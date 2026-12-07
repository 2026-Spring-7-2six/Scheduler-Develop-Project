package com.example.scheduler.user.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.scheduler.schedule.repository.ScheduleRepository;
import com.example.scheduler.user.dto.UserCreateRequestDto;
import com.example.scheduler.user.dto.UserResponseDto;
import com.example.scheduler.user.dto.UserUpdateRequestDto;
import com.example.scheduler.user.entity.User;
import com.example.scheduler.user.exception.DuplicateEmailException;
import com.example.scheduler.user.exception.UserHasSchedulesException;
import com.example.scheduler.user.exception.UserNotFoundException;
import com.example.scheduler.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class UserService {
    private final UserRepository userRepository;
    private final ScheduleRepository scheduleRepository;

    @Transactional 
    public UserResponseDto createUser(UserCreateRequestDto requestDto) {
        if(userRepository.existsByEmail(requestDto.email())) {
            throw new DuplicateEmailException("이미 사용중인 이메일입니다.");
        }
        User user = requestDto.toEntity();
        User savedUser = userRepository.save(user);
        return new UserResponseDto(savedUser);
    }

    @Transactional(readOnly = true)
    public List<UserResponseDto> getUsers() {
        return userRepository.findAll().stream()
            .map(UserResponseDto::new)
            .toList();
    }

    @Transactional(readOnly = true)
    public UserResponseDto getUser(Integer id) {
        User user  = findUserById(id);
        return new UserResponseDto(user);
    }

    @Transactional 
    public UserResponseDto updateUser(Integer id, UserUpdateRequestDto requestDto) {
        User user = findUserById(id);
        user.update(requestDto.name(), requestDto.email());
        userRepository.flush();
        return new UserResponseDto(user);
    }

    @Transactional 
    public void deleteUser(Integer id) {
        User user = findUserById(id);
        if(scheduleRepository.existsByUser(user)) {
            throw new UserHasSchedulesException("해당 유저에게 등록된 일정이 있어 삭제할 수 없습니다. ID: " + id);
        }
        userRepository.delete(user);
    }

    private User findUserById(Integer id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("해당 유저가 존재하지 않습니다. ID: " + id));
    }
}

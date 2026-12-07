package com.example.scheduler.user.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.scheduler.common.config.PasswordEncoder;
import com.example.scheduler.common.exception.ForbiddenException;
import com.example.scheduler.schedule.repository.ScheduleRepository;
import com.example.scheduler.user.dto.*;
import com.example.scheduler.user.entity.User;
import com.example.scheduler.user.exception.*;
import com.example.scheduler.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class UserService {
    private final UserRepository userRepository;
    private final ScheduleRepository scheduleRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional 
    public UserResponseDto createUser(UserCreateRequestDto requestDto) {
        if(userRepository.existsByEmail(requestDto.email())) {
            throw new DuplicateEmailException("이미 사용중인 이메일입니다.");
        }

        String encodedPassword = passwordEncoder.encode(requestDto.password());
        User user = requestDto.toEntity(encodedPassword);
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
    public UserResponseDto updateUser(Integer id, Integer loginUserId, UserUpdateRequestDto requestDto) {
        User user = findUserById(id);
        if (!user.getId().equals(loginUserId)) {
            throw new ForbiddenException("본인 계정만 수정할 수 있습니다.");
        }

        user.update(requestDto.name(), requestDto.email());
        userRepository.flush();
        return new UserResponseDto(user);
    }

    @Transactional 
    public void deleteUser(Integer id, Integer loginUserId) {
        User user = findUserById(id);
        if (!user.getId().equals(loginUserId)) {
            throw new ForbiddenException("본인 계정만 삭제할 수 있습니다.");
        }

        if(scheduleRepository.existsByUser(user)) {
            throw new UserHasSchedulesException("해당 유저에게 등록된 일정이 있어 삭제할 수 없습니다. ID: " + id);
        }
        userRepository.delete(user);
    }

    @Transactional(readOnly = true)
    public LoginResponseDto login(LoginRequestDto requestDto) {
        User user = userRepository.findByEmail(requestDto.email())
            .orElseThrow(() -> new LoginFailedException("일치하는 이메일이 없습니다."));
        if (!passwordEncoder.matches(requestDto.password(), user.getPassword())) {
            throw new LoginFailedException("비밀번호가 일치하지 않습니다.");
        }
        return new LoginResponseDto(user);
    }

    private User findUserById(Integer id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("해당 유저가 존재하지 않습니다. ID: " + id));
    }
}

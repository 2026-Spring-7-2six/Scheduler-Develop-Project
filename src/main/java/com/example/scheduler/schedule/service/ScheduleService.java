package com.example.scheduler.schedule.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.scheduler.schedule.dto.ScheduleCreateRequestDto;
import com.example.scheduler.schedule.dto.ScheduleResponseDto;
import com.example.scheduler.schedule.dto.ScheduleUpdateRequestDto;
import com.example.scheduler.schedule.entity.Schedule;
import com.example.scheduler.schedule.exception.ScheduleNotFoundException;
import com.example.scheduler.schedule.repository.ScheduleRepository;
import com.example.scheduler.user.entity.User;
import com.example.scheduler.user.exception.UserNotFoundException;
import com.example.scheduler.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class ScheduleService {
    private final ScheduleRepository scheduleRepository;
    private final UserRepository userRepository;

    @Transactional
    public ScheduleResponseDto createSchedule(ScheduleCreateRequestDto requestDto) {
        User user = userRepository.findById(requestDto.userId())
            .orElseThrow(() -> new UserNotFoundException("해당 유저가 존재하지 않습니다. ID: " + requestDto.userId()));

        Schedule schedule = requestDto.toEntity(user);
        Schedule savedSchedule = scheduleRepository.save(schedule);
        return new ScheduleResponseDto(savedSchedule);
    }

    @Transactional(readOnly = true)
    public List<ScheduleResponseDto> getSchedules() {
        List<Schedule> schedules = scheduleRepository.findAllByOrderByUpdatedAtDesc();

        return schedules.stream()
            .map(ScheduleResponseDto::new)
            .toList();
    }

    @Transactional(readOnly = true)
    public ScheduleResponseDto getSchedule(Integer id) {
        Schedule schedule = findScheduleById(id);
        return new ScheduleResponseDto(schedule);
    }

    @Transactional
    public ScheduleResponseDto updateSchedule(Integer id, ScheduleUpdateRequestDto requestDto) {
        Schedule schedule = findScheduleById(id);
        schedule.update(requestDto.title(), requestDto.content());
        scheduleRepository.flush();
        return new ScheduleResponseDto(schedule);
    }

    @Transactional
    public void deleteSchedule(Integer id) {
        Schedule schedule = findScheduleById(id);
        scheduleRepository.delete(schedule);
    }

    private Schedule findScheduleById(Integer id) {
        return scheduleRepository.findById(id)
            .orElseThrow(() -> new ScheduleNotFoundException("해당 일정이 존재하지 않습니다. ID: " + id));
    }
}
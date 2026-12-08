package com.example.scheduler.schedule.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.scheduler.comment.repository.CommentRepository;
import com.example.scheduler.common.exception.ForbiddenException;
import com.example.scheduler.common.exception.InvalidQueryParameterException;
import com.example.scheduler.schedule.dto.ScheduleCreateRequestDto;
import com.example.scheduler.schedule.dto.SchedulePageResponseDto;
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
    private final CommentRepository commentRepository;

    @Transactional
    public ScheduleResponseDto createSchedule(Integer loginUserId, ScheduleCreateRequestDto requestDto) {
        User user = userRepository.findById(loginUserId)
            .orElseThrow(() -> new UserNotFoundException("해당 유저가 존재하지 않습니다. ID: " + loginUserId));

        Schedule schedule = requestDto.toEntity(user);
        Schedule savedSchedule = scheduleRepository.save(schedule);
        return new ScheduleResponseDto(savedSchedule);
    }

    @Transactional(readOnly = true)
    public List<ScheduleResponseDto> getSchedules(String userName, String sortBy, String direction) {
        if (!List.of("id", "user.name", "createdAt", "updatedAt").contains(sortBy)) {
            throw new InvalidQueryParameterException("지원하지 않는 정렬 기준입니다.");
        }

        if (!List.of("asc", "desc").contains(direction)) {
            throw new InvalidQueryParameterException("지원하지 않는 정렬 방향입니다.");
        }

        Sort sort = Sort.by(Sort.Direction.fromString(direction), sortBy);

        List<Schedule> schedules = (userName != null && !userName.isBlank()) ? scheduleRepository.findByUser_Name(userName, sort) : scheduleRepository.findAll(sort);

        return schedules.stream()
            .map(ScheduleResponseDto::new)
            .toList();
    }

    @Transactional(readOnly = true)
    public ScheduleResponseDto getSchedule(Integer id) {
        Schedule schedule = findScheduleById(id);
        return new ScheduleResponseDto(schedule);
    }

    @Transactional(readOnly = true)
    public Page<SchedulePageResponseDto> getSchedulesByPage(Pageable pageable) {
        Page<Schedule> schedulePage = scheduleRepository.findAll(pageable);

        return schedulePage.map(schedule -> {
            int commentCount = commentRepository.countByScheduleId(schedule.getId());
            return SchedulePageResponseDto.from(schedule, commentCount);
        });
    }

    @Transactional
    public ScheduleResponseDto updateSchedule(Integer id, Integer loginUserId, ScheduleUpdateRequestDto requestDto) {
        Schedule schedule = findScheduleById(id);
        if (!schedule.getUser().getId().equals(loginUserId)) {
            throw new ForbiddenException("본인이 작성한 일정만 수정할 수 있습니다.");
        }

        schedule.update(requestDto.title(), requestDto.content());
        scheduleRepository.flush();
        return new ScheduleResponseDto(schedule);
    }

    @Transactional
    public void deleteSchedule(Integer id, Integer loginUserId) {
        Schedule schedule = findScheduleById(id);
        if (!schedule.getUser().getId().equals(loginUserId)) {
            throw new ForbiddenException("본인이 작성한 일정만 삭제할 수 있습니다.");
        }

        scheduleRepository.delete(schedule);
    }

    private Schedule findScheduleById(Integer id) {
        return scheduleRepository.findById(id)
            .orElseThrow(() -> new ScheduleNotFoundException("해당 일정이 존재하지 않습니다. ID: " + id));
    }
}
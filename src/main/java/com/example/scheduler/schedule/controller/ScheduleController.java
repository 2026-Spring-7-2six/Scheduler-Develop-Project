package com.example.scheduler.schedule.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.scheduler.common.SessionUtil;
import com.example.scheduler.schedule.dto.ScheduleCreateRequestDto;
import com.example.scheduler.schedule.dto.SchedulePageResponseDto;
import com.example.scheduler.schedule.dto.ScheduleResponseDto;
import com.example.scheduler.schedule.dto.ScheduleUpdateRequestDto;
import com.example.scheduler.schedule.service.ScheduleService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController 
@RequestMapping("/schedules")
@RequiredArgsConstructor 
public class ScheduleController {
    private final ScheduleService scheduleService;

    @PostMapping
    public ResponseEntity<ScheduleResponseDto> createSchedule(@Valid @RequestBody ScheduleCreateRequestDto requestDto, HttpSession session) {
        Integer loginUserId = SessionUtil.getLoginUserId(session);
        
        ScheduleResponseDto responseDto = scheduleService.createSchedule(loginUserId, requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

    @GetMapping
    public ResponseEntity<List<ScheduleResponseDto>> getSchedules(@RequestParam(required = false) String userName, @RequestParam(defaultValue = "updatedAt") String sortBy, @RequestParam(defaultValue = "desc") String direction) {
        List<ScheduleResponseDto> responseDtos = scheduleService.getSchedules(userName, sortBy, direction);
        return ResponseEntity.ok(responseDtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ScheduleResponseDto> getSchedule(@PathVariable Integer id) {
        ScheduleResponseDto responseDto = scheduleService.getSchedule(id);
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping("/page")
    public ResponseEntity<Page<SchedulePageResponseDto>> getSchedulesByPage(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("updatedAt").descending());
        Page<SchedulePageResponseDto> responseDto = scheduleService.getSchedulesByPage(pageable);
        return ResponseEntity.ok(responseDto);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ScheduleResponseDto> updateSchedule(@PathVariable Integer id, @Valid @RequestBody ScheduleUpdateRequestDto requestDto, HttpSession session) {        
        Integer loginUserId = SessionUtil.getLoginUserId(session);

        ScheduleResponseDto responseDto = scheduleService.updateSchedule(id, loginUserId, requestDto);
        return ResponseEntity.ok(responseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSchedule(@PathVariable Integer id, HttpSession session) {
        Integer loginUserId = SessionUtil.getLoginUserId(session);

        scheduleService.deleteSchedule(id, loginUserId);
        return ResponseEntity.noContent().build();
    }
}

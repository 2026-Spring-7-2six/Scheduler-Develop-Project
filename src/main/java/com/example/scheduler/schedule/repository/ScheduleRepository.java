package com.example.scheduler.schedule.repository;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.scheduler.schedule.entity.Schedule;
import com.example.scheduler.user.entity.User;

public interface ScheduleRepository extends JpaRepository<Schedule, Integer> {
    List<Schedule> findByUser_Name(String name, Sort sort);
    boolean existsByUser(User user);
}

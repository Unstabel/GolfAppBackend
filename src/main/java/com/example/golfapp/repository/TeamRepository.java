package com.example.golfapp.repository;

import com.example.golfapp.model.Team;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TeamRepository extends JpaRepository<Team, Long> {
    List<Team> findByTrainerId(Long trainerId);
    List<Team> findByMembers_Id(Long userId);

}

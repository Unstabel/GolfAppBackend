package com.example.golfapp.repository;

import com.example.golfapp.model.Message;
import com.example.golfapp.model.Team;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByTeamIdOrderByTimestampAsc(Long teamId);

List<Message> findByTeamId(Long teamId);

}
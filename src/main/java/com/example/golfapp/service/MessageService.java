package com.example.golfapp.service;

import com.example.golfapp.model.AppUser;
import com.example.golfapp.model.Message;
import com.example.golfapp.model.Team;
import com.example.golfapp.repository.AppUserRepository;
import com.example.golfapp.repository.MessageRepository;
import com.example.golfapp.repository.TeamRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MessageService {

    private final MessageRepository messageRepo;
    private final AppUserRepository userRepo;
    private final TeamRepository teamRepo;

    public MessageService(MessageRepository messageRepo, AppUserRepository userRepo, TeamRepository teamRepo) {
        this.messageRepo = messageRepo;
        this.userRepo = userRepo;
        this.teamRepo = teamRepo;
    }

    public List<Message> getMessagesForTeam(Long teamId, Long userId) {
    AppUser user = userRepo.findById(userId).orElseThrow();
    Team team = teamRepo.findById(teamId).orElseThrow();

    if (!team.getTrainer().getId().equals(userId) &&
        team.getMembers().stream().noneMatch(m -> m.getId().equals(userId))) {
        throw new RuntimeException("Du har ikke adgang til denne chat.");
    }

    return messageRepo.findByTeamIdOrderByTimestampAsc(teamId);
}

public Message sendMessage(Long teamId, Long userId, String content) {
    AppUser sender = userRepo.findById(userId).orElseThrow();
    Team team = teamRepo.findById(teamId).orElseThrow();

    if (!team.getTrainer().getId().equals(userId) &&
        team.getMembers().stream().noneMatch(m -> m.getId().equals(userId))) {
        throw new RuntimeException("Du kan ikke sende beskeder til dette hold.");
    }

    Message msg = new Message();
    msg.setSender(sender);
    msg.setTeam(team);
    msg.setContent(content);
    msg.setTimestamp(LocalDateTime.now());

    return messageRepo.save(msg);
}

}

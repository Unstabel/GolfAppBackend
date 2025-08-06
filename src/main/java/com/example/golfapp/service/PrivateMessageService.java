package com.example.golfapp.service;

import com.example.golfapp.model.AppUser;
import com.example.golfapp.model.PrivateMessage;
import com.example.golfapp.model.Team;
import com.example.golfapp.repository.AppUserRepository;
import com.example.golfapp.repository.PrivateMessageRepository;
import com.example.golfapp.repository.TeamRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PrivateMessageService {

    private final PrivateMessageRepository repo;
    private final AppUserRepository userRepo;
    private final TeamRepository teamRepo;

    public PrivateMessageService(PrivateMessageRepository repo, AppUserRepository userRepo, TeamRepository teamRepo) {
        this.repo = repo;
        this.userRepo = userRepo;
        this.teamRepo = teamRepo;
    }

    public List<PrivateMessage> getMessages(Long teamId, Long userId, Long otherId) {
        AppUser user = userRepo.findById(userId).orElseThrow();
        AppUser other = userRepo.findById(otherId).orElseThrow();
        Team team = teamRepo.findById(teamId).orElseThrow();

        return repo.findByTeamAndSenderAndReceiverOrTeamAndSenderAndReceiverOrderByTimestampAsc(
                team, user, other, team, other, user
        );
    }

    public PrivateMessage sendMessage(Long teamId, Long senderId, Long receiverId, String content) {
        AppUser sender = userRepo.findById(senderId).orElseThrow();
        AppUser receiver = userRepo.findById(receiverId).orElseThrow();
        Team team = teamRepo.findById(teamId).orElseThrow();

        PrivateMessage msg = new PrivateMessage();
        msg.setSender(sender);
        msg.setReceiver(receiver);
        msg.setTeam(team);
        msg.setContent(content);
        msg.setTimestamp(LocalDateTime.now());

        return repo.save(msg);
    }


    public List<PrivateMessage> getMessagesBetweenUsers(Long user1Id, Long user2Id) {
    AppUser user1 = userRepo.findById(user1Id)
        .orElseThrow(() -> new RuntimeException("User1 not found"));
    AppUser user2 = userRepo.findById(user2Id)
        .orElseThrow(() -> new RuntimeException("User2 not found"));

    return repo.findConversationBetweenUsers(user1, user2);
}





}

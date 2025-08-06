package com.example.golfapp.service;

import com.example.golfapp.model.AppUser;
import com.example.golfapp.model.Team;
import com.example.golfapp.repository.AppUserRepository;
import com.example.golfapp.repository.TeamRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeamService {
    private final TeamRepository repo;
    private final AppUserRepository appUserRepository;


    public TeamService(TeamRepository repo, AppUserRepository appUserRepository) {
    this.repo = repo;
    this.appUserRepository = appUserRepository;
}


    public List<Team> getAllTeams() {
        return repo.findAll();
    }

    public Team getTeam(Long id) {
        return repo.findById(id).orElse(null);
    }

    public List<Team> getTeamsByTrainerId(Long trainerId) {
        return repo.findByTrainerId(trainerId);
    }

    public void addMemberToTeam(Long teamId, Long userId) {
    Team team = repo.findById(teamId)
        .orElseThrow(() -> new RuntimeException("Team not found"));

    AppUser user = appUserRepository.findById(userId)
        .orElseThrow(() -> new RuntimeException("User not found"));

    if (!team.getMembers().contains(user)) {
        team.getMembers().add(user);
        repo.save(team);
    }
    }

    public void removeMemberFromTeam(Long teamId, Long userId) {
    Team team = repo.findById(teamId)
        .orElseThrow(() -> new RuntimeException("Team not found"));

    AppUser user = appUserRepository.findById(userId)
        .orElseThrow(() -> new RuntimeException("User not found"));

    team.getMembers().remove(user);
    repo.save(team);
    }



}
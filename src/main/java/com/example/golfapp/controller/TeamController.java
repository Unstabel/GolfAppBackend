package com.example.golfapp.controller;

import com.example.golfapp.model.Team;
import com.example.golfapp.service.TeamService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/teams")
public class TeamController {
    private final TeamService service;

    public TeamController(TeamService service) {
        this.service = service;
    }

    @GetMapping("/trainer/{trainerId}")
    public ResponseEntity<List<Team>> getTeamsByTrainer(@PathVariable Long trainerId) {
        List<Team> teams = service.getTeamsByTrainerId(trainerId);
        return ResponseEntity.ok(teams);
    }


    @PostMapping("/{teamId}/join")
public ResponseEntity<String> joinTeam(
        @PathVariable Long teamId,
        @RequestParam Long userId) {

    service.addMemberToTeam(teamId, userId);
    return ResponseEntity.ok("Tilmelding gennemført");
}

@DeleteMapping("/{teamId}/leave")
public ResponseEntity<String> leaveTeam(@PathVariable Long teamId, @RequestParam Long userId) {
    service.removeMemberFromTeam(teamId, userId);
    return ResponseEntity.ok("Afmeldt");
}

    
    
    @GetMapping
    public List<Team> getAll() {
        return service.getAllTeams();
    }

    @GetMapping("/{id}")
    public Team getOne(@PathVariable Long id) {
        return service.getTeam(id);
    }
}
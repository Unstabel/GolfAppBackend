package com.example.golfapp.controller;

import com.example.golfapp.model.Message;
import com.example.golfapp.model.Team;
import com.example.golfapp.service.MessageService;
import com.example.golfapp.service.TeamService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
@CrossOrigin(origins = "http://localhost:5173")
public class MessageController {

    private final MessageService service;

    public MessageController(MessageService service) {
        this.service = service;
    }

    @GetMapping("/{teamId}")
public List<Message> getMessages(
    @PathVariable Long teamId,
    @RequestParam Long userId
) {
    return service.getMessagesForTeam(teamId, userId);
}


    @PostMapping("/{teamId}/send")
    public Message sendMessage(
        @PathVariable Long teamId,
        @RequestParam Long userId,
        @RequestBody String content
    ) {
        return service.sendMessage(teamId, userId, content);
    }
}
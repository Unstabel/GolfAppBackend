package com.example.golfapp.controller;

import com.example.golfapp.model.PrivateMessage;
import com.example.golfapp.service.PrivateMessageService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/private-messages")
@CrossOrigin(origins = "http://localhost:5173")
public class PrivateMessageController {

    private final PrivateMessageService service;

    public PrivateMessageController(PrivateMessageService service) {
        this.service = service;
    }

    @GetMapping
public List<PrivateMessage> getMessages(
    @RequestParam Long user1,
    @RequestParam Long user2
) {
    return service.getMessagesBetweenUsers(user1, user2);
}


    @GetMapping("/{teamId}")
    public List<PrivateMessage> getMessages(
            @PathVariable Long teamId,
            @RequestParam Long userId,
            @RequestParam Long otherId
    ) {
        return service.getMessages(teamId, userId, otherId);
    }

    @PostMapping("/{teamId}/send")
    public PrivateMessage sendMessage(
            @PathVariable Long teamId,
            @RequestParam Long senderId,
            @RequestParam Long receiverId,
            @RequestBody String content
    ) {
        return service.sendMessage(teamId, senderId, receiverId, content);
    }
}

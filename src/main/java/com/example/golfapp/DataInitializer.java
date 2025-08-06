package com.example.golfapp;

import com.example.golfapp.model.Team;
import com.example.golfapp.model.AppUser;
import com.example.golfapp.repository.TeamRepository;
import com.example.golfapp.repository.AppUserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {

    private final AppUserRepository userRepository;
    private final TeamRepository teamRepository;

    public DataInitializer(AppUserRepository userRepository, TeamRepository teamRepository) {
        this.userRepository = userRepository;
        this.teamRepository = teamRepository;
    }

    @PostConstruct
    public void init() {
        // Create a trainer
        AppUser trainer = new AppUser();
        trainer.setName("Thomas Træner");
        trainer.setEmail("thomas@golfklub.dk");
        trainer.setRole("TRAINER");
        trainer.setPassword("123");
        userRepository.save(trainer);

        // Create a member
        AppUser member = new AppUser();
        member.setName("Maria Medlem");
        member.setEmail("maria@eksempel.dk");
        member.setRole("MEMBER");
        member.setPassword("123");
        userRepository.save(member);

        // Create teams
        Team t1 = new Team();
        t1.setName("Begynderhold Mandag");
        t1.setDescription("Holdtræning for begyndere hver mandag kl. 17.");
        t1.setTrainer(trainer);
        teamRepository.save(t1);

        Team t2 = new Team();
        t2.setName("Letøvede Onsdag");
        t2.setDescription("Letøvet træning onsdage kl. 18.");
        t2.setTrainer(trainer);
        teamRepository.save(t2);
    }
}
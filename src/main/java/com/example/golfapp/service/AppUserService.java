package com.example.golfapp.service;

import com.example.golfapp.model.AppUser;
import com.example.golfapp.repository.AppUserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppUserService {
    private final AppUserRepository repo;

    public AppUserService(AppUserRepository repo) {
        this.repo = repo;
    }

    public AppUser getUser(Long id) {
        return repo.findById(id).orElse(null);
    }

    public List<AppUser> getAllUsers() {
        return repo.findAll();
    }

    public AppUser getUserByEmail(String email) {
     return repo.findByEmail(email);
}


}
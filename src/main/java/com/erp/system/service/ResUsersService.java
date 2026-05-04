package com.erp.system.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.erp.system.entity.ResUsers;
import com.erp.system.repository.ResUsersRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResUsersService {

    private final ResUsersRepository usersRepository;

    public List<ResUsers> findAll() {
        return usersRepository.findAll();
    }

    public ResUsers findById(Long id) {
        return usersRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public ResUsers findByUsername(String username) {
        return usersRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Username not found"));
    }

    public ResUsers save(ResUsers user) {
        return usersRepository.save(user);
    }

    public void delete(Long id) {
        usersRepository.deleteById(id);
    }
}

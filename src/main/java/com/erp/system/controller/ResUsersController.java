package com.erp.system.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.erp.system.entity.ResUsers;
import com.erp.system.service.ResUsersService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class ResUsersController {

    private final ResUsersService usersService;

    @GetMapping
    public List<ResUsers> getAll() {
        return usersService.findAll();
    }

    @GetMapping("/{id}")
    public ResUsers getById(@PathVariable Long id) {
        return usersService.findById(id);
    }

    @GetMapping("/username/{username}")
    public ResUsers getByUsername(@PathVariable String username) {
        return usersService.findByUsername(username);
    }

    @PostMapping
    public ResUsers create(@RequestBody ResUsers user) {
        return usersService.save(user);
    }

    @PutMapping("/{id}")
    public ResUsers update(@PathVariable Long id, @RequestBody ResUsers user) {
        user.setUserId(id);
        return usersService.save(user);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        usersService.delete(id);
    }
}

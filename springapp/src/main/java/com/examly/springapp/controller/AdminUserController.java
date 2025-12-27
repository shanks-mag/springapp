package com.examly.springapp.controller;

import com.examly.springapp.model.AdminUser;
import com.examly.springapp.service.AdminUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/admin", produces = "application/json")
public class AdminUserController {

  @Autowired
  private AdminUserService adminUserService;

  @PostMapping(value = "/create", consumes = "application/json")
  public ResponseEntity<AdminUser> addAdmin(@RequestBody AdminUser admin) {
    return ResponseEntity.ok(adminUserService.saveAdminUser(admin));
  }

  @GetMapping("/{id}")
  public ResponseEntity<AdminUser> getAdminById(@PathVariable Long id) {
    return ResponseEntity.ok(adminUserService.getAdminUserById(id));
  }

  @PutMapping(value = "/{id}", consumes = "application/json")
  public ResponseEntity<AdminUser> updateAdmin(@PathVariable Long id,
               @RequestBody AdminUser admin) {
    admin.setId(id);
    return ResponseEntity.ok(adminUserService.saveAdminUser(admin));
  }

  @GetMapping
  public ResponseEntity<List<AdminUser>> getAllAdmins() {
    return ResponseEntity.ok(adminUserService.getAllAdminUsers());
  }
}


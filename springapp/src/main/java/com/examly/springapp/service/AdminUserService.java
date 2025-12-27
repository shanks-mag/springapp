package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.AdminUser;
import com.examly.springapp.repository.AdminUserRepository;

import java.util.List;

@Service
public class AdminUserService {
  
  @Autowired
  private AdminUserRepository adminUserRepo;

  public AdminUser saveAdminUser(AdminUser adminUser) {
    return adminUserRepo.save(adminUser);
  }

  public AdminUser getAdminUserById(Long id) {
    return adminUserRepo.findById(id).orElse(null);
  }

  public List<AdminUser> getAllAdminUsers() {
    return adminUserRepo.findAll();
  }

  public AdminUser createAdminUser(AdminUser adminUser){
    return adminUserRepo.save(adminUser);
  }
  
  public AdminUser fetchByadminId(Long adminUserId){
    return adminUserRepo.findById(adminUserId).orElse(null);
  }
}


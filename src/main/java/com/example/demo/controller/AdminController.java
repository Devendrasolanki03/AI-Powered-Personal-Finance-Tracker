//package com.example.demo.controller;
//
//
//
//import java.util.List;
//
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//
//import com.example.demo.entity.User;
//import com.example.demo.service.UserService;
//
//@RestController
//@RequestMapping("/admin")
//public class AdminController {
//	@Autowired
//	private UserService service;
//	
//    @PreAuthorize("hasRole('ADMIN')")
//    @GetMapping("/dashboard")
//    public String adminDashboard() {
//        return "Admin Dashboard Accessed";
//    }
//    @PreAuthorize("hasRole('ADMIN')")
//    @GetMapping("/allusers")
//    public ResponseEntity<List<User>> getAllUsers() {
//        List<User> list = service.getAllUsers();
//
//        if (list.isEmpty()) {
//            return ResponseEntity.noContent().build(); 
//        }
//
//        return ResponseEntity.ok(list);
//    }
//    // ADMIN
//    @PreAuthorize("hasRole('ADMIN')")
//    @GetMapping("/{id}")
//    public User getUser(@PathVariable Long id) {
//        return service.getUserById(id);
//    }
//
//   
//
//    // ADMIN
//    @PreAuthorize("hasRole('ADMIN')")
//    @PutMapping("/{id}")
//    public User updateUser(@PathVariable Long id,
//                           @RequestBody User user) {
//        return service.updateUser(id, user);
//    }
//
//   
//    @PreAuthorize("hasRole('ADMIN')")
//    @DeleteMapping("/{id}")
//    public String deleteUser(@PathVariable Long id) {
//        service.deleteUser(id);
//        return "User deleted successfully";
//    }
//
//}
package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:3000")
public class AdminController {

    @Autowired
    private UserService service;

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/dashboard")
    public String adminDashboard() {
        return "Admin Dashboard Accessed";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/allusers")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> list = service.getAllUsers();

        if (list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(list);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return service.getUserById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        return service.updateUser(id, user);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        service.deleteUser(id);
        return "User deleted successfully";
    }
}


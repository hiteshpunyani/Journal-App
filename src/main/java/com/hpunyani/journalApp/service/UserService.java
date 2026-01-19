package com.hpunyani.journalApp.service;

import com.hpunyani.journalApp.entity.JournalEntry;
import com.hpunyani.journalApp.entity.User;
import com.hpunyani.journalApp.repository.JournalEntryRepository;
import com.hpunyani.journalApp.repository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
public class UserService {

    @Autowired
    private UserRepository userRepository;

    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public boolean saveNewUser(User myEntry){
        try{
            myEntry.setPassword(passwordEncoder.encode(myEntry.getPassword()));
            myEntry.setRoles(Arrays.asList("ADMIN"));
            userRepository.save(myEntry);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void saveEntry(User myEntry){
        userRepository.save(myEntry);
    }

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public Optional<User> getEntryById(ObjectId id){
        return userRepository.findById(id);
    }

    public void deleteEntryById(ObjectId id){
        userRepository.deleteById(id);
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}

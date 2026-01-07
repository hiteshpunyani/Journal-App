package com.hpunyani.journalApp.service;

import com.hpunyani.journalApp.entity.JournalEntry;
import com.hpunyani.journalApp.entity.User;
import com.hpunyani.journalApp.repository.JournalEntryRepository;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@Component
@Slf4j
public class JournalEntryService {

  @Autowired
  private JournalEntryRepository journalEntryRepository;

  @Autowired
  private UserService userService;

  @Transactional
  public void saveEntry(JournalEntry myEntry, String userName) {
   try{
     User user = userService.findByUsername(userName);
     myEntry.setDate(LocalDateTime.now());
     JournalEntry saved=journalEntryRepository.save(myEntry);
     user.getJournalEntries().add(saved);
     userService.saveEntry(user);
   }catch (Exception e){
     throw new RuntimeException("An error occurred while saving the journal entry: " + e.getMessage());
   }
  }

  public void saveEntry(JournalEntry myEntry){
    myEntry.setDate(LocalDateTime.now());
    journalEntryRepository.save(myEntry);
  }

  public List<JournalEntry> getAllEntries() {
    return journalEntryRepository.findAll();
  }

  public Optional<JournalEntry> getEntryById(ObjectId id){
    return journalEntryRepository.findById(id);
  }

  @Transactional
  public void deleteEntryById(ObjectId id, String userName){
    try {
      User user = userService.findByUsername(userName);
      boolean removed = user.getJournalEntries().removeIf(x -> x.getId().equals(id));
      if(removed){
        userService.saveEntry(user);
        journalEntryRepository.deleteById(id);
      }
    } catch (Exception e) {
      log.error("Error deleting journal entry with id {}: {}", id, e.getMessage());
      throw new RuntimeException("An error occurred while deleting the entry.",e);
    }

  }

}

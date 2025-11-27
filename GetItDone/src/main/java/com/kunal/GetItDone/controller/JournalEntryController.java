package com.kunal.GetItDone.controller;

import Entity.JournalEntry;
import Service.JournalEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/_journal")
public class JournalEntryController {
        @Autowired
        private JournalEntryService journalEntryService;
    @GetMapping
    public List<JournalEntry> getAll() {
        return null;
    }
    @PostMapping
    public boolean createEntry(@RequestBody JournalEntry myEntry){
        journalEntryService.saveEntry(myEntry);
        return true;
    }

    @GetMapping("id/{myId}")
    public JournalEntry getById(@PathVariable Long myId){
        return null;
    }
    @DeleteMapping("id/{myId}")
    public JournalEntry deleteById(@PathVariable Long myId){
        return null;
    }

    @PutMapping("id/{id}")
    public JournalEntry UpdateById(@PathVariable Long id,@RequestBody  JournalEntry myEntry){
        return null;
    }

}

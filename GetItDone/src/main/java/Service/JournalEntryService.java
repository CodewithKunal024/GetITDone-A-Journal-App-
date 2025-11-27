package Service;

import Entity.JournalEntry;
import Repository.JournalEntryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class JournalEntryService {
    @Autowired
    private JournalEntryRepo journalentryrepo;
    public void saveEntry(JournalEntry journalEntry){
        journalentryrepo.save(journalEntry);

    }
}

package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final SequenceGeneratorService sequenceGenerator;

    @Autowired
    public AccountService(AccountRepository accountRepository,
                          SequenceGeneratorService sequenceGenerator) {
        this.accountRepository = accountRepository;
        this.sequenceGenerator = sequenceGenerator;
    }

    public Account save(Account account) {
        if (account.getId() == null || account.getId().isEmpty()) {
            // Generate the next numeric sequence and set as string ID
            long seqId = sequenceGenerator.getNextSequence("account_sequence");
            account.setId(String.valueOf(seqId));
        }
        return accountRepository.save(account);
    }

    public Account findById(String id) {
        return accountRepository.findById(id).orElse(null);
    }

    public Account deleteById(String id) {
        Optional<Account> acc = accountRepository.findById(id);
        acc.ifPresent(account -> accountRepository.deleteById(id));
        return acc.orElse(null);
    }

    public List<Account> findAll() {
        return accountRepository.findAll();
    }
}

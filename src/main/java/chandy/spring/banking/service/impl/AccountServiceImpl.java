package chandy.spring.banking.service.impl;

import chandy.spring.banking.dto.AccountRequest;
import chandy.spring.banking.dto.AccountResponse;
import chandy.spring.banking.entity.Account;
import chandy.spring.banking.repository.AccountRepository;
import chandy.spring.banking.service.AccountService;
import org.springframework.stereotype.Service;
import chandy.spring.banking.exception.BusinessException;
import chandy.spring.banking.exception.DuplicateResourceException;
import chandy.spring.banking.exception.ResourceNotFoundException;
import java.math.BigDecimal;
import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountResponse saveAccount(AccountRequest request) {
        if (accountRepository.existsByAccountName(request.accountName())) {
            throw new DuplicateResourceException("Account name already exists: " + request.accountName());
        }
        Account account = new Account();
        account.setAccountName(request.accountName());
        account.setBalance(request.balance());

        return AccountResponse.fromEntity(accountRepository.save(account));
    }

    @Override
    public List<AccountResponse> getAll() {
        return accountRepository.findAll()
                .stream()
                .map(AccountResponse::fromEntity)
                .toList();
    }

    @Override
    public AccountResponse getAccountById(Integer id) {
        return AccountResponse.fromEntity(findAccountOrThrow(id));
    }

    @Override
    public AccountResponse updatedAccount(Integer id, AccountRequest request) {
        Account existingAccount = findAccountOrThrow(id);
        if (accountRepository.existsByAccountNameAndIdNot(request.accountName(), id)) {
            throw new DuplicateResourceException("Account name already exists: " + request.accountName());
        }
        existingAccount.setAccountName(request.accountName());
        existingAccount.setBalance(request.balance());

        return AccountResponse.fromEntity(accountRepository.save(existingAccount));
    }

    @Override
    public void deletedAccount(Integer id) {
        Account account = findAccountOrThrow(id);
        if (account.getBalance().compareTo(BigDecimal.ZERO) > 0) {
            throw new BusinessException("Cannot delete an account that still has money");
        }
        accountRepository.delete(account);
    }

    private Account findAccountOrThrow(Integer id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id));
    }
}

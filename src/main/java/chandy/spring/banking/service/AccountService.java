package chandy.spring.banking.service;

import chandy.spring.banking.dto.AccountRequest;
import chandy.spring.banking.dto.AccountResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
//@RequiredArgsConstructor
public interface AccountService {
    AccountResponse saveAccount(AccountRequest request);

    List<AccountResponse> getAll();

    AccountResponse getAccountById(Integer id);

    AccountResponse updatedAccount(Integer id, AccountRequest request);

    void deletedAccount(Integer id);

}
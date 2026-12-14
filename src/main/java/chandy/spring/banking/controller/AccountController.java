package chandy.spring.banking.controller;

import chandy.spring.banking.dto.AccountRequest;
import chandy.spring.banking.dto.AccountResponse;
import chandy.spring.banking.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponse createAccount(@Valid @RequestBody AccountRequest accountRequest) {
        return accountService.saveAccount(accountRequest);
    }
    @GetMapping
    public List<AccountResponse> getAll() {
        return accountService.getAll();
    }

    @GetMapping("/{id}")
    public AccountResponse findById(@PathVariable Integer id) {
        return accountService.getAccountById(id);
    }

    @PutMapping("/{id}")
    public AccountResponse updatedAccount(@PathVariable Integer id, @RequestBody AccountRequest account){
        return accountService.updatedAccount(id, account);
    }

    @DeleteMapping("/{id}")
    public String deletedAccount(@PathVariable Integer id){
        accountService.deletedAccount(id);
        return "Deleted success";
    }




}
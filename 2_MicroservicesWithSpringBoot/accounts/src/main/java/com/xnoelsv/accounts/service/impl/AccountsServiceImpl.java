package com.xnoelsv.accounts.service.impl;

import com.xnoelsv.accounts.dto.CustomerDTO;
import com.xnoelsv.accounts.repository.AccountsRepository;
import com.xnoelsv.accounts.repository.CustomerRepository;
import com.xnoelsv.accounts.service.IAccountsService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AccountsServiceImpl implements IAccountsService {

    private AccountsRepository accountsRepository;
    private CustomerRepository customerRepository;

    @Override
    public void createAccount(CustomerDTO customerDTO) {

    }

}

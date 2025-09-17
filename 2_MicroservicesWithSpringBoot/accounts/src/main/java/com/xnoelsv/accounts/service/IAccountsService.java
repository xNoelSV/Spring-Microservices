package com.xnoelsv.accounts.service;

import com.xnoelsv.accounts.dto.CustomerDTO;

public interface IAccountsService {

    /**
     * Create account.
     * @param customerDTO - CustomerDTO object containing customer details.
     */
    void createAccount(CustomerDTO customerDTO);

}

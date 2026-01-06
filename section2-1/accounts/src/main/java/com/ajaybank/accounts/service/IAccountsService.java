package com.ajaybank.accounts.service;

import com.ajaybank.accounts.dto.CustomerDto;

public interface IAccountsService {

    /**
     * Create a new account for the given customer.
     *
     * @param customerDto - CustomerDto object
     */
    void createAccount(CustomerDto customerDto);
    /**
     * Fetch account details for the given mobile number.
     *
     * @param mobileNumber - Mobile number of the customer
     * @return CustomerDto object containing account details
     */
    CustomerDto fetchAccount(String mobileNumber);

    /**
     * Update account details for the given customer.
     *
     * @param customerDto - CustomerDto object
     * @return boolean indicating success or failure of the update operation
     */
    boolean updateAccount(CustomerDto customerDto);

    /**
     * Delete account for the given mobile number.
     *
     * @param mobileNumber - Mobile number of the customer
     * @return boolean indicating success or failure of the delete operation
     */
    boolean deleteAccount(String mobileNumber);
}

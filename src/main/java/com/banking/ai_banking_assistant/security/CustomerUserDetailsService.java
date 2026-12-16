package com.banking.ai_banking_assistant.security;

import com.banking.ai_banking_assistant.entity.Customer;
import com.banking.ai_banking_assistant.repository.CustomerRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomerUserDetailsService implements UserDetailsService {

    private final CustomerRepository customerRepository ;

    public CustomerUserDetailsService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository ;
    }


    @Override
    public UserDetails loadUserByUsername(String customerId) throws UsernameNotFoundException {

        Customer customer = customerRepository.findByCustomerId(customerId)
                                                .orElseThrow(() ->
                                                                new UsernameNotFoundException("Customer not found: " + customerId)
                                                            ) ;
        return User.withUsername(customer.getCustomerId())
                .password(customer.getPassword())
                .roles("CUSTOMER")
                .build();
    }
}

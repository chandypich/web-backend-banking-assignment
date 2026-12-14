package chandy.spring.banking.service.impl;

import chandy.spring.banking.dto.CustomerRequest;
import chandy.spring.banking.dto.CustomerResponse;
import chandy.spring.banking.entity.Customer;
import chandy.spring.banking.exception.ResourceNotFoundException;
import chandy.spring.banking.repository.CustomerRepository;
import chandy.spring.banking.service.CustomerService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public CustomerResponse createCustomer(CustomerRequest customerRequest) {
        Customer customer = new Customer();
        customer.setFullName(customerRequest.fullName());
        customer.setEmail(customerRequest.email());
        customer.setPhoneNumber(customerRequest.phoneNumber());
        customer.setCreatedAt(LocalDateTime.now());

        return CustomerResponse.fromCustomerEntity(customerRepository.save(customer));
    }

    @Override
    public List<CustomerResponse> getAllCustomer() {
        return customerRepository.findAll()
                .stream()
                .map(CustomerResponse::fromCustomerEntity)
                .toList();
    }

    @Override
    public CustomerResponse getCustomerById(Long id) {
        return CustomerResponse.fromCustomerEntity(findCustomerById(id));
    }

    @Override
    public CustomerResponse updateCustomer(Long id, CustomerRequest customerRequest) {
        Customer existingCustomer = findCustomerById(id);
        existingCustomer.setFullName(customerRequest.fullName());
        existingCustomer.setEmail(customerRequest.email());
        existingCustomer.setPhoneNumber(customerRequest.phoneNumber());

        return CustomerResponse.fromCustomerEntity(customerRepository.save(existingCustomer));
    }

    @Override
    public void deleteCustomer(Long id) {
        customerRepository.delete(findCustomerById(id));
    }

    private Customer findCustomerById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));
    }
}
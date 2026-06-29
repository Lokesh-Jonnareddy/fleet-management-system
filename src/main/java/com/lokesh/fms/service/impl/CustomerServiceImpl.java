package com.lokesh.fms.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lokesh.fms.dto.CustomerDto;
import com.lokesh.fms.entity.Customer;
import com.lokesh.fms.repository.CustomerRepository;
import com.lokesh.fms.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public CustomerDto saveCustomer(CustomerDto customerDto) {

        Customer customer = new Customer();

        customer.setName(customerDto.getName());
        customer.setEmail(customerDto.getEmail());
        customer.setPhoneNumber(customerDto.getPhoneNumber());
        customer.setAddress(customerDto.getAddress());
        customer.setStatus(customerDto.getStatus());

        Customer savedCustomer = customerRepository.save(customer);

        CustomerDto response = new CustomerDto();

        response.setId(savedCustomer.getId());
        response.setName(savedCustomer.getName());
        response.setEmail(savedCustomer.getEmail());
        response.setPhoneNumber(savedCustomer.getPhoneNumber());
        response.setAddress(savedCustomer.getAddress());
        response.setStatus(savedCustomer.getStatus());

        return response;
    }

    @Override
    public List<CustomerDto> getAllCustomers() {

        List<Customer> customers = customerRepository.findAll();
        List<CustomerDto> customerDtos = new ArrayList<>();

        for (Customer customer : customers) {

            CustomerDto dto = new CustomerDto();

            dto.setId(customer.getId());
            dto.setName(customer.getName());
            dto.setEmail(customer.getEmail());
            dto.setPhoneNumber(customer.getPhoneNumber());
            dto.setAddress(customer.getAddress());
            dto.setStatus(customer.getStatus());

            customerDtos.add(dto);
        }

        return customerDtos;
    }

    @Override
    public CustomerDto getCustomerById(Long id) {

        Customer customer = customerRepository.findById(id).orElse(null);

        if (customer == null) {
            return null;
        }

        CustomerDto dto = new CustomerDto();

        dto.setId(customer.getId());
        dto.setName(customer.getName());
        dto.setEmail(customer.getEmail());
        dto.setPhoneNumber(customer.getPhoneNumber());
        dto.setAddress(customer.getAddress());
        dto.setStatus(customer.getStatus());

        return dto;
    }

    @Override
    public CustomerDto updateCustomer(Long id, CustomerDto customerDto) {

        Customer customer = customerRepository.findById(id).orElse(null);

        if (customer == null) {
            return null;
        }

        customer.setName(customerDto.getName());
        customer.setEmail(customerDto.getEmail());
        customer.setPhoneNumber(customerDto.getPhoneNumber());
        customer.setAddress(customerDto.getAddress());
        customer.setStatus(customerDto.getStatus());

        Customer updatedCustomer = customerRepository.save(customer);

        CustomerDto response = new CustomerDto();

        response.setId(updatedCustomer.getId());
        response.setName(updatedCustomer.getName());
        response.setEmail(updatedCustomer.getEmail());
        response.setPhoneNumber(updatedCustomer.getPhoneNumber());
        response.setAddress(updatedCustomer.getAddress());
        response.setStatus(updatedCustomer.getStatus());

        return response;
    }

    @Override
    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }
}
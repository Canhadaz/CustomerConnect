package tech.buildrun.customerconnect.dto;

public record UpdateCustomerDto(String name,
                                String cpf,
                                String email,
                                String number) {}

package tech.buildrun.customerconnect.dto;

public record CreateCustomerDto(String name,
                                String cpf,
                                String email,
                                String number) {}

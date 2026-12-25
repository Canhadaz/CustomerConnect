package tech.buildrun.customerconnect.dto;

public record PaginationResponse (Integer page,
                                  Integer pageSize,
                                  Long totalElements,
                                  Integer totalPages){}

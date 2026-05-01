package com.celimar.hexagonal.adapters.in.controller.exception.dto;

import java.io.Serializable;

public record ErrorDto(Long timestamp, Integer status, String message, String path) implements Serializable {
}

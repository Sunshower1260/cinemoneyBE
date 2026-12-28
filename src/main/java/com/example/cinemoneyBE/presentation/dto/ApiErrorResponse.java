package com.example.cinemoneyBE.presentation.dto;

import java.util.Map;

public record ApiErrorResponse(
                int status,
                String message,
                String code,
                Map<String, String> errors) {
}

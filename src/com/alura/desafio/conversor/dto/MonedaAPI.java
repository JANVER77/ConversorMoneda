package com.alura.desafio.conversor.dto;

import java.util.Map;

public record MonedaAPI(
        String result,
        String base_code,
        Map<String, Double> conversion_rates
) {}

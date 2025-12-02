package com.demo.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.demo.dto.SumRequest;
import com.demo.dto.SumResponse;

import java.math.BigDecimal;

@RestController
@RequestMapping("/stats")
@CrossOrigin(origins = "http://localhost:4200")
public class StatsController {

    @PostMapping("/sum")
    public ResponseEntity<SumResponse> calculateSum(@RequestBody SumRequest request) {
        BigDecimal sum = request.getNumbers().stream()
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return ResponseEntity.ok(new SumResponse(sum));
    }
}
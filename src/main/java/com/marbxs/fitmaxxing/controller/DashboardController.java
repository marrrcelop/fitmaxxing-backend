package com.marbxs.fitmaxxing.controller;

import com.marbxs.fitmaxxing.dto.DashboardResponse;
import com.marbxs.fitmaxxing.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping
    public DashboardResponse getDashboard(
            @RequestParam Long userId,
            @RequestParam(required = false) LocalDate date
    ) {
        LocalDate selectedDate = date != null ? date : LocalDate.now();

        return dashboardService.getDashboard(userId, selectedDate);
    }
}

package com.example.demo.service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Income;
import com.example.demo.exception.InvalidRequestException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.IncomeRepository;

@Service
public class ReportService {

    private final IncomeRepository incomeRepo;

    public ReportService(IncomeRepository incomeRepo) {
        this.incomeRepo = incomeRepo;
    }

    // ================= MONTHLY =================
    public List<Income> getMonthlyIncome(String email, YearMonth month) {

        if (email == null || email.isBlank()) {
            throw new InvalidRequestException("Email is required");
        }

        LocalDate start = month.atDay(1);
        LocalDate end = month.atEndOfMonth();

        List<Income> list = incomeRepo.findMonthlyIncome(email, start, end);

        if (list.isEmpty()) {
            throw new ResourceNotFoundException("No income found for this month");
        }

        return list;
    }


    public Map<String, Double> getMonthlyIncomeSummary(String email, YearMonth month) {
        LocalDate start = month.atDay(1);
        LocalDate end = month.atEndOfMonth();
        Double total = incomeRepo.getMonthlyTotalIncome(email, start, end);
        if (total == null) total = 0.0;

        Map<String, Double> map = new HashMap<>();
        map.put("month", (double) month.getMonthValue());
        map.put("totalIncome", total);
        return map;
    }

    // ================= YEARLY =================
    public List<Income> getYearlyIncome(String email, int year) {
        return incomeRepo.findYearlyIncome(email, year);
    }

    public Map<String, Double> getYearlyIncomeSummary(String email, int year) {
        Double total = incomeRepo.getYearlyTotalIncome(email, year);
        if (total == null) total = 0.0;

        Map<String, Double> map = new HashMap<>();
        map.put("year", (double) year);
        map.put("totalIncome", total);
        return map;
    }

    // ✅ Monthly breakdown of a year (Chart)
    public Map<String, Double> getYearlyMonthlyIncomeChart(String email, int year) {
        List<Object[]> data = incomeRepo.getYearlyMonthlyIncomeChart(email, year);

        Map<String, Double> chart = new LinkedHashMap<>();
        for (Object[] row : data) {
            Integer month = (Integer) row[0];
            Double total = (Double) row[1];
            chart.put("Month " + month, total);
        }
        return chart;
    }
}

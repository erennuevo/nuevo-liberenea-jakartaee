package org.eclipse.jakarta.infrastracture.repository;

import java.util.ArrayList;
import java.util.List;

import org.eclipse.jakarta.dto.ReportDto;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ReportRepository {
    private List<ReportDto> reports = new ArrayList<>();
    private int currentId = 1;

    public List<ReportDto> findAll() {
        return reports;
    }

    public void create(ReportDto report) {
    	report.setId(currentId++);
        reports.add(report);
    }
    
    public ReportDto read(int id) {
    	return reports.stream().filter(report -> report.getId() == id)
                .findFirst()
                .orElse(null);
    }
    
    public void delete(ReportDto report) {
        this.reports.remove(report); 
    }
    
    public void update(ReportDto report, String newTitle, String newDetail) {
    	report.setTitle(newTitle);
    	report.setDetail(newDetail);
    }
}
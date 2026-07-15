package org.eclipse.jakarta.backingbean;

import java.io.Serializable;

import org.eclipse.jakarta.dto.ReportDto;
import org.eclipse.jakarta.infrastracture.repository.ReportRepository;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@SessionScoped
public class ReportUpdateBean implements Serializable {
	
    private ReportDto selectedReport;
    
    @Inject
    private ReportRepository reportRepository;
	
    public String selectReport(ReportDto report){
        this.selectedReport = report;
        
        return "/reportEdit.xhtml?faces-redirect=true";
    }
    
    public String saveReport() {
    	reportRepository.update(selectedReport, selectedReport.getTitle(), selectedReport.getDetail());
    	return "/reportList.xhtml?faces-redirect=true";
    }

	public ReportDto getSelectedReport() {
		return selectedReport;
	}

	public void setSelectedReport(ReportDto selectedReport) {
		this.selectedReport = selectedReport;
	}
	
}
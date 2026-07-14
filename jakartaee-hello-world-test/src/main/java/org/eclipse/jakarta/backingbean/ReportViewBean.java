package org.eclipse.jakarta.backingbean;

import java.io.Serializable;

import org.eclipse.jakarta.dto.ReportDto;
import org.eclipse.jakarta.infrastracture.repository.ReportRepository;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@SessionScoped
public class ReportViewBean implements Serializable {
	
    private ReportDto selectedReport;
    
    @Inject
    private ReportRepository reportRepository;
	
    public String viewReport(ReportDto report) {
    	this.selectedReport = report;
        return "/reportView.xhtml?faces-redirect=true";
    }
    
	public ReportDto getSelectedReport() {
		return selectedReport;
	}

	public void setSelectedReport(ReportDto selectedReport) {
		this.selectedReport = selectedReport;
	}
	
}
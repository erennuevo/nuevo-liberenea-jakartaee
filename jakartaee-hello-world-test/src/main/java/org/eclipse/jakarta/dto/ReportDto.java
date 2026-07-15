package org.eclipse.jakarta.dto;

import java.io.Serializable;

import jakarta.validation.constraints.NotBlank;

public class ReportDto implements Serializable {
    @NotBlank(message = "You cannot leave the title blank.")
    private int id;
    private String title;
    private String detail;

    public ReportDto() {}

    public ReportDto(String title, String detail) {
        this.title = title;
        this.detail = detail;
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }
}
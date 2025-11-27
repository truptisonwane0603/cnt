package com.example.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "student_result")
public class StudentResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Student details
    @NotBlank
    private String name;

    @NotBlank
    private String prn;

    @NotBlank
    private String branch;

    @NotBlank
    private String year;

    // ANN
    @Min(0) @Max(30)
    private Integer annMse;

    @Min(0) @Max(70)
    private Integer annEse;

    // CN
    @Min(0) @Max(30)
    private Integer cnMse;

    @Min(0) @Max(70)
    private Integer cnEse;

    // DAA
    @Min(0) @Max(30)
    private Integer daaMse;

    @Min(0) @Max(70)
    private Integer daaEse;

    // CC
    @Min(0) @Max(30)
    private Integer ccMse;

    @Min(0) @Max(70)
    private Integer ccEse;

    // computed
    private Integer totalMarks; // out of 400
    private Double cgpa; // out of 10

    public StudentResult() {}

    // --- compute method ---
    public void computeTotalsAndCgpa(){
        int annTotal = (annMse != null ? annMse : 0) + (annEse != null ? annEse : 0);
        int cnTotal  = (cnMse  != null ? cnMse  : 0) + (cnEse  != null ? cnEse  : 0);
        int daaTotal = (daaMse != null ? daaMse : 0) + (daaEse != null ? daaEse : 0);
        int ccTotal  = (ccMse  != null ? ccMse  : 0) + (ccEse  != null ? ccEse  : 0);

        this.totalMarks = annTotal + cnTotal + daaTotal + ccTotal;

        if (this.totalMarks != null) {
            double raw = ((double) this.totalMarks / 400.0) * 10.0;
            this.cgpa = Math.round(raw * 100.0) / 100.0;
        } else {
            this.cgpa = 0.0;
        }
    }

    // --- getters & setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPrn() { return prn; }
    public void setPrn(String prn) { this.prn = prn; }

    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }

    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }

    public Integer getAnnMse() { return annMse; }
    public void setAnnMse(Integer annMse) { this.annMse = annMse; }

    public Integer getAnnEse() { return annEse; }
    public void setAnnEse(Integer annEse) { this.annEse = annEse; }

    public Integer getCnMse() { return cnMse; }
    public void setCnMse(Integer cnMse) { this.cnMse = cnMse; }

    public Integer getCnEse() { return cnEse; }
    public void setCnEse(Integer cnEse) { this.cnEse = cnEse; }

    public Integer getDaaMse() { return daaMse; }
    public void setDaaMse(Integer daaMse) { this.daaMse = daaMse; }

    public Integer getDaaEse() { return daaEse; }
    public void setDaaEse(Integer daaEse) { this.daaEse = daaEse; }

    public Integer getCcMse() { return ccMse; }
    public void setCcMse(Integer ccMse) { this.ccMse = ccMse; }

    public Integer getCcEse() { return ccEse; }
    public void setCcEse(Integer ccEse) { this.ccEse = ccEse; }

    public Integer getTotalMarks() { return totalMarks; }
    public void setTotalMarks(Integer totalMarks) { this.totalMarks = totalMarks; }

    public Double getCgpa() { return cgpa; }
    public void setCgpa(Double cgpa) { this.cgpa = cgpa; }
}

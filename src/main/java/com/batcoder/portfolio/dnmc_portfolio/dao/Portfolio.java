package com.batcoder.portfolio.dnmc_portfolio.dao;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Portfolio entity representing a user's professional portfolio")
public class Portfolio {

    @Schema(description = "Unique identifier for the portfolio document", example = "portfolio123")
    private String _id;
    
    @Schema(description = "Revision identifier for CouchDB", example = "1-abc123def456")
    private String _rev;
    
    @Schema(description = "User identifier associated with this portfolio", example = "user123")
    private String user_id;
    
    @Schema(description = "Full name of the portfolio owner", example = "John Doe")
    private String name;
    
    @Schema(description = "List of professional positions held", example = "[\"Software Engineer\", \"Senior Developer\"]")
    private List<String> position;
    
    @Schema(description = "List of contact information", example = "[\"+1-555-0123\", \"john.doe@email.com\"]")
    private List<String> contact;
    
    @Schema(description = "List of email addresses", example = "[\"john.doe@email.com\", \"john.doe@company.com\"]")
    private List<String> email;
    
    @Schema(description = "LinkedIn profile URL", example = "https://linkedin.com/in/johndoe")
    private String linkedInHyperLink;
    
    @Schema(description = "Current location", example = "San Francisco, CA")
    private String location;
    
    @Schema(description = "Personal description or summary", example = "Experienced software engineer with 5+ years in web development")
    private String aboutMe;
    
    @Schema(description = "List of major projects completed")
    private List<MajorProject> majorProjects;
    
    @Schema(description = "Employment history")
    private List<EmploymentHistory> employmentHistory;
    
    @Schema(description = "Academic background")
    private List<AcademicHistory> academicHistory;
    
    @Schema(description = "Professional roles and responsibilities")
    private Roles roles;
    
    @Schema(description = "Technical and soft skills")
    private Skills skills;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Schema(description = "Major project information")
    public static class MajorProject {
        @Schema(description = "Project title", example = "E-commerce Platform")
        private String title;
        
        @Schema(description = "Project description", example = "Built a scalable e-commerce platform using Spring Boot and React")
        private String description;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Schema(description = "Employment history entry")
    public static class EmploymentHistory {
        @Schema(description = "Job position", example = "Senior Software Engineer")
        private String position;
        
        @Schema(description = "Organization name", example = "Tech Corp")
        private String organization;
        
        @Schema(description = "Detailed role information")
        private List<RoleDetail> roles;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Schema(description = "Detailed role information")
    public static class RoleDetail {
        @Schema(description = "Specific role title", example = "Backend Developer")
        private String role;
        
        @Schema(description = "Work location", example = "San Francisco, CA")
        private String location;
        
        @Schema(description = "Start year", example = "2020")
        private String startYear;
        
        @Schema(description = "End year", example = "2023")
        private String endYear;
        
        @Schema(description = "Work details and responsibilities", example = "Developed REST APIs and microservices")
        private String workDetails;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Schema(description = "Academic history entry")
    public static class AcademicHistory {
        @Schema(description = "Degree obtained", example = "Bachelor of Science")
        private String degree;
        
        @Schema(description = "Field of study", example = "Computer Science")
        private String branch;
        
        @Schema(description = "University name", example = "Stanford University")
        private String university;
        
        @Schema(description = "Start year", example = "2016")
        private String startYear;
        
        @Schema(description = "End year", example = "2020")
        private String endYear;
        
        @Schema(description = "University location", example = "Stanford, CA")
        private String location;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Schema(description = "Professional roles and responsibilities")
    public static class Roles {
        @Schema(description = "Technology roles", example = "[\"Full Stack Developer\", \"DevOps Engineer\"]")
        private List<String> technology;
        
        @Schema(description = "Management roles", example = "[\"Team Lead\", \"Project Manager\"]")
        private List<String> management;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Schema(description = "Skills categorization")
    public static class Skills {
        @Schema(description = "Primary skills", example = "[\"Java\", \"Spring Boot\", \"React\"]")
        private List<String> primary;
        
        @Schema(description = "Secondary skills", example = "[\"Docker\", \"AWS\", \"MongoDB\"]")
        private List<String> secondary;
    }
}

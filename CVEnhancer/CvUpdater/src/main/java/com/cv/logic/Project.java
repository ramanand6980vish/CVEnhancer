package com.cv.logic;

import java.util.List;

public class Project {

    private String title;
    private String technologies;
    private List<String> description;

    public Project(String title, String technologies, List<String> description) {
        this.title = title;
        this.technologies = technologies;
        this.description = description;
    }
    
    public Project() {};

    public void setTitle(String title) {
		this.title = title;
	}

	public void setTechnologies(String technologies) {
		this.technologies = technologies;
	}

	public void setDescription(List<String> description) {
		this.description = description;
	}

	public String getTitle() {
        return title;
    }

    public String getTechnologies() {
        return technologies;
    }

    public List<String> getDescription() {
        return description;
    }
}
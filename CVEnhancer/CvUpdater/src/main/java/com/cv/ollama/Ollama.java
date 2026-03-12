package com.cv.ollama;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.stereotype.Service;

import com.cv.logic.Project;
import com.cv.skill.SkillResponse;

import tools.jackson.databind.ObjectMapper;

@Service
public class Ollama {

	private final OllamaChatModel chat;

	public Ollama(OllamaChatModel chat) {
		this.chat = chat;
	}
	public String analyze(String jd) {
		String prompt = """
				Extract important technical skills from this job description.
				Return only skill names.

				Job Description:
				""" + jd;

		return chat.call(prompt);
	}
	
	public List<String> matchSkills(List<String> jobskills, List<String> myskills) throws Exception {

	    String prompt = """
	You are a strict skill matching engine.

	My Skills:
	""" + myskills + """

	Job Required Skills:
	""" + jobskills + """

	Rules:
	1. Case-insensitive matching.
	2. If a job skill appears inside a skill from "My Skills", treat it as a match.
	3. Return the skill EXACTLY as written in "My Skills".

	Return ONLY valid JSON:

	{
	 "matchedSkills":["skill1","skill2"]
	}
	""";

	    String response = chat.call(prompt);

	    System.err.println("RAW AI RESPONSE:\n" + response);

	    response = response.replace("```json", "")
	                       .replace("```", "")
	                       .trim();

	    int start = response.indexOf("{");
	    int end = response.lastIndexOf("}");

	    if (start == -1 || end == -1) {
	        throw new RuntimeException("Invalid AI response: " + response);
	    }

	    String json = response.substring(start, end + 1);

//	    System.err.println("CLEAN JSON:\n" + json);

	    ObjectMapper mapper = new ObjectMapper();
	    SkillResponse result = mapper.readValue(json, SkillResponse.class);

	    return result.getMatchedSkills();
	}
	
	public List<String> exactAndPartialMatch(List<String> jobSkills, List<String> mySkills) {

	    Set<String> matched = new HashSet<>();

	    for (String job : jobSkills) {
	        String jobLower = job.toLowerCase().trim();

	        for (String my : mySkills) {
	            String myLower = my.toLowerCase().trim();

	            if (myLower.equals(jobLower)) {
	                matched.add(my);
	            }
	            else if (myLower.contains(jobLower) || jobLower.contains(myLower)) {
	                matched.add(my);
	            }
	        }
	    }

	    return new ArrayList<>(matched);
	}
	
	
	public List<Project> enhanceProject(List<Project> projects, String jd) {

	    List<Project> result = new ArrayList<>();

	    for (Project project : projects) {

	        String prompt = """
	SYSTEM ROLE:
	You are a strict resume rewriting engine.
	You ONLY rewrite project descriptions.
	You NEVER explain anything.

	JOB DESCRIPTION:
	""" + jd + """

	PROJECT DATA:

	Title:
	""" + project.getTitle() + """

	Technologies:
	""" + project.getTechnologies() + """

	Description:
	""" + project.getDescription() + """

	TASK:

	Step 1:
	Compare the project technologies with the job description.

	Step 2:
	If there is technology overlap (Java ↔ Java, SQL ↔ MySQL etc.) rewrite the description.

	Step 3:
	If there is NO overlap return the ORIGINAL description exactly.

	CONSTRAINTS:

	- Never add technologies not present in the project.
	- Never replace the technology stack.
	- Never explain reasoning.
	- Output exactly 3 sentences.
	- Plain text only.
	- Separate sentences using newline.

	OUTPUT FORMAT:

	<RESULT>
	Sentence 1
	Sentence 2
	Sentence 3
	</RESULT>
	""";

	        String response = chat.call(prompt).trim();

	        // Extract RESULT block safely
	        int start = response.indexOf("<RESULT>");
	        int end = response.indexOf("</RESULT>");

	        if (start != -1 && end != -1) {
	            response = response.substring(start + 8, end).trim();
	        } else {
	            // fallback → use original description
	            response = String.join("\n", project.getDescription());
	        }

	        List<String> description = Arrays.stream(response.split("\n"))
	                .map(String::trim)
	                .map(s -> s.replace("<RESULT>", ""))
	                .map(s -> s.replace("</RESULT>", ""))
	                .map(s -> s.replaceAll("^[•\\-*]\\s*", ""))
	                .map(s -> s.replaceAll("^[0-9]+\\.\\s*", ""))
	                .filter(s -> !s.isEmpty())
	                .toList();

	        Project newProject = new Project();
	        newProject.setTitle(project.getTitle());
	        newProject.setTechnologies(project.getTechnologies());
	        newProject.setDescription(description);

	        result.add(newProject);
	    }

	    return result;
	}
}
	


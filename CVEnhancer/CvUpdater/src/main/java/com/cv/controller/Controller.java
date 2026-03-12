package com.cv.controller;



import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.cv.details.SkillandJD;
import com.cv.logic.CVRequest;
import com.cv.logic.Pdf;
import com.cv.logic.Project;
import com.cv.ollama.Ollama;

import org.springframework.core.io.ClassPathResource;
//import com.openhtmltopdf.resource.Resource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;

@RestController
public class Controller {
	
	@Autowired
	Ollama oo;
	
//	public List<List<String>> chunkSkills(List<String> skills, int chunkSize) {
//
//	    List<List<String>> chunks = new ArrayList<>();
//
//	    for (int i = 0; i < skills.size(); i += chunkSize) {
//	        chunks.add(skills.subList(i, Math.min(i + chunkSize, skills.size())));
//	    }
//
//	    return chunks;
//	}
//	
	@PostMapping("/cvData")
	public ResponseEntity<String> getSkill(@RequestBody CVRequest cvrequest) throws Exception {
		
		List<String> ll=cvrequest.getSkills();
		
		
		List<String>matchSkill=oo.exactAndPartialMatch(ll,SkillandJD.MY_SKILLS);
		
		List<Project> projects=oo.enhanceProject(SkillandJD.PROJECTS,cvrequest.getJd());
		StringBuilder skillHtml = new StringBuilder();

		for(int i = 0; i < matchSkill.size(); i++){
		    skillHtml.append(matchSkill.get(i));

		    if(i != matchSkill.size() - 1){
		        skillHtml.append(", ");
		    }
		}
		StringBuilder projectHtml = new StringBuilder();

		for(Project p : projects){
		    projectHtml.append("<h3>").append(p.getTitle()).append("</h3>");
		    projectHtml.append("<p><b>Technologies:</b> ")
		               .append(p.getTechnologies())
		               .append("</p>");

		    projectHtml.append("<ul>");

		    for(String d : p.getDescription()){
		        projectHtml.append("<li>").append(d).append("</li>");
		    }

		    projectHtml.append("</ul>");
		}
		
		ClassPathResource resource = new ClassPathResource("templates/resume.html");

		String template = new String(resource.getInputStream().readAllBytes());
		
//		String template = Files.readString(Paths.get("resume.html"));
		template = template.replace("{{skills}}", skillHtml.toString());
		template = template.replace("{{projects}}", projectHtml.toString());
		
//		System.out.println(template);
		Pdf.generatePdf(template);
		
//		for(String ss:matchSkill)System.out.println(ss);
		
		
		
		
		return ResponseEntity.ok()
	            .header("Content-Type", "text/html")
	            .body(template);
	}
	
	@GetMapping("/download-resume")
	public ResponseEntity<Resource> downloadResume() throws Exception {

	    Path path = Paths.get("resumes/resume.pdf");

	    Resource resource = new UrlResource(path.toUri());


	    return ResponseEntity.ok()
	            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=resume.pdf")
	            .contentType(MediaType.APPLICATION_PDF)
	            .body(resource);
	}
	
	
	
	
	
	
//	public  List<Project> cvProjectDescEnhancer(List<Project> pp,String jd) {
//	List<Project> Description=oo.enhanceProject(pp, jd);
//		for(Project ll:Description) {
//			System.out.println(ll.getTitle());
//			System.err.println(ll.getTechnologies());
//			System.out.println(ll.getDescription());
//		}
//		return Description;
//	}

}

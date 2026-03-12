package com.cv.details;

import java.util.List;

import com.cv.logic.Project;

public class SkillandJD {
	
	public static final List<String> MY_SKILLS = List.of(
			"Java","Core Java","Advanced Java",
			"Object Oriented Programming","Encapsulation","Inheritance","Polymorphism","Abstraction",
			"Exception Handling","Multithreading","Concurrency","Thread Synchronization",
			"Java Streams","Lambda Expressions","Functional Interfaces",
			"File Handling","Serialization","Deserialization","Reflection API","Garbage Collection","JVM",

			"Collections Framework","ArrayList","LinkedList","Vector","Stack","Queue","Deque",
			"PriorityQueue","HashMap","LinkedHashMap","TreeMap",
			"HashSet","LinkedHashSet","TreeSet",
			"Iterator","ListIterator","Comparable","Comparator",

			"Servlet","JSP","JSTL","JDBC",
			"Session Management","Cookie Handling","Request Dispatcher",
			"MVC Architecture","Web Application Development",
			"Server Side Programming","Servlet Filters","Servlet Listeners",
			"programming",

			"Spring Framework","Spring Core","Spring Boot","Spring MVC",
			"Spring ORM","Spring Data JPA","Spring JPA","Spring AI",
			"Spring Security","Spring Web","Spring WebFlux",
			"Spring AOP","Spring Validation","Spring Actuator",
			"Dependency Injection","Inversion of Control","Bean Lifecycle",

			"Hibernate","JPA","ORM",
			"Entity Mapping","JPQL","Criteria API",
			"Lazy Loading","Eager Loading",
			"OneToOne Mapping","OneToMany Mapping","ManyToOne Mapping","ManyToMany Mapping",

			"MySQL","PostgreSQL","MongoDB","Redis","Oracle Database",
			"SQL","Relational Database","NoSQL",
			"Database Design","Database Normalization",
			"Indexes","Stored Procedures","Triggers",
			"Transactions","ACID Properties","CRUD Operations","Query Optimization",

			"REST API","RESTful Web Services","API Development",
			"Microservices","Monolithic Architecture",
			"Service Oriented Architecture","API Gateway",
			"JSON","XML","HTTP","HTTPS","WebSocket","gRPC","API Versioning",

			"HTML","HTML5","CSS","CSS3","JavaScript","TypeScript",
			"React","Frontend Development","Responsive Web Design",
			"DOM Manipulation","State Management","Single Page Application",

			"Maven","Gradle","Git","GitHub",
			"Docker","CI/CD",
			"Postman","OpenAPI","API Testing",

			"JUnit","Spring Boot Test",

			"Spring Security","JWT Authentication","OAuth2",
			"Authentication","Authorization","Role Based Access Control",
			"Password Encryption","Secure APIs",

			"Microservices Architecture","Layered Architecture","Clean Architecture",
			"Design Patterns","Singleton Pattern","Factory Pattern",
			"Repository Pattern","MVC Pattern","SOLID Principles"
			);

	public static final List<Project> PROJECTS = List.of(

		    new Project(
		        "BankEase Banking System",
		        "Java, Spring Boot, Spring Data JPA, MySQL, Maven, REST API",
		        List.of(
		            "Developed a secure banking system enabling users to create and manage bank accounts.",
		            "Implemented features such as balance inquiry, account statements, and profile management.",
		            "Built secure fund transfer functionality ensuring transaction integrity.",
		            "Integrated Spring Boot, JPA, and MySQL with REST APIs for efficient backend processing."
		        )
		    ),
		    new Project(
		        "EcoBin Waste Management System",
		        "Java, JDBC, Servlet, HTML, CSS, SQL",
		        List.of(
		            "Developed a web-based waste management platform with interactive user interface.",
		            "Implemented user authentication including login and registration functionality.",
		            "Connected the application with SQL database using JDBC for data management.",
		            "Used Java Servlets to enable dynamic interaction between frontend and backend."
		        )
		    ),
		    new Project(
		        "Online Compiler",
		        "JavaScript, TypeScript, React, CodeMirror API",
		        List.of(
		            "Developed a web-based online compiler supporting JavaScript and TypeScript execution.",
		            "Integrated CodeMirror API for real-time syntax highlighting and code editing.",
		            "Built dynamic user interface using React with efficient state management.",
		            "Implemented live code execution and error handling for seamless user experience."
		        )
		    )
		   
		);
	
}

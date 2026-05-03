package com.nit;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.nit.Repo.StudentRepo;
import com.nit.entity.Student;

import jakarta.transaction.Transactional;

@SpringBootApplication
public class CurdOpertionsApplication {

	public static void main(String[] args) {
		ApplicationContext con =SpringApplication.run(CurdOpertionsApplication.class, args);
		
		StudentRepo re= con.getBean(StudentRepo.class);
		    Student s1 = new Student();
		    s1.setId(1);
		    s1.setName("sandhya");
		    s1.setDepartment("IT");

		    Student s2 = new Student();
		    s2.setId(2);
		    s2.setName("seema");
		    s2.setDepartment("Non IT");

		    // 👉 Save again
		    re.save(s1);
		    re.save(s2);

		    // 👉 Fetch (return data)
		    Iterable<Student> all = re.findAll();
		    all.forEach(s -> System.out.println(s));
			  
		    // List<Student> s4=List.of(s1,s2); /// java 9 feature
		  //saving multiple user
		      //Iterable <Student>result=re.saveAll(s4);
		        // result.forEach(Studnet->{System.out.println(result);
		        	 
		         //});
		     
		 // 8 feature  //List<Student> list = new ArrayList<>();
		   // list.add(s1);
		    //list.add(s2);
		    //saving single user
		    //re.save(list);   // ✅ Correct  // ✅ Correct 
         // System.out.println(list);
		  
		  /* update 
		   Optional <Student>op= re.findById(2);
		     Student s2=op.get();
		     s2.setName("saniya");
		     re.save(s2);
		     System.out.println(s2);
		  */
		    
		    //how to get data // findbyid(id)= return optinal container your data 
		   
		    Iterable<Student> it=re.findAll();
		    //Iterator<Student> i= it.iterator();
		    it.forEach(s3->{System.out.println();});
	
		    
		    // delete th useer
		    
		   /* System.out.println("Before delete: " + re.findAll());

		    re.deleteById(1);

		    System.out.println("After delete: " + re.findAll());
		    System.out.println("delect");
		  
		Iterable <Student>all=re.findAll();
		 all.forEach(s1->System.out.println(s1));
		 re.deleteAll(all);*/
	
	
}}
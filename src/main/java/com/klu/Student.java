package com.klu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component

public class Student 
{
	@Autowired
	Course c1;
	public void display()
	{
		System.out.println("Course name:"+c1.getCourseName());
	}
	

}

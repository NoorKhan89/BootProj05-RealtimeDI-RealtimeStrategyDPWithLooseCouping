package com.nt;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ImportResource;
import org.springframework.core.env.Environment;

import com.nt.controller.CollegeOperationsController;
import com.nt.model.Employee;

@SpringBootApplication
@ImportResource("com/nt/cfgs/applicationContext.xml")
public class BootProj05RealtimeDiRealtimeStrategyDpApplication {

	@Autowired
	private Environment env;
	
	public BootProj05RealtimeDiRealtimeStrategyDpApplication()
	{
		System.out.println(
				"BootProj05RealtimeDiRealtimeStrategyDpApplication.BootProj05RealtimeDiRealtimeStrategyDpApplication()");
	}
	public static void main(String[] args) {
		//get  Accecs to IOC Container
		
		
	ApplicationContext ctx = SpringApplication.run(BootProj05RealtimeDiRealtimeStrategyDpApplication.class, args);
	// get controler class 
	CollegeOperationsController controller = ctx.getBean("clgController",CollegeOperationsController.class);
	
	
	// invoke the b.methode
	
	
	
	try
	{
		List<Employee> list = controller.showEmployeesByDesgs("CLERK","MANAGER","SALESMAN");

		System.out.println("BootProj05RealtimeDiRealtimeStrategyDpApplication.main()");
		list.forEach(emp ->{
			System.out.println("Details are found :: "+emp);
		});
		
	} 
	catch (Exception e)
	{
		e.printStackTrace();
	}
	
	((ConfigurableApplicationContext) ctx).close();
	
	}

}

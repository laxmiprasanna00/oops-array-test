package array;
import java.util.*;


class Employee{
	public String employeeName;
	public int employeeId;
	public String department;
	public Employee(String employeeName, int employeeId, String department) {
		super();
		this.employeeName = employeeName;
		this.employeeId = employeeId;
		this.department = department;
	}
	
}
class ProjectEmployee  extends Employee{
	public String projectName;
	public String projectRole;
	public int[] monthlyPerformance = new int[3];
	public ProjectEmployee(String employeeName, int employeeId, String department, String projectName,
			String projectRole, int[] monthlyPerformance) {
		super(employeeName, employeeId, department);
		this.projectName = projectName;
		this.projectRole = projectRole;
		this.monthlyPerformance = monthlyPerformance;
		System.out.println("Profile created ");
	}
public void updateprojectrole(String newprojectRole) {
		
		if(newprojectRole == null || newprojectRole.equals(" ")) {
			System.out.println("The Entered data is invaid Please Enter Valid Details");
		}
		else {
			projectRole = newprojectRole;
			System.out.println("updated sucessfully");
		}
	}
	
public void updateprojectName(String newprojectName) {
	
	if(newprojectName == null || newprojectName.equals(" ")) {
		System.out.println("The Entered data is invaid Please Enter Valid Details");
	}
	else {
		projectName = newprojectName;
		System.out.println("updated sucessfully");
	}
}
public void displayDetails() {
    System.out.println("--- Employee Details ---");
    System.out.println("Name : "+employeeName);
    System.out.println("Employee ID : "+employeeId);
    System.out.println("Department : "+department);    
    System.out.println(" Project Name :  " + projectName);
    System.out.println("Project Role  : " + projectRole);
}
public void averagePerformance() {
	int sum = 0;
    for (int score : monthlyPerformance) {
        sum += score;
    }
    

    double average = sum / 3.0;
    System.out.println("Average Performance Score: " + average);
}
	
}

	

public class EmployeeManagement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Employee Name :");
		String employeeName = sc.next();
		System.out.println("Enter Employee ID :");
		int employeeId = sc.nextInt();
		System.out.println("Enter Employee Department :");
		String department = sc.next();
		System.out.println("Enter Project Name :");
		String projectName = sc.next();
		System.out.println("Enter Project Role :");
		String projectRole = sc.next();
		System.out.println("Enter Monthly Performance Scores  :");
		int[] monthlyPerformance = new int[3];
		
		for(int i=0;i<monthlyPerformance.length;i++) {
			System.out.println("Enter" +(i+1)+" monthly score");
			monthlyPerformance[i]=sc.nextInt();
		}
		
		
		ProjectEmployee obj = new ProjectEmployee( employeeName,  employeeId,  department,  projectName,
				 projectRole, monthlyPerformance);
		
		boolean status=true;
		int choice = 0;
		while(status) {
		
			System.out.println("---menu----");
			System.out.println("1. Update Project Role");
			System.out.println("2. Update Project Name");
			System.out.println("3. View Employee Profile");
			System.out.println("4. View Average Performance");
			System.out.println("5. Exit  \n");
			
			System.out.println("enter choice :");
			choice = sc.nextInt();
			sc.next(); 
			switch(choice) {
			case 1:
				System.out.println("Enter new Project Role ");
				String newprojectRole = sc.next();
				obj.updateprojectrole(newprojectRole);
				break;
			
			case 2:
				System.out.println("Enter new Department name");
				String newprojectName = sc.next();
				obj.updateprojectName(newprojectName);
				break;
			
			case 3:
				obj.displayDetails();
				break;
				
			case 4:
				obj.averagePerformance();
				break;
			
			case 5 :
				System.out.println("Thank you");
				status=false;
				break;
			
			default:
                System.out.println("Invalid choice. Please try again.");
			}
			
		
		
		
	}
sc.close();
}
	
}


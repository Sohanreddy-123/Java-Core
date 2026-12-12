package code;

 class Employee{
	int id;
	String Name;
	int Salary;
	
	void workInOffice() {
		System.out.println("Is A Smart and clever Employee");
	}
	
	void breakTimeTaken() {
		System.out.println("15-20 min -Evening Break");
	}
}
public class ClassAndObject {

	public static void main(String[] args) {
		
		Employee Emp = new Employee();

		Emp.breakTimeTaken();
		Emp.workInOffice();
		
	}

}

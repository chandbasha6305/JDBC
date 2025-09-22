package jdbc1;
class empolyeeDet{
	private int id;
	private String name;
	private String gmail;
	private String department;
	private int salary;
	
	
	public empolyeeDet() {
		
	}
	public empolyeeDet(int id,String name,String gmail,String department, int salary) {
		this.id=id;
		this.name=name;
		this.gmail=gmail;
		this.department=department;
		this.salary=salary;
	}
	public void setId(int id) {
		this.id=id;
	}
	public int getId() {
		return id;
	}
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return name;
	}
	public void setGmail(String gmail) {
		this.gmail=gmail;
	}
	public String getGmail() {
		return gmail;
	}
	public void setDepartment(String Department) {
		this.department=department;
	}
	public String getDepartment() {
		return department;
	}
	public void setSalary(int salary) {
		this.salary=salary;
	}
	public int getSalary() {
		return salary;
	}
}





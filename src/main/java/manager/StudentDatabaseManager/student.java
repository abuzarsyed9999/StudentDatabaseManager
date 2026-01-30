package manager.StudentDatabaseManager;

public class student {  // i created my POjo 
	private int id;
	private String rollNo;
	private String name;
	private String branch;
	private String cgpa;
	private String email;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getRollNo() {
		return rollNo;
	}
	public void setRollNo(String rollNo) {
		this.rollNo = rollNo;
	}
	public String getName() {
		return name;
	}
	@Override
	public String toString() {
		return "student [id=" + id + ", rollNo=" + rollNo + ", name=" + name + ", branch=" + branch + ", cgpa=" + cgpa
				+ ", email=" + email + "]";
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public String getCgpa() {
		return cgpa;
	}
	public void setCgpa(String cgpa) {
		this.cgpa = cgpa;
	}
	public String getEmail() {
		return email;
	}
	public student(int id, String rollNo, String name, String branch, String cgpa, String email) {
		super();
		this.id = id;
		this.rollNo = rollNo;
		this.name = name;
		this.branch = branch;
		this.cgpa = cgpa;
		this.email = email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public student() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}

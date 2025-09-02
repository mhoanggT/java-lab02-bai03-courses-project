/**
 * @description this class represents a course with its attributes and methods
 * @author Thai Minh Hoang
 * @version 1.0
 * @created 02/09/2025 11:50 PM
 */
package edu.iuh.fit;

public class Course {
	private String id;
	private String title;
	private int credit;
	private String department;
	
	
	public Course() {
	}

	public Course(String id, String title, int credit, String department) {
		setId(id);
		setTitle(title);
		setCredit(credit);
		setDepartment(department);
	}

	public int getCredit() {
		return credit;
	}

	public void setCredit(int credit) {
		if(credit <= 0) {
			throw new IllegalArgumentException("Credit must be greater than 0");
		}
		this.credit = credit;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		if(department == null || department.trim().isEmpty()) {
			throw new IllegalArgumentException(
					"Department must not be empty");
		}
		this.department = department;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		if(id == null || id.length() < 3) {
			throw new IllegalArgumentException("ID must have at least 3 characters");
		}
		if(!(id.matches("[A-Z a-z 0-9]+"))) {
			throw new IllegalArgumentException("ID must contain only letters or digits");
		}
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		if(title == null || title.isEmpty()) {
			throw new IllegalArgumentException("Title must not be empty");
		}
		this.title = title;
	}
	
	@Override
	public boolean equals(Object o) {
	    if (this == o) return true;
	    if (!(o instanceof Course)) return false;
	    Course c = (Course) o;
	    return id.equalsIgnoreCase(c.id);
	}

	@Override
	public int hashCode() {
	    return id.toLowerCase().hashCode();
	}

	@Override
	public String toString() {
		return String.format("%-10s %-25s %-10d %-15s", id, title, credit, department);
	}
}

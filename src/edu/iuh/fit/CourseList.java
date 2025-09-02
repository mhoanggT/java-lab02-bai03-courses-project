/**
 * @description this class represents a course list with its attributes and methods
 * @author Thai Minh Hoang
 * @version 1.0
 * @created 02/09/2025 11:50 PM
 */
package edu.iuh.fit;

import java.util.HashMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.Comparator;

public class CourseList {
	private int count;
	private Course[] courses;
	
	public CourseList(int size) {
		if(size <= 0) {
			throw new IllegalArgumentException("Length of the array must be greater than 0");
		}
		this.courses = new Course[size];
		this.count = 0;
	}
	
	public int getCount() {
		return count;
	}

	public Course[] getCourses() {
		return courses;
	}
	
	public void setCount(int count) {
		if(count < 0) {
			throw new IllegalArgumentException("count must be greater than 0");
		}
		this.count = count;
	}
	
	public void setCourses(Course[] courses) {
		if(courses == null) {
			throw new IllegalArgumentException("courses must not be null");
		}
		this.courses = courses;
	}

	public boolean addCourse(Course c) {
		if(count < courses.length) {
			courses[count++] = c;
			return true;
		}
		return false;
	}
	
	public boolean exist(Course c) {
		for(int i = 0;i < count;i++) {
			if(courses[i].getId().equalsIgnoreCase(c.getId())) {
				return true;
			}
		}
		return false;
	}
	
	public String findDepartmentWithMostCourses() {
		if(count == 0) {
			return null;
		}
		HashMap<String, Integer > map = new HashMap<>();
		for (int i = 0; i < count; i++) {
			map.put(courses[i].getDepartment(),map.getOrDefault(courses[i].getDepartment(),0) + 1);
		}
		return Collections.max(map.entrySet(), Map.Entry.comparingByValue()).getKey();
	}
	
	public Course[] findMaxCreditCourses() {
		if(count == 0) {
			return null;
		}
		int maxCredit = courses[0].getCredit();
		for(int i = 1;i < count;i++) {
			if(courses[i].getCredit() > maxCredit) {
				maxCredit = courses[i].getCredit();
			}
		}
		int cnt = 0;
		Course[] temp = new Course[count];
		for(int i = 0;i < count;i++) {
			if(courses[i].getCredit() == maxCredit) {
				temp[cnt++] = courses[i];
			}
		}
		if(cnt == 0) return new Course[0];
		return Arrays.copyOf(temp, cnt);
	}
	
	public boolean removeCourse(String id) {
		for (int i = 0; i < count; i++) {
			if(courses[i].getId().equalsIgnoreCase(id)) {
				for(int j = i;j < count - 1;j++) {
					courses[j] = courses[j + 1];
				}
				courses[--count] = null;
				return true;
			}
		}
		return false;
	}
	
	public Course[] searchCourse(String key) {
		int cnt = 0;
		Course[] temp = new Course[count];
		for(int i = 0;i < count;i++) {
			if(courses[i].getTitle().toLowerCase().contains(key.toLowerCase())) {
				temp[cnt++] = courses[i];
			}
		}
		if(cnt == 0) return new Course[0];
		return Arrays.copyOf(temp, cnt);
	}
	
	public Course[] searchCourseByDepartment(String department) {
		int cnt = 0;
		Course[] temp = new Course[count];
		for(int i = 0;i < count;i++) {
			if(courses[i].getDepartment().equalsIgnoreCase(department)) {
				temp[cnt++] = courses[i];
			}
		}
		if(cnt == 0) return new Course[0];
		return Arrays.copyOf(temp,cnt);
	}
	
	public Course searchCourseById(String id) {
		for(int i = 0;i < count;i++) {
			if(courses[i].getId().equalsIgnoreCase(id)) {
				return courses[i];
			}
		}
		return null;
	}
	
	public Course[] sortCourses() {
		Course[] sorted = Arrays.copyOf(courses, count);
		Arrays.sort(sorted, Comparator.comparing(Course::getTitle, String.CASE_INSENSITIVE_ORDER));
		return sorted;
	}
}
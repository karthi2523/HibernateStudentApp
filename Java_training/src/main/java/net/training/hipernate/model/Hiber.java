package net.training.hipernate.model;

import javax.persistence.*;


@Entity
@Table(name = "students2")


public class Hiber {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "roll_no")
	private int roll_no;
	 @Column(name = "name")
	private String name;
	 @Column(name = "subject")
	private String subject;
	 @Column(name = "marks")
	private int marks;
	
	
	
	public int getRoll_no() {
		return roll_no;
	}
	public void setRoll_no(int roll_no) {
		this.roll_no = roll_no;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	
	
	public Hiber(int roll_no, String name, String subject, int marks) {
		super();
		this.roll_no = roll_no;
		this.name = name;
		this.subject = subject;
		this.marks = marks;
	}
	
	
	public Hiber() {
		super();
	}
}

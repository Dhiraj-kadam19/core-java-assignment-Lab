package friend.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;

public class Friend  {
//	Q2. Write a java program to store information of your friends
//	id,name,lastname,hobbies,mobno,email,bdate,address
//	note: hobbies- a friend may have multiple hobbies
//
//	Accept all friends details and store it in an array
	
	private int id;
	private String name;
	private String lastname;
	private String  hobbies1;
	private String  hobbies2;
	private String  hobbies3;
	private String mob;
	private String Email;
	private LocalDate bdate;
	private String address;
	
	public Friend() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Friend(int id, String name, String lastname, String hobbies1, String hobbies2, String hobbies3, String mob,
			String email, LocalDate bdate, String address) {
		super();
		this.id = id;
		this.name = name;
		this.lastname = lastname;
		this.hobbies1 = hobbies1;
		this.hobbies2 = hobbies2;
		this.hobbies3 = hobbies3;
		this.mob = mob;
		Email = email;
		this.bdate = bdate;
		this.address = address;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
	}
	public String getHobbies1() {
		return hobbies1;
	}
	public void setHobbies1(String hobbies1) {
		this.hobbies1 = hobbies1;
	}
	public String getHobbies2() {
		return hobbies2;
	}
	public void setHobbies2(String hobbies2) {
		this.hobbies2 = hobbies2;
	}
	public String getHobbies3() {
		return hobbies3;
	}
	public void setHobbies3(String hobbies3) {
		this.hobbies3 = hobbies3;
	}
	public String getMob() {
		return mob;
	}
	public void setMob(String mob) {
		this.mob = mob;
	}
	public String getEmail() {
		return Email;
	}
	public void setEmail(String email) {
		Email = email;
	}
	public LocalDate getBdate() {
		return bdate;
	}
	public void setBdate(LocalDate bdate) {
		this.bdate = bdate;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	@Override
	public String toString() {
		LocalDate today = LocalDate.now();

        DateTimeFormatter formatter = DateTimeFormatter
                .ofPattern("dd MMMM yyyy");

		return "Friend [id=" + id + ", name=" + name + ", lastname=" + lastname + ", hobbies1=" + hobbies1
				+ ", hobbies2=" + hobbies2 + ", hobbies3=" + hobbies3 + ", mob=" + mob + ", Email=" + Email + ", bdate="
				+ bdate + ", address=" + address + today +"]";
	}
	
}

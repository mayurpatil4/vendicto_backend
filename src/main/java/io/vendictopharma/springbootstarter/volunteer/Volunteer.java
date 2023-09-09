package io.vendictopharma.springbootstarter.volunteer;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Volunteer {
	
	@Id
	public String name;
	public String gender;
	public String email;
	public String contact;
	public String profession;
	public String location;
	public String message;
//	@ManyToOne
//	public Volunteer volunteer;
	
	public Volunteer() {
		super();
	}
	
	public Volunteer(String name, String gender, String email, String contact, String profession, String location,
			String message, String volunteerName) {
		super();
		this.name = name;
		this.gender = gender;
		this.email = email;
		this.contact = contact;
		this.profession = profession;
		this.location = location;
		this.message = message;
//		this.volunteer = new Volunteer(volunteerName, "", "", "", "", "", "", "");
		
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getContact() {
		return contact;
	}
	public void setContact(String contact) {
		this.contact = contact;
	}
	public String getProfession() {
		return profession;
	}
	public void setProfession(String profession) {
		this.profession = profession;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}

	@Override
	public String toString() {
		return "Volunteer [name=" + name + ", gender=" + gender + ", email=" + email + ", contact=" + contact
				+ ", profession=" + profession + ", location=" + location + ", message=" + message + "]";
	}

//	public void setVolunteer(Volunteer volunteer2) {
//		// TODO Auto-generated method stub
//		
//	}
	
	

}

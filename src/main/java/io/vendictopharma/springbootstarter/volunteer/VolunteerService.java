package io.vendictopharma.springbootstarter.volunteer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class VolunteerService {
	
	@Autowired
	private VolunteerRepository volunteerRepository;

	

	public List<Volunteer> getAllVolunteers() {
		
		List<Volunteer> volunteers = new ArrayList<>();
		volunteerRepository.findAll().forEach(volunteers::add);
		return volunteers;
	}

	public Volunteer getVolunteer(String name) {
		return volunteerRepository.findById(name).orElse(null);

	}

	public void addVolunteer(Volunteer volunteer) {
		System.out.println("Adding volunteer");
		System.out.println(volunteer);
		volunteerRepository.save(volunteer);

	}

}

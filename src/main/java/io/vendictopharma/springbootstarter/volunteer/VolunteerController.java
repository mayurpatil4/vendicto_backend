package io.vendictopharma.springbootstarter.volunteer;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;


@CrossOrigin(origins = "*")
@RestController
public class VolunteerController{
	
	@Autowired VolunteerService volunteerService;
	
	@RequestMapping ("/volunteers")
	public List<Volunteer> getAllVolunteers() {
		return volunteerService.getAllVolunteers();
	}
	
	@RequestMapping("/volunteers/{name}")
	public Volunteer getVolunteer(@PathVariable String name) {
		return volunteerService.getVolunteer(name);
		
	}
	
	@RequestMapping(method=RequestMethod.POST, value="/volunteers" )
	public void addVolunteer(@RequestBody Volunteer volunteer) {
//		 volunteer.setVolunteer(new Volunteer(volunteerName,"", "", "", "", "", "", ""));
		volunteerService.addVolunteer(volunteer);
		
	}

}



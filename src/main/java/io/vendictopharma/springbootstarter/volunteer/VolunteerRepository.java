package io.vendictopharma.springbootstarter.volunteer;

import org.springframework.data.repository.CrudRepository;

public interface VolunteerRepository extends CrudRepository<Volunteer, String> {

//	Volunteer findOne(String name);
	
	

}

package stepDefinition;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {
	@Before("@DeletePlace")
	public void beforeScenario() throws IOException {
		StepDefinition sd = new StepDefinition();
		if (sd.place_id == null) {
			sd.add_place_payload("Ayushi", "English", "Kasia");
			sd.user_call_using_http_request("AddPlaceAPI", "post");
			sd.verify_place_id_created_map_to_using("Ayushi", "GetPlaceAPI");
		}
	}
}

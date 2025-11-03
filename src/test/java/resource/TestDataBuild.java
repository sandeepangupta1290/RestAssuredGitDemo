package resource;

import java.util.ArrayList;
import java.util.List;

import pojo.SerialBody;
import pojo.SerialLocation;

public class TestDataBuild {
	public SerialBody addPlaceData(String name, String language, String address) {
		SerialBody sb = new SerialBody();
		SerialLocation sl = new SerialLocation();
		sl.setLat(-38.383494);
		sl.setLng(33.427362);
		sb.setLocation(sl);
		sb.setAccuracy(50);
		sb.setAddress(address);
		sb.setName(name);
		sb.setPhoneNumber("(+91) 983 893 3937");
		List<String> type = new ArrayList<String>();
		type.add("shoe park");
		type.add("shop");
		sb.setType(type);
		sb.setWebsite("https://rahulshettyacademy.com/");
		sb.setLanguage(language);
		return sb;
	}

	public String deletePlaceBody(String place_id) {
		return "{\r\n" + "\"place_id\":\""+place_id+"\"\r\n" + "}";
	}
}

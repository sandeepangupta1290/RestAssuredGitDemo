Feature: Validating Place API's

@AddPlace
Scenario Outline:
: Verify if place successfully added using AddPlaceAPI
Given Add place payload "<name>" "<language>" "<address>"
When User call "AddPlaceAPI" using "POST" http request
Then the API call is success with status code 200
And "status" in response body is "OK"
And "scope" in response body is "APP"
And Verify placeID created map to "<name>" using "GetPlaceAPI"

Examples:
|name   |language|address      |
|Sandeep|English |Greater Noida|
#|Ayushi |Hindi   |Uttar Pradesh|

@DeletePlace
Scenario:
Given DeletePlace payload
When User call "DeletePlaceAPI" using "POST" http request
Then the API call is success with status code 200
And "status" in response body is "OK"

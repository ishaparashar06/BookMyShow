Feature: Movie Search Module

@movieSearch
Scenario: search for currently running movie and validate search results
Given user opens BookMyShow website
When user searches for one of the currently running movies
Then results for the same movie are shown

@uiTest
Scenario: validating UI elements
Given user opens BookMyShow website
Then movie page ui elements should be visible

@linkTest
Scenario:  Validate In Cinemas near you link is visible
Given user opens BookMyShow website
When user clicks on movies tab
And clicks on Explore Upcoming Movies link
Then In Cinemas near you link should be visible
@test
Feature: Sanity Check
Background:
	 Given WebChromeAgent open "https://amazon.in"
  Scenario: Demo Test1
    Then Wait 5 seconds
    Then WebChromeAgent is on "HomePage"
    Then WebChromeAgent capture screenshot
    Then WebChromeAgent click on searchBox
    Then WebChromeAgent enter searchBox "iPhone 17"
    Then WebChromeAgent capture screenshot
    Then Wait 5 seconds
    Then WebChromeAgent verfies submitSearch is present
    Then WebChromeAgent click on submitSearch
    Then WebChromeAgent close browser
    
    

Scenario: Demo Test2
    Then Wait 5 seconds
    Then WebChromeAgent is on "HomePage"
    Then WebChromeAgent capture screenshot
    Then WebChromeAgent click on searchBox
    Then WebChromeAgent enter searchBox "iPhone 17"
    Then WebChromeAgent capture screenshot
    Then Wait 5 seconds
    Then WebChromeAgent verfies submitSearch is present
    Then WebChromeAgent click on submitSearch
    Then WebChromeAgent close browser
    
    
    
    
    
   
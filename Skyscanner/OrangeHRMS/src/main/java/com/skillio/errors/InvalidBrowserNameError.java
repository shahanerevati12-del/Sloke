package com.skillio.errors;





public class InvalidBrowserNameError extends Error {
	
	private String browserName;

	public InvalidBrowserNameError(String browserName) {
		this.browserName = browserName;
		
		
		
	}

	public String  getMessage(){
        return "Invalid Browser Name: "+browserName;
    }
	

}

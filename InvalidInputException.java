package com.wipro.bus.util;

public class InvalidInputException extends Exception{
	public InvalidInputException() {
		super();
	}
	public InvalidInputException(String displayMessage) {
		super(displayMessage);
	}
	@Override
    public String toString()
    {
        return "INVALID INPUT";
    }
}

package com.skillio.stepdefinations;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Parameterization {
	String fruitName;
	int x,y,result=0;
	@Given("i have two number {int} and {int}")
	public  void acceptTwoNumber(int x,int y) {
		this.x=x;
		this.y=y;

	}
	
	@When("i add them")
	public void addingTheNumber() {
	result=x+y;	

	}
	
	@Then("Print the result")
	public void displayTheResult() {
		System.out.println(result);

	}
	
	@Given("I have an {word}")
	public void acceptFruit(String fruitName) {
		this.fruitName=fruitName;

	}
	
	@And("Its quantity is {int}")
	public void acceptQuantity(int qty) {
		System.out.println("Quantity"+qty);
		
	}
	@Then("Print {string}")
	public void printMsg(String msg) {
		System.out.println(msg);
	}
	}



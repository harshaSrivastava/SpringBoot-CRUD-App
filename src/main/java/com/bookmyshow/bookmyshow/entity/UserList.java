package com.bookmyshow.bookmyshow.entity;

import java.util.ArrayList;
import java.util.List;

public class UserList 
{
	private int id;
	private String name;
	private String password;
	
	public UserList(int id, String name, String password)
	{
		this.id = id;
		this.name = name;
		this.password = password;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
//		List<Users> users = new ArrayList<Users>();
//		users.add(new Users(1, "Harsha","harsha123"));
//		users.add(new Users(2, "Golu","golu123"));
//		users.add(new Users(3, "Sulu","sulu123"));
//	
	
	

}

package com.bookmyshow.bookmyshow.statuscode;

import com.fasterxml.jackson.annotation.JsonInclude;

public class Response 
{
	
	private String status;
	private String message;
	@JsonInclude(JsonInclude.Include.NON_NULL)
	private Object data;
	
	
	public Response(String status, String message) {
		super();
		this.status = status;
		this.message = message;
	}

	public Response(String status, String message, Object data) {
		super();
		
		this.status = status;
		this.message = message;
		this.data = data;
	}
	
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}

	public Object getData() {
		return data;
	}

	public void setData(Object data) {
		this.data = data;
	}
	
	

}

package com.klef.fsad.exam;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="booking")
public class Booking 
{
	@Id
	private int id;
	private String name;
	private String date;
	private String status;
	private double amount;
	private String location;

	public Booking()
	{
		
	}

	public Booking(int id, String name, String date, String status, double amount, String location)
	{
		this.id = id;
		this.name = name;
		this.date = date;
		this.status = status;
		this.amount = amount;
		this.location = location;
	}

	public String toString()
	{
		return id+" "+name+" "+date+" "+status+" "+amount+" "+location;
	}
}
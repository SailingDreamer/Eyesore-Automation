package com.mycompany.guidesign.helpers;

import java.io.Serializable;

public class Location implements Serializable {
	private int x;
	private int y;

	public Location(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public Location(Location location) {
		this.x = location.getX();
		this.y = location.getY();
	}

	public int getX() {
		return this.x;
	}

	public int getY() {
		return this.y;
	}

	public void setX(int x) {
		this.x = x;
	}

	public void setY(int y) {
		this.y = y;
	}

}


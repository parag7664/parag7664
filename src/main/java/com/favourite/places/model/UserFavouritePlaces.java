package com.favourite.places.model;

import java.util.List;

public class UserFavouritePlaces {

	private String userName;
	private List<Place> placeList;

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public List<Place> getPlaceList() {
		return placeList;
	}

	public void setPlaceList(List<Place> placeList) {
		this.placeList = placeList;
	}

}

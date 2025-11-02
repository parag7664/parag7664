package com.favourite.places.dao;

import com.favourite.places.model.UserFavouritePlaces;

public interface UserFavouritePlacesDao {
	UserFavouritePlaces getUserFavouritePlaceList(String userName);
}

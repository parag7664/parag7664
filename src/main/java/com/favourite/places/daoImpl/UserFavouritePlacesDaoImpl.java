package com.favourite.places.daoImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.favourite.places.dao.UserFavouritePlacesDao;
import com.favourite.places.model.Place;
import com.favourite.places.model.UserFavouritePlaces;
import com.favourite.places.rowmapper.PlacesMapper;

@Repository
public class UserFavouritePlacesDaoImpl implements UserFavouritePlacesDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public UserFavouritePlaces getUserFavouritePlaceList(String userName) {
		List<Place> placeList = (List<Place>) jdbcTemplate.query("select * from user_places where user_name = ?",
				new Object[] { userName }, new PlacesMapper());
		UserFavouritePlaces userFavouritePlaces = new UserFavouritePlaces();
		userFavouritePlaces.setPlaceList(placeList);
		userFavouritePlaces.setUserName(userName);
		return userFavouritePlaces;
	}

}

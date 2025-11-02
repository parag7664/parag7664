package com.favourite.places.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.favourite.places.dao.UserFavouritePlacesDao;
import com.favourite.places.model.UserFavouritePlaces;
import com.favourite.places.service.UserFavouritePlacesService;

@Service
public class UserFavouritePlacesServiceImpl implements UserFavouritePlacesService {

	@Autowired
	UserFavouritePlacesDao userFavouritePlacesDao;

	@Transactional
	@Override
	public UserFavouritePlaces getUserFavouritePlaceList(String userName) {
		return userFavouritePlacesDao.getUserFavouritePlaceList(userName);
	}

}

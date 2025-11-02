package com.favourite.places.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.favourite.places.model.UserFavouritePlaces;
import com.favourite.places.service.UserFavouritePlacesService;

@Controller
public class FavouritePlacesController {

	@Autowired
	UserFavouritePlacesService userFavouritePlacesService;

	@RequestMapping(value = "/", method = RequestMethod.GET)
	public String favouritePlaces() {
		return "favouritePlaces";
	}

	@ResponseBody
	@RequestMapping(value = "/places", method = RequestMethod.GET)
	public UserFavouritePlaces user(@RequestParam("userName") String userName) {
		return userFavouritePlacesService.getUserFavouritePlaceList(userName);
	}
}

package com.favourite.places.rowmapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.favourite.places.model.Place;

public class PlacesMapper implements RowMapper<Place> {

	@Override
	public Place mapRow(ResultSet rs, int rowNum) throws SQLException {
		Place place = new Place();
		place.setName(rs.getString("name"));
		place.setLat(rs.getFloat("lat"));
		place.setLng(rs.getFloat("lng"));
		return place;
	}

}

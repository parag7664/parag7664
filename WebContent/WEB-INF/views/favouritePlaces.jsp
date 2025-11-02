<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page session="false"%>
<!DOCTYPE html>
<html>
<head>
<title>Your Places</title>
<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/3.4.1/jquery.min.js"></script>
<meta name="viewport" content="initial-scale=1.0">
<meta charset="utf-8">
<style>
#map {
	height: 100%;
}

html, body {
	height: 100%;
	margin: 0;
	padding: 0;
}
</style>
</head>
<body>
	<div>
		Select User : <select
			onchange="loadFavouritePlacesByUserName(this.options[this.selectedIndex].value)">
			<option value="Parag">Parag</option>
			<option value="Shailesh">Shailesh</option>
		</select>
	</div>

	<div id="map"></div>
	<script>
		$(document).ready(function() {
			loadFavouritePlacesByUserName("Parag");
		});
		
		function loadFavouritePlacesByUserName(userName) {
			var url = "/MyFavouritePlaces/places?userName=" + userName;
			$.ajax({
				url : url,
				success : function(result) {
					initMap(result);
				}
			});
		}

		//var geocoder;
		var map;
		function initMap(result) {
			geocoder = new google.maps.Geocoder();
			var myLatLng = {
				lat : 18.57011400,
				lng : 73.77419000
			};

			var map = new google.maps.Map(document.getElementById('map'), {
				zoom : 13,
				center : myLatLng
			});

			for (var i = 0; i < result.placeList.length; i++) {
				var latLong = {
					lat : result.placeList[i].lat,
					lng : result.placeList[i].lng
				};
				var marker = new google.maps.Marker({
					position : latLong,
					map : map,
					title : result.placeList[i].name
				});
				marker.setMap(map);
			}
		}
	</script>
	<script
		src="https://maps.googleapis.com/maps/api/js?key=AIzaSyDFGmaPITciwVA42WLBKN9n2AFyYeP0k1Y"
		async defer></script>
</body>
</html>
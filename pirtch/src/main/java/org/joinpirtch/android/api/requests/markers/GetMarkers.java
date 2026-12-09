package org.joinpirtch.android.api.requests.markers;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.TimelineMarkers;

public class GetMarkers extends PirtchAPIRequest<TimelineMarkers>{
	public GetMarkers(){
		super(HttpMethod.GET, "/markers", TimelineMarkers.class);
		addQueryParameter("timeline[]", "home");
		addQueryParameter("timeline[]", "notifications");
	}
}

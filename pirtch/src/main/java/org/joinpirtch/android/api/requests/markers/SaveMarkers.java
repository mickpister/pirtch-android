package org.joinpirtch.android.api.requests.markers;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.api.gson.JsonObjectBuilder;
import org.joinpirtch.android.model.TimelineMarkers;

public class SaveMarkers extends PirtchAPIRequest<TimelineMarkers>{
	public SaveMarkers(String lastSeenHomePostID, String lastSeenNotificationID){
		super(HttpMethod.POST, "/markers", TimelineMarkers.class);
		JsonObjectBuilder builder=new JsonObjectBuilder();
		if(lastSeenHomePostID!=null)
			builder.add("home", new JsonObjectBuilder().add("last_read_id", lastSeenHomePostID));
		if(lastSeenNotificationID!=null)
			builder.add("notifications", new JsonObjectBuilder().add("last_read_id", lastSeenNotificationID));
		setRequestBody(builder.build());
	}
}

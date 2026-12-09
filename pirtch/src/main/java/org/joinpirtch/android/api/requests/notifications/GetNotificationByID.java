package org.joinpirtch.android.api.requests.notifications;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Notification;

public class GetNotificationByID extends PirtchAPIRequest<Notification>{
	public GetNotificationByID(String id){
		super(HttpMethod.GET, "/notifications/"+id, Notification.class);
	}
}

package org.joinpirtch.android.api.requests.notifications;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.NotificationsPolicy;

public class GetNotificationsPolicy extends PirtchAPIRequest<NotificationsPolicy>{
	public GetNotificationsPolicy(){
		super(HttpMethod.GET, "/notifications/policy", NotificationsPolicy.class);
	}
}

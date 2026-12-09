package org.joinpirtch.android.api.requests.notifications;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.NotificationsPolicy;

public class SetNotificationsPolicy extends PirtchAPIRequest<NotificationsPolicy>{
	public SetNotificationsPolicy(NotificationsPolicy policy){
		super(HttpMethod.PUT, "/notifications/policy", NotificationsPolicy.class);
		setRequestBody(policy);
	}
}

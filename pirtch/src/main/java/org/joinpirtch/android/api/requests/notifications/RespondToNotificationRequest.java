package org.joinpirtch.android.api.requests.notifications;

import org.joinpirtch.android.api.ResultlessPirtchAPIRequest;

public class RespondToNotificationRequest extends ResultlessPirtchAPIRequest{
	public RespondToNotificationRequest(String id, boolean allow){
		super(HttpMethod.POST, "/notifications/requests/"+id+(allow ? "/accept" : "/dismiss"));
		setRequestBody(new Object());
	}
}

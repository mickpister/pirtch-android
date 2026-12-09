package org.joinpirtch.android.api.requests.statuses;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Status;

public class SetStatusConversationMuted extends PirtchAPIRequest<Status>{
	public SetStatusConversationMuted(String id, boolean muted){
		super(HttpMethod.POST, "/statuses/"+id+(muted ? "/mute" : "/unmute"), Status.class);
		setRequestBody(new Object());
	}
}

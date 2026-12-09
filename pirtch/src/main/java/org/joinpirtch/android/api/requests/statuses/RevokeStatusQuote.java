package org.joinpirtch.android.api.requests.statuses;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Status;

public class RevokeStatusQuote extends PirtchAPIRequest<Status>{
	public RevokeStatusQuote(String id, String quoteID){
		super(HttpMethod.POST, "/statuses/"+id+"/quotes/"+quoteID+"/revoke", Status.class);
		setRequestBody(new Object());
	}
}

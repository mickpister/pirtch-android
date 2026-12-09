package org.joinpirtch.android.api.requests.statuses;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Status;
import org.joinpirtch.android.model.StatusQuotePolicy;

import java.util.Map;

public class SetStatusInteractionPolicies extends PirtchAPIRequest<Status>{
	public SetStatusInteractionPolicies(String id, StatusQuotePolicy quotePolicy){
		super(HttpMethod.PUT, "/statuses/"+id+"/interaction_policy", Status.class);
		setRequestBody(Map.of("quote_approval_policy", quotePolicy));
	}
}

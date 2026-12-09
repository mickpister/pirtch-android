package org.joinpirtch.android.api.requests.accounts;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Relationship;

public class AcceptFollowRequest extends PirtchAPIRequest<Relationship> {
	public AcceptFollowRequest(String accountID) {
		super(HttpMethod.POST, "/follow_requests/" + accountID + "/authorize", Relationship.class);
		setRequestBody(new Object());
	}
}

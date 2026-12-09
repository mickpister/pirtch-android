package org.joinpirtch.android.api.requests.accounts;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Relationship;

public class RejectFollowRequest extends PirtchAPIRequest<Relationship> {
	public RejectFollowRequest(String accountID) {
		super(HttpMethod.POST, "/follow_requests/" + accountID + "/reject", Relationship.class);
		setRequestBody(new Object());
	}
}

package org.joinpirtch.android.api.requests.accounts;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Relationship;

public class SetAccountBlocked extends PirtchAPIRequest<Relationship>{
	public SetAccountBlocked(String id, boolean blocked){
		super(HttpMethod.POST, "/accounts/"+id+"/"+(blocked ? "block" : "unblock"), Relationship.class);
		setRequestBody(new Object());
	}
}

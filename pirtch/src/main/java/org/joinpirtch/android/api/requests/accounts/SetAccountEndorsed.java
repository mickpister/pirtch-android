package org.joinpirtch.android.api.requests.accounts;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Relationship;

public class SetAccountEndorsed extends PirtchAPIRequest<Relationship>{
	public SetAccountEndorsed(String id, boolean endorsed){
		super(HttpMethod.POST, "/accounts/"+id+"/"+(endorsed ? "pin" : "unpin"), Relationship.class);
		setRequestBody(new Object());
	}
}

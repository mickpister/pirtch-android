package org.joinpirtch.android.api.requests.accounts;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Relationship;

public class RemoveAccountFromFollowers extends PirtchAPIRequest<Relationship>{
	public RemoveAccountFromFollowers(String id){
		super(HttpMethod.POST, "/accounts/"+id+"/remove_from_followers", Relationship.class);
		setRequestBody(new Object());
	}
}

package org.joinpirtch.android.api.requests.accounts;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Relationship;

import java.util.Map;

public class SetAccountPersonalNote extends PirtchAPIRequest<Relationship>{
	public SetAccountPersonalNote(String id, String note){
		super(HttpMethod.POST, "/accounts/"+id+"/note", Relationship.class);
		setRequestBody(Map.of("comment", note));
	}
}

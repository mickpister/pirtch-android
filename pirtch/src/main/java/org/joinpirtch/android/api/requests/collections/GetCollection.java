package org.joinpirtch.android.api.requests.collections;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.collections.CollectionWithAccounts;

public class GetCollection extends PirtchAPIRequest<CollectionWithAccounts>{
	public GetCollection(String id){
		super(HttpMethod.GET, "/collections/"+id, CollectionWithAccounts.class);
	}
}

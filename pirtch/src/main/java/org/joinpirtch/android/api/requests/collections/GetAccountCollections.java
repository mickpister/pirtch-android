package org.joinpirtch.android.api.requests.collections;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.collections.AccountCollections;

public class GetAccountCollections extends PirtchAPIRequest<AccountCollections>{
	public GetAccountCollections(String accountID, int offset, int limit){
		super(HttpMethod.GET, "/accounts/"+accountID+"/collections", AccountCollections.class);
		addQueryParameter("offset", offset+"");
		addQueryParameter("limit", limit+"");
	}
}

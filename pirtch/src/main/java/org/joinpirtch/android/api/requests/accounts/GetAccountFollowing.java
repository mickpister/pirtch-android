package org.joinpirtch.android.api.requests.accounts;

import com.google.gson.reflect.TypeToken;

import org.joinpirtch.android.api.requests.HeaderPaginationRequest;
import org.joinpirtch.android.model.Account;

public class GetAccountFollowing extends HeaderPaginationRequest<Account>{
	public GetAccountFollowing(String id, String maxID, int limit){
		super(HttpMethod.GET, "/accounts/"+id+"/following", new TypeToken<>(){});
		if(maxID!=null)
			addQueryParameter("max_id", maxID);
		if(limit>0)
			addQueryParameter("limit", limit+"");
	}
}

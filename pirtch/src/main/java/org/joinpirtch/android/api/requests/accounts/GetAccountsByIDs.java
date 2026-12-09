package org.joinpirtch.android.api.requests.accounts;

import com.google.gson.reflect.TypeToken;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Account;

import java.util.Collection;
import java.util.List;

public class GetAccountsByIDs extends PirtchAPIRequest<List<Account>>{
	public GetAccountsByIDs(Collection<String> ids){
		super(HttpMethod.GET, "/accounts", new TypeToken<>(){});
		for(String id:ids)
			addQueryParameter("id[]", id);
	}
}

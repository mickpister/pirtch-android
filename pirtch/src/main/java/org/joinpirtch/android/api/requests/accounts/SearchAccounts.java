package org.joinpirtch.android.api.requests.accounts;

import com.google.gson.reflect.TypeToken;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Account;

import java.util.List;

public class SearchAccounts extends PirtchAPIRequest<List<Account>>{
	public SearchAccounts(String q, int limit, int offset, boolean resolve, boolean following){
		super(HttpMethod.GET, "/accounts/search", new TypeToken<>(){});
		addQueryParameter("q", q);
		if(limit>0)
			addQueryParameter("limit", limit+"");
		if(offset>0)
			addQueryParameter("offset", offset+"");
		if(resolve)
			addQueryParameter("resolve", "true");
		if(following)
			addQueryParameter("following", "true");
	}
}

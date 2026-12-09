package org.joinpirtch.android.api.requests.accounts;

import com.google.gson.reflect.TypeToken;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.FamiliarFollowers;

import java.util.Collection;
import java.util.List;

public class GetAccountFamiliarFollowers extends PirtchAPIRequest<List<FamiliarFollowers>>{
	public GetAccountFamiliarFollowers(Collection<String> ids){
		super(HttpMethod.GET, "/accounts/familiar_followers", new TypeToken<>(){});
		for(String id:ids){
			addQueryParameter("id[]", id);
		}
	}
}

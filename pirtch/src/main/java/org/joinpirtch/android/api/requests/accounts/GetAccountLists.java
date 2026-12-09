package org.joinpirtch.android.api.requests.accounts;

import com.google.gson.reflect.TypeToken;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.FollowList;

import java.util.List;

public class GetAccountLists extends PirtchAPIRequest<List<FollowList>>{
	public GetAccountLists(String id){
		super(HttpMethod.GET, "/accounts/"+id+"/lists", new TypeToken<>(){});
	}
}

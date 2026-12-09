package org.joinpirtch.android.api.requests.lists;

import com.google.gson.reflect.TypeToken;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.FollowList;

import java.util.List;

public class GetLists extends PirtchAPIRequest<List<FollowList>>{
	public GetLists(){
		super(HttpMethod.GET, "/lists", new TypeToken<>(){});
	}
}

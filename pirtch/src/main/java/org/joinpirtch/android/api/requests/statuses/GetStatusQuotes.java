package org.joinpirtch.android.api.requests.statuses;

import com.google.gson.reflect.TypeToken;

import org.joinpirtch.android.api.requests.HeaderPaginationRequest;
import org.joinpirtch.android.model.Status;

public class GetStatusQuotes extends HeaderPaginationRequest<Status>{
	public GetStatusQuotes(String id, String maxID, int limit){
		super(HttpMethod.GET, "/statuses/"+id+"/quotes", new TypeToken<>(){});
		if(maxID!=null)
			addQueryParameter("max_id", maxID);
		if(limit>0)
			addQueryParameter("limit", limit+"");
	}
}

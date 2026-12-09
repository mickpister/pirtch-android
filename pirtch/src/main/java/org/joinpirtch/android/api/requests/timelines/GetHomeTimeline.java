package org.joinpirtch.android.api.requests.timelines;

import com.google.gson.reflect.TypeToken;

import org.joinpirtch.android.api.requests.HeaderPaginationRequest;
import org.joinpirtch.android.model.Status;

public class GetHomeTimeline extends HeaderPaginationRequest<Status>{
	public GetHomeTimeline(String maxID, String minID, int limit, String sinceID){
		super(HttpMethod.GET, "/timelines/home", new TypeToken<>(){});
		if(maxID!=null)
			addQueryParameter("max_id", maxID);
		if(minID!=null)
			addQueryParameter("min_id", minID);
		if(sinceID!=null)
			addQueryParameter("since_id", sinceID);
		if(limit>0)
			addQueryParameter("limit", ""+limit);
		removeUnsupportedItems=true;
	}
}

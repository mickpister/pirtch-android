package org.joinpirtch.android.api.requests.statuses;

import com.google.gson.reflect.TypeToken;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Status;

import java.util.Collection;
import java.util.List;

public class GetStatusesByIDs extends PirtchAPIRequest<List<Status>>{
	public GetStatusesByIDs(Collection<String> ids){
		super(HttpMethod.GET, "/statuses", new TypeToken<>(){});
		for(String id:ids)
			addQueryParameter("id[]", id);
	}
}

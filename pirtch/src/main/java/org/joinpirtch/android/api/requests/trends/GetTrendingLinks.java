package org.joinpirtch.android.api.requests.trends;

import com.google.gson.reflect.TypeToken;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Card;

import java.util.List;

public class GetTrendingLinks extends PirtchAPIRequest<List<Card>>{
	public GetTrendingLinks(int limit){
		super(HttpMethod.GET, "/trends/links", new TypeToken<>(){});
		addQueryParameter("limit", String.valueOf(limit));
	}
}

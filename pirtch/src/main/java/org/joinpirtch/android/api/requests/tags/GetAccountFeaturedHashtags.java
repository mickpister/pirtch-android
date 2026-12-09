package org.joinpirtch.android.api.requests.tags;

import com.google.gson.reflect.TypeToken;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Hashtag;

import java.util.List;

public class GetAccountFeaturedHashtags extends PirtchAPIRequest<List<Hashtag>>{
	public GetAccountFeaturedHashtags(String id){
		super(HttpMethod.GET, "/accounts/"+id+"/featured_tags", new TypeToken<>(){});
	}
}

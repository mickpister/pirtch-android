package org.joinpirtch.android.api.requests.tags;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Hashtag;

import java.util.Map;

public class AddFeaturedHashtag extends PirtchAPIRequest<Hashtag>{
	public AddFeaturedHashtag(String tag){
		super(HttpMethod.POST, "/featured_tags", Hashtag.class);
		setRequestBody(Map.of("name", tag));
	}
}

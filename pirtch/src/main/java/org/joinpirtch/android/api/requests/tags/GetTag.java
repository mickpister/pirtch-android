package org.joinpirtch.android.api.requests.tags;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Hashtag;

public class GetTag extends PirtchAPIRequest<Hashtag>{
	public GetTag(String tag){
		super(HttpMethod.GET, "/tags/"+tag, Hashtag.class);
	}
}

package org.joinpirtch.android.api.requests.tags;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Hashtag;

public class SetTagFollowed extends PirtchAPIRequest<Hashtag>{
	public SetTagFollowed(String tag, boolean followed){
		super(HttpMethod.POST, "/tags/"+tag+(followed ? "/follow" : "/unfollow"), Hashtag.class);
		setRequestBody(new Object());
	}
}

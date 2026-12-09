package org.joinpirtch.android.api.requests.tags;

import org.joinpirtch.android.api.ResultlessPirtchAPIRequest;

public class RemoveFeaturedHashtag extends ResultlessPirtchAPIRequest{
	public RemoveFeaturedHashtag(String id){
		super(HttpMethod.DELETE, "/featured_tags/"+id);
	}
}

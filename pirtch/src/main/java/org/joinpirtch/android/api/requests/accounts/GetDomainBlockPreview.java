package org.joinpirtch.android.api.requests.accounts;

import org.joinpirtch.android.api.PirtchAPIRequest;

public class GetDomainBlockPreview extends PirtchAPIRequest<GetDomainBlockPreview.Response>{
	public GetDomainBlockPreview(String domain){
		super(HttpMethod.GET, "/domain_blocks/preview", Response.class);
		addQueryParameter("domain", domain);
	}

	public static class Response{
		public int followingCount;
		public int followersCount;
	}
}

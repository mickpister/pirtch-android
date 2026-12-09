package org.joinpirtch.android.api.requests.instance;

import org.joinpirtch.android.api.PirtchAPIRequest;

import java.time.Instant;

public class GetInstanceExtendedDescription extends PirtchAPIRequest<GetInstanceExtendedDescription.Response>{
	public GetInstanceExtendedDescription(){
		super(HttpMethod.GET, "/instance/extended_description", Response.class);
	}

	public static class Response{
		public Instant updatedAt;
		public String content;
	}
}

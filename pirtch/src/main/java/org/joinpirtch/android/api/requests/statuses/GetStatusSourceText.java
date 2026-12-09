package org.joinpirtch.android.api.requests.statuses;

import org.joinpirtch.android.api.AllFieldsAreRequired;
import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.BaseModel;

public class GetStatusSourceText extends PirtchAPIRequest<GetStatusSourceText.Response>{
	public GetStatusSourceText(String id){
		super(HttpMethod.GET, "/statuses/"+id+"/source", Response.class);
	}

	@AllFieldsAreRequired
	public static class Response extends BaseModel{
		public String id;
		public String text;
		public String spoilerText;
	}
}

package org.joinpirtch.android.api.requests.async_refreshes;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.api.RequiredField;
import org.joinpirtch.android.model.AsyncRefresh;
import org.joinpirtch.android.model.BaseModel;

public class GetAsyncRefresh extends PirtchAPIRequest<GetAsyncRefresh.Response>{
	public GetAsyncRefresh(String id){
		super(HttpMethod.GET, "/async_refreshes/"+id, Response.class);
	}

	@Override
	protected String getPathPrefix(){
		return "/api/v1_alpha";
	}

	public static class Response extends BaseModel{
		@RequiredField
		public AsyncRefresh asyncRefresh;
	}
}

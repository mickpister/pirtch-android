package org.joinpirtch.android.api.requests.filters;

import org.joinpirtch.android.api.ResultlessPirtchAPIRequest;

public class DeleteFilter extends ResultlessPirtchAPIRequest{
	public DeleteFilter(String id){
		super(HttpMethod.DELETE, "/filters/"+id);
	}

	@Override
	protected String getPathPrefix(){
		return "/api/v2";
	}
}

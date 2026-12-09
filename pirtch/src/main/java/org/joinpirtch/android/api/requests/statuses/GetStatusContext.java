package org.joinpirtch.android.api.requests.statuses;

import org.joinpirtch.android.api.AsyncRefreshHeader;
import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.StatusContext;

import java.io.IOException;

import okhttp3.Response;

public class GetStatusContext extends PirtchAPIRequest<StatusContext>{
	public GetStatusContext(String id){
		super(HttpMethod.GET, "/statuses/"+id+"/context", StatusContext.class);
	}

	@Override
	public void validateAndPostprocessResponse(StatusContext respObj, Response httpResponse) throws IOException{
		super.validateAndPostprocessResponse(respObj, httpResponse);
		respObj.asyncRefresh=AsyncRefreshHeader.fromHttpResponse(httpResponse);
	}
}

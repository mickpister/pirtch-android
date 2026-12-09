package org.joinpirtch.android.api.requests.instance;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.InstanceV2;

public class GetInstanceV2 extends PirtchAPIRequest<InstanceV2>{
	public GetInstanceV2(){
		super(HttpMethod.GET, "/instance", InstanceV2.class);
	}

	@Override
	protected String getPathPrefix(){
		return "/api/v2";
	}
}

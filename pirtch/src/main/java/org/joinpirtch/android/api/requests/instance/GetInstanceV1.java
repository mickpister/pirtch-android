package org.joinpirtch.android.api.requests.instance;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.InstanceV1;

public class GetInstanceV1 extends PirtchAPIRequest<InstanceV1>{
	public GetInstanceV1(){
		super(HttpMethod.GET, "/instance", InstanceV1.class);
	}
}

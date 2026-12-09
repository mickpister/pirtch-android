package org.joinpirtch.android.api.requests.statuses;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Status;

public class DeleteStatus extends PirtchAPIRequest<Status>{
	public DeleteStatus(String id){
		super(HttpMethod.DELETE, "/statuses/"+id, Status.class);
	}
}

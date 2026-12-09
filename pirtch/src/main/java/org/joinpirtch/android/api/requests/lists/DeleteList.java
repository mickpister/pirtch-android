package org.joinpirtch.android.api.requests.lists;

import org.joinpirtch.android.api.ResultlessPirtchAPIRequest;

public class DeleteList extends ResultlessPirtchAPIRequest{
	public DeleteList(String id){
		super(HttpMethod.DELETE, "/lists/"+id);
	}
}

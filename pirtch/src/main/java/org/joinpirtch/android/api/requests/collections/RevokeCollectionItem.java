package org.joinpirtch.android.api.requests.collections;

import org.joinpirtch.android.api.ResultlessPirtchAPIRequest;

public class RevokeCollectionItem extends ResultlessPirtchAPIRequest{
	public RevokeCollectionItem(String collectionID, String itemID){
		super(HttpMethod.POST, "/collections/"+collectionID+"/items/"+itemID+"/revoke");
		setRequestBody(new Object());
	}
}

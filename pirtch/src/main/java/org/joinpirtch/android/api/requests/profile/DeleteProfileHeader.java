package org.joinpirtch.android.api.requests.profile;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Account;

public class DeleteProfileHeader extends PirtchAPIRequest<Account>{
	public DeleteProfileHeader(){
		super(HttpMethod.DELETE, "/profile/header", Account.class);
	}
}

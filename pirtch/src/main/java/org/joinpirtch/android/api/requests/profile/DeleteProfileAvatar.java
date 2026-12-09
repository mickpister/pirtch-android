package org.joinpirtch.android.api.requests.profile;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Account;

public class DeleteProfileAvatar extends PirtchAPIRequest<Account>{
	public DeleteProfileAvatar(){
		super(HttpMethod.DELETE, "/profile/avatar", Account.class);
	}
}

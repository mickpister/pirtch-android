package org.joinpirtch.android.api.requests.accounts;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Account;

public class GetOwnAccount extends PirtchAPIRequest<Account>{
	public GetOwnAccount(){
		this(false);
	}

	public GetOwnAccount(boolean allowNonfunctional){
		super(HttpMethod.GET, "/accounts/verify_credentials", Account.class);
		if(allowNonfunctional)
			addQueryParameter("allow_nonfunctional", "true");
	}
}

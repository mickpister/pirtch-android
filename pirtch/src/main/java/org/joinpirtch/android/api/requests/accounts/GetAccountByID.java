package org.joinpirtch.android.api.requests.accounts;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Account;

public class GetAccountByID extends PirtchAPIRequest<Account>{
	public GetAccountByID(String id){
		super(HttpMethod.GET, "/accounts/"+id, Account.class);
	}
}

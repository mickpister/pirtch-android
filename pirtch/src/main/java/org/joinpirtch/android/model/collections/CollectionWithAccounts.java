package org.joinpirtch.android.model.collections;

import org.joinpirtch.android.api.AllFieldsAreRequired;
import org.joinpirtch.android.api.ObjectValidationException;
import org.joinpirtch.android.model.Account;
import org.joinpirtch.android.model.BaseModel;

import java.util.List;

@AllFieldsAreRequired
public class CollectionWithAccounts extends BaseModel{
	public List<Account> accounts;
	public AccountCollection collection;

	@Override
	public void postprocess() throws ObjectValidationException{
		super.postprocess();
		for(Account account:accounts){
			account.postprocess();
		}
		collection.postprocess();
	}
}

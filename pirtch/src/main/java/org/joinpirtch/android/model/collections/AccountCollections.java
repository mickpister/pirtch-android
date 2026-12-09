package org.joinpirtch.android.model.collections;

import org.joinpirtch.android.api.ObjectValidationException;
import org.joinpirtch.android.api.RequiredField;
import org.joinpirtch.android.model.BaseModel;
import org.joinpirtch.android.model.PartialAccount;

import java.util.List;

public class AccountCollections extends BaseModel{
	@RequiredField
	public List<AccountCollection> collections;
	//public List<PartialAccount> partialAccounts=List.of();

	@Override
	public void postprocess() throws ObjectValidationException{
		super.postprocess();
		for(AccountCollection collection:collections){
			collection.postprocess();
		}
//		for(PartialAccount acc:partialAccounts){
//			acc.postprocess();
//		}
	}
}

package org.joinpirtch.android.model;

import org.joinpirtch.android.api.AllFieldsAreRequired;
import org.joinpirtch.android.api.ObjectValidationException;

import java.util.List;

@AllFieldsAreRequired
public class FamiliarFollowers extends BaseModel{
	public String id;
	public List<Account> accounts;

	@Override
	public void postprocess() throws ObjectValidationException{
		super.postprocess();
		for(Account acc:accounts){
			acc.postprocess();
		}
	}
}

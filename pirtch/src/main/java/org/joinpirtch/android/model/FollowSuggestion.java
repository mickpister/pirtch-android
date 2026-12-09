package org.joinpirtch.android.model;

import org.joinpirtch.android.api.ObjectValidationException;
import org.joinpirtch.android.api.RequiredField;

public class FollowSuggestion extends BaseModel{
	@RequiredField
	public Account account;
//	public String source;

	@Override
	public void postprocess() throws ObjectValidationException{
		super.postprocess();
		account.postprocess();
	}
}

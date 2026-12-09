package org.joinpirtch.android.model.collections;

import org.joinpirtch.android.api.ObjectValidationException;
import org.joinpirtch.android.api.RequiredField;
import org.joinpirtch.android.model.BaseModel;

public class WrappedCollection extends BaseModel{
	@RequiredField
	public AccountCollection collection;

	@Override
	public void postprocess() throws ObjectValidationException{
		super.postprocess();
		collection.postprocess();
	}
}

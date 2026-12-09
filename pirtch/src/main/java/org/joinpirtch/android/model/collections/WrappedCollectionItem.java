package org.joinpirtch.android.model.collections;

import org.joinpirtch.android.api.ObjectValidationException;
import org.joinpirtch.android.api.RequiredField;
import org.joinpirtch.android.model.BaseModel;

public class WrappedCollectionItem extends BaseModel{
	@RequiredField
	public CollectionItem collectionItem;

	@Override
	public void postprocess() throws ObjectValidationException{
		super.postprocess();
		collectionItem.postprocess();
	}
}

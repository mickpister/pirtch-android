package org.joinpirtch.android.model.collections;

import org.joinpirtch.android.api.AllFieldsAreRequired;
import org.joinpirtch.android.model.BaseModel;
import org.parceler.Parcel;

import java.time.Instant;

@AllFieldsAreRequired
@Parcel
public class CollectionItem extends BaseModel{
	public String id;
	public String accountId;
	public CollectionInclusionState state=CollectionInclusionState.PENDING;
	public Instant createdAt;
}

package org.joinpirtch.android.model;

import org.joinpirtch.android.api.AllFieldsAreRequired;
import org.joinpirtch.android.api.AsyncRefreshHeader;
import org.joinpirtch.android.api.ObjectValidationException;

import java.util.List;

@AllFieldsAreRequired
public class StatusContext extends BaseModel{
	public List<Status> ancestors;
	public List<Status> descendants;
	public transient AsyncRefreshHeader asyncRefresh;

	@Override
	public void postprocess() throws ObjectValidationException{
		super.postprocess();
		for(Status s:ancestors)
			s.postprocess();
		for(Status s:descendants)
			s.postprocess();
	}
}

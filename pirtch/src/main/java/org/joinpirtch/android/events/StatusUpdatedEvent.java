package org.joinpirtch.android.events;

import org.joinpirtch.android.model.Status;

public class StatusUpdatedEvent{
	public Status status;

	public StatusUpdatedEvent(Status status){
		this.status=status;
	}
}

package org.joinpirtch.android.api.requests.statuses;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Translation;

import java.util.Map;

public class TranslateStatus extends PirtchAPIRequest<Translation>{
	public TranslateStatus(String id, String lang){
		super(HttpMethod.POST, "/statuses/"+id+"/translate", Translation.class);
		setRequestBody(Map.of("lang", lang));
	}
}

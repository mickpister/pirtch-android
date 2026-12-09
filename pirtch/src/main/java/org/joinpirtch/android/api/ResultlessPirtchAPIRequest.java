package org.joinpirtch.android.api;

import com.google.gson.reflect.TypeToken;

public abstract class ResultlessPirtchAPIRequest extends PirtchAPIRequest<Void>{
	public ResultlessPirtchAPIRequest(HttpMethod method, String path){
		super(method, path, (Class<Void>)null);
	}
}

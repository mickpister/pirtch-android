package org.joinpirtch.android.api.requests.catalog;

import android.net.Uri;

import com.google.gson.reflect.TypeToken;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.catalog.CatalogDefaultInstance;

import java.util.List;

public class GetCatalogDefaultInstances extends PirtchAPIRequest<List<CatalogDefaultInstance>>{
	public GetCatalogDefaultInstances(){
		super(HttpMethod.GET, null, new TypeToken<>(){});
		setTimeout(500);
	}

	@Override
	public Uri getURL(){
		return Uri.parse("https://api.joinmastodon.org/default-servers");
	}
}

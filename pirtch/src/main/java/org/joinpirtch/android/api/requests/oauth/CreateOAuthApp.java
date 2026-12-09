package org.joinpirtch.android.api.requests.oauth;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.api.session.AccountSessionManager;
import org.joinpirtch.android.model.Application;

public class CreateOAuthApp extends PirtchAPIRequest<Application>{
	public CreateOAuthApp(){
		super(HttpMethod.POST, "/apps", Application.class);
		setRequestBody(new Request());
	}

	private static class Request{
		public String clientName="Pirtch for Android";
		public String redirectUris=AccountSessionManager.REDIRECT_URI;
		public String scopes=AccountSessionManager.SCOPE;
		public String website="https://app.joinmastodon.org/android";
	}
}

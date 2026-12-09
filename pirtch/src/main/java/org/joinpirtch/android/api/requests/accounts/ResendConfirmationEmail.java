package org.joinpirtch.android.api.requests.accounts;

import org.joinpirtch.android.api.PirtchAPIRequest;

public class ResendConfirmationEmail extends PirtchAPIRequest<Object>{
	public ResendConfirmationEmail(String email){
		super(HttpMethod.POST, "/emails/confirmations", Object.class);
//		setRequestBody(new Body(email));
		setRequestBody(new Object());
	}

	private static class Body{
		public String email;

		public Body(String email){
			this.email=email;
		}
	}
}

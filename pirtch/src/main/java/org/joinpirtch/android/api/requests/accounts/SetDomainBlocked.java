package org.joinpirtch.android.api.requests.accounts;

import org.joinpirtch.android.api.PirtchAPIRequest;

public class SetDomainBlocked extends PirtchAPIRequest<Object>{
	public SetDomainBlocked(String domain, boolean blocked){
		super(blocked ? HttpMethod.POST : HttpMethod.DELETE, "/domain_blocks", Object.class);
		setRequestBody(new Request(domain));
	}

	private static class Request{
		public String domain;

		public Request(String domain){
			this.domain=domain;
		}
	}
}

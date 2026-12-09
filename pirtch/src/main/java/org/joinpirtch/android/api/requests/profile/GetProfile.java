package org.joinpirtch.android.api.requests.profile;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Profile;

public class GetProfile extends PirtchAPIRequest<Profile>{
	public GetProfile(){
		super(HttpMethod.GET, "/profile", Profile.class);
	}
}

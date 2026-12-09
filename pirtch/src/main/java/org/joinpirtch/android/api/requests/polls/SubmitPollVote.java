package org.joinpirtch.android.api.requests.polls;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Poll;

import java.util.List;

public class SubmitPollVote extends PirtchAPIRequest<Poll>{
	public SubmitPollVote(String pollID, List<Integer> choices){
		super(HttpMethod.POST, "/polls/"+pollID+"/votes", Poll.class);
		setRequestBody(new Body(choices));
	}

	private static class Body{
		public List<Integer> choices;

		public Body(List<Integer> choices){
			this.choices=choices;
		}
	}
}

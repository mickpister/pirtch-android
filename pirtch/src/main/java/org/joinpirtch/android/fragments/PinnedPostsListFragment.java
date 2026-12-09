package org.joinpirtch.android.fragments;

import android.os.Bundle;

import org.joinpirtch.android.R;
import org.joinpirtch.android.api.requests.accounts.GetAccountStatuses;
import org.joinpirtch.android.model.Account;
import org.joinpirtch.android.model.HeaderPaginationList;
import org.joinpirtch.android.model.Status;
import org.parceler.Parcels;

import me.grishka.appkit.api.SimpleCallback;

public class PinnedPostsListFragment extends StatusListFragment{
	private Account account;

	@Override
	public void onCreate(Bundle savedInstanceState){
		super.onCreate(savedInstanceState);
		account=Parcels.unwrap(getArguments().getParcelable("profileAccount"));
		setTitle(R.string.posts);
		loadData();
	}

	@Override
	protected void doLoadData(int offset, int count){
		new GetAccountStatuses(account.id, null, null, 100, GetAccountStatuses.Filter.PINNED, null)
				.setCallback(new SimpleCallback<>(this){
					@Override
					public void onSuccess(HeaderPaginationList<Status> result){
						onDataLoaded(result, false);
					}
				}).exec(accountID);
	}
}

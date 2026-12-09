package org.joinpirtch.android.fragments.account_list;

import android.os.Bundle;

import org.joinpirtch.android.R;
import org.joinpirtch.android.api.requests.HeaderPaginationRequest;
import org.joinpirtch.android.api.requests.accounts.GetAccountEndorsements;
import org.joinpirtch.android.model.Account;
import org.joinpirtch.android.ui.viewholders.AccountViewHolder;

public class FeaturedAccountListFragment extends AccountRelatedAccountListFragment{

	@Override
	public void onCreate(Bundle savedInstanceState){
		super.onCreate(savedInstanceState);
		setTitle(R.string.profile_featured);
	}

	@Override
	public HeaderPaginationRequest<Account> onCreateRequest(String maxID, int count){
		return new GetAccountEndorsements(account.id, count, maxID);
	}

	@Override
	protected void onConfigureViewHolder(AccountViewHolder holder){
		super.onConfigureViewHolder(holder);
		holder.followReferrer="featured_account";
	}
}

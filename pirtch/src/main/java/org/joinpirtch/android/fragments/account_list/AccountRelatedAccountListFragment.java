package org.joinpirtch.android.fragments.account_list;

import android.os.Bundle;

import org.joinpirtch.android.model.Account;
import org.joinpirtch.android.ui.viewholders.AccountViewHolder;
import org.parceler.Parcels;

public abstract class AccountRelatedAccountListFragment extends PaginatedAccountListFragment{
	protected Account account;

	@Override
	public void onCreate(Bundle savedInstanceState){
		super.onCreate(savedInstanceState);
		account=Parcels.unwrap(getArguments().getParcelable("targetAccount"));
		setTitle("@"+account.acct);
	}

	@Override
	protected void onConfigureViewHolder(AccountViewHolder holder){
		super.onConfigureViewHolder(holder);
		holder.followReferrer="account";
	}
}

package org.joinpirtch.android.fragments.discover;

import android.os.Bundle;

import org.joinpirtch.android.api.requests.accounts.GetFollowSuggestions;
import org.joinpirtch.android.fragments.ScrollableToTop;
import org.joinpirtch.android.fragments.account_list.BaseAccountListFragment;
import org.joinpirtch.android.model.FollowSuggestion;
import org.joinpirtch.android.model.viewmodel.AccountViewModel;
import org.joinpirtch.android.ui.utils.DiscoverInfoBannerHelper;
import org.joinpirtch.android.ui.viewholders.AccountViewHolder;

import java.util.List;
import java.util.stream.Collectors;

import androidx.recyclerview.widget.RecyclerView;
import me.grishka.appkit.api.SimpleCallback;
import me.grishka.appkit.utils.MergeRecyclerAdapter;

public class DiscoverAccountsFragment extends BaseAccountListFragment implements ScrollableToTop{
	private DiscoverInfoBannerHelper bannerHelper;

	@Override
	public void onCreate(Bundle savedInstanceState){
		super.onCreate(savedInstanceState);
		bannerHelper=new DiscoverInfoBannerHelper(DiscoverInfoBannerHelper.BannerType.ACCOUNTS, accountID);
	}

	@Override
	protected void doLoadData(int offset, int count){
		currentRequest=new GetFollowSuggestions(count)
				.setCallback(new SimpleCallback<>(this){
					@Override
					public void onSuccess(List<FollowSuggestion> result){
						List<AccountViewModel> accounts=result.stream().map(fs->new AccountViewModel(fs.account, accountID, getActivity())).collect(Collectors.toList());
						onDataLoaded(accounts, false);
						bannerHelper.onBannerBecameVisible();
					}
				})
				.exec(accountID);
	}

	@Override
	protected RecyclerView.Adapter getAdapter(){
		MergeRecyclerAdapter adapter=new MergeRecyclerAdapter();
		bannerHelper.maybeAddBanner(list, adapter);
		adapter.addAdapter(super.getAdapter());
		return adapter;
	}

	@Override
	public void scrollToTop(){
		smoothScrollRecyclerViewToTop(list);
	}

	@Override
	protected void onConfigureViewHolder(AccountViewHolder holder){
		super.onConfigureViewHolder(holder);
		holder.followReferrer="suggestions";
	}
}

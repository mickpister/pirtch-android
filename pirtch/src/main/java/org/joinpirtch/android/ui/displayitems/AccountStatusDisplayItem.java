package org.joinpirtch.android.ui.displayitems;

import android.content.Context;
import android.graphics.drawable.Drawable;

import org.joinpirtch.android.model.Account;
import org.joinpirtch.android.model.viewmodel.AccountViewModel;
import org.joinpirtch.android.ui.viewholders.AccountViewHolder;

import me.grishka.appkit.imageloader.ImageLoaderViewHolder;
import me.grishka.appkit.imageloader.requests.ImageLoaderRequest;

public class AccountStatusDisplayItem extends StatusDisplayItem{
	public final AccountViewModel account;

	public AccountStatusDisplayItem(String parentID, Callbacks callbacks, Context context, Account account, String accountID){
		super(parentID, callbacks, context);
		this.account=new AccountViewModel(account, accountID, context);
	}

	@Override
	public Type getType(){
		return Type.ACCOUNT;
	}

	@Override
	public int getImageCount(){
		return 1+account.emojiHelper.getImageCount();
	}

	@Override
	public ImageLoaderRequest getImageRequest(int index){
		if(index==0)
			return account.avaRequest;
		return account.emojiHelper.getImageRequest(index-1);
	}

	public static class Holder extends StatusDisplayItem.Holder<AccountStatusDisplayItem> implements ImageLoaderViewHolder{
		public final AccountViewHolder realHolder;

		public Holder(AccountViewHolder realHolder){
			super(realHolder.itemView);
			this.realHolder=realHolder;
			realHolder.setStyle(AccountViewHolder.AccessoryType.BUTTON, false);
		}

		@Override
		public void onBind(AccountStatusDisplayItem item){
			realHolder.bind(item.account);
		}

		@Override
		public void setImage(int index, Drawable image){
			realHolder.setImage(index, image);
		}

		@Override
		public void clearImage(int index){
			realHolder.clearImage(index);
		}

		@Override
		public void onClick(){
			realHolder.onClick();
		}
	}
}

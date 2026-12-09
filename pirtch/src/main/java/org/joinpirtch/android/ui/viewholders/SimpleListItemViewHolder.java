package org.joinpirtch.android.ui.viewholders;

import android.content.Context;
import android.view.ViewGroup;

import org.joinpirtch.android.R;
import org.joinpirtch.android.model.viewmodel.ListItem;

public class SimpleListItemViewHolder extends ListItemViewHolder<ListItem<?>>{
	public SimpleListItemViewHolder(Context context, ViewGroup parent){
		super(context, R.layout.item_generic_list, parent);
	}
}

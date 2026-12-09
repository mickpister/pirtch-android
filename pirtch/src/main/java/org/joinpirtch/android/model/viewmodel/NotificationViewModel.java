package org.joinpirtch.android.model.viewmodel;

import org.joinpirtch.android.model.Account;
import org.joinpirtch.android.model.DisplayItemsParent;
import org.joinpirtch.android.model.Notification;
import org.joinpirtch.android.model.NotificationGroup;
import org.joinpirtch.android.model.Status;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class NotificationViewModel implements DisplayItemsParent{
	public NotificationGroup notification;
	public List<Account> accounts;
	public Status status;

	public static List<NotificationViewModel> makeNotificationViewModels(List<NotificationGroup> notifications, Map<String, Account> accounts, Map<String, Status> statuses){
		return notifications.stream()
				.filter(ng->ng.type!=null)
				.map(ng->{
					NotificationViewModel nvm=new NotificationViewModel();
					nvm.notification=ng;
					nvm.accounts=ng.sampleAccountIds.stream().map(accounts::get).filter(Objects::nonNull).collect(Collectors.toList());
					if(nvm.accounts.size()!=ng.sampleAccountIds.size())
						return null;
					if(ng.statusId!=null){
						nvm.status=statuses.get(ng.statusId);
						if(nvm.status==null)
							return null;
					}
					return nvm;
				})
				.filter(Objects::nonNull)
				.collect(Collectors.toList());
	}

	public static NotificationViewModel fromLegacyNotification(Notification n){
		NotificationGroup group=NotificationGroup.fromLegacyNotification(n);
		NotificationViewModel nvm=new NotificationViewModel();
		nvm.notification=group;
		nvm.status=n.status;
		nvm.accounts=List.of(n.account);
		return nvm;
	}

	@Override
	public String getID(){
		return notification.groupKey;
	}
}

package org.joinpirtch.android.events;

import org.joinpirtch.android.model.Account;

public record SelfAccountUpdatedEvent(String accountID, Account account){
}

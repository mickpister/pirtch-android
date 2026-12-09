package org.joinpirtch.android.events;

import org.joinpirtch.android.model.Hashtag;

public record OwnFeaturedHashtagRemovedEvent(String accountID, Hashtag tag, int newTotal){
}

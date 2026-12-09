package org.joinpirtch.android.events;

import org.joinpirtch.android.model.Hashtag;

public record OwnFeaturedHashtagAddedEvent(String accountID, Hashtag tag){
}

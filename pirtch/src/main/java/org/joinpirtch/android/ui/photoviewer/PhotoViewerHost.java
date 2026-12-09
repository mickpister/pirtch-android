package org.joinpirtch.android.ui.photoviewer;

import org.joinpirtch.android.model.Status;
import org.joinpirtch.android.ui.displayitems.MediaGridStatusDisplayItem;

public interface PhotoViewerHost{
	void openPhotoViewer(String parentID, Status status, int attachmentIndex, MediaGridStatusDisplayItem.Holder gridHolder);
}

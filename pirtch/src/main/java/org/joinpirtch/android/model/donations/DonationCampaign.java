package org.joinpirtch.android.model.donations;

import org.joinpirtch.android.api.AllFieldsAreRequired;
import org.joinpirtch.android.api.ObjectValidationException;
import org.joinpirtch.android.api.RequiredField;
import org.joinpirtch.android.model.BaseModel;

import java.util.Map;

@AllFieldsAreRequired
public class DonationCampaign extends BaseModel{
	public String id;
	public String bannerMessage;
	public String bannerButtonText;
	public String donationMessage;
	public String donationButtonText;
	public Amounts amounts;
	public String defaultCurrency;
	public String donationUrl;
	public String donationSuccessPost;

	@Override
	public void postprocess() throws ObjectValidationException{
		super.postprocess();
		amounts.postprocess();
	}

	public static class Amounts extends BaseModel{
		public Map<String, long[]> oneTime;
		@RequiredField
		public Map<String, long[]> monthly;
		public Map<String, long[]> yearly;
	}
}

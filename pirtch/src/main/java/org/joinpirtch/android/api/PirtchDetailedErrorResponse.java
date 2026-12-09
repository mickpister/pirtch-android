package org.joinpirtch.android.api;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PirtchDetailedErrorResponse extends PirtchErrorResponse{
	public Map<String, List<FieldError>> detailedErrors;

	public PirtchDetailedErrorResponse(String error, int httpStatus, Throwable exception){
		super(error, httpStatus, exception);
	}

	public static class FieldError{
		public String error;
		public String description;
	}
}

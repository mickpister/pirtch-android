package org.joinpirtch.android.api.requests.filters;

import org.joinpirtch.android.api.PirtchAPIRequest;
import org.joinpirtch.android.model.Filter;
import org.joinpirtch.android.model.FilterAction;
import org.joinpirtch.android.model.FilterContext;
import org.joinpirtch.android.model.FilterKeyword;

import java.util.EnumSet;
import java.util.List;
import java.util.stream.Collectors;

public class CreateFilter extends PirtchAPIRequest<Filter>{
	public CreateFilter(String title, EnumSet<FilterContext> context, FilterAction action, int expiresIn, List<FilterKeyword> words){
		super(HttpMethod.POST, "/filters", Filter.class);
		setRequestBody(new FilterRequest(title, context, action, expiresIn==0 ? null : expiresIn, words.stream().map(w->new KeywordAttribute(null, null, w.keyword, w.wholeWord)).collect(Collectors.toList())));
	}

	@Override
	protected String getPathPrefix(){
		return "/api/v2";
	}
}

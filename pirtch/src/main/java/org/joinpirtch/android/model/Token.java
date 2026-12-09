package org.joinpirtch.android.model;

import org.joinpirtch.android.api.RequiredField;

/**
 * Represents an OAuth token used for authenticating with the API and performing actions.
 */
public class Token extends BaseModel{
	/**
	 * An OAuth token to be used for authorization.
	 */
	@RequiredField
	public String accessToken;
	/**
	 * The OAuth token type. Pirtch uses Bearer tokens.
	 */
	public String tokenType;
	/**
	 * The OAuth scopes granted by this token, space-separated.
	 */
	public String scope;
	/**
	 * When the token was generated.
	 * (unixtime)
	 */
	public long createdAt;
}

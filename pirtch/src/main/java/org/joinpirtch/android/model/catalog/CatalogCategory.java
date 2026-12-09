package org.joinpirtch.android.model.catalog;

import org.joinpirtch.android.api.AllFieldsAreRequired;
import org.joinpirtch.android.model.BaseModel;

@AllFieldsAreRequired
public class CatalogCategory extends BaseModel{
	public String category;
	public int serversCount;

	@Override
	public String toString(){
		return "CatalogCategory{"+
				"category='"+category+'\''+
				", serversCount="+serversCount+
				'}';
	}
}

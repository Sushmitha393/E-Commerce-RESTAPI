package com.ecomm.app.request;

import lombok.Data;

@Data
public class CategoryUpdateRequest {
	
   private String categoryName;
	
	private Integer parentCategory;
	
	

}

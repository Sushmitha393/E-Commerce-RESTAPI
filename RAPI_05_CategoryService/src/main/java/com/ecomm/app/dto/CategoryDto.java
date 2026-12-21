package com.ecomm.app.dto;

import lombok.Data;

@Data
public class CategoryDto {
	
	private Integer categoryId;
	
	private String categoryName;
	
    private Integer parentCategory;
	
	private String  categoryImage;
	
	private  String categoryPublicId;
	
	

}

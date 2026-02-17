package app.ecom.sb.services;

import java.util.List;

import app.ecom.sb.dto.CategoryRequestDTO;

public interface CategoryService {

	 CategoryRequestDTO fetchOneCategory(int categoryId);
	 List<CategoryRequestDTO> fetchAllCategories();
	 
	 CategoryRequestDTO addOneCategory(CategoryRequestDTO categoryToAdd);
	 CategoryRequestDTO updateOneCategory(int categoryId,CategoryRequestDTO categoryToUpdate);
	 CategoryRequestDTO deleteOneCategory(int categoryId);
}

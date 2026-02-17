package app.ecom.sb.services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import app.ecom.sb.dto.CategoryRequestDTO;
import app.ecom.sb.entities.Category;
import app.ecom.sb.exceptions.ResourceNotFoundException;
import app.ecom.sb.mappers.CategoryMapper;
import app.ecom.sb.repositories.CategoryRepository;
import app.ecom.sb.services.CategoryService;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService{

	@Autowired
	private CategoryRepository categoryRepository;
	
	@Override
	public CategoryRequestDTO fetchOneCategory(int categoryId) {
		boolean result=categoryRepository.existsById(categoryId);
		
		if(result) {
			
			Optional<Category> optionalCategory=categoryRepository.findById(categoryId);
			Category category=optionalCategory.get();
			return CategoryMapper.toCategoryDTO(category);
		}
		else {
			throw new ResourceNotFoundException("Category with id: " + categoryId + " does not exist");
		}
		
	}

	@Override
	public List<CategoryRequestDTO> fetchAllCategories() {
		
		List<Category> categories=categoryRepository.findAll();
		if(categories.size()==0) {
			throw new ResourceNotFoundException("No Category found");
		}
		else {
			List<CategoryRequestDTO> categoryDTOs=new ArrayList<CategoryRequestDTO>();
			for(Category category:categories) {
				categoryDTOs.add(CategoryMapper.toCategoryDTO(category));
			}
			return categoryDTOs;
		}
	}

	@Override
	public CategoryRequestDTO addOneCategory(CategoryRequestDTO categoryToAdd) {
		
		return null;
	}

	@Override
	public CategoryRequestDTO updateOneCategory(int categoryId, CategoryRequestDTO categoryToUpdate) {
		
		return null;
	}

	@Override
	public CategoryRequestDTO deleteOneCategory(int categoryId) {
		
		return null;
	}

}

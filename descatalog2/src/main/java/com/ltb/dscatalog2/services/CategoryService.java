package com.ltb.dscatalog2.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ltb.dscatalog2.dto.CategoryDTO;
/*import com.ltb.dscatalog.dto.CategoryDTO;
import com.ltb.dscatalog.services.exceptions.DatabaseException;
import com.ltb.dscatalog.services.exceptions.ResourceNotFoundException;*/
import com.ltb.dscatalog2.entities.Category;
import com.ltb.dscatalog2.repositories.CategoryRepository;
import com.ltb.dscatalog2.services.exceptions.EntityNotFoundException;

@Service
public class CategoryService {

	@Autowired
	private CategoryRepository repository;

	@Transactional(readOnly = true)
	public List<CategoryDTO> findAll(){
		List<Category> list = repository.findAll();
		
		return list.stream().map(x -> new CategoryDTO(x)).collect(Collectors.toList());
	}
	
//	@Transactional(readOnly = true)
//	public Page<CategoryDTO> findAllPaged(Pageable pageable){
//		Page<Category> list = repository.findAll(pageable);
		
		/*
		 * List<CategoryDTO> listDto = new ArrayList<>(); for(Category cat : list) {
		 * listDto.add(new CategoryDTO(cat)); }
		 */
		
//		return list.map(x -> new CategoryDTO(x));
//	}

	@Transactional(readOnly = true)
	public CategoryDTO findById(Long id) {
		Optional<Category> obj = repository.findById(id);
		Category entity = obj.orElseThrow(() -> new EntityNotFoundException("Entidade nao encontrada."));
		return new CategoryDTO(entity);
	}

/*	@Transactional
	public CategoryDTO insert(CategoryDTO dto) {
		Category entity = new Category();
		entity.setName(dto.getName());
		entity = repository.save(entity);
		return new CategoryDTO(entity);
	}
/*
	@Transactional
	public CategoryDTO update(Long id, CategoryDTO dto) {
		try {
			*/
			//Category entity = repository.getReferenceById(id);
/*			Category entity = repository.getOne(id); // mudança aqui para Java 11 Spring 2.4.4
			entity.setName(dto.getName());
			entity = repository.save(entity);
			return new CategoryDTO(entity);			
		}
		catch(EntityNotFoundException e) {
			throw new ResourceNotFoundException("Id not found " + id);
		}
	}*/

/*	public void delete(Long id) {
		try {
			repository.deleteById(id);
			System.out.println("Tentei executar uma delecao " + id);
		} 
		catch (EmptyResultDataAccessException e) {
			System.out.println("Passei dentro do Catch - " + id);
			System.out.println("Falha: item não encontrado " + id);
			throw new ResourceNotFoundException("Id not found " + id);
		}
		catch (DataIntegrityViolationException e) {
			throw new DatabaseException("Violacao de integridade");
		}
	}
*/
}

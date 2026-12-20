package com.lbms.table_section_service.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.lbms.table_section_service.Entity.TableSection;
import com.lbms.table_section_service.Repository.TableSectionRepository;

@Service
public class TableSectionService {
	private final TableSectionRepository repository;

    public TableSectionService(TableSectionRepository repository) {
        this.repository = repository;
    }

    public TableSection saveSection(TableSection section) {
        return repository.save(section);
    }

    public List<TableSection> getAllSections() {
        return repository.findAll();
    }

 
    	public TableSection getSectionById(Long id) {
    	    return repository.findById(id)
    	            .orElseThrow(() ->
    	                new RuntimeException("Table Section not found with ID: " + id));
    	}
    }


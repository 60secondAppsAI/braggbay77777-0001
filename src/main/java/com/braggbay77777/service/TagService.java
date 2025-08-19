package com.braggbay77777.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggbay77777.domain.Tag;
import com.braggbay77777.dto.TagDTO;
import com.braggbay77777.dto.TagSearchDTO;
import com.braggbay77777.dto.TagPageDTO;
import com.braggbay77777.dto.TagConvertCriteriaDTO;
import com.braggbay77777.service.GenericService;
import com.braggbay77777.dto.common.RequestDTO;
import com.braggbay77777.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface TagService extends GenericService<Tag, Integer> {

	List<Tag> findAll();

	ResultDTO addTag(TagDTO tagDTO, RequestDTO requestDTO);

	ResultDTO updateTag(TagDTO tagDTO, RequestDTO requestDTO);

    Page<Tag> getAllTags(Pageable pageable);

    Page<Tag> getAllTags(Specification<Tag> spec, Pageable pageable);

	ResponseEntity<TagPageDTO> getTags(TagSearchDTO tagSearchDTO);
	
	List<TagDTO> convertTagsToTagDTOs(List<Tag> tags, TagConvertCriteriaDTO convertCriteria);

	TagDTO getTagDTOById(Integer tagId);



	
}

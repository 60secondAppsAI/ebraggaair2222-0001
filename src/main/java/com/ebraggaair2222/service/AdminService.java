package com.ebraggaair2222.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.ebraggaair2222.domain.Admin;
import com.ebraggaair2222.dto.AdminDTO;
import com.ebraggaair2222.dto.AdminSearchDTO;
import com.ebraggaair2222.dto.AdminPageDTO;
import com.ebraggaair2222.dto.AdminConvertCriteriaDTO;
import com.ebraggaair2222.service.GenericService;
import com.ebraggaair2222.dto.common.RequestDTO;
import com.ebraggaair2222.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AdminService extends GenericService<Admin, Integer> {

	List<Admin> findAll();

	ResultDTO addAdmin(AdminDTO adminDTO, RequestDTO requestDTO);

	ResultDTO updateAdmin(AdminDTO adminDTO, RequestDTO requestDTO);

    Page<Admin> getAllAdmins(Pageable pageable);

    Page<Admin> getAllAdmins(Specification<Admin> spec, Pageable pageable);

	ResponseEntity<AdminPageDTO> getAdmins(AdminSearchDTO adminSearchDTO);
	
	List<AdminDTO> convertAdminsToAdminDTOs(List<Admin> admins, AdminConvertCriteriaDTO convertCriteria);

	AdminDTO getAdminDTOById(Integer adminId);







}






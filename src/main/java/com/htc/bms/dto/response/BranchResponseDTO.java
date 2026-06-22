package com.htc.bms.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BranchResponseDTO {
	
    private Long branchId;

    private String branchName;

    private String ifscCode;

    private String location;
    
}

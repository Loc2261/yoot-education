package com.yoot.day1.services;

import com.yoot.day1.common.exception.BadRequestException;
import com.yoot.day1.common.exception.NotFoundException;
import com.yoot.day1.dto.parent.ParentDashBoardResponse;

public interface ParentPortalService {
     ParentDashBoardResponse getDashboard(String username) throws BadRequestException, NotFoundException;
}

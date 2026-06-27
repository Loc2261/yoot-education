package com.yoot.day1.dto.parent;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ParentResponse {
      Long parentId;
      String fullName;
      String email;
      String phone;
      String address;
}

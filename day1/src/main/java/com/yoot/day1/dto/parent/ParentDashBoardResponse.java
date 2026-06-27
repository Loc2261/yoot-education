package com.yoot.day1.dto.parent;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ParentDashBoardResponse {
    private Long parentId;
    private String parentName;
    private String username;
    private List<StudentCard> students;
    private List<InvoiceCard> invoices;
    private List<NotificationCard> notifications;
}

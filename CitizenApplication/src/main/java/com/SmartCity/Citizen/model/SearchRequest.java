package com.SmartCity.Citizen.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SearchRequest {
    List<SearchFilter> filters;
    String SortBy;
    boolean sortAsc;
}

package com.twsila.common.dto;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class LookupDto {
  private String lookupKey;
  private String language;
}


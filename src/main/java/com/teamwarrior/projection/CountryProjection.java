package com.teamwarrior.projection;

import java.io.Serial;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class CountryProjection extends BaseProjection {

  @Serial
  private static final long serialVersionUID = 1L;

  private Long countryId;
  private String countryName;
}

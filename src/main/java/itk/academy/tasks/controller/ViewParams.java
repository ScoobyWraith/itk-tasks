package itk.academy.tasks.controller;

import itk.academy.tasks.enums.Sorting;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;
import lombok.experimental.FieldDefaults;

@Getter
@Builder
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ViewParams {
    int page;
    int limit;
    Sorting sort;
}

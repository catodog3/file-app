package com.github.kazaryan;

import lombok.Builder;
import lombok.Data;

import java.nio.file.Path;

@Data
@Builder
public class FileDto {
    Path baseDir;
    String extension;
}

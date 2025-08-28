package org.example.util;

import org.example.exception.CreateWriterException;
import org.example.model.Arguments;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public final class BufferedWriterFactory {

    private static final Logger log = LoggerFactory.getLogger(BufferedWriterFactory.class);

    private BufferedWriterFactory() {
    }

    public static BufferedWriter create(String defaultFileName, Arguments arguments) {
        try {

            Path path = getPath(defaultFileName, arguments);
            log.info("File output path: {}", path);

            if (isAppendable(arguments, path)) {
                log.debug("Create file writer with append option");
                return Files.newBufferedWriter(path, StandardOpenOption.APPEND);
            } else {
                log.debug("Create file writer with create option");
                return Files.newBufferedWriter(path, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            }

        } catch (NoSuchFileException e) {
            log.error("Output file {} not exist.", defaultFileName, e);
            throw new CreateWriterException("Output file %s not exists.".formatted(defaultFileName), e);

        } catch (IOException e) {
            log.error("Error while creating writer for {}", defaultFileName, e);
            throw new CreateWriterException("Error creating output file %s.".formatted(defaultFileName), e);
        }
    }

    private static Path getPath(String defaultFileName, Arguments arguments) {
        String fileName = defaultFileName;

        String fileNamePrefix = arguments.fileNameOutputPrefix();
        if (fileNamePrefix != null) {
            fileName = fileNamePrefix + fileName;
        }

        String filePath = arguments.outputFilesPath();
        if (filePath != null) {

            if (!filePath.endsWith(File.separator)) {
                filePath += File.separator;
            }

            fileName = filePath + fileName;
        }

        try {
            return Path.of(fileName);
        } catch (InvalidPathException e) {
            log.error("Illegal file path {}.", fileName, e);
            throw new CreateWriterException("Invalid symbol in file path: %s by index %s"
                    .formatted(fileName, e.getIndex()), e);
        }
    }

    private static boolean isAppendable(Arguments arguments, Path path) {
        return arguments.isAppend() && Files.exists(path);
    }
}

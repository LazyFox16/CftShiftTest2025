package org.example.processor;

import org.example.exception.ReaderException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class FileReaderProcessor {

    private static final Logger log = LoggerFactory.getLogger(FileReaderProcessor.class);

    private final List<String> inputFilePaths;
    private final List<String> exceptionMessages;

    public FileReaderProcessor(List<String> inputFilePaths) {
        this.inputFilePaths = inputFilePaths;
        this.exceptionMessages = new ArrayList<>();
    }

    public void process(Consumer<String> lineHandler) {

        for (String fileName : inputFilePaths) {
            log.debug("File path to read: {}", fileName);

            try (BufferedReader bufferedReader = Files.newBufferedReader(Path.of(fileName))) {

                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }

                    log.debug("Read new line: {}", line);
                    lineHandler.accept(line);
                }

            } catch (InvalidPathException e) {
                log.warn("Illegal file path {}. But we will continue process", fileName, e);
                exceptionMessages.add("Invalid symbol in file path: %s by index %s".formatted(fileName, e.getIndex()));
            } catch (NoSuchFileException e) {
                log.warn("Input file {} not exist. But we will continue process", fileName, e);
                exceptionMessages.add("Invalid file path: %s.".formatted(fileName));
            } catch (IOException e) {
                log.warn("Input file {} reading error. But we will continue process", fileName, e);
                exceptionMessages.add("Error reading file: %s.".formatted(fileName));
            }
        }

        if (!exceptionMessages.isEmpty()) {
            // только по окончанию чтения бросаем исключение
            throw new ReaderException(exceptionMessages);
        }
    }
}

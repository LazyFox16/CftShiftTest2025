package org.example.unit.processor;

import org.example.exception.NonFatalException;
import org.example.processor.FileReaderProcessor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.io.TempDir;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class FileReaderProcessorTest {

    @TempDir
    Path tempDir;

    @Mock
    Consumer<String> lineHandler;

    FileReaderProcessor fileReaderProcessor;

    @Test
    void processSingleFile() throws IOException {

        Path testFile = tempDir.resolve("single_test.txt");
        List<String> lines = List.of("line1", "line2", "line3");
        Files.write(testFile, lines);

        fileReaderProcessor = new FileReaderProcessor(Collections.singletonList(testFile.toString()));
        fileReaderProcessor.process(lineHandler);

        verify(lineHandler).accept("line1");
        verify(lineHandler).accept("line2");
        verify(lineHandler).accept("line3");

        verify(lineHandler, times(3)).accept(anyString());
    }

    @Test
    void processMultipleFiles() throws IOException {

        Path file1 = tempDir.resolve("file1.txt");
        Files.write(file1, List.of("hello", "world"));

        Path file2 = tempDir.resolve("file2.txt");
        Files.write(file2, List.of("cat", "kitty"));

        fileReaderProcessor = new FileReaderProcessor(List.of(file1.toString(), file2.toString()));

        fileReaderProcessor.process(lineHandler);

        verify(lineHandler).accept("hello");
        verify(lineHandler).accept("world");
        verify(lineHandler).accept("cat");
        verify(lineHandler).accept("kitty");

        verify(lineHandler, times(4)).accept(anyString());
    }

    @Test
    void processEmptyFile() throws IOException {

        Path emptyFile = tempDir.resolve("empty.txt");
        Files.createFile(emptyFile);

        fileReaderProcessor = new FileReaderProcessor(Collections.singletonList(emptyFile.toString()));

        fileReaderProcessor.process(lineHandler);

        verify(lineHandler, never()).accept(anyString());
    }

    @Test
    void processTwoFilesAndOneNotExists() throws IOException {

        Path existingFile = tempDir.resolve("existing.txt");
        Files.write(existingFile, List.of("cat"));

        Path nonExistentFile = tempDir.resolve("non_existent.txt");

        fileReaderProcessor = new FileReaderProcessor(Arrays.asList(nonExistentFile.toString(), existingFile.toString()));

        Assertions.assertThrows(NonFatalException.class, () -> fileReaderProcessor.process(lineHandler));

        verify(lineHandler).accept("cat");

        verify(lineHandler, times(1)).accept(anyString());
    }
}

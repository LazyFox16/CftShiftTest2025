package org.example.unit.processor;

import org.example.Constants;
import org.example.exception.FatalException;
import org.example.model.Arguments;
import org.example.processor.IntegerFileWriterProcessor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.io.TempDir;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(MockitoExtension.class)
class IntegerFileWriterProcessorTest {

    Path outputFile;

    @TempDir
    Path tempDir;


    @BeforeEach
    void init() {
        outputFile = tempDir.resolve(Constants.INTEGER_FILE_NAME);
    }

    @Test
    void writeToFile() throws IOException {

        String testString = "45";

        Arguments arguments = Arguments.builder()
                .inputFilePaths(List.of("input.txt"))
                .outputFilesPath(tempDir.toString())
                .build();

        try (IntegerFileWriterProcessor processor = new IntegerFileWriterProcessor(arguments);) {
            processor.process(testString);
        }

        assertTrue(Files.exists(outputFile));
        List<String> lines = Files.readAllLines(outputFile);
        assertEquals(1, lines.size());
        assertEquals(testString, lines.get(0));
    }

    @Test
    void appendToFileWhenAppendableIsTrue() throws IOException {

        String testString1 = "67";
        String testString2 = "88";

        Arguments arguments1 = Arguments.builder()
                .inputFilePaths(List.of("input.txt"))
                .outputFilesPath(tempDir.toString())
                .build();

        try (IntegerFileWriterProcessor processor1 = new IntegerFileWriterProcessor(arguments1)) {
            processor1.process(testString1);
        }

        Arguments arguments2 = Arguments.builder()
                .inputFilePaths(List.of("input.txt"))
                .outputFilesPath(tempDir.toString())
                .isAppend(true)
                .build();

        try (IntegerFileWriterProcessor processor2 = new IntegerFileWriterProcessor(arguments2)) {
            processor2.process(testString2);
        }

        List<String> lines = Files.readAllLines(outputFile);
        assertEquals(2, lines.size());
        assertEquals(testString1, lines.get(0));
        assertEquals(testString2, lines.get(1));

    }

    @Test
    void appendToFileWhenAppendableIsFalse() throws IOException {

        String testString1 = "67";
        String testString2 = "88";
        String testString3 = "77";

        Arguments arguments1 = Arguments.builder()
                .inputFilePaths(List.of("input.txt"))
                .outputFilesPath(tempDir.toString())
                .build();

        try (IntegerFileWriterProcessor processor1 = new IntegerFileWriterProcessor(arguments1)) {
            processor1.process(testString1);
        }

        Arguments arguments2 = Arguments.builder()
                .inputFilePaths(List.of("input.txt"))
                .outputFilesPath(tempDir.toString())
                .isAppend(true)
                .build();

        try (IntegerFileWriterProcessor processor2 = new IntegerFileWriterProcessor(arguments2)) {
            processor2.process(testString2);
        }

        Arguments arguments3 = Arguments.builder()
                .inputFilePaths(List.of("input.txt"))
                .outputFilesPath(tempDir.toString())
                .build();

        try (IntegerFileWriterProcessor processor3 = new IntegerFileWriterProcessor(arguments3)) {
            processor3.process(testString3);
        }

        List<String> lines = Files.readAllLines(outputFile);
        assertEquals(1, lines.size());
        assertEquals(testString3, lines.get(0));
    }

    @Test
    void writeToFileWithInvalidOutputPath() {

        String testString = "123";

        Arguments arguments = Arguments.builder()
                .inputFilePaths(List.of("input.txt"))
                .outputFilesPath(tempDir.toString() + "?/")
                .build();

        try (IntegerFileWriterProcessor processor = new IntegerFileWriterProcessor(arguments)) {
            assertThrows(FatalException.class, () -> processor.process(testString));
        }
    }
}

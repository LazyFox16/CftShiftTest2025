package org.example.unit.processor;

import org.example.Constants;
import org.example.exception.FatalException;
import org.example.model.Arguments;
import org.example.processor.FloatFileWriterProcessor;
import org.example.processor.StringFileWriterProcessor;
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
class FloatFileWriterProcessorTest {

    Path outputFile;

    @TempDir
    Path tempDir;


    @BeforeEach
    void init() {
        outputFile = tempDir.resolve(Constants.FLOATS_FILE_NAME);
    }

    @Test
    void writeToFile() throws IOException {

        String testString = "67.9";

        Arguments arguments = Arguments.builder()
                .inputFilePaths(List.of("input.txt"))
                .outputFilesPath(tempDir.toString())
                .build();

        try (FloatFileWriterProcessor processor = new FloatFileWriterProcessor(arguments)) {
            processor.process(testString);
        }

        assertTrue(Files.exists(outputFile));
        List<String> lines = Files.readAllLines(outputFile);
        assertEquals(1, lines.size());
        assertEquals(testString, lines.get(0));
    }

    @Test
    void appendToFileWhenAppendableIsTrue() throws IOException {

        String testString1 = "67.9";
        String testString2 = "88.9";

        Arguments arguments1 = Arguments.builder()
                .inputFilePaths(List.of("input.txt"))
                .outputFilesPath(tempDir.toString())
                .build();

        try (FloatFileWriterProcessor processor1 = new FloatFileWriterProcessor(arguments1)) {
            processor1.process(testString1);
        }


        Arguments arguments2 = Arguments.builder()
                .inputFilePaths(List.of("input.txt"))
                .outputFilesPath(tempDir.toString())
                .isAppend(true)
                .build();

        try (FloatFileWriterProcessor processor2 = new FloatFileWriterProcessor(arguments2)) {
            processor2.process(testString2);
        }

        List<String> lines = Files.readAllLines(outputFile);
        assertEquals(2, lines.size());
        assertEquals(testString1, lines.get(0));
        assertEquals(testString2, lines.get(1));

    }

    @Test
    void appendToFileWhenAppendableIsFalse() throws IOException {

        String testString1 = "67.9";
        String testString2 = "88.9";
        String testString3 = "77.3";

        Arguments arguments1 = Arguments.builder()
                .inputFilePaths(List.of("input.txt"))
                .outputFilesPath(tempDir.toString())
                .build();

        try (FloatFileWriterProcessor processor1 = new FloatFileWriterProcessor(arguments1)) {
            processor1.process(testString1);
        }


        Arguments arguments2 = Arguments.builder()
                .inputFilePaths(List.of("input.txt"))
                .outputFilesPath(tempDir.toString())
                .isAppend(true)
                .build();


        try (FloatFileWriterProcessor processor2 = new FloatFileWriterProcessor(arguments2)) {
            processor2.process(testString2);
        }

        Arguments arguments3 = Arguments.builder()
                .inputFilePaths(List.of("input.txt"))
                .outputFilesPath(tempDir.toString())
                .build();

        try (FloatFileWriterProcessor processor3 = new FloatFileWriterProcessor(arguments3)) {
            processor3.process(testString3);
        }

        List<String> lines = Files.readAllLines(outputFile);
        assertEquals(1, lines.size());
        assertEquals(testString3, lines.get(0));
    }

    @Test
    void writeToFileWithInvalidOutputPath() {

        String testString = "67.9";

        Arguments arguments = Arguments.builder()
                .inputFilePaths(List.of("input.txt"))
                .outputFilesPath(tempDir.toString() + "?/")
                .build();

        try (FloatFileWriterProcessor processor = new FloatFileWriterProcessor(arguments)) {
            assertThrows(FatalException.class, () -> processor.process(testString));
        }
    }
}

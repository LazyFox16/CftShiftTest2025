package org.example.unit;

import org.example.Starter;
import org.example.model.Arguments;
import org.example.processor.FileProcessor;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class StarterTest {

    @Mock
    FileProcessor fileProcessor;

    @InjectMocks
    Starter starter;

    @Test
    void singleInputFile() {
        Arguments expectedArguments = Arguments.builder()
                .inputFilePaths(List.of("input.txt"))
                .build();

        setInteractiveArguments("input.txt\n-e");

        starter.startApp();

        ArgumentCaptor<Arguments> captor = ArgumentCaptor.forClass(Arguments.class);
        verify(fileProcessor).execute(captor.capture());

        Arguments arguments = captor.getValue();
        assertEquals(expectedArguments, arguments);
    }

    @Test
    void allArgumentsInOrder() {
        Arguments expectedArguments = Arguments.builder()
                .needStats(true)
                .isFullStats(true)
                .inputFilePaths(List.of("input.txt"))
                .outputFilesPath("/path/to/output")
                .isAppend(true)
                .fileNameOutputPrefix("prefix")
                .build();

        setInteractiveArguments("-o /path/to/output -p prefix -f -a input.txt\n-e");

        starter.startApp();

        ArgumentCaptor<Arguments> captor = ArgumentCaptor.forClass(Arguments.class);
        verify(fileProcessor).execute(captor.capture());

        Arguments arguments = captor.getValue();
        assertEquals(expectedArguments, arguments);
    }

    @Test
    void argumentsInRandomOrder() {
        Arguments expectedArguments = Arguments.builder()
                .needStats(true)
                .isFullStats(true)
                .inputFilePaths(List.of("input.txt"))
                .outputFilesPath("/path/to/output")
                .isAppend(true)
                .fileNameOutputPrefix("prefix")
                .build();

        setInteractiveArguments("-f -a input.txt -p prefix -o /path/to/output\n-e");

        starter.startApp();

        ArgumentCaptor<Arguments> captor = ArgumentCaptor.forClass(Arguments.class);
        verify(fileProcessor).execute(captor.capture());

        Arguments arguments = captor.getValue();
        assertEquals(expectedArguments, arguments);
    }

    @Test
    void missingValueForOutputPath() {
        setInteractiveArguments("-o\n-e");
        starter.startApp();
        verify(fileProcessor, never()).execute(any());
    }

    @Test
    void missingValueForPrefix() {
        setInteractiveArguments("-p\n-e");
        starter.startApp();
        verify(fileProcessor, never()).execute(any());
    }

    @Test
    void blankArgument() {
        setInteractiveArguments(" \n-e");
        starter.startApp();
        verify(fileProcessor, never()).execute(any());
    }

    @Test
    void interactiveModeExitCommand() {
        setInteractiveArguments("-e");
        starter.startApp();
        verify(fileProcessor, never()).execute(any());
    }

    @Test
    void interactiveModeWithValidInput() {
        setInteractiveArguments("-o output.txt input.txt");
        starter.startApp();
        verify(fileProcessor).execute(any(Arguments.class));
    }

    @Test
    void interactiveModeWithInvalidInput() {
        setInteractiveArguments("-o\n");
        starter.startApp();
        verify(fileProcessor, never()).execute(any());
    }

    @Test
    void interactiveModeWithMultipleCommands() {
        setInteractiveArguments("-o output.txt input.txt\n-e");
        starter.startApp();
        verify(fileProcessor).execute(any(Arguments.class));
    }

    static void setInteractiveArguments(String inputArguments) {
        InputStream in = new ByteArrayInputStream(inputArguments.getBytes());
        System.setIn(in);
    }
}

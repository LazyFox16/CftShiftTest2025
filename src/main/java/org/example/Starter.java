package org.example;

import org.example.exception.CommandArgumentsException;
import org.example.exception.FatalException;
import org.example.exception.NonFatalException;
import org.example.model.Arguments;
import org.example.processor.FileProcessor;
import org.example.util.ArgumentsParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class Starter {

    private static final Logger log = LoggerFactory.getLogger(Starter.class);

    private static final String EXIT = "-e";
    private static final String HELP = "-h";
    private static final Pattern WHITESPACE_PATTERN = Pattern.compile("\\s+");

    private final FileProcessor fileProcessor;

    public Starter() {
        this(new FileProcessor());
    }

    public Starter(FileProcessor fileProcessor) {
        this.fileProcessor = fileProcessor;
    }

    public void startApp() {
        try (BufferedReader consoleReader = new BufferedReader(new InputStreamReader(System.in))) {

            displayInstructions();
            while (true) {

                System.out.println("Enter your arguments and press 'Enter':");
                String consoleInput = consoleReader.readLine();

                if (consoleInput == null) {
                    log.info("No input received, exit");
                    return;
                }

                String trimmedConsoleInput = consoleInput.trim();
                log.debug("Argument string from user input: {}", trimmedConsoleInput);

                if (trimmedConsoleInput.isEmpty()) {
                    continue;
                }

                if (trimmedConsoleInput.equalsIgnoreCase(EXIT)) {
                    log.info("Exit command received");
                    return;
                }

                if (trimmedConsoleInput.equalsIgnoreCase(HELP)) {
                    displayInstructions();
                    continue;
                }

                String[] argsFromConsole = WHITESPACE_PATTERN.split(trimmedConsoleInput);
                start(argsFromConsole);
            }

        } catch (IOException e) {
            log.error("Error while reading user console input", e);
        }
    }

    private void start(String[] args) {
        try {
            Arguments arguments = ArgumentsParser.parseArguments(args);
            executeFileProcessor(arguments);
        } catch (CommandArgumentsException e) {
            log.warn("Error occurred while processing command arguments: {}", Arrays.toString(args), e);
            System.err.println("Invalid arguments. Use key -h for help");
        } catch (Exception e) {
            log.error("Unexpected error", e);
            System.err.println("Something went wrong");
        }
    }

    private void executeFileProcessor(Arguments arguments) {
        try {

            fileProcessor.execute(arguments);
            System.out.println("Command completed");

        } catch (FatalException e) {
            log.error("Fatal error", e);
            System.err.println(e.getMessage());
        } catch (NonFatalException e) {
            log.warn("Non fatal error: {}", arguments);
            List<String> messages = e.getMessages();
            if (messages == null || messages.isEmpty()) {
                System.err.println(e.getMessage());
            } else {
                StringBuilder sb = new StringBuilder();
                messages.forEach(m -> sb.append(m).append('\n'));
                System.err.println(sb);
            }
        }
    }

    private static void displayInstructions() {
        String instructions = """
                Please enter arguments separated by spaces, following the instructions below.
                
                Specify paths to files that need to be filtered.
                The following options are also available:
                -o        specify path for saving results (optional)
                -p        specify prefix for output file names (optional)
                -s        enable short statistics (optional)
                -f        enable full statistics (optional)
                -a        enable append mode to existing files (optional)
                
                To exit the program, use -e without additional arguments.
                For help, use -h without additional arguments.
                
                Example: -s -o output_dir input1.txt input2.txt
                """;

        System.out.println(instructions);
    }
}

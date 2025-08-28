package org.example.processor;

import org.example.exception.CommandArgumentsException;
import org.example.model.Arguments;
import org.example.model.Type;
import org.example.util.TypeResolver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class FileProcessor {

    private static final Logger log = LoggerFactory.getLogger(FileProcessor.class);

    public void execute(Arguments arguments) {

        log.debug("Received arguments: {}", arguments);

        if (arguments == null) {
            throw new CommandArgumentsException("Arguments is null");
        }

        List<String> inputFilePaths = arguments.inputFilePaths();
        if (inputFilePaths == null || inputFilePaths.isEmpty()) {
            throw new CommandArgumentsException("No files to read");
        }

        Map<Type, FileWriterProcessor> outputFileProcessors = createOutProcessors(arguments);
        FileReaderProcessor fileReaderProcessor = new FileReaderProcessor(inputFilePaths);

        try {
            fileReaderProcessor.process(line -> determineTypeAndProcess(line, outputFileProcessors));
        } finally {
            outputFileProcessors.values().forEach(FileProcessor::showStatsAndCloseOutProcessor);
        }
    }

    private static void determineTypeAndProcess(String line,
                                                Map<Type, FileWriterProcessor> outputFileProcessors) {
        Type type = TypeResolver.resolve(line);
        log.debug("Type for {} is {}", line, type);
        outputFileProcessors.get(type).process(line);
    }

    private static void showStatsAndCloseOutProcessor(FileWriterProcessor processor) {
        processor.showStats();
        processor.close();
    }

    private static Map<Type, FileWriterProcessor> createOutProcessors(Arguments arguments) {

        Map<Type, FileWriterProcessor> processors = new EnumMap<>(Type.class);
        processors.put(Type.INTEGER, new IntegerFileWriterProcessor(arguments));
        processors.put(Type.FLOAT, new FloatFileWriterProcessor(arguments));
        processors.put(Type.STRING, new StringFileWriterProcessor(arguments));
        return processors;
    }
}
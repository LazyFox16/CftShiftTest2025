package org.example.util;

import org.example.exception.CommandArgumentsException;
import org.example.model.Arguments;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public final class ArgumentsParser {

    // 1 - задать путь для результатов (-o), опционально. По умолчанию в текущей папке
    // 2 - статистика краткая (-s) или полная (-f), необязательно
    // 3 - задать режим добаления в существующие файлы (-a), опционально. По умолчанию файлы перезаписываются
    // 4 - задать префикс имен выходных файлов (-p), опционально
    // 5 - задать входной файл

    private static final String OUTPUT_PATH = "-o";
    private static final String OUTPUT_PATH_UPPER = "-O";
    private static final String SHORT_STATS = "-s";
    private static final String SHORT_STATS_UPPER = "-S";
    private static final String FULL_STATS = "-f";
    private static final String FULL_STATS_UPPER = "-F";
    private static final String APPEND = "-a";
    private static final String APPEND_UPPER = "-A";
    private static final String PREFIX = "-p";
    private static final String PREFIX_UPPER = "-P";

    private ArgumentsParser() {
    }

    public static Arguments parseArguments(String[] args) {
        if (args == null || args.length == 0) {
            throw new CommandArgumentsException("Missing command arguments");
        }

        List<String> inputFilePaths = new ArrayList<>();
        Arguments.Builder argumentsBuilder = Arguments.builder();

        for (int i = 0; i < args.length; i++) {

            String arg = args[i];

            if (arg == null || arg.isBlank()) {
                throw new CommandArgumentsException("Invalid argument: " + arg);
            }

            switch (arg) {
                case SHORT_STATS, SHORT_STATS_UPPER -> argumentsBuilder.needStats(true);
                case FULL_STATS, FULL_STATS_UPPER -> argumentsBuilder.needStats(true).isFullStats(true);
                case APPEND, APPEND_UPPER -> argumentsBuilder.isAppend(true);
                case OUTPUT_PATH, OUTPUT_PATH_UPPER ->
                        handleArgValue(++i, args, argumentsBuilder::outputFilesPath, OUTPUT_PATH);
                case PREFIX, PREFIX_UPPER ->
                        handleArgValue(++i, args, argumentsBuilder::fileNameOutputPrefix, PREFIX);
                // считаем, что все остальное - пути до входных файлов
                default -> inputFilePaths.add(arg);
            }
        }

        if (inputFilePaths.isEmpty()) {
            throw new CommandArgumentsException("Empty input file paths");
        }

        return argumentsBuilder.inputFilePaths(inputFilePaths).build();
    }

    private static void handleArgValue(int index, String[] args, Consumer<String> consumer, String option) {
        // сначала проверяем, есть ли значение для ключа
        if (index < args.length) {
            consumer.accept(args[index]);
        } else {
            throw new CommandArgumentsException("Missing value for option: " + option);
        }
    }
}

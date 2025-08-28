package org.example.processor;

import org.example.exception.FatalException;
import org.example.exception.StatisticException;
import org.example.exception.WritingException;
import org.example.model.Arguments;
import org.example.statistic.Stats;
import org.example.util.BufferedWriterFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedWriter;
import java.io.IOException;

public abstract class FileWriterProcessor implements AutoCloseable {

    private static final Logger log = LoggerFactory.getLogger(FileWriterProcessor.class);

    protected final Arguments arguments;
    protected final Stats stats;

    protected String defaultFileName;
    protected BufferedWriter writer;

    public FileWriterProcessor(Arguments arguments, String defaultFileName, Stats stats) {
        this.arguments = arguments;
        this.defaultFileName = defaultFileName;
        this.stats = stats;
    }

    public void process(String lineToWrite) {
        try {

            writeToFile(lineToWrite);

            if (arguments.needStats()) {
                stats.add(lineToWrite, arguments.isFullStats());
            }

        } catch (StatisticException e) {
            log.warn("Error, while adding to statistic value {}. But we will continue process", lineToWrite, e);
        } catch (Exception e) {
            throw new FatalException("Unexpected error writing value %s in file: %s."
                    .formatted(lineToWrite, defaultFileName), e);
        }
    }

    protected void writeToFile(String lineToWrite) {

        if (writer == null) {
            log.debug("Create new writer for {}", defaultFileName);
            writer = BufferedWriterFactory.create(defaultFileName, arguments);
        }

        writeLine(lineToWrite);
    }

    private void writeLine(String lineToWrite) {
        try {
            writer.write(lineToWrite);
            writer.newLine();
            log.debug("Write value '{}' to file: {}", lineToWrite, defaultFileName);

        } catch (IOException e) {
            throw new WritingException("Error writing value %s in file: %s.".formatted(lineToWrite, defaultFileName), e);
        }
    }

    public void showStats() {
        if (arguments.needStats()) {
            if (arguments.isFullStats()) {
                stats.showFullStats();
            } else {
                stats.showShortStats();
            }
        }
    }

    @Override
    public void close() {
        try {

            if (writer != null) {
                log.debug("Closing writer");
                writer.flush();
                writer.close();
            }

        } catch (IOException e) {
            log.error("Failed to close file writer", e);
        }
    }
}


package org.example.processor;

import org.example.Constants;
import org.example.model.Arguments;
import org.example.statistic.StringStats;

public class StringFileWriterProcessor extends FileWriterProcessor {

    public StringFileWriterProcessor(Arguments arguments) {
        super(arguments, Constants.STRING_FILE_NAME, new StringStats());
    }
}

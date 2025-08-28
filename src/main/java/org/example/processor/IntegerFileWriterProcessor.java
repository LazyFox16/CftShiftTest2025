package org.example.processor;

import org.example.Constants;
import org.example.model.Arguments;
import org.example.statistic.IntegerStats;

public class IntegerFileWriterProcessor extends FileWriterProcessor {

    public IntegerFileWriterProcessor(Arguments arguments) {
        super(arguments, Constants.INTEGER_FILE_NAME, new IntegerStats());
    }
}

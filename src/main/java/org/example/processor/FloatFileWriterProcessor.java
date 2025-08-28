package org.example.processor;

import org.example.Constants;
import org.example.model.Arguments;
import org.example.statistic.FloatStats;

public class FloatFileWriterProcessor extends FileWriterProcessor {

    public FloatFileWriterProcessor(Arguments arguments) {
        super(arguments, Constants.FLOATS_FILE_NAME, new FloatStats());
    }
}

package org.example.model;

import java.util.List;

public record Arguments(
        // -o
        String outputFilesPath,
        // -p
        String fileNameOutputPrefix,
        // путь входного файла
        List<String> inputFilePaths,
        // нужна ли статистика
        boolean needStats,
        // -s,-f
        boolean isFullStats,
        //-a
        boolean isAppend
) {

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String outputFilesPath;
        private String fileNameOutputPrefix;
        private List<String> inputFilePaths;
        private boolean needStats;
        private boolean isFullStats;
        private boolean isAppend;

        public Builder outputFilesPath(String outputFilesPath) {
            this.outputFilesPath = outputFilesPath;
            return this;
        }

        public Builder fileNameOutputPrefix(String fileNameOutputPrefix) {
            this.fileNameOutputPrefix = fileNameOutputPrefix;
            return this;
        }

        public Builder inputFilePaths(List<String> inputFilePaths) {
            this.inputFilePaths = inputFilePaths;
            return this;
        }

        public Builder needStats(boolean needStats) {
            this.needStats = needStats;
            return this;
        }

        public Builder isFullStats(boolean isFullStats) {
            this.isFullStats = isFullStats;
            return this;
        }

        public Builder isAppend(boolean isAppend) {
            this.isAppend = isAppend;
            return this;
        }

        public Arguments build() {
            return new Arguments(
                    outputFilesPath,
                    fileNameOutputPrefix,
                    inputFilePaths,
                    needStats,
                    isFullStats,
                    isAppend);
        }
    }
}

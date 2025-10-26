package common.helper;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class StepLogger {
    private static int stepCounter = 1;
    private static final Logger log = LogManager.getLogger(StepLogger.class);

    private static void writeLog(String logMessage) {
        log.info(logMessage);
    }

    public static void logStep(String stepName, String stepDesciption) {
        String message = stepName + " - Step " + String.format("%02d", stepCounter++) + ": " + stepDesciption;
        writeLog(message);
    }

    public static void reset() {
        stepCounter = 1;
    }
}

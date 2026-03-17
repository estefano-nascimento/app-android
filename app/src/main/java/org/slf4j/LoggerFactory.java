package org.slf4j;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.event.SubstituteLoggingEvent;
import org.slf4j.helpers.NOPLogger;
import org.slf4j.helpers.NOPLoggerFactory;
import org.slf4j.helpers.SubstituteLogger;
import org.slf4j.helpers.SubstituteLoggerFactory;
import org.slf4j.helpers.Util;

/* JADX INFO: loaded from: classes5.dex */
public final class LoggerFactory {
    static volatile int IsEnabledMessage = 0;
    static final SubstituteLoggerFactory FlutterError = new SubstituteLoggerFactory();
    static final NOPLoggerFactory ColorUtils = new NOPLoggerFactory();
    static boolean IsEnabledMessageCompanion = Util.FlutterError("slf4j.detectLoggerNameMismatch");
    private static final String[] ColorUtilsCompanion = {"1.6", "1.7"};
    private static String ToggleMessageCompanion = "org/slf4j/impl/StaticLoggerBinder.class";

    private LoggerFactory() {
    }

    private static void FlutterError() {
        SubstituteLoggerFactory substituteLoggerFactory = FlutterError;
        synchronized (substituteLoggerFactory) {
            substituteLoggerFactory.IsEnabledMessageCompanion = true;
            for (SubstituteLogger substituteLogger : new ArrayList(substituteLoggerFactory.FlutterError.values())) {
                substituteLogger.IsEnabledMessageCompanion = ColorUtils().IsEnabledMessage(substituteLogger.IsEnabledMessageCompanion());
            }
        }
    }

    private static Set<URL> IsEnabledMessage() {
        Enumeration<URL> resources;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            ClassLoader classLoader = LoggerFactory.class.getClassLoader();
            if (classLoader == null) {
                resources = ClassLoader.getSystemResources(ToggleMessageCompanion);
            } else {
                resources = classLoader.getResources(ToggleMessageCompanion);
            }
            while (resources.hasMoreElements()) {
                linkedHashSet.add(resources.nextElement());
            }
        } catch (IOException e) {
            Util.FlutterError("Error getting resources from path", e);
        }
        return linkedHashSet;
    }

    public static Logger FlutterError(String str) {
        return ColorUtils().IsEnabledMessage(str);
    }

    public static Logger ColorUtils(Class<?> cls) {
        Class<?> clsIsEnabledMessageCompanion;
        Logger loggerIsEnabledMessage = ColorUtils().IsEnabledMessage(cls.getName());
        if (IsEnabledMessageCompanion && (clsIsEnabledMessageCompanion = Util.IsEnabledMessageCompanion()) != null && (!clsIsEnabledMessageCompanion.isAssignableFrom(cls))) {
            Util.ColorUtilsCompanion(String.format("Detected logger name mismatch. Given name: \"%s\"; computed name: \"%s\".", loggerIsEnabledMessage.IsEnabledMessageCompanion(), clsIsEnabledMessageCompanion.getName()));
            Util.ColorUtilsCompanion("See http://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
        }
        return loggerIsEnabledMessage;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x0104 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static org.slf4j.ILoggerFactory ColorUtils() {
        /*
            Method dump skipped, instruction units count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.slf4j.LoggerFactory.ColorUtils():org.slf4j.ILoggerFactory");
    }

    private static void IsEnabledMessageCompanion(SubstituteLoggingEvent substituteLoggingEvent, int i) {
        if (substituteLoggingEvent.IsEnabledMessageCompanion.IsEnabledMessage()) {
            StringBuilder sb = new StringBuilder("A number (");
            sb.append(i);
            sb.append(") of logging calls during the initialization phase have been intercepted and are");
            Util.ColorUtilsCompanion(sb.toString());
            Util.ColorUtilsCompanion("now being replayed. These are subject to the filtering rules of the underlying logging system.");
            Util.ColorUtilsCompanion("See also http://www.slf4j.org/codes.html#replay");
            return;
        }
        if (substituteLoggingEvent.IsEnabledMessageCompanion.IsEnabledMessageCompanion instanceof NOPLogger) {
            return;
        }
        Util.ColorUtilsCompanion("The following set of substitute loggers may have been accessed");
        Util.ColorUtilsCompanion("during the initialization phase. Logging calls during this");
        Util.ColorUtilsCompanion("phase were not honored. However, subsequent logging calls to these");
        Util.ColorUtilsCompanion("loggers will work as normally expected.");
        Util.ColorUtilsCompanion("See also http://www.slf4j.org/codes.html#substituteLogger");
    }

    private static void IsEnabledMessageCompanion() {
        LinkedBlockingQueue<SubstituteLoggingEvent> linkedBlockingQueue = FlutterError.ColorUtils;
        int size = linkedBlockingQueue.size();
        ArrayList<SubstituteLoggingEvent> arrayList = new ArrayList(128);
        int i = 0;
        while (linkedBlockingQueue.drainTo(arrayList, 128) != 0) {
            for (SubstituteLoggingEvent substituteLoggingEvent : arrayList) {
                IsEnabledMessageCompanion(substituteLoggingEvent);
                if (i == 0) {
                    IsEnabledMessageCompanion(substituteLoggingEvent, size);
                }
                i++;
            }
            arrayList.clear();
        }
    }

    private static void IsEnabledMessageCompanion(SubstituteLoggingEvent substituteLoggingEvent) {
        if (substituteLoggingEvent == null) {
            return;
        }
        SubstituteLogger substituteLogger = substituteLoggingEvent.IsEnabledMessageCompanion;
        String strIsEnabledMessageCompanion = substituteLogger.IsEnabledMessageCompanion();
        if (substituteLogger.IsEnabledMessageCompanion == null) {
            throw new IllegalStateException("Delegate logger cannot be null at this state.");
        }
        if (substituteLogger.IsEnabledMessageCompanion instanceof NOPLogger) {
            return;
        }
        if (substituteLogger.IsEnabledMessage()) {
            substituteLogger.ColorUtilsCompanion(substituteLoggingEvent);
        } else {
            Util.ColorUtilsCompanion(strIsEnabledMessageCompanion);
        }
    }
}

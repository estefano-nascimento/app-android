package org.slf4j.impl;

import org.slf4j.ILoggerFactory;
import org.slf4j.spi.LoggerFactoryBinder;

/* JADX INFO: loaded from: classes5.dex */
public class StaticLoggerBinder implements LoggerFactoryBinder {
    public final ILoggerFactory ColorUtils = new SimpleLoggerFactory();
    private static final StaticLoggerBinder IsEnabledMessage = new StaticLoggerBinder();
    public static String ColorUtilsCompanion = "1.6.99";
    private static final String FlutterError = SimpleLoggerFactory.class.getName();

    private StaticLoggerBinder() {
    }

    public static String ColorUtils() {
        return FlutterError;
    }

    public static final StaticLoggerBinder FlutterError() {
        return IsEnabledMessage;
    }
}

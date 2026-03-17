package org.slf4j.impl;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class SimpleLoggerFactory implements ILoggerFactory {
    ConcurrentMap<String, Logger> FlutterError = new ConcurrentHashMap();

    public SimpleLoggerFactory() {
        SimpleLogger.ColorUtilsCompanion();
    }

    @Override // org.slf4j.ILoggerFactory
    public final Logger IsEnabledMessage(String str) {
        Logger logger = this.FlutterError.get(str);
        if (logger != null) {
            return logger;
        }
        SimpleLogger simpleLogger = new SimpleLogger(str);
        Logger loggerPutIfAbsent = this.FlutterError.putIfAbsent(str, simpleLogger);
        return loggerPutIfAbsent == null ? simpleLogger : loggerPutIfAbsent;
    }
}

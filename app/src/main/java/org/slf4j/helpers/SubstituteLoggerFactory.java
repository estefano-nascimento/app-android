package org.slf4j.helpers;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;
import org.slf4j.event.SubstituteLoggingEvent;

/* JADX INFO: loaded from: classes5.dex */
public class SubstituteLoggerFactory implements ILoggerFactory {
    public boolean IsEnabledMessageCompanion = false;
    public final Map<String, SubstituteLogger> FlutterError = new HashMap();
    public final LinkedBlockingQueue<SubstituteLoggingEvent> ColorUtils = new LinkedBlockingQueue<>();

    @Override // org.slf4j.ILoggerFactory
    public final Logger IsEnabledMessage(String str) {
        SubstituteLogger substituteLogger;
        synchronized (this) {
            substituteLogger = this.FlutterError.get(str);
            if (substituteLogger == null) {
                substituteLogger = new SubstituteLogger(str, this.ColorUtils, this.IsEnabledMessageCompanion);
                this.FlutterError.put(str, substituteLogger);
            }
        }
        return substituteLogger;
    }
}

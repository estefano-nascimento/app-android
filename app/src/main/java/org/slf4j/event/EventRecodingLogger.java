package org.slf4j.event;

import java.util.Queue;
import org.slf4j.Logger;
import org.slf4j.Marker;
import org.slf4j.helpers.MessageFormatter;
import org.slf4j.helpers.SubstituteLogger;

/* JADX INFO: loaded from: classes5.dex */
public class EventRecodingLogger implements Logger {
    SubstituteLogger ColorUtils;
    Queue<SubstituteLoggingEvent> FlutterError;
    String IsEnabledMessage;

    public EventRecodingLogger(SubstituteLogger substituteLogger, Queue<SubstituteLoggingEvent> queue) {
        this.ColorUtils = substituteLogger;
        this.IsEnabledMessage = substituteLogger.IsEnabledMessageCompanion();
        this.FlutterError = queue;
    }

    @Override // org.slf4j.Logger
    public final void FlutterError(String str, Object obj) {
        IsEnabledMessage(Level.TRACE, null, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessage(String str) {
        IsEnabledMessage(Level.DEBUG, null, str, null, null);
    }

    @Override // org.slf4j.Logger
    public final void ColorUtils(String str, Object obj) {
        IsEnabledMessage(Level.DEBUG, null, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessageCompanion(String str, Object obj, Object obj2) {
        IsEnabledMessageCompanion(Level.DEBUG, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public final void ColorUtilsCompanion(String str, Object... objArr) {
        IsEnabledMessageCompanion(Level.DEBUG, str, objArr);
    }

    @Override // org.slf4j.Logger
    public final void ColorUtils(String str) {
        IsEnabledMessage(Level.INFO, null, str, null, null);
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessage(String str, Object obj) {
        IsEnabledMessage(Level.INFO, null, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.Logger
    public final void ColorUtils(String str, Object obj, Object obj2) {
        IsEnabledMessageCompanion(Level.INFO, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public final void FlutterError(String str) {
        IsEnabledMessage(Level.WARN, null, str, null, null);
    }

    @Override // org.slf4j.Logger
    public final void ColorUtilsCompanion(String str, Object obj) {
        IsEnabledMessage(Level.WARN, null, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessageCompanion(String str, Throwable th) {
        IsEnabledMessage(Level.WARN, null, str, null, th);
    }

    @Override // org.slf4j.Logger
    public final void ColorUtilsCompanion(String str) {
        IsEnabledMessage(Level.ERROR, null, str, null, null);
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessageCompanion(String str, Object obj) {
        IsEnabledMessage(Level.ERROR, null, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessage(String str, Object obj, Object obj2) {
        IsEnabledMessageCompanion(Level.ERROR, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessage(String str, Object... objArr) {
        IsEnabledMessageCompanion(Level.ERROR, str, objArr);
    }

    @Override // org.slf4j.Logger
    public final void ColorUtils(String str, Throwable th) {
        IsEnabledMessage(Level.ERROR, null, str, null, th);
    }

    private void IsEnabledMessageCompanion(Level level, String str, Object obj, Object obj2) {
        if (obj2 instanceof Throwable) {
            IsEnabledMessage(level, null, str, new Object[]{obj}, (Throwable) obj2);
        } else {
            IsEnabledMessage(level, null, str, new Object[]{obj, obj2}, null);
        }
    }

    private void IsEnabledMessageCompanion(Level level, String str, Object[] objArr) {
        Throwable thColorUtilsCompanion = MessageFormatter.ColorUtilsCompanion(objArr);
        if (thColorUtilsCompanion != null) {
            IsEnabledMessage(level, null, str, MessageFormatter.IsEnabledMessageCompanion(objArr), thColorUtilsCompanion);
        } else {
            IsEnabledMessage(level, null, str, objArr, null);
        }
    }

    private void IsEnabledMessage(Level level, Marker marker, String str, Object[] objArr, Throwable th) {
        SubstituteLoggingEvent substituteLoggingEvent = new SubstituteLoggingEvent();
        substituteLoggingEvent.ToggleMessageCompanion = System.currentTimeMillis();
        substituteLoggingEvent.IsEnabledMessage = level;
        substituteLoggingEvent.IsEnabledMessageCompanion = this.ColorUtils;
        substituteLoggingEvent.ColorUtils = this.IsEnabledMessage;
        substituteLoggingEvent.FlutterError = null;
        substituteLoggingEvent.WakelockPlusApi = str;
        substituteLoggingEvent.Messages_gKt = Thread.currentThread().getName();
        substituteLoggingEvent.ColorUtilsCompanion = objArr;
        substituteLoggingEvent.ToggleMessage = th;
        this.FlutterError.add(substituteLoggingEvent);
    }

    @Override // org.slf4j.Logger
    public final String IsEnabledMessageCompanion() {
        return this.IsEnabledMessage;
    }
}

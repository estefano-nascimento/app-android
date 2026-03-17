package org.slf4j.helpers;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Queue;
import org.slf4j.Logger;
import org.slf4j.event.EventRecodingLogger;
import org.slf4j.event.LoggingEvent;
import org.slf4j.event.SubstituteLoggingEvent;

/* JADX INFO: loaded from: classes5.dex */
public class SubstituteLogger implements Logger {
    private Queue<SubstituteLoggingEvent> ColorUtils;
    private final boolean ColorUtilsCompanion;
    private EventRecodingLogger FlutterError;
    private Boolean IsEnabledMessage;
    public volatile Logger IsEnabledMessageCompanion;
    private final String Messages_gKt;
    private Method ToggleMessage;

    public SubstituteLogger(String str, Queue<SubstituteLoggingEvent> queue, boolean z) {
        this.Messages_gKt = str;
        this.ColorUtils = queue;
        this.ColorUtilsCompanion = z;
    }

    @Override // org.slf4j.Logger
    public final void FlutterError(String str, Object obj) {
        ColorUtils().FlutterError(str, obj);
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessage(String str) {
        Logger logger;
        if (this.IsEnabledMessageCompanion != null) {
            logger = this.IsEnabledMessageCompanion;
        } else if (this.ColorUtilsCompanion) {
            logger = NOPLogger.ColorUtils;
        } else {
            if (this.FlutterError == null) {
                this.FlutterError = new EventRecodingLogger(this, this.ColorUtils);
            }
            logger = this.FlutterError;
        }
        logger.IsEnabledMessage(str);
    }

    @Override // org.slf4j.Logger
    public final void ColorUtils(String str, Object obj) {
        Logger logger;
        if (this.IsEnabledMessageCompanion != null) {
            logger = this.IsEnabledMessageCompanion;
        } else if (this.ColorUtilsCompanion) {
            logger = NOPLogger.ColorUtils;
        } else {
            if (this.FlutterError == null) {
                this.FlutterError = new EventRecodingLogger(this, this.ColorUtils);
            }
            logger = this.FlutterError;
        }
        logger.ColorUtils(str, obj);
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessageCompanion(String str, Object obj, Object obj2) {
        Logger logger;
        if (this.IsEnabledMessageCompanion != null) {
            logger = this.IsEnabledMessageCompanion;
        } else if (this.ColorUtilsCompanion) {
            logger = NOPLogger.ColorUtils;
        } else {
            if (this.FlutterError == null) {
                this.FlutterError = new EventRecodingLogger(this, this.ColorUtils);
            }
            logger = this.FlutterError;
        }
        logger.IsEnabledMessageCompanion(str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public final void ColorUtilsCompanion(String str, Object... objArr) {
        Logger logger;
        if (this.IsEnabledMessageCompanion != null) {
            logger = this.IsEnabledMessageCompanion;
        } else if (this.ColorUtilsCompanion) {
            logger = NOPLogger.ColorUtils;
        } else {
            if (this.FlutterError == null) {
                this.FlutterError = new EventRecodingLogger(this, this.ColorUtils);
            }
            logger = this.FlutterError;
        }
        logger.ColorUtilsCompanion(str, objArr);
    }

    @Override // org.slf4j.Logger
    public final void ColorUtils(String str) {
        ColorUtils().ColorUtils(str);
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessage(String str, Object obj) {
        ColorUtils().IsEnabledMessage(str, obj);
    }

    @Override // org.slf4j.Logger
    public final void ColorUtils(String str, Object obj, Object obj2) {
        ColorUtils().ColorUtils(str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public final void FlutterError(String str) {
        ColorUtils().FlutterError(str);
    }

    @Override // org.slf4j.Logger
    public final void ColorUtilsCompanion(String str, Object obj) {
        ColorUtils().ColorUtilsCompanion(str, obj);
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessageCompanion(String str, Throwable th) {
        ColorUtils().IsEnabledMessageCompanion(str, th);
    }

    @Override // org.slf4j.Logger
    public final void ColorUtilsCompanion(String str) {
        ColorUtils().ColorUtilsCompanion(str);
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessageCompanion(String str, Object obj) {
        ColorUtils().IsEnabledMessageCompanion(str, obj);
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessage(String str, Object obj, Object obj2) {
        ColorUtils().IsEnabledMessage(str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessage(String str, Object... objArr) {
        ColorUtils().IsEnabledMessage(str, objArr);
    }

    @Override // org.slf4j.Logger
    public final void ColorUtils(String str, Throwable th) {
        ColorUtils().ColorUtils(str, th);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.Messages_gKt.equals(((SubstituteLogger) obj).Messages_gKt);
    }

    public int hashCode() {
        return this.Messages_gKt.hashCode();
    }

    private Logger ColorUtils() {
        if (this.IsEnabledMessageCompanion != null) {
            return this.IsEnabledMessageCompanion;
        }
        if (this.ColorUtilsCompanion) {
            return NOPLogger.ColorUtils;
        }
        if (this.FlutterError == null) {
            this.FlutterError = new EventRecodingLogger(this, this.ColorUtils);
        }
        return this.FlutterError;
    }

    public final boolean IsEnabledMessage() {
        Boolean bool = this.IsEnabledMessage;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.ToggleMessage = this.IsEnabledMessageCompanion.getClass().getMethod("log", LoggingEvent.class);
            this.IsEnabledMessage = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.IsEnabledMessage = Boolean.FALSE;
        }
        return this.IsEnabledMessage.booleanValue();
    }

    public final void ColorUtilsCompanion(LoggingEvent loggingEvent) {
        if (IsEnabledMessage()) {
            try {
                this.ToggleMessage.invoke(this.IsEnabledMessageCompanion, loggingEvent);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }

    @Override // org.slf4j.Logger
    public final String IsEnabledMessageCompanion() {
        return this.Messages_gKt;
    }
}

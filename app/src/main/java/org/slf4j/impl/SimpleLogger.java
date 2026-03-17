package org.slf4j.impl;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.slf4j.helpers.FormattingTuple;
import org.slf4j.helpers.MarkerIgnoringBase;
import org.slf4j.helpers.MessageFormatter;
import org.slf4j.helpers.Util;

/* JADX INFO: loaded from: classes5.dex */
public class SimpleLogger extends MarkerIgnoringBase {
    protected int IsEnabledMessageCompanion;
    private transient String Messages_gKt = null;
    private static long ColorUtils = System.currentTimeMillis();
    private static boolean FlutterError = false;
    static SimpleLoggerConfiguration ColorUtilsCompanion = null;

    SimpleLogger(String str) {
        this.IsEnabledMessageCompanion = 20;
        this.IsEnabledMessage = str;
        String strSubstring = this.IsEnabledMessage;
        int length = strSubstring.length();
        String str2 = null;
        while (str2 == null && length >= 0) {
            strSubstring = strSubstring.substring(0, length);
            SimpleLoggerConfiguration simpleLoggerConfiguration = ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("org.slf4j.simpleLogger.log.");
            sb.append(strSubstring);
            String strIsEnabledMessage = simpleLoggerConfiguration.IsEnabledMessage(sb.toString());
            str2 = strIsEnabledMessage != null ? strIsEnabledMessage : null;
            length = String.valueOf(strSubstring).lastIndexOf(".");
        }
        if (str2 != null) {
            this.IsEnabledMessageCompanion = SimpleLoggerConfiguration.FlutterError(str2);
        } else {
            this.IsEnabledMessageCompanion = ColorUtilsCompanion.WakelockPlusApi;
        }
    }

    private static String ColorUtils(int i) {
        if (i == 0) {
            return "TRACE";
        }
        if (i == 10) {
            return "DEBUG";
        }
        if (i == 20) {
            return "INFO";
        }
        if (i == 30) {
            return ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        if (i == 40) {
            return "ERROR";
        }
        StringBuilder sb = new StringBuilder("Unrecognized level [");
        sb.append(i);
        sb.append("]");
        throw new IllegalStateException(sb.toString());
    }

    private static String ColorUtils() {
        String str;
        Date date = new Date();
        synchronized (ColorUtilsCompanion.FlutterError) {
            str = ColorUtilsCompanion.FlutterError.format(date);
        }
        return str;
    }

    @Override // org.slf4j.Logger
    public final void FlutterError(String str, Object obj) throws IOException {
        ColorUtils(0, str, obj, null);
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessage(String str) throws IOException {
        ColorUtils(10, str, (Throwable) null);
    }

    @Override // org.slf4j.Logger
    public final void ColorUtils(String str, Object obj) throws IOException {
        ColorUtils(10, str, obj, null);
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessageCompanion(String str, Object obj, Object obj2) throws IOException {
        ColorUtils(10, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public final void ColorUtilsCompanion(String str, Object... objArr) throws IOException {
        IsEnabledMessageCompanion(10, str, objArr);
    }

    @Override // org.slf4j.Logger
    public final void ColorUtils(String str) throws IOException {
        ColorUtils(20, str, (Throwable) null);
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessage(String str, Object obj) throws IOException {
        ColorUtils(20, str, obj, null);
    }

    @Override // org.slf4j.Logger
    public final void ColorUtils(String str, Object obj, Object obj2) throws IOException {
        ColorUtils(20, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public final void FlutterError(String str) throws IOException {
        ColorUtils(30, str, (Throwable) null);
    }

    @Override // org.slf4j.Logger
    public final void ColorUtilsCompanion(String str, Object obj) throws IOException {
        ColorUtils(30, str, obj, null);
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessageCompanion(String str, Throwable th) throws IOException {
        ColorUtils(30, str, th);
    }

    @Override // org.slf4j.Logger
    public final void ColorUtilsCompanion(String str) throws IOException {
        ColorUtils(40, str, (Throwable) null);
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessageCompanion(String str, Object obj) throws IOException {
        ColorUtils(40, str, obj, null);
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessage(String str, Object obj, Object obj2) throws IOException {
        ColorUtils(40, str, obj, obj2);
    }

    @Override // org.slf4j.Logger
    public final void IsEnabledMessage(String str, Object... objArr) throws IOException {
        IsEnabledMessageCompanion(40, str, objArr);
    }

    @Override // org.slf4j.Logger
    public final void ColorUtils(String str, Throwable th) throws IOException {
        ColorUtils(40, str, th);
    }

    private void ColorUtils(int i, String str, Object obj, Object obj2) throws IOException {
        if (i >= this.IsEnabledMessageCompanion) {
            FormattingTuple formattingTupleFlutterError = MessageFormatter.FlutterError(str, obj, obj2);
            ColorUtils(i, formattingTupleFlutterError.ColorUtilsCompanion, formattingTupleFlutterError.ColorUtils);
        }
    }

    private void IsEnabledMessageCompanion(int i, String str, Object... objArr) throws IOException {
        if (i >= this.IsEnabledMessageCompanion) {
            FormattingTuple formattingTupleColorUtils = MessageFormatter.ColorUtils(str, objArr);
            ColorUtils(i, formattingTupleColorUtils.ColorUtilsCompanion, formattingTupleColorUtils.ColorUtils);
        }
    }

    static void ColorUtilsCompanion() {
        if (FlutterError) {
            return;
        }
        FlutterError = true;
        SimpleLoggerConfiguration simpleLoggerConfiguration = new SimpleLoggerConfiguration();
        ColorUtilsCompanion = simpleLoggerConfiguration;
        InputStream inputStream = (InputStream) AccessController.doPrivileged(new PrivilegedAction<InputStream>() { // from class: org.slf4j.impl.SimpleLoggerConfiguration.1
            AnonymousClass1() {
            }

            @Override // java.security.PrivilegedAction
            public /* synthetic */ InputStream run() {
                ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
                if (contextClassLoader != null) {
                    return contextClassLoader.getResourceAsStream("simplelogger.properties");
                }
                return ClassLoader.getSystemResourceAsStream("simplelogger.properties");
            }
        });
        if (inputStream != null) {
            try {
                simpleLoggerConfiguration.WakelockPlusApiCompanion.load(inputStream);
            } catch (IOException unused) {
            } catch (Throwable th) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
            try {
                inputStream.close();
            } catch (IOException unused3) {
            }
        }
        String strIsEnabledMessage = simpleLoggerConfiguration.IsEnabledMessage("org.slf4j.simpleLogger.defaultLogLevel");
        if (strIsEnabledMessage == null) {
            strIsEnabledMessage = null;
        }
        if (strIsEnabledMessage != null) {
            simpleLoggerConfiguration.WakelockPlusApi = SimpleLoggerConfiguration.FlutterError(strIsEnabledMessage);
        }
        String strIsEnabledMessage2 = simpleLoggerConfiguration.IsEnabledMessage("org.slf4j.simpleLogger.showLogName");
        simpleLoggerConfiguration.WakelockPlusApiCodec = strIsEnabledMessage2 != null ? "true".equalsIgnoreCase(strIsEnabledMessage2) : true;
        String strIsEnabledMessage3 = simpleLoggerConfiguration.IsEnabledMessage("org.slf4j.simpleLogger.showShortLogName");
        simpleLoggerConfiguration.WakelockPlusApiCompanioncodec2 = strIsEnabledMessage3 != null ? "true".equalsIgnoreCase(strIsEnabledMessage3) : false;
        String strIsEnabledMessage4 = simpleLoggerConfiguration.IsEnabledMessage("org.slf4j.simpleLogger.showDateTime");
        simpleLoggerConfiguration.WakelockPlusApiCompanionExternalSyntheticLambda1 = strIsEnabledMessage4 != null ? "true".equalsIgnoreCase(strIsEnabledMessage4) : false;
        String strIsEnabledMessage5 = simpleLoggerConfiguration.IsEnabledMessage("org.slf4j.simpleLogger.showThreadName");
        simpleLoggerConfiguration.ArtificialStackFrames = strIsEnabledMessage5 != null ? "true".equalsIgnoreCase(strIsEnabledMessage5) : true;
        String str = SimpleLoggerConfiguration.IsEnabledMessage;
        String strIsEnabledMessage6 = simpleLoggerConfiguration.IsEnabledMessage("org.slf4j.simpleLogger.dateTimeFormat");
        if (strIsEnabledMessage6 != null) {
            str = strIsEnabledMessage6;
        }
        SimpleLoggerConfiguration.ColorUtilsCompanion = str;
        String strIsEnabledMessage7 = simpleLoggerConfiguration.IsEnabledMessage("org.slf4j.simpleLogger.levelInBrackets");
        simpleLoggerConfiguration.ToggleMessageCompanion = strIsEnabledMessage7 != null ? "true".equalsIgnoreCase(strIsEnabledMessage7) : false;
        String strIsEnabledMessage8 = simpleLoggerConfiguration.IsEnabledMessage("org.slf4j.simpleLogger.warnLevelString");
        if (strIsEnabledMessage8 == null) {
            strIsEnabledMessage8 = "WARN";
        }
        simpleLoggerConfiguration.WakelockPlusApiCompanionExternalSyntheticLambda0 = strIsEnabledMessage8;
        String str2 = simpleLoggerConfiguration.Messages_gKt;
        String strIsEnabledMessage9 = simpleLoggerConfiguration.IsEnabledMessage("org.slf4j.simpleLogger.logFile");
        if (strIsEnabledMessage9 != null) {
            str2 = strIsEnabledMessage9;
        }
        simpleLoggerConfiguration.Messages_gKt = str2;
        String strIsEnabledMessage10 = simpleLoggerConfiguration.IsEnabledMessage("org.slf4j.simpleLogger.cacheOutputStream");
        boolean zEqualsIgnoreCase = strIsEnabledMessage10 != null ? "true".equalsIgnoreCase(strIsEnabledMessage10) : false;
        simpleLoggerConfiguration.ColorUtils = zEqualsIgnoreCase;
        simpleLoggerConfiguration.ToggleMessage = SimpleLoggerConfiguration.IsEnabledMessage(simpleLoggerConfiguration.Messages_gKt, zEqualsIgnoreCase);
        if (SimpleLoggerConfiguration.ColorUtilsCompanion != null) {
            try {
                simpleLoggerConfiguration.FlutterError = new SimpleDateFormat(SimpleLoggerConfiguration.ColorUtilsCompanion);
            } catch (IllegalArgumentException e) {
                Util.FlutterError("Bad date format in simplelogger.properties; will output relative time", e);
            }
        }
    }

    private void ColorUtils(int i, String str, Throwable th) throws IOException {
        if (i >= this.IsEnabledMessageCompanion) {
            StringBuilder sb = new StringBuilder(32);
            if (ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                if (ColorUtilsCompanion.FlutterError != null) {
                    sb.append(ColorUtils());
                    sb.append(' ');
                } else {
                    sb.append(System.currentTimeMillis() - ColorUtils);
                    sb.append(' ');
                }
            }
            if (ColorUtilsCompanion.ArtificialStackFrames) {
                sb.append('[');
                sb.append(Thread.currentThread().getName());
                sb.append("] ");
            }
            if (ColorUtilsCompanion.ToggleMessageCompanion) {
                sb.append('[');
            }
            sb.append(ColorUtils(i));
            if (ColorUtilsCompanion.ToggleMessageCompanion) {
                sb.append(']');
            }
            sb.append(' ');
            if (ColorUtilsCompanion.WakelockPlusApiCompanioncodec2) {
                if (this.Messages_gKt == null) {
                    this.Messages_gKt = this.IsEnabledMessage.substring(this.IsEnabledMessage.lastIndexOf(".") + 1);
                }
                sb.append(String.valueOf(this.Messages_gKt));
                sb.append(" - ");
            } else if (ColorUtilsCompanion.WakelockPlusApiCodec) {
                sb.append(String.valueOf(this.IsEnabledMessage));
                sb.append(" - ");
            }
            sb.append(str);
            PrintStream printStreamFlutterError = ColorUtilsCompanion.ToggleMessage.FlutterError();
            printStreamFlutterError.println(sb.toString());
            if (th != null) {
                th.printStackTrace(printStreamFlutterError);
            }
            printStreamFlutterError.flush();
        }
    }
}

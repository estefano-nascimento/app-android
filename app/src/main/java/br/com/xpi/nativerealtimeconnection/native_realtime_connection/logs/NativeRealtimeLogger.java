package br.com.xpi.nativerealtimeconnection.native_realtime_connection.logs;

import android.os.Handler;
import android.os.Looper;
import com.appsflyer.AppsFlyerProperties;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.gson.Gson;
import com.samsung.android.sdk.samsungpay.v2.InternalConst;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002'(B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\tJ\u000e\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0005J(\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\bJ(\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\bJ0\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\bJ(\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\bJ*\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00062\b\b\u0002\u0010!\u001a\u00020\u00062\b\b\u0002\u0010\"\u001a\u00020\u0006J\u0016\u0010#\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\bJ<\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020&2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0019H\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/logs/NativeRealtimeLogger;", "", "()V", "connectionEnabledByContext", "Ljava/util/concurrent/ConcurrentHashMap;", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/logs/NativeRealtimeLogger$LogContext;", "", "contextChannels", "", "Lio/flutter/plugin/common/MethodChannel;", "debugEnabledByContext", "gson", "Lcom/google/gson/Gson;", "infoEnabledByContext", "initializedContexts", "mainHandler", "Landroid/os/Handler;", "addChannel", "", "context", "engineId", AppsFlyerProperties.CHANNEL, "isContextInitialized", "logConnection", "message", "", InternalConst.EXTRA_CLASS_NAME, "logDebug", "logError", "stackTrace", "logInfo", "markContextAsInitialized", "debugEnabled", "infoEnabled", "connectionEnabled", "removeChannel", "sendLog", FirebaseAnalytics.Param.LEVEL, "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/logs/NativeRealtimeLogger$LogLevel;", "LogContext", "LogLevel", "native_realtime_connection_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NativeRealtimeLogger {
    public static final NativeRealtimeLogger ColorUtilsCompanion = new NativeRealtimeLogger();
    private static final Gson ColorUtils = new Gson();
    private static final Handler WakelockPlusApi = new Handler(Looper.getMainLooper());
    private static final ConcurrentHashMap<LogContext, Boolean> IsEnabledMessage = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<LogContext, Boolean> ToggleMessageCompanion = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<LogContext, Boolean> FlutterError = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<LogContext, ConcurrentHashMap<Integer, MethodChannel>> IsEnabledMessageCompanion = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<LogContext, Boolean> Messages_gKt = new ConcurrentHashMap<>();

    private NativeRealtimeLogger() {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\n"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/logs/NativeRealtimeLogger$LogContext;", "", "", "p0", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "FlutterError", "Ljava/lang/String;", "IsEnabledMessage", "ColorUtilsCompanion", "ColorUtils"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum LogContext {
        ORDER("order"),
        QUOTE("quote");


        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        final String IsEnabledMessage;

        LogContext(String str) {
            this.IsEnabledMessage = str;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\b"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/logs/NativeRealtimeLogger$LogLevel;", "", "", "p0", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "IsEnabledMessage", "Ljava/lang/String;", "FlutterError", "ColorUtils", "IsEnabledMessageCompanion", "ColorUtilsCompanion"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum LogLevel {
        INFO("info"),
        DEBUG("debug"),
        CONNECTION("connection"),
        ERROR(Constants.IPC_BUNDLE_KEY_SEND_ERROR);


        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        final String FlutterError;

        LogLevel(String str) {
            this.FlutterError = str;
        }
    }

    public static boolean ColorUtils(LogContext logContext) {
        Intrinsics.checkNotNullParameter(logContext, "");
        return Intrinsics.areEqual(Messages_gKt.get(logContext), Boolean.TRUE);
    }

    public final void IsEnabledMessage(LogContext logContext, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(logContext, "");
        Messages_gKt.put(logContext, Boolean.TRUE);
        IsEnabledMessage.put(logContext, Boolean.valueOf(z));
        ToggleMessageCompanion.put(logContext, Boolean.valueOf(z2));
        FlutterError.put(logContext, Boolean.valueOf(z3));
        StringBuilder sb = new StringBuilder("Context initialized: ");
        sb.append(logContext);
        sb.append(", debugEnabled: ");
        sb.append(z);
        ColorUtils(sb.toString(), "NativeRealtimeLogger", logContext, 0);
    }

    public final void IsEnabledMessage(LogContext logContext, int i, MethodChannel methodChannel) {
        ConcurrentHashMap<Integer, MethodChannel> concurrentHashMapPutIfAbsent;
        Intrinsics.checkNotNullParameter(logContext, "");
        Intrinsics.checkNotNullParameter(methodChannel, "");
        ConcurrentHashMap<LogContext, ConcurrentHashMap<Integer, MethodChannel>> concurrentHashMap = IsEnabledMessageCompanion;
        ConcurrentHashMap<LogContext, ConcurrentHashMap<Integer, MethodChannel>> concurrentHashMap2 = concurrentHashMap;
        ConcurrentHashMap<Integer, MethodChannel> concurrentHashMap3 = concurrentHashMap2.get(logContext);
        if (concurrentHashMap3 == null && (concurrentHashMapPutIfAbsent = concurrentHashMap2.putIfAbsent(logContext, (concurrentHashMap3 = new ConcurrentHashMap<>()))) != null) {
            concurrentHashMap3 = concurrentHashMapPutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(concurrentHashMap3, "");
        concurrentHashMap3.put(Integer.valueOf(i), methodChannel);
        StringBuilder sb = new StringBuilder("Channel added - context: ");
        sb.append(logContext);
        sb.append(", engineId: ");
        sb.append(i);
        sb.append(", total channels: ");
        ConcurrentHashMap<Integer, MethodChannel> concurrentHashMap4 = concurrentHashMap.get(logContext);
        sb.append(concurrentHashMap4 != null ? Integer.valueOf(concurrentHashMap4.size()) : null);
        ColorUtils(sb.toString(), "NativeRealtimeLogger", logContext, i);
    }

    public final void ColorUtils(LogContext logContext, int i) {
        Intrinsics.checkNotNullParameter(logContext, "");
        ConcurrentHashMap<LogContext, ConcurrentHashMap<Integer, MethodChannel>> concurrentHashMap = IsEnabledMessageCompanion;
        ConcurrentHashMap<Integer, MethodChannel> concurrentHashMap2 = concurrentHashMap.get(logContext);
        if (concurrentHashMap2 != null) {
            concurrentHashMap2.remove(Integer.valueOf(i));
        }
        ConcurrentHashMap<Integer, MethodChannel> concurrentHashMap3 = concurrentHashMap.get(logContext);
        int size = concurrentHashMap3 != null ? concurrentHashMap3.size() : 0;
        if (size == 0) {
            concurrentHashMap.remove(logContext);
            StringBuilder sb = new StringBuilder("Channel removed - context: ");
            sb.append(logContext);
            sb.append(", engineId: ");
            sb.append(i);
            sb.append(", no more active channels");
            ColorUtils(sb.toString(), "NativeRealtimeLogger", logContext, i);
            return;
        }
        StringBuilder sb2 = new StringBuilder("Channel removed - context: ");
        sb2.append(logContext);
        sb2.append(", engineId: ");
        sb2.append(i);
        sb2.append(", remaining channels: ");
        sb2.append(size);
        ColorUtils(sb2.toString(), "NativeRealtimeLogger", logContext, i);
    }

    public final void ColorUtils(String str, String str2, LogContext logContext, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(logContext, "");
        IsEnabledMessageCompanion(LogLevel.INFO, str, str2, logContext, i, null);
    }

    public final void FlutterError(String str, String str2, LogContext logContext, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(logContext, "");
        IsEnabledMessageCompanion(LogLevel.DEBUG, str, str2, logContext, i, null);
    }

    public final void IsEnabledMessageCompanion(String str, String str2, LogContext logContext, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(logContext, "");
        IsEnabledMessageCompanion(LogLevel.CONNECTION, str, str2, logContext, i, null);
    }

    public static void ColorUtilsCompanion(String str, String str2, String str3, LogContext logContext, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(logContext, "");
        IsEnabledMessageCompanion(LogLevel.ERROR, str, str3, logContext, i, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void IsEnabledMessageCompanion(br.com.xpi.nativerealtimeconnection.native_realtime_connection.logs.NativeRealtimeLogger.LogLevel r3, java.lang.String r4, java.lang.String r5, final br.com.xpi.nativerealtimeconnection.native_realtime_connection.logs.NativeRealtimeLogger.LogContext r6, final int r7, java.lang.String r8) {
        /*
            int[] r0 = br.com.xpi.nativerealtimeconnection.native_realtime_connection.logs.NativeRealtimeLogger.WhenMappings.$EnumSwitchMapping$0
            int r1 = r3.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L35
            r1 = 2
            if (r0 == r1) goto L28
            r1 = 3
            if (r0 == r1) goto L1b
            r1 = 4
            if (r0 != r1) goto L15
            goto L44
        L15:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L1b:
            java.util.concurrent.ConcurrentHashMap<br.com.xpi.nativerealtimeconnection.native_realtime_connection.logs.NativeRealtimeLogger$LogContext, java.lang.Boolean> r0 = br.com.xpi.nativerealtimeconnection.native_realtime_connection.logs.NativeRealtimeLogger.FlutterError
            java.lang.Object r0 = r0.get(r6)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            goto L41
        L28:
            java.util.concurrent.ConcurrentHashMap<br.com.xpi.nativerealtimeconnection.native_realtime_connection.logs.NativeRealtimeLogger$LogContext, java.lang.Boolean> r0 = br.com.xpi.nativerealtimeconnection.native_realtime_connection.logs.NativeRealtimeLogger.ToggleMessageCompanion
            java.lang.Object r0 = r0.get(r6)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            goto L41
        L35:
            java.util.concurrent.ConcurrentHashMap<br.com.xpi.nativerealtimeconnection.native_realtime_connection.logs.NativeRealtimeLogger$LogContext, java.lang.Boolean> r0 = br.com.xpi.nativerealtimeconnection.native_realtime_connection.logs.NativeRealtimeLogger.IsEnabledMessage
            java.lang.Object r0 = r0.get(r6)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
        L41:
            if (r0 != 0) goto L44
            return
        L44:
            java.util.Map r0 = kotlin.collections.MapsKt.createMapBuilder()
            java.lang.String r1 = "log_level"
            java.lang.String r2 = r3.FlutterError
            r0.put(r1, r2)
            java.lang.String r1 = "message"
            r0.put(r1, r4)
            java.lang.String r4 = "class_name"
            r0.put(r4, r5)
            java.lang.String r4 = "context"
            java.lang.String r5 = r6.IsEnabledMessage
            r0.put(r4, r5)
            java.lang.String r4 = "engine_id"
            java.lang.Integer r5 = java.lang.Integer.valueOf(r7)
            r0.put(r4, r5)
            long r4 = java.lang.System.currentTimeMillis()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.String r5 = "timestamp"
            r0.put(r5, r4)
            if (r8 == 0) goto L7d
            java.lang.String r4 = "stack_trace"
            r0.put(r4, r8)
        L7d:
            java.util.Map r4 = kotlin.collections.MapsKt.build(r0)
            com.google.gson.Gson r5 = br.com.xpi.nativerealtimeconnection.native_realtime_connection.logs.NativeRealtimeLogger.ColorUtils
            java.lang.String r4 = r5.toJson(r4)
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.logs.NativeRealtimeLogger$LogLevel r5 = br.com.xpi.nativerealtimeconnection.native_realtime_connection.logs.NativeRealtimeLogger.LogLevel.ERROR
            if (r3 != r5) goto L8e
            java.lang.String r3 = "streamErrorLogs"
            goto L90
        L8e:
            java.lang.String r3 = "streamLogs"
        L90:
            android.os.Handler r5 = br.com.xpi.nativerealtimeconnection.native_realtime_connection.logs.NativeRealtimeLogger.WakelockPlusApi
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.logs.NativeRealtimeLogger$$ExternalSyntheticLambda0 r8 = new br.com.xpi.nativerealtimeconnection.native_realtime_connection.logs.NativeRealtimeLogger$$ExternalSyntheticLambda0
            r8.<init>()
            r5.post(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpi.nativerealtimeconnection.native_realtime_connection.logs.NativeRealtimeLogger.IsEnabledMessageCompanion(br.com.xpi.nativerealtimeconnection.native_realtime_connection.logs.NativeRealtimeLogger$LogLevel, java.lang.String, java.lang.String, br.com.xpi.nativerealtimeconnection.native_realtime_connection.logs.NativeRealtimeLogger$LogContext, int, java.lang.String):void");
    }

    public static /* synthetic */ void FlutterError(LogContext logContext, int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(logContext, "");
        Intrinsics.checkNotNullParameter(str2, "");
        ConcurrentHashMap<Integer, MethodChannel> concurrentHashMap = IsEnabledMessageCompanion.get(logContext);
        ConcurrentHashMap<Integer, MethodChannel> concurrentHashMap2 = concurrentHashMap;
        if (concurrentHashMap2 == null || concurrentHashMap2.isEmpty()) {
            String str3 = logContext.IsEnabledMessage;
            return;
        }
        if (i != 0) {
            MethodChannel methodChannel = concurrentHashMap.get(Integer.valueOf(i));
            if (methodChannel != null) {
                try {
                    Map mapMapOf = MapsKt.mapOf(TuplesKt.to("data", str));
                    Intrinsics.checkNotNull(mapMapOf, "");
                    methodChannel.invokeMethod(str2, mapMapOf);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            return;
        }
        for (Map.Entry<Integer, MethodChannel> entry : concurrentHashMap2.entrySet()) {
            entry.getKey();
            MethodChannel value = entry.getValue();
            try {
                Map mapMapOf2 = MapsKt.mapOf(TuplesKt.to("data", str));
                Intrinsics.checkNotNull(mapMapOf2, "");
                value.invokeMethod(str2, mapMapOf2);
            } catch (Exception unused2) {
            }
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LogLevel.values().length];
            iArr[LogLevel.DEBUG.ordinal()] = 1;
            iArr[LogLevel.INFO.ordinal()] = 2;
            iArr[LogLevel.CONNECTION.ordinal()] = 3;
            iArr[LogLevel.ERROR.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }
}

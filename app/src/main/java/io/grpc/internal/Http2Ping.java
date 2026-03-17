package io.grpc.internal;

import com.google.common.base.Stopwatch;
import io.grpc.internal.ClientTransport;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class Http2Ping {
    private static final Logger WakelockPlusApi = Logger.getLogger(Http2Ping.class.getName());
    public boolean ColorUtils;
    public Throwable ColorUtilsCompanion;
    public final long FlutterError;
    public long IsEnabledMessage;
    public Map<ClientTransport.PingCallback, Executor> IsEnabledMessageCompanion = new LinkedHashMap();
    private final Stopwatch ToggleMessageCompanion;

    public Http2Ping(long j, Stopwatch stopwatch) {
        this.FlutterError = j;
        this.ToggleMessageCompanion = stopwatch;
    }

    public final boolean IsEnabledMessageCompanion() {
        synchronized (this) {
            if (this.ColorUtils) {
                return false;
            }
            this.ColorUtils = true;
            long jElapsed = this.ToggleMessageCompanion.elapsed(TimeUnit.NANOSECONDS);
            this.IsEnabledMessage = jElapsed;
            Map<ClientTransport.PingCallback, Executor> map = this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = null;
            for (Map.Entry<ClientTransport.PingCallback, Executor> entry : map.entrySet()) {
                try {
                    entry.getValue().execute(new AnonymousClass1(entry.getKey(), jElapsed));
                } catch (Throwable th) {
                    WakelockPlusApi.log(Level.SEVERE, "Failed to execute PingCallback", th);
                }
            }
            return true;
        }
    }

    public final void ColorUtils(Throwable th) {
        synchronized (this) {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            this.ColorUtilsCompanion = th;
            Map<ClientTransport.PingCallback, Executor> map = this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = null;
            for (Map.Entry<ClientTransport.PingCallback, Executor> entry : map.entrySet()) {
                FlutterError(entry.getKey(), entry.getValue(), th);
            }
        }
    }

    public static void ColorUtilsCompanion(Executor executor, Runnable runnable) {
        try {
            executor.execute(runnable);
        } catch (Throwable th) {
            WakelockPlusApi.log(Level.SEVERE, "Failed to execute PingCallback", th);
        }
    }

    /* JADX INFO: renamed from: io.grpc.internal.Http2Ping$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ long IsEnabledMessage;
        final /* synthetic */ ClientTransport.PingCallback IsEnabledMessageCompanion;

        @Override // java.lang.Runnable
        public void run() {
        }

        AnonymousClass1(ClientTransport.PingCallback pingCallback, long j) {
            this.IsEnabledMessageCompanion = pingCallback;
            this.IsEnabledMessage = j;
        }
    }

    public static Runnable IsEnabledMessage(ClientTransport.PingCallback pingCallback, long j) {
        return new AnonymousClass1(pingCallback, j);
    }

    /* JADX INFO: renamed from: io.grpc.internal.Http2Ping$2, reason: invalid class name */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ ClientTransport.PingCallback ColorUtilsCompanion;
        final /* synthetic */ Throwable IsEnabledMessageCompanion;

        AnonymousClass2(ClientTransport.PingCallback pingCallback, Throwable th) {
            this.ColorUtilsCompanion = pingCallback;
            this.IsEnabledMessageCompanion = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        }
    }

    public static Runnable FlutterError(ClientTransport.PingCallback pingCallback, Throwable th) {
        return new AnonymousClass2(pingCallback, th);
    }

    public static void FlutterError(ClientTransport.PingCallback pingCallback, Executor executor, Throwable th) {
        try {
            executor.execute(new AnonymousClass2(pingCallback, th));
        } catch (Throwable th2) {
            WakelockPlusApi.log(Level.SEVERE, "Failed to execute PingCallback", th2);
        }
    }
}

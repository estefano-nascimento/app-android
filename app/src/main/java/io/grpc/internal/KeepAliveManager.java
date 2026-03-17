package io.grpc.internal;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.common.util.concurrent.MoreExecutors;
import io.grpc.Status;
import io.grpc.internal.ClientTransport;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class KeepAliveManager {
    public State ColorUtils;
    public final boolean ColorUtilsCompanion;
    private final KeepAlivePinger IsEnabledMessage;
    private final long Messages_gKt;
    private final Runnable ToggleMessage;
    private ScheduledFuture<?> ToggleMessageCompanion;
    private final ScheduledExecutorService WakelockPlusApi;
    private final long WakelockPlusApiCompanion;
    private final Runnable WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Stopwatch WakelockPlusApiCompanionExternalSyntheticLambda1;
    private ScheduledFuture<?> WakelockPlusApiCompanioncodec2;
    private static final long IsEnabledMessageCompanion = TimeUnit.SECONDS.toNanos(10);
    private static final long FlutterError = TimeUnit.MILLISECONDS.toNanos(10);

    public interface KeepAlivePinger {
        void ColorUtils();

        void ColorUtilsCompanion();
    }

    public enum State {
        IDLE,
        PING_SCHEDULED,
        PING_DELAYED,
        PING_SENT,
        IDLE_AND_PING_SENT,
        DISCONNECTED
    }

    public KeepAliveManager(KeepAlivePinger keepAlivePinger, ScheduledExecutorService scheduledExecutorService, long j, long j2, boolean z) {
        this(keepAlivePinger, scheduledExecutorService, Stopwatch.createUnstarted(), j, j2, z);
    }

    private KeepAliveManager(KeepAlivePinger keepAlivePinger, ScheduledExecutorService scheduledExecutorService, Stopwatch stopwatch, long j, long j2, boolean z) {
        this.ColorUtils = State.IDLE;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new LogExceptionRunnable(new Runnable() { // from class: io.grpc.internal.KeepAliveManager.1
            @Override // java.lang.Runnable
            public void run() {
                boolean z2;
                synchronized (KeepAliveManager.this) {
                    if (KeepAliveManager.this.ColorUtils != State.DISCONNECTED) {
                        KeepAliveManager.this.ColorUtils = State.DISCONNECTED;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    KeepAliveManager.this.IsEnabledMessage.ColorUtils();
                }
            }
        });
        this.ToggleMessage = new LogExceptionRunnable(new Runnable() { // from class: io.grpc.internal.KeepAliveManager.2
            @Override // java.lang.Runnable
            public void run() {
                boolean z2;
                synchronized (KeepAliveManager.this) {
                    KeepAliveManager.this.ToggleMessageCompanion = null;
                    if (KeepAliveManager.this.ColorUtils == State.PING_SCHEDULED) {
                        KeepAliveManager.this.ColorUtils = State.PING_SENT;
                        KeepAliveManager keepAliveManager = KeepAliveManager.this;
                        keepAliveManager.WakelockPlusApiCompanioncodec2 = keepAliveManager.WakelockPlusApi.schedule(KeepAliveManager.this.WakelockPlusApiCompanionExternalSyntheticLambda0, KeepAliveManager.this.WakelockPlusApiCompanion, TimeUnit.NANOSECONDS);
                        z2 = true;
                    } else {
                        if (KeepAliveManager.this.ColorUtils == State.PING_DELAYED) {
                            KeepAliveManager keepAliveManager2 = KeepAliveManager.this;
                            keepAliveManager2.ToggleMessageCompanion = keepAliveManager2.WakelockPlusApi.schedule(KeepAliveManager.this.ToggleMessage, KeepAliveManager.this.Messages_gKt - KeepAliveManager.this.WakelockPlusApiCompanionExternalSyntheticLambda1.elapsed(TimeUnit.NANOSECONDS), TimeUnit.NANOSECONDS);
                            KeepAliveManager.this.ColorUtils = State.PING_SCHEDULED;
                        }
                        z2 = false;
                    }
                }
                if (z2) {
                    KeepAliveManager.this.IsEnabledMessage.ColorUtilsCompanion();
                }
            }
        });
        this.IsEnabledMessage = (KeepAlivePinger) Preconditions.checkNotNull(keepAlivePinger, "keepAlivePinger");
        this.WakelockPlusApi = (ScheduledExecutorService) Preconditions.checkNotNull(scheduledExecutorService, "scheduler");
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = (Stopwatch) Preconditions.checkNotNull(stopwatch, "stopwatch");
        this.Messages_gKt = j;
        this.WakelockPlusApiCompanion = j2;
        this.ColorUtilsCompanion = z;
        stopwatch.reset().start();
    }

    public final void IsEnabledMessage() {
        synchronized (this) {
            if (this.ColorUtilsCompanion) {
                ColorUtilsCompanion();
            }
        }
    }

    public final void FlutterError() {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.reset().start();
            if (this.ColorUtils == State.PING_SCHEDULED) {
                this.ColorUtils = State.PING_DELAYED;
            } else if (this.ColorUtils == State.PING_SENT || this.ColorUtils == State.IDLE_AND_PING_SENT) {
                ScheduledFuture<?> scheduledFuture = this.WakelockPlusApiCompanioncodec2;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                if (this.ColorUtils == State.IDLE_AND_PING_SENT) {
                    this.ColorUtils = State.IDLE;
                } else {
                    this.ColorUtils = State.PING_SCHEDULED;
                    Preconditions.checkState(this.ToggleMessageCompanion == null, "There should be no outstanding pingFuture");
                    this.ToggleMessageCompanion = this.WakelockPlusApi.schedule(this.ToggleMessage, this.Messages_gKt, TimeUnit.NANOSECONDS);
                }
            }
        }
    }

    public final void ColorUtilsCompanion() {
        synchronized (this) {
            if (this.ColorUtils == State.IDLE) {
                this.ColorUtils = State.PING_SCHEDULED;
                if (this.ToggleMessageCompanion == null) {
                    this.ToggleMessageCompanion = this.WakelockPlusApi.schedule(this.ToggleMessage, this.Messages_gKt - this.WakelockPlusApiCompanionExternalSyntheticLambda1.elapsed(TimeUnit.NANOSECONDS), TimeUnit.NANOSECONDS);
                }
            } else if (this.ColorUtils == State.IDLE_AND_PING_SENT) {
                this.ColorUtils = State.PING_SENT;
            }
        }
    }

    public final void ColorUtils() {
        synchronized (this) {
            if (this.ColorUtils != State.DISCONNECTED) {
                this.ColorUtils = State.DISCONNECTED;
                ScheduledFuture<?> scheduledFuture = this.WakelockPlusApiCompanioncodec2;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                ScheduledFuture<?> scheduledFuture2 = this.ToggleMessageCompanion;
                if (scheduledFuture2 != null) {
                    scheduledFuture2.cancel(false);
                    this.ToggleMessageCompanion = null;
                }
            }
        }
    }

    public static long ColorUtilsCompanion(long j) {
        return Math.max(j, IsEnabledMessageCompanion);
    }

    public static final class ClientKeepAlivePinger implements KeepAlivePinger {
        private final ConnectionClientTransport ColorUtilsCompanion;

        public ClientKeepAlivePinger(ConnectionClientTransport connectionClientTransport) {
            this.ColorUtilsCompanion = connectionClientTransport;
        }

        @Override // io.grpc.internal.KeepAliveManager.KeepAlivePinger
        public final void ColorUtilsCompanion() {
            this.ColorUtilsCompanion.ColorUtils(new ClientTransport.PingCallback() { // from class: io.grpc.internal.KeepAliveManager.ClientKeepAlivePinger.1
                @Override // io.grpc.internal.ClientTransport.PingCallback
                public final void IsEnabledMessageCompanion() {
                    ConnectionClientTransport connectionClientTransport = ClientKeepAlivePinger.this.ColorUtilsCompanion;
                    Status status = Status.CoroutineDebuggingKt;
                    if (!Objects.equal(status.ICustomTabsServiceDefault, "Keepalive failed. The connection is likely gone")) {
                        status = new Status(status.ICustomTabsCallbackStub, "Keepalive failed. The connection is likely gone", status.ICustomTabsCallback);
                    }
                    connectionClientTransport.FlutterError(status);
                }
            }, MoreExecutors.directExecutor());
        }

        @Override // io.grpc.internal.KeepAliveManager.KeepAlivePinger
        public final void ColorUtils() {
            ConnectionClientTransport connectionClientTransport = this.ColorUtilsCompanion;
            Status status = Status.CoroutineDebuggingKt;
            if (!Objects.equal(status.ICustomTabsServiceDefault, "Keepalive failed. The connection is likely gone")) {
                status = new Status(status.ICustomTabsCallbackStub, "Keepalive failed. The connection is likely gone", status.ICustomTabsCallback);
            }
            connectionClientTransport.FlutterError(status);
        }
    }
}

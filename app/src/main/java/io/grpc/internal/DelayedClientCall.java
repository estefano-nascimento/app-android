package io.grpc.internal;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import io.grpc.Attributes;
import io.grpc.ClientCall;
import io.grpc.Context;
import io.grpc.Metadata;
import io.grpc.Status;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class DelayedClientCall<ReqT, RespT> extends ClientCall<ReqT, RespT> {
    private DelayedListener<RespT> ColorUtilsCompanion;
    private final Executor FlutterError;
    private final Context IsEnabledMessageCompanion;
    private Status Messages_gKt;
    private volatile boolean ToggleMessage;
    private List<Runnable> ToggleMessageCompanion = new ArrayList();
    private ClientCall.Listener<RespT> WakelockPlusApi;

    @Nullable
    private final ScheduledFuture<?> WakelockPlusApiCompanion;
    private ClientCall<ReqT, RespT> WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static final Logger IsEnabledMessage = Logger.getLogger(DelayedClientCall.class.getName());
    private static final ClientCall<Object, Object> ColorUtils = new ClientCall<Object, Object>() { // from class: io.grpc.internal.DelayedClientCall.8
        @Override // io.grpc.ClientCall
        public void cancel(String str, Throwable th) {
        }

        @Override // io.grpc.ClientCall
        public void halfClose() {
        }

        @Override // io.grpc.ClientCall
        public boolean isReady() {
            return false;
        }

        @Override // io.grpc.ClientCall
        public void request(int i) {
        }

        @Override // io.grpc.ClientCall
        public void sendMessage(Object obj) {
        }

        @Override // io.grpc.ClientCall
        public void start(ClientCall.Listener<Object> listener, Metadata metadata) {
        }
    };

    protected void IsEnabledMessageCompanion() {
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected DelayedClientCall(java.util.concurrent.Executor r18, java.util.concurrent.ScheduledExecutorService r19, @javax.annotation.Nullable io.grpc.Deadline r20) {
        /*
            Method dump skipped, instruction units count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.DelayedClientCall.<init>(java.util.concurrent.Executor, java.util.concurrent.ScheduledExecutorService, io.grpc.Deadline):void");
    }

    public final Runnable ColorUtilsCompanion(ClientCall<ReqT, RespT> clientCall) {
        synchronized (this) {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
                return null;
            }
            IsEnabledMessageCompanion((ClientCall) Preconditions.checkNotNull(clientCall, "call"));
            return new ContextRunnable(this.IsEnabledMessageCompanion) { // from class: io.grpc.internal.DelayedClientCall.1
                @Override // io.grpc.internal.ContextRunnable
                public final void IsEnabledMessage() {
                    DelayedClientCall.this.ColorUtilsCompanion();
                }
            };
        }
    }

    @Override // io.grpc.ClientCall
    public final void start(final ClientCall.Listener<RespT> listener, final Metadata metadata) {
        Status status;
        boolean z;
        Preconditions.checkState(this.WakelockPlusApi == null, "already started");
        synchronized (this) {
            this.WakelockPlusApi = (ClientCall.Listener) Preconditions.checkNotNull(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            status = this.Messages_gKt;
            z = this.ToggleMessage;
            if (!z) {
                DelayedListener<RespT> delayedListener = new DelayedListener<>(listener);
                this.ColorUtilsCompanion = delayedListener;
                listener = delayedListener;
            }
        }
        if (status != null) {
            this.FlutterError.execute(new CloseListenerRunnable(listener, status));
        } else if (z) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.start(listener, metadata);
        } else {
            FlutterError(new Runnable() { // from class: io.grpc.internal.DelayedClientCall.2
                @Override // java.lang.Runnable
                public void run() {
                    DelayedClientCall.this.WakelockPlusApiCompanionExternalSyntheticLambda1.start(listener, metadata);
                }
            });
        }
    }

    @Override // io.grpc.ClientCall
    public final void cancel(@Nullable String str, @Nullable Throwable th) {
        Status status = Status.IsEnabledMessage;
        if (str != null) {
            if (!Objects.equal(status.ICustomTabsServiceDefault, str)) {
                status = new Status(status.ICustomTabsCallbackStub, str, status.ICustomTabsCallback);
            }
        } else if (!Objects.equal(status.ICustomTabsServiceDefault, "Call cancelled without message")) {
            status = new Status(status.ICustomTabsCallbackStub, "Call cancelled without message", status.ICustomTabsCallback);
        }
        if (th != null && !Objects.equal(status.ICustomTabsCallback, th)) {
            status = new Status(status.ICustomTabsCallbackStub, status.ICustomTabsServiceDefault, th);
        }
        IsEnabledMessageCompanion(status, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void IsEnabledMessageCompanion(final Status status, boolean z) {
        boolean z2;
        ClientCall.Listener<RespT> listener;
        synchronized (this) {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 == null) {
                IsEnabledMessageCompanion(ColorUtils);
                listener = this.WakelockPlusApi;
                this.Messages_gKt = status;
                z2 = false;
            } else {
                if (z) {
                    return;
                }
                z2 = true;
                listener = null;
            }
            if (z2) {
                FlutterError(new Runnable() { // from class: io.grpc.internal.DelayedClientCall.3
                    @Override // java.lang.Runnable
                    public void run() {
                        DelayedClientCall.this.WakelockPlusApiCompanionExternalSyntheticLambda1.cancel(status.ICustomTabsServiceDefault, status.ICustomTabsCallback);
                    }
                });
            } else {
                if (listener != null) {
                    this.FlutterError.execute(new CloseListenerRunnable(listener, status));
                }
                ColorUtilsCompanion();
            }
            IsEnabledMessageCompanion();
        }
    }

    private void FlutterError(Runnable runnable) {
        synchronized (this) {
            if (!this.ToggleMessage) {
                this.ToggleMessageCompanion.add(runnable);
            } else {
                runnable.run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        if (r0.hasNext() == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        r0.next().run();
     */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ColorUtilsCompanion() {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L5:
            monitor-enter(r3)
            java.util.List<java.lang.Runnable> r1 = r3.ToggleMessageCompanion     // Catch: java.lang.Throwable -> L42
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L42
            if (r1 == 0) goto L24
            r0 = 0
            r3.ToggleMessageCompanion = r0     // Catch: java.lang.Throwable -> L42
            r0 = 1
            r3.ToggleMessage = r0     // Catch: java.lang.Throwable -> L42
            io.grpc.internal.DelayedClientCall$DelayedListener<RespT> r0 = r3.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L42
            monitor-exit(r3)
            if (r0 == 0) goto L23
            java.util.concurrent.Executor r1 = r3.FlutterError
            io.grpc.internal.DelayedClientCall$1DrainListenerRunnable r2 = new io.grpc.internal.DelayedClientCall$1DrainListenerRunnable
            r2.<init>()
            r1.execute(r2)
        L23:
            return
        L24:
            java.util.List<java.lang.Runnable> r1 = r3.ToggleMessageCompanion     // Catch: java.lang.Throwable -> L42
            r3.ToggleMessageCompanion = r0     // Catch: java.lang.Throwable -> L42
            monitor-exit(r3)
            java.util.Iterator r0 = r1.iterator()
        L2d:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L3d
            java.lang.Object r2 = r0.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            goto L2d
        L3d:
            r1.clear()
            r0 = r1
            goto L5
        L42:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.DelayedClientCall.ColorUtilsCompanion():void");
    }

    private void IsEnabledMessageCompanion(ClientCall<ReqT, RespT> clientCall) {
        ClientCall<ReqT, RespT> clientCall2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Preconditions.checkState(clientCall2 == null, "realCall already set to %s", clientCall2);
        ScheduledFuture<?> scheduledFuture = this.WakelockPlusApiCompanion;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = clientCall;
    }

    @Override // io.grpc.ClientCall
    public final void sendMessage(final ReqT reqt) {
        if (this.ToggleMessage) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.sendMessage(reqt);
        } else {
            FlutterError(new Runnable() { // from class: io.grpc.internal.DelayedClientCall.4
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    DelayedClientCall.this.WakelockPlusApiCompanionExternalSyntheticLambda1.sendMessage(reqt);
                }
            });
        }
    }

    @Override // io.grpc.ClientCall
    public final void setMessageCompression(final boolean z) {
        if (this.ToggleMessage) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.setMessageCompression(z);
        } else {
            FlutterError(new Runnable() { // from class: io.grpc.internal.DelayedClientCall.5
                @Override // java.lang.Runnable
                public void run() {
                    DelayedClientCall.this.WakelockPlusApiCompanionExternalSyntheticLambda1.setMessageCompression(z);
                }
            });
        }
    }

    @Override // io.grpc.ClientCall
    public final void request(final int i) {
        if (this.ToggleMessage) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.request(i);
        } else {
            FlutterError(new Runnable() { // from class: io.grpc.internal.DelayedClientCall.6
                @Override // java.lang.Runnable
                public void run() {
                    DelayedClientCall.this.WakelockPlusApiCompanionExternalSyntheticLambda1.request(i);
                }
            });
        }
    }

    @Override // io.grpc.ClientCall
    public final void halfClose() {
        FlutterError(new Runnable() { // from class: io.grpc.internal.DelayedClientCall.7
            @Override // java.lang.Runnable
            public void run() {
                DelayedClientCall.this.WakelockPlusApiCompanionExternalSyntheticLambda1.halfClose();
            }
        });
    }

    @Override // io.grpc.ClientCall
    public final boolean isReady() {
        if (this.ToggleMessage) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1.isReady();
        }
        return false;
    }

    @Override // io.grpc.ClientCall
    public final Attributes getAttributes() {
        ClientCall<ReqT, RespT> clientCall;
        synchronized (this) {
            clientCall = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        if (clientCall != null) {
            return clientCall.getAttributes();
        }
        return Attributes.FlutterError;
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("realCall", this.WakelockPlusApiCompanionExternalSyntheticLambda1).toString();
    }

    final class CloseListenerRunnable extends ContextRunnable {
        final ClientCall.Listener<RespT> ColorUtils;
        final Status ColorUtilsCompanion;

        CloseListenerRunnable(ClientCall.Listener<RespT> listener, Status status) {
            super(DelayedClientCall.this.IsEnabledMessageCompanion);
            this.ColorUtils = listener;
            this.ColorUtilsCompanion = status;
        }

        @Override // io.grpc.internal.ContextRunnable
        public final void IsEnabledMessage() {
            this.ColorUtils.onClose(this.ColorUtilsCompanion, new Metadata());
        }
    }

    static final class DelayedListener<RespT> extends ClientCall.Listener<RespT> {
        volatile boolean ColorUtils;
        private final ClientCall.Listener<RespT> ColorUtilsCompanion;
        List<Runnable> FlutterError = new ArrayList();

        public DelayedListener(ClientCall.Listener<RespT> listener) {
            this.ColorUtilsCompanion = listener;
        }

        private void IsEnabledMessage(Runnable runnable) {
            synchronized (this) {
                if (!this.ColorUtils) {
                    this.FlutterError.add(runnable);
                } else {
                    runnable.run();
                }
            }
        }

        @Override // io.grpc.ClientCall.Listener
        public final void onHeaders(final Metadata metadata) {
            if (this.ColorUtils) {
                this.ColorUtilsCompanion.onHeaders(metadata);
            } else {
                IsEnabledMessage(new Runnable() { // from class: io.grpc.internal.DelayedClientCall.DelayedListener.1
                    @Override // java.lang.Runnable
                    public void run() {
                        DelayedListener.this.ColorUtilsCompanion.onHeaders(metadata);
                    }
                });
            }
        }

        @Override // io.grpc.ClientCall.Listener
        public final void onMessage(final RespT respt) {
            if (this.ColorUtils) {
                this.ColorUtilsCompanion.onMessage(respt);
            } else {
                IsEnabledMessage(new Runnable() { // from class: io.grpc.internal.DelayedClientCall.DelayedListener.2
                    @Override // java.lang.Runnable
                    public void run() {
                        DelayedListener.this.ColorUtilsCompanion.onMessage(respt);
                    }
                });
            }
        }

        @Override // io.grpc.ClientCall.Listener
        public final void onClose(final Status status, final Metadata metadata) {
            IsEnabledMessage(new Runnable() { // from class: io.grpc.internal.DelayedClientCall.DelayedListener.3
                @Override // java.lang.Runnable
                public void run() {
                    DelayedListener.this.ColorUtilsCompanion.onClose(status, metadata);
                }
            });
        }

        @Override // io.grpc.ClientCall.Listener
        public final void onReady() {
            if (this.ColorUtils) {
                this.ColorUtilsCompanion.onReady();
            } else {
                IsEnabledMessage(new Runnable() { // from class: io.grpc.internal.DelayedClientCall.DelayedListener.4
                    @Override // java.lang.Runnable
                    public void run() {
                        DelayedListener.this.ColorUtilsCompanion.onReady();
                    }
                });
            }
        }
    }
}

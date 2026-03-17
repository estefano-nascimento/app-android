package io.grpc.internal;

import com.google.common.base.Preconditions;
import io.grpc.Decompressor;
import io.grpc.internal.ApplicationThreadDeframerListener;
import io.grpc.internal.MessageDeframer;
import io.grpc.internal.StreamListener;
import io.perfmark.Link;
import io.perfmark.PerfMark;
import java.io.Closeable;
import java.util.Queue;

/* JADX INFO: loaded from: classes10.dex */
final class MigratingThreadDeframer implements ThreadOptimizedDeframer {
    private final Object ColorUtils;
    private final ApplicationThreadDeframerListener ColorUtilsCompanion;
    private boolean FlutterError;
    private final MessageDeframer IsEnabledMessage;
    private final DeframeMessageProducer IsEnabledMessageCompanion;
    private final ApplicationThreadDeframerListener.TransportExecutor Messages_gKt;
    private boolean ToggleMessage;
    private final MessageDeframer.Listener ToggleMessageCompanion;
    private final Queue<Op> WakelockPlusApi;
    private final MigratingDeframerListener WakelockPlusApiCompanion;

    interface Op {
        void IsEnabledMessageCompanion(boolean z);
    }

    static /* synthetic */ boolean ColorUtils(MigratingThreadDeframer migratingThreadDeframer) {
        migratingThreadDeframer.ToggleMessage = false;
        return false;
    }

    @Override // io.grpc.internal.Deframer
    public final void IsEnabledMessageCompanion(Decompressor decompressor) {
        this.IsEnabledMessage.IsEnabledMessageCompanion(decompressor);
    }

    final boolean ColorUtils(Op op, boolean z) {
        boolean z2;
        boolean z3;
        synchronized (this.ColorUtils) {
            z2 = this.FlutterError;
            z3 = this.ToggleMessage;
            if (!z2) {
                this.WakelockPlusApi.offer(op);
                this.ToggleMessage = true;
            }
        }
        if (z2) {
            op.IsEnabledMessageCompanion(true);
            return true;
        }
        if (z3) {
            return false;
        }
        if (z) {
            PerfMark.ToggleMessageCompanion();
            try {
                this.ToggleMessageCompanion.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                return false;
            } finally {
                PerfMark.WakelockPlusApiCompanion();
            }
        }
        final Link linkToggleMessage = PerfMark.ToggleMessage();
        this.Messages_gKt.IsEnabledMessageCompanion(new Runnable() { // from class: io.grpc.internal.MigratingThreadDeframer.1
            @Override // java.lang.Runnable
            public void run() {
                PerfMark.ToggleMessageCompanion();
                PerfMark.FlutterError();
                try {
                    MigratingThreadDeframer.this.ToggleMessageCompanion.ColorUtilsCompanion(MigratingThreadDeframer.this.IsEnabledMessageCompanion);
                } finally {
                    PerfMark.WakelockPlusApiCompanion();
                }
            }
        });
        return false;
    }

    /* JADX INFO: renamed from: io.grpc.internal.MigratingThreadDeframer$1RequestOp, reason: invalid class name */
    class C1RequestOp implements Op {
        final /* synthetic */ int FlutterError;

        C1RequestOp(int i) {
            this.FlutterError = i;
        }

        @Override // io.grpc.internal.MigratingThreadDeframer.Op
        public final void IsEnabledMessageCompanion(boolean z) {
            if (z) {
                final Link linkToggleMessage = PerfMark.ToggleMessage();
                MigratingThreadDeframer.this.Messages_gKt.IsEnabledMessageCompanion(new Runnable() { // from class: io.grpc.internal.MigratingThreadDeframer.1RequestOp.1
                    @Override // java.lang.Runnable
                    public void run() {
                        PerfMark.ToggleMessageCompanion();
                        PerfMark.FlutterError();
                        try {
                            MigratingThreadDeframer.IsEnabledMessage(MigratingThreadDeframer.this, C1RequestOp.this.FlutterError);
                        } finally {
                            PerfMark.WakelockPlusApiCompanion();
                        }
                    }
                });
            } else {
                PerfMark.ToggleMessageCompanion();
                try {
                    MigratingThreadDeframer.this.IsEnabledMessage.ColorUtilsCompanion(this.FlutterError);
                } finally {
                    try {
                    } finally {
                    }
                }
            }
        }
    }

    @Override // io.grpc.internal.Deframer
    public final void ColorUtilsCompanion(int i) {
        ColorUtils(new C1RequestOp(i), false);
    }

    /* JADX INFO: renamed from: io.grpc.internal.MigratingThreadDeframer$1DeframeOp, reason: invalid class name */
    class C1DeframeOp implements Op, Closeable {
        final /* synthetic */ ReadableBuffer ColorUtils;

        C1DeframeOp(ReadableBuffer readableBuffer) {
            this.ColorUtils = readableBuffer;
        }

        @Override // io.grpc.internal.MigratingThreadDeframer.Op
        public final void IsEnabledMessageCompanion(boolean z) {
            PerfMark.ToggleMessageCompanion();
            try {
                if (z) {
                    MigratingThreadDeframer.this.IsEnabledMessage.ColorUtils(this.ColorUtils);
                    return;
                }
                try {
                    MigratingThreadDeframer.this.IsEnabledMessage.ColorUtils(this.ColorUtils);
                } catch (Throwable th) {
                    MigratingThreadDeframer.this.ColorUtilsCompanion.ColorUtilsCompanion(th);
                    MigratingThreadDeframer.this.IsEnabledMessage.close();
                }
            } finally {
                PerfMark.WakelockPlusApiCompanion();
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.ColorUtils.close();
        }
    }

    @Override // io.grpc.internal.Deframer
    public final void ColorUtils(ReadableBuffer readableBuffer) {
        ColorUtils(new C1DeframeOp(readableBuffer), true);
    }

    @Override // io.grpc.internal.Deframer
    public final void IsEnabledMessageCompanion() {
        ColorUtils(new Op() { // from class: io.grpc.internal.MigratingThreadDeframer.1CloseWhenCompleteOp
            @Override // io.grpc.internal.MigratingThreadDeframer.Op
            public final void IsEnabledMessageCompanion(boolean z) {
                MigratingThreadDeframer.this.IsEnabledMessage.IsEnabledMessageCompanion();
            }
        }, true);
    }

    @Override // io.grpc.internal.Deframer
    public final void close() {
        if (ColorUtils(new Op() { // from class: io.grpc.internal.MigratingThreadDeframer.1CloseOp
            @Override // io.grpc.internal.MigratingThreadDeframer.Op
            public final void IsEnabledMessageCompanion(boolean z) {
                MigratingThreadDeframer.this.IsEnabledMessage.close();
            }
        }, true)) {
            return;
        }
        this.IsEnabledMessage.Messages_gKt = true;
    }

    class DeframeMessageProducer implements StreamListener.MessageProducer, Closeable {
        final /* synthetic */ MigratingThreadDeframer ColorUtils;

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
        
            if (r5.ColorUtils.IsEnabledMessage.WakelockPlusApi == 0) goto L12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0034, code lost:
        
            io.perfmark.PerfMark.IsEnabledMessage();
            r5.ColorUtils.WakelockPlusApiCompanion.ColorUtils = (io.grpc.internal.MessageDeframer.Listener) com.google.common.base.Preconditions.checkNotNull(r5.ColorUtils.ToggleMessageCompanion, "delegate");
            r5.ColorUtils.FlutterError = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0053, code lost:
        
            io.grpc.internal.MigratingThreadDeframer.ColorUtils(r5.ColorUtils);
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0059, code lost:
        
            return null;
         */
        @Override // io.grpc.internal.StreamListener.MessageProducer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.io.InputStream FlutterError() {
            /*
                r5 = this;
            L0:
                io.grpc.internal.MigratingThreadDeframer r0 = r5.ColorUtils
                io.grpc.internal.ApplicationThreadDeframerListener r0 = io.grpc.internal.MigratingThreadDeframer.WakelockPlusApiCompanion(r0)
                java.util.Queue<java.io.InputStream> r0 = r0.IsEnabledMessage
                java.lang.Object r0 = r0.poll()
                java.io.InputStream r0 = (java.io.InputStream) r0
                if (r0 == 0) goto L11
                return r0
            L11:
                io.grpc.internal.MigratingThreadDeframer r0 = r5.ColorUtils
                java.lang.Object r0 = io.grpc.internal.MigratingThreadDeframer.WakelockPlusApi(r0)
                monitor-enter(r0)
                io.grpc.internal.MigratingThreadDeframer r1 = r5.ColorUtils     // Catch: java.lang.Throwable -> L61
                java.util.Queue r1 = io.grpc.internal.MigratingThreadDeframer.ToggleMessage(r1)     // Catch: java.lang.Throwable -> L61
                java.lang.Object r1 = r1.poll()     // Catch: java.lang.Throwable -> L61
                io.grpc.internal.MigratingThreadDeframer$Op r1 = (io.grpc.internal.MigratingThreadDeframer.Op) r1     // Catch: java.lang.Throwable -> L61
                if (r1 != 0) goto L5b
                io.grpc.internal.MigratingThreadDeframer r1 = r5.ColorUtils     // Catch: java.lang.Throwable -> L61
                io.grpc.internal.MessageDeframer r1 = io.grpc.internal.MigratingThreadDeframer.IsEnabledMessage(r1)     // Catch: java.lang.Throwable -> L61
                long r1 = r1.WakelockPlusApi     // Catch: java.lang.Throwable -> L61
                r3 = 0
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 == 0) goto L53
                io.perfmark.PerfMark.IsEnabledMessage()     // Catch: java.lang.Throwable -> L61
                io.grpc.internal.MigratingThreadDeframer r1 = r5.ColorUtils     // Catch: java.lang.Throwable -> L61
                io.grpc.internal.MigratingThreadDeframer$MigratingDeframerListener r1 = io.grpc.internal.MigratingThreadDeframer.Messages_gKt(r1)     // Catch: java.lang.Throwable -> L61
                io.grpc.internal.MigratingThreadDeframer r2 = r5.ColorUtils     // Catch: java.lang.Throwable -> L61
                io.grpc.internal.MessageDeframer$Listener r2 = io.grpc.internal.MigratingThreadDeframer.ColorUtilsCompanion(r2)     // Catch: java.lang.Throwable -> L61
                java.lang.String r3 = "delegate"
                java.lang.Object r2 = com.google.common.base.Preconditions.checkNotNull(r2, r3)     // Catch: java.lang.Throwable -> L61
                io.grpc.internal.MessageDeframer$Listener r2 = (io.grpc.internal.MessageDeframer.Listener) r2     // Catch: java.lang.Throwable -> L61
                r1.ColorUtils = r2     // Catch: java.lang.Throwable -> L61
                io.grpc.internal.MigratingThreadDeframer r1 = r5.ColorUtils     // Catch: java.lang.Throwable -> L61
                r2 = 1
                io.grpc.internal.MigratingThreadDeframer.IsEnabledMessageCompanion(r1, r2)     // Catch: java.lang.Throwable -> L61
            L53:
                io.grpc.internal.MigratingThreadDeframer r1 = r5.ColorUtils     // Catch: java.lang.Throwable -> L61
                io.grpc.internal.MigratingThreadDeframer.ColorUtils(r1)     // Catch: java.lang.Throwable -> L61
                monitor-exit(r0)
                r0 = 0
                return r0
            L5b:
                monitor-exit(r0)
                r0 = 0
                r1.IsEnabledMessageCompanion(r0)
                goto L0
            L61:
                r1 = move-exception
                monitor-exit(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.MigratingThreadDeframer.DeframeMessageProducer.FlutterError():java.io.InputStream");
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Op op;
            while (true) {
                synchronized (this.ColorUtils.ColorUtils) {
                    do {
                        op = (Op) this.ColorUtils.WakelockPlusApi.poll();
                        if (op == null) {
                            break;
                        }
                    } while (!(op instanceof Closeable));
                    if (op == null) {
                        MigratingThreadDeframer.ColorUtils(this.ColorUtils);
                        return;
                    }
                }
                GrpcUtil.IsEnabledMessageCompanion((Closeable) op);
            }
        }
    }

    static /* synthetic */ void IsEnabledMessage(MigratingThreadDeframer migratingThreadDeframer, final int i) {
        migratingThreadDeframer.ColorUtils(new Op() { // from class: io.grpc.internal.MigratingThreadDeframer.1RequestAgainOp
            @Override // io.grpc.internal.MigratingThreadDeframer.Op
            public final void IsEnabledMessageCompanion(boolean z) {
                if (z) {
                    try {
                        MigratingThreadDeframer.this.IsEnabledMessage.ColorUtilsCompanion(i);
                    } catch (Throwable th) {
                        MigratingThreadDeframer.this.ColorUtilsCompanion.ColorUtilsCompanion(th);
                        MigratingThreadDeframer.this.IsEnabledMessage.close();
                    }
                    if (MigratingThreadDeframer.this.IsEnabledMessage.WakelockPlusApi != 0) {
                        return;
                    }
                    synchronized (MigratingThreadDeframer.this.ColorUtils) {
                        PerfMark.IsEnabledMessage();
                        MigratingThreadDeframer.this.WakelockPlusApiCompanion.ColorUtils = (MessageDeframer.Listener) Preconditions.checkNotNull(MigratingThreadDeframer.this.ColorUtilsCompanion, "delegate");
                        MigratingThreadDeframer.this.FlutterError = false;
                    }
                    return;
                }
                MigratingThreadDeframer migratingThreadDeframer2 = MigratingThreadDeframer.this;
                migratingThreadDeframer2.ColorUtils(migratingThreadDeframer2.new C1RequestOp(i), false);
            }
        }, true);
    }

    @Override // io.grpc.internal.Deframer
    public final void FlutterError(int i) {
        this.IsEnabledMessage.IsEnabledMessageCompanion = i;
    }

    static class MigratingDeframerListener extends ForwardingDeframerListener {
        MessageDeframer.Listener ColorUtils;

        @Override // io.grpc.internal.ForwardingDeframerListener
        protected final MessageDeframer.Listener ColorUtilsCompanion() {
            return this.ColorUtils;
        }
    }
}

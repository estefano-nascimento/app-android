package io.grpc.internal;

import com.google.common.base.Preconditions;
import io.grpc.Codec;
import io.grpc.Compressor;
import io.grpc.internal.ApplicationThreadDeframer;
import io.grpc.internal.MessageDeframer;
import io.grpc.internal.StreamListener;
import io.perfmark.Link;
import io.perfmark.PerfMark;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractStream implements Stream {
    protected abstract Framer WakelockPlusApiCompanion();

    protected abstract TransportState WakelockPlusApiCompanionExternalSyntheticLambda0();

    @Override // io.grpc.internal.Stream
    public final void IsEnabledMessage() {
        TransportState transportStateWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0();
        transportStateWakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError.ColorUtilsCompanion = transportStateWakelockPlusApiCompanionExternalSyntheticLambda0;
        transportStateWakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils = transportStateWakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError;
    }

    @Override // io.grpc.internal.Stream
    public final void ColorUtils(boolean z) {
        WakelockPlusApiCompanion().FlutterError(z);
    }

    @Override // io.grpc.internal.Stream
    public final void ColorUtils(int i) {
        TransportState.FlutterError(WakelockPlusApiCompanionExternalSyntheticLambda0(), i);
    }

    @Override // io.grpc.internal.Stream
    public final void FlutterError(InputStream inputStream) {
        Preconditions.checkNotNull(inputStream, "message");
        try {
            if (!WakelockPlusApiCompanion().IsEnabledMessage()) {
                WakelockPlusApiCompanion().IsEnabledMessageCompanion(inputStream);
            }
        } finally {
            GrpcUtil.IsEnabledMessageCompanion(inputStream);
        }
    }

    @Override // io.grpc.internal.Stream
    public final void ColorUtils() {
        if (WakelockPlusApiCompanion().IsEnabledMessage()) {
            return;
        }
        WakelockPlusApiCompanion().ColorUtilsCompanion();
    }

    protected final void WakelockPlusApiCodec() {
        WakelockPlusApiCompanion().ColorUtils();
    }

    @Override // io.grpc.internal.Stream
    public final void IsEnabledMessageCompanion(Compressor compressor) {
        WakelockPlusApiCompanion().IsEnabledMessageCompanion((Compressor) Preconditions.checkNotNull(compressor, "compressor"));
    }

    @Override // io.grpc.internal.Stream
    public boolean ColorUtilsCompanion() {
        return WakelockPlusApiCompanionExternalSyntheticLambda0().ColorUtils();
    }

    public final void IsEnabledMessageCompanion(int i) {
        TransportState.ColorUtilsCompanion(WakelockPlusApiCompanionExternalSyntheticLambda0(), i);
    }

    public static abstract class TransportState implements ApplicationThreadDeframer.TransportExecutor, MessageDeframer.Listener {
        Deframer ColorUtils;
        private int ColorUtilsCompanion;
        final MessageDeframer FlutterError;
        private boolean IsEnabledMessage;
        private boolean IsEnabledMessageCompanion;
        private final StatsTraceContext ToggleMessage;
        private final TransportTracer WakelockPlusApi;
        private final Object WakelockPlusApiCompanion = new Object();

        protected abstract StreamListener IsEnabledMessageCompanion();

        static /* synthetic */ void ColorUtilsCompanion(TransportState transportState, int i) {
            synchronized (transportState.WakelockPlusApiCompanion) {
                transportState.ColorUtilsCompanion += i;
            }
        }

        static /* synthetic */ void FlutterError(TransportState transportState, final int i) {
            if (transportState.ColorUtils instanceof ThreadOptimizedDeframer) {
                PerfMark.ToggleMessageCompanion();
                try {
                    transportState.ColorUtils.ColorUtilsCompanion(i);
                    return;
                } finally {
                    PerfMark.WakelockPlusApiCompanion();
                }
            }
            final Link linkToggleMessage = PerfMark.ToggleMessage();
            transportState.IsEnabledMessageCompanion(new Runnable() { // from class: io.grpc.internal.AbstractStream.TransportState.1RequestRunnable
                @Override // java.lang.Runnable
                public void run() {
                    PerfMark.ToggleMessageCompanion();
                    PerfMark.FlutterError();
                    try {
                        TransportState.this.ColorUtils.ColorUtilsCompanion(i);
                    } finally {
                        try {
                        } finally {
                        }
                    }
                }
            });
        }

        protected TransportState(int i, StatsTraceContext statsTraceContext, TransportTracer transportTracer) {
            this.ToggleMessage = (StatsTraceContext) Preconditions.checkNotNull(statsTraceContext, "statsTraceCtx");
            this.WakelockPlusApi = (TransportTracer) Preconditions.checkNotNull(transportTracer, "transportTracer");
            MessageDeframer messageDeframer = new MessageDeframer(this, Codec.Identity.IsEnabledMessage, i, statsTraceContext, transportTracer);
            this.FlutterError = messageDeframer;
            this.ColorUtils = messageDeframer;
        }

        @Override // io.grpc.internal.MessageDeframer.Listener
        public final void ColorUtilsCompanion(StreamListener.MessageProducer messageProducer) {
            IsEnabledMessageCompanion().ColorUtils(messageProducer);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0014  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean ColorUtils() {
            /*
                r3 = this;
                java.lang.Object r0 = r3.WakelockPlusApiCompanion
                monitor-enter(r0)
                boolean r1 = r3.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L17
                if (r1 == 0) goto L14
                int r1 = r3.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L17
                r2 = 32768(0x8000, float:4.5918E-41)
                if (r1 >= r2) goto L14
                boolean r1 = r3.IsEnabledMessage     // Catch: java.lang.Throwable -> L17
                if (r1 != 0) goto L14
                r1 = 1
                goto L15
            L14:
                r1 = 0
            L15:
                monitor-exit(r0)
                return r1
            L17:
                r1 = move-exception
                monitor-exit(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.AbstractStream.TransportState.ColorUtils():boolean");
        }

        public void ColorUtilsCompanion() {
            Preconditions.checkState(IsEnabledMessageCompanion() != null);
            synchronized (this.WakelockPlusApiCompanion) {
                Preconditions.checkState(!this.IsEnabledMessageCompanion, "Already allocated");
                this.IsEnabledMessageCompanion = true;
            }
            Messages_gKt();
        }

        protected final void IsEnabledMessage() {
            synchronized (this.WakelockPlusApiCompanion) {
                this.IsEnabledMessage = true;
            }
        }

        public final void ColorUtilsCompanion(int i) {
            boolean z;
            synchronized (this.WakelockPlusApiCompanion) {
                Preconditions.checkState(this.IsEnabledMessageCompanion, "onStreamAllocated was not called, but it seems the stream is active");
                int i2 = this.ColorUtilsCompanion;
                boolean z2 = i2 < 32768;
                int i3 = i2 - i;
                this.ColorUtilsCompanion = i3;
                z = !z2 && (i3 < 32768);
            }
            if (z) {
                Messages_gKt();
            }
        }

        private void Messages_gKt() {
            boolean zColorUtils;
            synchronized (this.WakelockPlusApiCompanion) {
                zColorUtils = ColorUtils();
            }
            if (zColorUtils) {
                IsEnabledMessageCompanion().FlutterError();
            }
        }

        protected final TransportTracer FlutterError() {
            return this.WakelockPlusApi;
        }
    }
}

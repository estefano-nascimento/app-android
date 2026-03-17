package io.grpc.internal;

/* JADX INFO: loaded from: classes5.dex */
public final class TransportTracer {
    private static final Factory WakelockPlusApiCompanioncodec2 = new Factory(TimeProvider.FlutterError);
    long ArtificialStackFrames;
    public long ColorUtils;
    public long ColorUtilsCompanion;
    volatile long FlutterError;
    public FlowControlReader IsEnabledMessage;
    public long IsEnabledMessageCompanion;
    long Messages_gKt;
    public long ToggleMessage;
    public long ToggleMessageCompanion;
    final LongCounter WakelockPlusApi;
    long WakelockPlusApiCompanion;
    public final TimeProvider WakelockPlusApiCompanionExternalSyntheticLambda1;

    public interface FlowControlReader {
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class FlowControlWindows {
    }

    public /* synthetic */ TransportTracer(TimeProvider timeProvider, byte b) {
        this(timeProvider);
    }

    public TransportTracer() {
        this.WakelockPlusApi = LongCounterFactory.IsEnabledMessage();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = TimeProvider.FlutterError;
    }

    private TransportTracer(TimeProvider timeProvider) {
        this.WakelockPlusApi = LongCounterFactory.IsEnabledMessage();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = timeProvider;
    }

    public static final class Factory {
        public final TimeProvider FlutterError;

        public Factory(TimeProvider timeProvider) {
            this.FlutterError = timeProvider;
        }
    }

    public static Factory ColorUtils() {
        return WakelockPlusApiCompanioncodec2;
    }
}

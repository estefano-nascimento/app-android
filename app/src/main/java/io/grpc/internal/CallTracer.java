package io.grpc.internal;

import io.grpc.InternalChannelz;

/* JADX INFO: loaded from: classes5.dex */
final class CallTracer {
    static final Factory IsEnabledMessageCompanion = new Factory() { // from class: io.grpc.internal.CallTracer.1
        @Override // io.grpc.internal.CallTracer.Factory
        public final CallTracer FlutterError() {
            return new CallTracer(TimeProvider.FlutterError);
        }
    };
    volatile long ColorUtils;
    final TimeProvider WakelockPlusApi;
    final LongCounter FlutterError = LongCounterFactory.IsEnabledMessage();
    final LongCounter ColorUtilsCompanion = LongCounterFactory.IsEnabledMessage();
    final LongCounter IsEnabledMessage = LongCounterFactory.IsEnabledMessage();

    public interface Factory {
        CallTracer FlutterError();
    }

    CallTracer(TimeProvider timeProvider) {
        this.WakelockPlusApi = timeProvider;
    }

    final void IsEnabledMessageCompanion(InternalChannelz.ChannelStats.Builder builder) {
        builder.ColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion();
        builder.FlutterError = this.ColorUtilsCompanion.ColorUtilsCompanion();
        builder.IsEnabledMessage = this.IsEnabledMessage.ColorUtilsCompanion();
        builder.ColorUtils = this.ColorUtils;
    }
}

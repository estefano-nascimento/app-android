package io.grpc.internal;

import io.grpc.ClientStreamTracer;
import io.grpc.ServerStreamTracer;
import io.grpc.Status;
import io.grpc.StreamTracer;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public final class StatsTraceContext {
    public static final StatsTraceContext ColorUtilsCompanion = new StatsTraceContext(new StreamTracer[0]);
    private final AtomicBoolean FlutterError = new AtomicBoolean(false);
    final StreamTracer[] IsEnabledMessage;

    public static StatsTraceContext ColorUtilsCompanion(ClientStreamTracer[] clientStreamTracerArr) {
        StatsTraceContext statsTraceContext = new StatsTraceContext(clientStreamTracerArr);
        for (ClientStreamTracer clientStreamTracer : clientStreamTracerArr) {
        }
        return statsTraceContext;
    }

    public static StatsTraceContext ColorUtilsCompanion(List<? extends ServerStreamTracer.Factory> list) {
        if (list.isEmpty()) {
            return ColorUtilsCompanion;
        }
        int size = list.size();
        StreamTracer[] streamTracerArr = new StreamTracer[size];
        for (int i = 0; i < size; i++) {
            streamTracerArr[i] = list.get(i).IsEnabledMessageCompanion();
        }
        return new StatsTraceContext(streamTracerArr);
    }

    private StatsTraceContext(StreamTracer[] streamTracerArr) {
        this.IsEnabledMessage = streamTracerArr;
    }

    public final void ColorUtils(Status status) {
        if (this.FlutterError.compareAndSet(false, true)) {
            for (StreamTracer streamTracer : this.IsEnabledMessage) {
                streamTracer.ColorUtilsCompanion(status);
            }
        }
    }

    public final void FlutterError(long j) {
        for (StreamTracer streamTracer : this.IsEnabledMessage) {
            streamTracer.ColorUtils(j);
        }
    }
}

package io.grpc.internal;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.common.base.Preconditions;
import io.grpc.internal.MessageDeframer;
import io.grpc.internal.StreamListener;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes5.dex */
final class ApplicationThreadDeframerListener implements MessageDeframer.Listener {
    private final TransportExecutor ColorUtilsCompanion;
    final Queue<InputStream> IsEnabledMessage = new ArrayDeque();
    private final MessageDeframer.Listener IsEnabledMessageCompanion;

    public interface TransportExecutor {
        void IsEnabledMessageCompanion(Runnable runnable);
    }

    public ApplicationThreadDeframerListener(MessageDeframer.Listener listener, TransportExecutor transportExecutor) {
        this.IsEnabledMessageCompanion = (MessageDeframer.Listener) Preconditions.checkNotNull(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.ColorUtilsCompanion = (TransportExecutor) Preconditions.checkNotNull(transportExecutor, "transportExecutor");
    }

    @Override // io.grpc.internal.MessageDeframer.Listener
    public final void IsEnabledMessage(final int i) {
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(new Runnable() { // from class: io.grpc.internal.ApplicationThreadDeframerListener.1
            @Override // java.lang.Runnable
            public void run() {
                ApplicationThreadDeframerListener.this.IsEnabledMessageCompanion.IsEnabledMessage(i);
            }
        });
    }

    @Override // io.grpc.internal.MessageDeframer.Listener
    public final void ColorUtilsCompanion(StreamListener.MessageProducer messageProducer) {
        while (true) {
            InputStream inputStreamFlutterError = messageProducer.FlutterError();
            if (inputStreamFlutterError == null) {
                return;
            } else {
                this.IsEnabledMessage.add(inputStreamFlutterError);
            }
        }
    }

    @Override // io.grpc.internal.MessageDeframer.Listener
    public final void ColorUtilsCompanion(final boolean z) {
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(new Runnable() { // from class: io.grpc.internal.ApplicationThreadDeframerListener.2
            @Override // java.lang.Runnable
            public void run() {
                ApplicationThreadDeframerListener.this.IsEnabledMessageCompanion.ColorUtilsCompanion(z);
            }
        });
    }

    @Override // io.grpc.internal.MessageDeframer.Listener
    public final void ColorUtilsCompanion(final Throwable th) {
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(new Runnable() { // from class: io.grpc.internal.ApplicationThreadDeframerListener.3
            @Override // java.lang.Runnable
            public void run() {
                ApplicationThreadDeframerListener.this.IsEnabledMessageCompanion.ColorUtilsCompanion(th);
            }
        });
    }
}

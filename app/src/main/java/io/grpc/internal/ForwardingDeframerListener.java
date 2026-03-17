package io.grpc.internal;

import io.grpc.internal.MessageDeframer;
import io.grpc.internal.StreamListener;

/* JADX INFO: loaded from: classes5.dex */
abstract class ForwardingDeframerListener implements MessageDeframer.Listener {
    protected abstract MessageDeframer.Listener ColorUtilsCompanion();

    ForwardingDeframerListener() {
    }

    @Override // io.grpc.internal.MessageDeframer.Listener
    public final void IsEnabledMessage(int i) {
        ColorUtilsCompanion().IsEnabledMessage(i);
    }

    @Override // io.grpc.internal.MessageDeframer.Listener
    public void ColorUtilsCompanion(StreamListener.MessageProducer messageProducer) {
        ColorUtilsCompanion().ColorUtilsCompanion(messageProducer);
    }

    @Override // io.grpc.internal.MessageDeframer.Listener
    public void ColorUtilsCompanion(boolean z) {
        ColorUtilsCompanion().ColorUtilsCompanion(z);
    }

    @Override // io.grpc.internal.MessageDeframer.Listener
    public void ColorUtilsCompanion(Throwable th) {
        ColorUtilsCompanion().ColorUtilsCompanion(th);
    }
}

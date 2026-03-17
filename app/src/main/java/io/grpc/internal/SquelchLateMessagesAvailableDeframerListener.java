package io.grpc.internal;

import io.grpc.internal.MessageDeframer;
import io.grpc.internal.StreamListener;
import java.io.Closeable;

/* JADX INFO: loaded from: classes5.dex */
final class SquelchLateMessagesAvailableDeframerListener extends ForwardingDeframerListener {
    private boolean ColorUtils;
    private final MessageDeframer.Listener IsEnabledMessageCompanion;

    public SquelchLateMessagesAvailableDeframerListener(MessageDeframer.Listener listener) {
        this.IsEnabledMessageCompanion = listener;
    }

    @Override // io.grpc.internal.ForwardingDeframerListener, io.grpc.internal.MessageDeframer.Listener
    public final void ColorUtilsCompanion(StreamListener.MessageProducer messageProducer) {
        if (this.ColorUtils) {
            if (messageProducer instanceof Closeable) {
                GrpcUtil.IsEnabledMessageCompanion((Closeable) messageProducer);
                return;
            }
            return;
        }
        super.ColorUtilsCompanion(messageProducer);
    }

    @Override // io.grpc.internal.ForwardingDeframerListener, io.grpc.internal.MessageDeframer.Listener
    public final void ColorUtilsCompanion(boolean z) {
        this.ColorUtils = true;
        super.ColorUtilsCompanion(z);
    }

    @Override // io.grpc.internal.ForwardingDeframerListener, io.grpc.internal.MessageDeframer.Listener
    public final void ColorUtilsCompanion(Throwable th) {
        this.ColorUtils = true;
        super.ColorUtilsCompanion(th);
    }

    @Override // io.grpc.internal.ForwardingDeframerListener
    protected final MessageDeframer.Listener ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}

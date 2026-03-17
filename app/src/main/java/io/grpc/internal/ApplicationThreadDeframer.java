package io.grpc.internal;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.common.base.Preconditions;
import io.grpc.Decompressor;
import io.grpc.internal.ApplicationThreadDeframerListener;
import io.grpc.internal.MessageDeframer;
import io.grpc.internal.StreamListener;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class ApplicationThreadDeframer implements Deframer {
    private final ApplicationThreadDeframerListener ColorUtilsCompanion;
    private final MessageDeframer.Listener IsEnabledMessage;
    private final MessageDeframer IsEnabledMessageCompanion;

    interface TransportExecutor extends ApplicationThreadDeframerListener.TransportExecutor {
    }

    ApplicationThreadDeframer(MessageDeframer.Listener listener, TransportExecutor transportExecutor, MessageDeframer messageDeframer) {
        SquelchLateMessagesAvailableDeframerListener squelchLateMessagesAvailableDeframerListener = new SquelchLateMessagesAvailableDeframerListener((MessageDeframer.Listener) Preconditions.checkNotNull(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER));
        this.IsEnabledMessage = squelchLateMessagesAvailableDeframerListener;
        ApplicationThreadDeframerListener applicationThreadDeframerListener = new ApplicationThreadDeframerListener(squelchLateMessagesAvailableDeframerListener, transportExecutor);
        this.ColorUtilsCompanion = applicationThreadDeframerListener;
        messageDeframer.ColorUtilsCompanion = applicationThreadDeframerListener;
        this.IsEnabledMessageCompanion = messageDeframer;
    }

    @Override // io.grpc.internal.Deframer
    public final void IsEnabledMessageCompanion(Decompressor decompressor) {
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(decompressor);
    }

    @Override // io.grpc.internal.Deframer
    public final void ColorUtilsCompanion(final int i) {
        this.IsEnabledMessage.ColorUtilsCompanion(new InitializingMessageProducer(this, new Runnable() { // from class: io.grpc.internal.ApplicationThreadDeframer.1
            @Override // java.lang.Runnable
            public void run() {
                MessageDeframer messageDeframer = ApplicationThreadDeframer.this.IsEnabledMessageCompanion;
                if (messageDeframer.ToggleMessageCompanion == null && messageDeframer.FlutterError == null) {
                    return;
                }
                try {
                    ApplicationThreadDeframer.this.IsEnabledMessageCompanion.ColorUtilsCompanion(i);
                } catch (Throwable th) {
                    ApplicationThreadDeframer.this.ColorUtilsCompanion.ColorUtilsCompanion(th);
                    ApplicationThreadDeframer.this.IsEnabledMessageCompanion.close();
                }
            }
        }, (byte) 0));
    }

    @Override // io.grpc.internal.Deframer
    public final void ColorUtils(final ReadableBuffer readableBuffer) {
        this.IsEnabledMessage.ColorUtilsCompanion(new CloseableInitializingMessageProducer(new Runnable() { // from class: io.grpc.internal.ApplicationThreadDeframer.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ApplicationThreadDeframer.this.IsEnabledMessageCompanion.ColorUtils(readableBuffer);
                } catch (Throwable th) {
                    ApplicationThreadDeframer.this.ColorUtilsCompanion.ColorUtilsCompanion(th);
                    ApplicationThreadDeframer.this.IsEnabledMessageCompanion.close();
                }
            }
        }, new Closeable() { // from class: io.grpc.internal.ApplicationThreadDeframer.3
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                readableBuffer.close();
            }
        }));
    }

    @Override // io.grpc.internal.Deframer
    public final void IsEnabledMessageCompanion() {
        this.IsEnabledMessage.ColorUtilsCompanion(new InitializingMessageProducer(this, new Runnable() { // from class: io.grpc.internal.ApplicationThreadDeframer.4
            @Override // java.lang.Runnable
            public void run() {
                MessageDeframer messageDeframer = ApplicationThreadDeframer.this.IsEnabledMessageCompanion;
                if (messageDeframer.ToggleMessageCompanion == null && messageDeframer.FlutterError == null) {
                    return;
                }
                if (messageDeframer.ColorUtils()) {
                    messageDeframer.close();
                } else {
                    messageDeframer.IsEnabledMessage = true;
                }
            }
        }, (byte) 0));
    }

    class InitializingMessageProducer implements StreamListener.MessageProducer {
        private final Runnable FlutterError;
        private boolean IsEnabledMessage;

        /* synthetic */ InitializingMessageProducer(ApplicationThreadDeframer applicationThreadDeframer, Runnable runnable, byte b) {
            this(runnable);
        }

        private InitializingMessageProducer(Runnable runnable) {
            this.IsEnabledMessage = false;
            this.FlutterError = runnable;
        }

        @Override // io.grpc.internal.StreamListener.MessageProducer
        @Nullable
        public final InputStream FlutterError() {
            if (!this.IsEnabledMessage) {
                this.FlutterError.run();
                this.IsEnabledMessage = true;
            }
            return ApplicationThreadDeframer.this.ColorUtilsCompanion.IsEnabledMessage.poll();
        }
    }

    class CloseableInitializingMessageProducer extends InitializingMessageProducer implements Closeable {
        private final Closeable FlutterError;

        public CloseableInitializingMessageProducer(Runnable runnable, Closeable closeable) {
            super(ApplicationThreadDeframer.this, runnable, (byte) 0);
            this.FlutterError = closeable;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.FlutterError.close();
        }
    }

    @Override // io.grpc.internal.Deframer
    public void close() {
        this.IsEnabledMessageCompanion.Messages_gKt = true;
        this.IsEnabledMessage.ColorUtilsCompanion(new InitializingMessageProducer(this, new Runnable() { // from class: io.grpc.internal.ApplicationThreadDeframer.5
            @Override // java.lang.Runnable
            public void run() {
                ApplicationThreadDeframer.this.IsEnabledMessageCompanion.close();
            }
        }, (byte) 0));
    }

    @Override // io.grpc.internal.Deframer
    public final void FlutterError(int i) {
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion = i;
    }
}

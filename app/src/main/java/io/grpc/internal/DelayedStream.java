package io.grpc.internal;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.common.base.Preconditions;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.grpc.Attributes;
import io.grpc.Compressor;
import io.grpc.Deadline;
import io.grpc.DecompressorRegistry;
import io.grpc.Metadata;
import io.grpc.Status;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.StreamListener;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import javax.annotation.CheckReturnValue;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class DelayedStream implements ClientStream {
    private volatile boolean ColorUtils;
    private DelayedStreamListener ColorUtilsCompanion;
    private Status FlutterError;
    private ClientStreamListener IsEnabledMessageCompanion;
    private ClientStream Messages_gKt;
    private long ToggleMessage;
    private long WakelockPlusApiCompanion;
    private List<Runnable> IsEnabledMessage = new ArrayList();
    private List<Runnable> ToggleMessageCompanion = new ArrayList();

    protected void IsEnabledMessageCompanion(Status status) {
    }

    DelayedStream() {
    }

    @Override // io.grpc.internal.ClientStream
    public final void FlutterError(final int i) {
        Preconditions.checkState(this.IsEnabledMessageCompanion == null, "May only be called before start");
        this.ToggleMessageCompanion.add(new Runnable() { // from class: io.grpc.internal.DelayedStream.1
            @Override // java.lang.Runnable
            public void run() {
                DelayedStream.this.Messages_gKt.FlutterError(i);
            }
        });
    }

    @Override // io.grpc.internal.ClientStream
    public final void ColorUtilsCompanion(final int i) {
        Preconditions.checkState(this.IsEnabledMessageCompanion == null, "May only be called before start");
        this.ToggleMessageCompanion.add(new Runnable() { // from class: io.grpc.internal.DelayedStream.2
            @Override // java.lang.Runnable
            public void run() {
                DelayedStream.this.Messages_gKt.ColorUtilsCompanion(i);
            }
        });
    }

    @Override // io.grpc.internal.ClientStream
    public final void IsEnabledMessage(final Deadline deadline) {
        Preconditions.checkState(this.IsEnabledMessageCompanion == null, "May only be called before start");
        this.ToggleMessageCompanion.add(new Runnable() { // from class: io.grpc.internal.DelayedStream.3
            @Override // java.lang.Runnable
            public void run() {
                DelayedStream.this.Messages_gKt.IsEnabledMessage(deadline);
            }
        });
    }

    @Override // io.grpc.internal.ClientStream
    public void ColorUtils(InsightBuilder insightBuilder) {
        synchronized (this) {
            if (this.IsEnabledMessageCompanion == null) {
                return;
            }
            if (this.Messages_gKt != null) {
                insightBuilder.IsEnabledMessageCompanion("buffered_nanos", Long.valueOf(this.ToggleMessage - this.WakelockPlusApiCompanion));
                this.Messages_gKt.ColorUtils(insightBuilder);
            } else {
                insightBuilder.IsEnabledMessageCompanion("buffered_nanos", Long.valueOf(System.nanoTime() - this.WakelockPlusApiCompanion));
                insightBuilder.FlutterError.add("waiting_for_connection");
            }
        }
    }

    @CheckReturnValue
    final Runnable FlutterError(ClientStream clientStream) {
        synchronized (this) {
            if (this.Messages_gKt != null) {
                return null;
            }
            ColorUtils((ClientStream) Preconditions.checkNotNull(clientStream, "stream"));
            ClientStreamListener clientStreamListener = this.IsEnabledMessageCompanion;
            if (clientStreamListener == null) {
                this.IsEnabledMessage = null;
                this.ColorUtils = true;
            }
            if (clientStreamListener == null) {
                return null;
            }
            IsEnabledMessage(clientStreamListener);
            return new Runnable() { // from class: io.grpc.internal.DelayedStream.4
                @Override // java.lang.Runnable
                public void run() {
                    DelayedStream.this.Messages_gKt();
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002a, code lost:
    
        if (r0.hasNext() == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        r0.next().run();
     */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Messages_gKt() {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L5:
            monitor-enter(r3)
            java.util.List<java.lang.Runnable> r1 = r3.IsEnabledMessage     // Catch: java.lang.Throwable -> L3b
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L3b
            if (r1 == 0) goto L1d
            r0 = 0
            r3.IsEnabledMessage = r0     // Catch: java.lang.Throwable -> L3b
            r0 = 1
            r3.ColorUtils = r0     // Catch: java.lang.Throwable -> L3b
            io.grpc.internal.DelayedStream$DelayedStreamListener r0 = r3.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r3)
            if (r0 == 0) goto L1c
            r0.IsEnabledMessageCompanion()
        L1c:
            return
        L1d:
            java.util.List<java.lang.Runnable> r1 = r3.IsEnabledMessage     // Catch: java.lang.Throwable -> L3b
            r3.IsEnabledMessage = r0     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r3)
            java.util.Iterator r0 = r1.iterator()
        L26:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L36
            java.lang.Object r2 = r0.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            goto L26
        L36:
            r1.clear()
            r0 = r1
            goto L5
        L3b:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.DelayedStream.Messages_gKt():void");
    }

    private void FlutterError(Runnable runnable) {
        Preconditions.checkState(this.IsEnabledMessageCompanion != null, "May only be called after start");
        synchronized (this) {
            if (!this.ColorUtils) {
                this.IsEnabledMessage.add(runnable);
            } else {
                runnable.run();
            }
        }
    }

    @Override // io.grpc.internal.ClientStream
    public final void ColorUtilsCompanion(final String str) {
        Preconditions.checkState(this.IsEnabledMessageCompanion == null, "May only be called before start");
        Preconditions.checkNotNull(str, "authority");
        this.ToggleMessageCompanion.add(new Runnable() { // from class: io.grpc.internal.DelayedStream.5
            @Override // java.lang.Runnable
            public void run() {
                DelayedStream.this.Messages_gKt.ColorUtilsCompanion(str);
            }
        });
    }

    @Override // io.grpc.internal.ClientStream
    public final void FlutterError(ClientStreamListener clientStreamListener) {
        Status status;
        boolean z;
        Preconditions.checkNotNull(clientStreamListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Preconditions.checkState(this.IsEnabledMessageCompanion == null, "already started");
        synchronized (this) {
            status = this.FlutterError;
            z = this.ColorUtils;
            if (!z) {
                DelayedStreamListener delayedStreamListener = new DelayedStreamListener(clientStreamListener);
                this.ColorUtilsCompanion = delayedStreamListener;
                clientStreamListener = delayedStreamListener;
            }
            this.IsEnabledMessageCompanion = clientStreamListener;
            this.WakelockPlusApiCompanion = System.nanoTime();
        }
        if (status != null) {
            clientStreamListener.ColorUtils(status, ClientStreamListener.RpcProgress.PROCESSED, new Metadata());
        } else if (z) {
            IsEnabledMessage(clientStreamListener);
        }
    }

    private void IsEnabledMessage(ClientStreamListener clientStreamListener) {
        Iterator<Runnable> it = this.ToggleMessageCompanion.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        this.ToggleMessageCompanion = null;
        this.Messages_gKt.FlutterError(clientStreamListener);
    }

    @Override // io.grpc.internal.ClientStream
    public final Attributes FlutterError() {
        ClientStream clientStream;
        synchronized (this) {
            clientStream = this.Messages_gKt;
        }
        if (clientStream != null) {
            return clientStream.FlutterError();
        }
        return Attributes.FlutterError;
    }

    @Override // io.grpc.internal.Stream
    public final void FlutterError(InputStream inputStream) {
        Preconditions.checkState(this.IsEnabledMessageCompanion != null, "May only be called after start");
        Preconditions.checkNotNull(inputStream, "message");
        if (this.ColorUtils) {
            this.Messages_gKt.FlutterError(inputStream);
        } else {
            FlutterError(new AnonymousClass6(inputStream));
        }
    }

    /* JADX INFO: renamed from: io.grpc.internal.DelayedStream$6, reason: invalid class name */
    public class AnonymousClass6 implements Runnable {
        public static int ColorUtils;
        public static int IsEnabledMessageCompanion;
        final /* synthetic */ InputStream FlutterError;

        AnonymousClass6(InputStream inputStream) {
            this.FlutterError = inputStream;
        }

        @Override // java.lang.Runnable
        public void run() {
            DelayedStream.this.Messages_gKt.FlutterError(this.FlutterError);
        }

        public static int IsEnabledMessageCompanion() {
            int i = ColorUtils;
            int i2 = i % 9014228;
            ColorUtils = i + 1;
            if (i2 != 0) {
                return IsEnabledMessageCompanion;
            }
            int iNextInt = new Random().nextInt(1969218228);
            IsEnabledMessageCompanion = iNextInt;
            return iNextInt;
        }
    }

    @Override // io.grpc.internal.Stream
    public final void ColorUtils() {
        Preconditions.checkState(this.IsEnabledMessageCompanion != null, "May only be called after start");
        if (this.ColorUtils) {
            this.Messages_gKt.ColorUtils();
        } else {
            FlutterError(new Runnable() { // from class: io.grpc.internal.DelayedStream.7
                @Override // java.lang.Runnable
                public void run() {
                    DelayedStream.this.Messages_gKt.ColorUtils();
                }
            });
        }
    }

    @Override // io.grpc.internal.ClientStream
    public void IsEnabledMessage(final Status status) {
        boolean z = false;
        Preconditions.checkState(this.IsEnabledMessageCompanion != null, "May only be called after start");
        Preconditions.checkNotNull(status, Constants.REASON);
        synchronized (this) {
            if (this.Messages_gKt == null) {
                ColorUtils(NoopClientStream.ColorUtils);
                this.FlutterError = status;
            } else {
                z = true;
            }
        }
        if (z) {
            FlutterError(new Runnable() { // from class: io.grpc.internal.DelayedStream.8
                @Override // java.lang.Runnable
                public void run() {
                    DelayedStream.this.Messages_gKt.IsEnabledMessage(status);
                }
            });
            return;
        }
        Messages_gKt();
        IsEnabledMessageCompanion(status);
        this.IsEnabledMessageCompanion.ColorUtils(status, ClientStreamListener.RpcProgress.PROCESSED, new Metadata());
    }

    private void ColorUtils(ClientStream clientStream) {
        ClientStream clientStream2 = this.Messages_gKt;
        Preconditions.checkState(clientStream2 == null, "realStream already set to %s", clientStream2);
        this.Messages_gKt = clientStream;
        this.ToggleMessage = System.nanoTime();
    }

    @Override // io.grpc.internal.ClientStream
    public final void IsEnabledMessageCompanion() {
        Preconditions.checkState(this.IsEnabledMessageCompanion != null, "May only be called after start");
        FlutterError(new Runnable() { // from class: io.grpc.internal.DelayedStream.9
            @Override // java.lang.Runnable
            public void run() {
                DelayedStream.this.Messages_gKt.IsEnabledMessageCompanion();
            }
        });
    }

    @Override // io.grpc.internal.Stream
    public final void ColorUtils(final int i) {
        Preconditions.checkState(this.IsEnabledMessageCompanion != null, "May only be called after start");
        if (this.ColorUtils) {
            this.Messages_gKt.ColorUtils(i);
        } else {
            FlutterError(new Runnable() { // from class: io.grpc.internal.DelayedStream.10
                @Override // java.lang.Runnable
                public void run() {
                    DelayedStream.this.Messages_gKt.ColorUtils(i);
                }
            });
        }
    }

    @Override // io.grpc.internal.Stream
    public final void IsEnabledMessage() {
        Preconditions.checkState(this.IsEnabledMessageCompanion == null, "May only be called before start");
        this.ToggleMessageCompanion.add(new Runnable() { // from class: io.grpc.internal.DelayedStream.11
            @Override // java.lang.Runnable
            public void run() {
                DelayedStream.this.Messages_gKt.IsEnabledMessage();
            }
        });
    }

    @Override // io.grpc.internal.Stream
    public final void IsEnabledMessageCompanion(final Compressor compressor) {
        Preconditions.checkState(this.IsEnabledMessageCompanion == null, "May only be called before start");
        Preconditions.checkNotNull(compressor, "compressor");
        this.ToggleMessageCompanion.add(new Runnable() { // from class: io.grpc.internal.DelayedStream.12
            @Override // java.lang.Runnable
            public void run() {
                DelayedStream.this.Messages_gKt.IsEnabledMessageCompanion(compressor);
            }
        });
    }

    @Override // io.grpc.internal.ClientStream
    public final void FlutterError(final boolean z) {
        Preconditions.checkState(this.IsEnabledMessageCompanion == null, "May only be called before start");
        this.ToggleMessageCompanion.add(new Runnable() { // from class: io.grpc.internal.DelayedStream.13
            @Override // java.lang.Runnable
            public void run() {
                DelayedStream.this.Messages_gKt.FlutterError(z);
            }
        });
    }

    @Override // io.grpc.internal.ClientStream
    public final void IsEnabledMessage(final DecompressorRegistry decompressorRegistry) {
        Preconditions.checkState(this.IsEnabledMessageCompanion == null, "May only be called before start");
        Preconditions.checkNotNull(decompressorRegistry, "decompressorRegistry");
        this.ToggleMessageCompanion.add(new Runnable() { // from class: io.grpc.internal.DelayedStream.14
            @Override // java.lang.Runnable
            public void run() {
                DelayedStream.this.Messages_gKt.IsEnabledMessage(decompressorRegistry);
            }
        });
    }

    @Override // io.grpc.internal.Stream
    public final boolean ColorUtilsCompanion() {
        if (this.ColorUtils) {
            return this.Messages_gKt.ColorUtilsCompanion();
        }
        return false;
    }

    @Override // io.grpc.internal.Stream
    public final void ColorUtils(final boolean z) {
        Preconditions.checkState(this.IsEnabledMessageCompanion != null, "May only be called after start");
        if (this.ColorUtils) {
            this.Messages_gKt.ColorUtils(z);
        } else {
            FlutterError(new Runnable() { // from class: io.grpc.internal.DelayedStream.15
                @Override // java.lang.Runnable
                public void run() {
                    DelayedStream.this.Messages_gKt.ColorUtils(z);
                }
            });
        }
    }

    static class DelayedStreamListener implements ClientStreamListener {
        private final ClientStreamListener FlutterError;
        private volatile boolean IsEnabledMessage;
        private List<Runnable> IsEnabledMessageCompanion = new ArrayList();

        public DelayedStreamListener(ClientStreamListener clientStreamListener) {
            this.FlutterError = clientStreamListener;
        }

        private void FlutterError(Runnable runnable) {
            synchronized (this) {
                if (!this.IsEnabledMessage) {
                    this.IsEnabledMessageCompanion.add(runnable);
                } else {
                    runnable.run();
                }
            }
        }

        @Override // io.grpc.internal.StreamListener
        public final void ColorUtils(final StreamListener.MessageProducer messageProducer) {
            if (this.IsEnabledMessage) {
                this.FlutterError.ColorUtils(messageProducer);
            } else {
                FlutterError(new Runnable() { // from class: io.grpc.internal.DelayedStream.DelayedStreamListener.1
                    @Override // java.lang.Runnable
                    public void run() {
                        DelayedStreamListener.this.FlutterError.ColorUtils(messageProducer);
                    }
                });
            }
        }

        @Override // io.grpc.internal.StreamListener
        public final void FlutterError() {
            if (this.IsEnabledMessage) {
                this.FlutterError.FlutterError();
            } else {
                FlutterError(new Runnable() { // from class: io.grpc.internal.DelayedStream.DelayedStreamListener.2
                    @Override // java.lang.Runnable
                    public void run() {
                        DelayedStreamListener.this.FlutterError.FlutterError();
                    }
                });
            }
        }

        @Override // io.grpc.internal.ClientStreamListener
        public final void IsEnabledMessageCompanion(final Metadata metadata) {
            FlutterError(new Runnable() { // from class: io.grpc.internal.DelayedStream.DelayedStreamListener.3
                @Override // java.lang.Runnable
                public void run() {
                    DelayedStreamListener.this.FlutterError.IsEnabledMessageCompanion(metadata);
                }
            });
        }

        @Override // io.grpc.internal.ClientStreamListener
        public final void ColorUtils(final Status status, final ClientStreamListener.RpcProgress rpcProgress, final Metadata metadata) {
            FlutterError(new Runnable() { // from class: io.grpc.internal.DelayedStream.DelayedStreamListener.4
                @Override // java.lang.Runnable
                public void run() {
                    DelayedStreamListener.this.FlutterError.ColorUtils(status, rpcProgress, metadata);
                }
            });
        }

        public final void IsEnabledMessageCompanion() {
            List<Runnable> list;
            List<Runnable> arrayList = new ArrayList<>();
            while (true) {
                synchronized (this) {
                    if (this.IsEnabledMessageCompanion.isEmpty()) {
                        this.IsEnabledMessageCompanion = null;
                        this.IsEnabledMessage = true;
                        return;
                    } else {
                        list = this.IsEnabledMessageCompanion;
                        this.IsEnabledMessageCompanion = arrayList;
                    }
                }
                Iterator<Runnable> it = list.iterator();
                while (it.hasNext()) {
                    it.next().run();
                }
                list.clear();
                arrayList = list;
            }
        }
    }
}

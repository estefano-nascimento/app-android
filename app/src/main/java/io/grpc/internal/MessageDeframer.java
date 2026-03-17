package io.grpc.internal;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import io.grpc.Codec;
import io.grpc.Decompressor;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import io.grpc.internal.StreamListener;
import java.io.Closeable;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class MessageDeframer implements Closeable, Deframer {
    private byte[] ArtificialStackFrames;
    Decompressor ColorUtils;
    Listener ColorUtilsCompanion;
    private final StatsTraceContext CoroutineDebuggingKt;
    GzipInflatingBuffer FlutterError;
    int IsEnabledMessageCompanion;
    private boolean ToggleMessage;
    long WakelockPlusApi;
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private CompositeReadableBuffer WakelockPlusApiCompanionExternalSyntheticLambda1;
    private int WakelockPlusApiCompanioncodec2;
    private final TransportTracer _CREATION;
    private State ICustomTabsCallback = State.HEADER;
    private int ICustomTabsCallbackDefault = 5;
    CompositeReadableBuffer ToggleMessageCompanion = new CompositeReadableBuffer();
    private boolean WakelockPlusApiCodec = false;
    private int WakelockPlusApiCompanion = -1;
    boolean IsEnabledMessage = false;
    volatile boolean Messages_gKt = false;

    public interface Listener {
        void ColorUtilsCompanion(StreamListener.MessageProducer messageProducer);

        void ColorUtilsCompanion(Throwable th);

        void ColorUtilsCompanion(boolean z);

        void IsEnabledMessage(int i);
    }

    enum State {
        HEADER,
        BODY
    }

    public MessageDeframer(Listener listener, Decompressor decompressor, int i, StatsTraceContext statsTraceContext, TransportTracer transportTracer) {
        this.ColorUtilsCompanion = (Listener) Preconditions.checkNotNull(listener, "sink");
        this.ColorUtils = (Decompressor) Preconditions.checkNotNull(decompressor, "decompressor");
        this.IsEnabledMessageCompanion = i;
        this.CoroutineDebuggingKt = (StatsTraceContext) Preconditions.checkNotNull(statsTraceContext, "statsTraceCtx");
        this._CREATION = (TransportTracer) Preconditions.checkNotNull(transportTracer, "transportTracer");
    }

    @Override // io.grpc.internal.Deframer
    public final void IsEnabledMessageCompanion(Decompressor decompressor) {
        Preconditions.checkState(this.FlutterError == null, "Already set full stream decompressor");
        this.ColorUtils = (Decompressor) Preconditions.checkNotNull(decompressor, "Can't pass an empty decompressor");
    }

    @Override // io.grpc.internal.Deframer
    public final void ColorUtilsCompanion(int i) {
        Preconditions.checkArgument(i > 0, "numMessages must be > 0");
        if (this.ToggleMessageCompanion == null && this.FlutterError == null) {
            return;
        }
        this.WakelockPlusApi += (long) i;
        ColorUtilsCompanion();
    }

    @Override // io.grpc.internal.Deframer
    public final void ColorUtils(ReadableBuffer readableBuffer) throws Throwable {
        Preconditions.checkNotNull(readableBuffer, "data");
        boolean z = true;
        try {
            if (!IsEnabledMessage()) {
                GzipInflatingBuffer gzipInflatingBuffer = this.FlutterError;
                if (gzipInflatingBuffer == null) {
                    this.ToggleMessageCompanion.FlutterError(readableBuffer);
                } else {
                    Preconditions.checkState(!gzipInflatingBuffer.IsEnabledMessage, "GzipInflatingBuffer is closed");
                    gzipInflatingBuffer.ToggleMessageCompanion.FlutterError(readableBuffer);
                    gzipInflatingBuffer.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
                }
                try {
                    ColorUtilsCompanion();
                    return;
                } catch (Throwable th) {
                    th = th;
                    z = false;
                    if (z) {
                        readableBuffer.close();
                    }
                    throw th;
                }
            }
            readableBuffer.close();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    final boolean ColorUtils() {
        GzipInflatingBuffer gzipInflatingBuffer = this.FlutterError;
        if (gzipInflatingBuffer == null) {
            return this.ToggleMessageCompanion.IsEnabledMessage == 0;
        }
        Preconditions.checkState(true ^ gzipInflatingBuffer.IsEnabledMessage, "GzipInflatingBuffer is closed");
        return gzipInflatingBuffer.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    /* JADX INFO: renamed from: io.grpc.internal.MessageDeframer$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ColorUtils;

        static {
            int[] iArr = new int[State.values().length];
            ColorUtils = iArr;
            try {
                iArr[State.HEADER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtils[State.BODY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0125, code lost:
    
        if (r7.Messages_gKt == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0127, code lost:
    
        close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x012c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012f, code lost:
    
        if (r7.IsEnabledMessage == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0135, code lost:
    
        if (ColorUtils() == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0137, code lost:
    
        close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x013c, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ColorUtilsCompanion() {
        /*
            Method dump skipped, instruction units count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.MessageDeframer.ColorUtilsCompanion():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ee, code lost:
    
        if (io.grpc.internal.GzipInflatingBuffer.GzipMetadataReader.ColorUtilsCompanion(r5.Messages_gKt) >= 10) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01f1, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01f2, code lost:
    
        r5.WakelockPlusApiCompanionExternalSyntheticLambda0 = r4;
        r3 = r15.FlutterError;
        r4 = r3.FlutterError;
        r3.FlutterError = 0;
        r1 = r1 + r4;
        r3 = r15.FlutterError;
        r4 = r3.IsEnabledMessageCompanion;
        r3.IsEnabledMessageCompanion = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0201, code lost:
    
        r2 = r2 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0202, code lost:
    
        if (r8 != 0) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0204, code lost:
    
        if (r1 <= 0) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0206, code lost:
    
        r15.ColorUtilsCompanion.IsEnabledMessage(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x020f, code lost:
    
        if (r15.ICustomTabsCallback != io.grpc.internal.MessageDeframer.State.FlutterError) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0213, code lost:
    
        if (r15.FlutterError == null) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0215, code lost:
    
        r15.WakelockPlusApiCompanionExternalSyntheticLambda0 += r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x021b, code lost:
    
        r15.WakelockPlusApiCompanionExternalSyntheticLambda0 += r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0220, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0221, code lost:
    
        r15.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(io.grpc.internal.ReadableBuffers.ColorUtils(r15.ArtificialStackFrames, r15.WakelockPlusApiCompanioncodec2, r8));
        r15.WakelockPlusApiCompanioncodec2 += r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01e0, code lost:
    
        if (r9 == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01e6, code lost:
    
        if (r5.ArtificialStackFrames != io.grpc.internal.GzipInflatingBuffer.State.HEADER) goto L103;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean WakelockPlusApi() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 726
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.MessageDeframer.WakelockPlusApi():boolean");
    }

    private InputStream FlutterError() {
        if (this.ColorUtils == Codec.Identity.IsEnabledMessage) {
            Status status = Status.WakelockPlusApi;
            if (!Objects.equal(status.ICustomTabsServiceDefault, "Can't decode compressed gRPC message as compression not configured")) {
                status = new Status(status.ICustomTabsCallbackStub, "Can't decode compressed gRPC message as compression not configured", status.ICustomTabsCallback);
            }
            throw new StatusRuntimeException(status);
        }
        try {
            return new SizeEnforcingInputStream(this.ColorUtils.IsEnabledMessageCompanion(ReadableBuffers.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1)), this.IsEnabledMessageCompanion, this.CoroutineDebuggingKt);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static final class SizeEnforcingInputStream extends FilterInputStream {
        private long ColorUtils;
        private long ColorUtilsCompanion;
        private long FlutterError;
        private final StatsTraceContext IsEnabledMessage;
        private final int IsEnabledMessageCompanion;

        SizeEnforcingInputStream(InputStream inputStream, int i, StatsTraceContext statsTraceContext) {
            super(inputStream);
            this.ColorUtils = -1L;
            this.IsEnabledMessageCompanion = i;
            this.IsEnabledMessage = statsTraceContext;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public final int read() throws IOException {
            int i = this.in.read();
            if (i != -1) {
                this.FlutterError++;
            }
            ColorUtils();
            long j = this.FlutterError;
            if (j > this.ColorUtilsCompanion) {
                this.ColorUtilsCompanion = j;
            }
            return i;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public final int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.in.read(bArr, i, i2);
            if (i3 != -1) {
                this.FlutterError += (long) i3;
            }
            ColorUtils();
            long j = this.FlutterError;
            if (j > this.ColorUtilsCompanion) {
                this.ColorUtilsCompanion = j;
            }
            return i3;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public final long skip(long j) throws IOException {
            long jSkip = this.in.skip(j);
            this.FlutterError += jSkip;
            ColorUtils();
            long j2 = this.FlutterError;
            if (j2 > this.ColorUtilsCompanion) {
                this.ColorUtilsCompanion = j2;
            }
            return jSkip;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public final void mark(int i) {
            synchronized (this) {
                this.in.mark(i);
                this.ColorUtils = this.FlutterError;
            }
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public final void reset() throws IOException {
            synchronized (this) {
                if (!this.in.markSupported()) {
                    throw new IOException("Mark not supported");
                }
                if (this.ColorUtils == -1) {
                    throw new IOException("Mark not set");
                }
                this.in.reset();
                this.FlutterError = this.ColorUtils;
            }
        }

        private void ColorUtils() {
            if (this.FlutterError <= this.IsEnabledMessageCompanion) {
                return;
            }
            Status status = Status.WakelockPlusApiCodec;
            StringBuilder sb = new StringBuilder("Decompressed gRPC message exceeds maximum size ");
            sb.append(this.IsEnabledMessageCompanion);
            String string = sb.toString();
            if (!Objects.equal(status.ICustomTabsServiceDefault, string)) {
                status = new Status(status.ICustomTabsCallbackStub, string, status.ICustomTabsCallback);
            }
            throw new StatusRuntimeException(status);
        }
    }

    static class SingleMessageProducer implements StreamListener.MessageProducer {
        private InputStream IsEnabledMessage;

        /* synthetic */ SingleMessageProducer(InputStream inputStream, byte b) {
            this(inputStream);
        }

        private SingleMessageProducer(InputStream inputStream) {
            this.IsEnabledMessage = inputStream;
        }

        @Override // io.grpc.internal.StreamListener.MessageProducer
        @Nullable
        public final InputStream FlutterError() {
            InputStream inputStream = this.IsEnabledMessage;
            this.IsEnabledMessage = null;
            return inputStream;
        }
    }

    private boolean IsEnabledMessage() {
        return (this.ToggleMessageCompanion == null && this.FlutterError == null) || this.IsEnabledMessage;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    @Override // java.io.Closeable, java.lang.AutoCloseable, io.grpc.internal.Deframer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void close() {
        /*
            r6 = this;
            io.grpc.internal.CompositeReadableBuffer r0 = r6.ToggleMessageCompanion
            if (r0 != 0) goto L9
            io.grpc.internal.GzipInflatingBuffer r0 = r6.FlutterError
            if (r0 != 0) goto L9
            return
        L9:
            io.grpc.internal.CompositeReadableBuffer r0 = r6.WakelockPlusApiCompanionExternalSyntheticLambda1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L15
            int r0 = r0.IsEnabledMessage
            if (r0 <= 0) goto L15
            r0 = r2
            goto L16
        L15:
            r0 = r1
        L16:
            r3 = 0
            io.grpc.internal.GzipInflatingBuffer r4 = r6.FlutterError     // Catch: java.lang.Throwable -> L54
            if (r4 == 0) goto L3a
            if (r0 != 0) goto L33
            boolean r0 = r4.IsEnabledMessage     // Catch: java.lang.Throwable -> L54
            r0 = r0 ^ r2
            java.lang.String r5 = "GzipInflatingBuffer is closed"
            com.google.common.base.Preconditions.checkState(r0, r5)     // Catch: java.lang.Throwable -> L54
            io.grpc.internal.GzipInflatingBuffer$GzipMetadataReader r0 = r4.Messages_gKt     // Catch: java.lang.Throwable -> L54
            int r0 = io.grpc.internal.GzipInflatingBuffer.GzipMetadataReader.ColorUtilsCompanion(r0)     // Catch: java.lang.Throwable -> L54
            if (r0 != 0) goto L33
            io.grpc.internal.GzipInflatingBuffer$State r0 = r4.ArtificialStackFrames     // Catch: java.lang.Throwable -> L54
            io.grpc.internal.GzipInflatingBuffer$State r4 = io.grpc.internal.GzipInflatingBuffer.State.HEADER     // Catch: java.lang.Throwable -> L54
            if (r0 == r4) goto L34
        L33:
            r1 = r2
        L34:
            io.grpc.internal.GzipInflatingBuffer r0 = r6.FlutterError     // Catch: java.lang.Throwable -> L54
            r0.close()     // Catch: java.lang.Throwable -> L54
            r0 = r1
        L3a:
            io.grpc.internal.CompositeReadableBuffer r1 = r6.ToggleMessageCompanion     // Catch: java.lang.Throwable -> L54
            if (r1 == 0) goto L41
            r1.close()     // Catch: java.lang.Throwable -> L54
        L41:
            io.grpc.internal.CompositeReadableBuffer r1 = r6.WakelockPlusApiCompanionExternalSyntheticLambda1     // Catch: java.lang.Throwable -> L54
            if (r1 == 0) goto L48
            r1.close()     // Catch: java.lang.Throwable -> L54
        L48:
            r6.FlutterError = r3
            r6.ToggleMessageCompanion = r3
            r6.WakelockPlusApiCompanionExternalSyntheticLambda1 = r3
            io.grpc.internal.MessageDeframer$Listener r1 = r6.ColorUtilsCompanion
            r1.ColorUtilsCompanion(r0)
            return
        L54:
            r0 = move-exception
            r6.FlutterError = r3
            r6.ToggleMessageCompanion = r3
            r6.WakelockPlusApiCompanionExternalSyntheticLambda1 = r3
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.MessageDeframer.close():void");
    }

    @Override // io.grpc.internal.Deframer
    public final void IsEnabledMessageCompanion() {
        if (this.ToggleMessageCompanion == null && this.FlutterError == null) {
            return;
        }
        if (ColorUtils()) {
            close();
        } else {
            this.IsEnabledMessage = true;
        }
    }

    @Override // io.grpc.internal.Deframer
    public final void FlutterError(int i) {
        this.IsEnabledMessageCompanion = i;
    }
}

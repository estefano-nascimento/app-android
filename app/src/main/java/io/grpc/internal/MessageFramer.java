package io.grpc.internal;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.io.ByteStreams;
import io.grpc.Codec;
import io.grpc.Compressor;
import io.grpc.Drainable;
import io.grpc.KnownLength;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class MessageFramer implements Framer {
    private final Sink ArtificialStackFrames;
    private WritableBuffer ColorUtils;
    private boolean ColorUtilsCompanion;
    private final WritableBufferAllocator IsEnabledMessage;
    private int Messages_gKt;
    private long WakelockPlusApi;
    private final StatsTraceContext WakelockPlusApiCompanioncodec2;
    private int ToggleMessage = -1;
    private Compressor FlutterError = Codec.Identity.IsEnabledMessage;
    private boolean WakelockPlusApiCompanion = true;
    private final OutputStreamAdapter WakelockPlusApiCompanionExternalSyntheticLambda1 = new OutputStreamAdapter(this, 0);
    private final ByteBuffer ToggleMessageCompanion = ByteBuffer.allocate(5);
    private int IsEnabledMessageCompanion = -1;

    public interface Sink {
        void IsEnabledMessageCompanion(@Nullable WritableBuffer writableBuffer, boolean z, boolean z2, int i);
    }

    public MessageFramer(Sink sink, WritableBufferAllocator writableBufferAllocator, StatsTraceContext statsTraceContext) {
        this.ArtificialStackFrames = (Sink) Preconditions.checkNotNull(sink, "sink");
        this.IsEnabledMessage = (WritableBufferAllocator) Preconditions.checkNotNull(writableBufferAllocator, "bufferAllocator");
        this.WakelockPlusApiCompanioncodec2 = (StatsTraceContext) Preconditions.checkNotNull(statsTraceContext, "statsTraceCtx");
    }

    @Override // io.grpc.internal.Framer
    public final void IsEnabledMessageCompanion(int i) {
        Preconditions.checkState(this.ToggleMessage == -1, "max size already set");
        this.ToggleMessage = i;
    }

    @Override // io.grpc.internal.Framer
    public final void IsEnabledMessageCompanion(InputStream inputStream) {
        int iColorUtilsCompanion;
        if (!this.ColorUtilsCompanion) {
            this.Messages_gKt++;
            this.IsEnabledMessageCompanion++;
            this.WakelockPlusApi = 0L;
            byte b = 0;
            boolean z = this.WakelockPlusApiCompanion && this.FlutterError != Codec.Identity.IsEnabledMessage;
            try {
                int iAvailable = ((inputStream instanceof KnownLength) || (inputStream instanceof ByteArrayInputStream)) ? inputStream.available() : -1;
                if (iAvailable != 0 && z) {
                    iColorUtilsCompanion = FlutterError(inputStream);
                } else if (iAvailable != -1) {
                    this.WakelockPlusApi = iAvailable;
                    int i = this.ToggleMessage;
                    if (i >= 0 && iAvailable > i) {
                        Status status = Status.WakelockPlusApiCodec;
                        String str = String.format(Locale.US, "message too large %d > %d", Integer.valueOf(iAvailable), Integer.valueOf(this.ToggleMessage));
                        if (!Objects.equal(status.ICustomTabsServiceDefault, str)) {
                            status = new Status(status.ICustomTabsCallbackStub, str, status.ICustomTabsCallback);
                        }
                        throw new StatusRuntimeException(status);
                    }
                    this.ToggleMessageCompanion.clear();
                    this.ToggleMessageCompanion.put((byte) 0).putInt(iAvailable);
                    if (this.ColorUtils == null) {
                        this.ColorUtils = this.IsEnabledMessage.ColorUtils(this.ToggleMessageCompanion.position() + iAvailable);
                    }
                    FlutterError(this.ToggleMessageCompanion.array(), 0, this.ToggleMessageCompanion.position());
                    iColorUtilsCompanion = ColorUtilsCompanion(inputStream, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                } else {
                    BufferChainOutputStream bufferChainOutputStream = new BufferChainOutputStream(this, b);
                    iColorUtilsCompanion = ColorUtilsCompanion(inputStream, bufferChainOutputStream);
                    int i2 = this.ToggleMessage;
                    if (i2 >= 0 && iColorUtilsCompanion > i2) {
                        Status status2 = Status.WakelockPlusApiCodec;
                        String str2 = String.format(Locale.US, "message too large %d > %d", Integer.valueOf(iColorUtilsCompanion), Integer.valueOf(this.ToggleMessage));
                        if (!Objects.equal(status2.ICustomTabsServiceDefault, str2)) {
                            status2 = new Status(status2.ICustomTabsCallbackStub, str2, status2.ICustomTabsCallback);
                        }
                        throw new StatusRuntimeException(status2);
                    }
                    ColorUtils(bufferChainOutputStream, false);
                }
                if (iAvailable != -1 && iColorUtilsCompanion != iAvailable) {
                    String str3 = String.format("Message length inaccurate %s != %s", Integer.valueOf(iColorUtilsCompanion), Integer.valueOf(iAvailable));
                    Status status3 = Status.WakelockPlusApi;
                    if (!Objects.equal(status3.ICustomTabsServiceDefault, str3)) {
                        status3 = new Status(status3.ICustomTabsCallbackStub, str3, status3.ICustomTabsCallback);
                    }
                    throw new StatusRuntimeException(status3);
                }
                this.WakelockPlusApiCompanioncodec2.FlutterError(this.WakelockPlusApi);
                return;
            } catch (IOException e) {
                Status status4 = Status.WakelockPlusApi;
                if (!Objects.equal(status4.ICustomTabsServiceDefault, "Failed to frame message")) {
                    status4 = new Status(status4.ICustomTabsCallbackStub, "Failed to frame message", status4.ICustomTabsCallback);
                }
                if (!Objects.equal(status4.ICustomTabsCallback, e)) {
                    status4 = new Status(status4.ICustomTabsCallbackStub, status4.ICustomTabsServiceDefault, e);
                }
                throw new StatusRuntimeException(status4);
            } catch (RuntimeException e2) {
                Status status5 = Status.WakelockPlusApi;
                if (!Objects.equal(status5.ICustomTabsServiceDefault, "Failed to frame message")) {
                    status5 = new Status(status5.ICustomTabsCallbackStub, "Failed to frame message", status5.ICustomTabsCallback);
                }
                if (!Objects.equal(status5.ICustomTabsCallback, e2)) {
                    status5 = new Status(status5.ICustomTabsCallbackStub, status5.ICustomTabsServiceDefault, e2);
                }
                throw new StatusRuntimeException(status5);
            }
        }
        throw new IllegalStateException("Framer already closed");
    }

    private int FlutterError(InputStream inputStream) throws IOException {
        BufferChainOutputStream bufferChainOutputStream = new BufferChainOutputStream(this, (byte) 0);
        OutputStream outputStreamColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(bufferChainOutputStream);
        try {
            int iColorUtilsCompanion = ColorUtilsCompanion(inputStream, outputStreamColorUtilsCompanion);
            outputStreamColorUtilsCompanion.close();
            int i = this.ToggleMessage;
            if (i >= 0 && iColorUtilsCompanion > i) {
                Status status = Status.WakelockPlusApiCodec;
                String str = String.format(Locale.US, "message too large %d > %d", Integer.valueOf(iColorUtilsCompanion), Integer.valueOf(this.ToggleMessage));
                if (!Objects.equal(status.ICustomTabsServiceDefault, str)) {
                    status = new Status(status.ICustomTabsCallbackStub, str, status.ICustomTabsCallback);
                }
                throw new StatusRuntimeException(status);
            }
            ColorUtils(bufferChainOutputStream, true);
            return iColorUtilsCompanion;
        } catch (Throwable th) {
            outputStreamColorUtilsCompanion.close();
            throw th;
        }
    }

    private void ColorUtils(BufferChainOutputStream bufferChainOutputStream, boolean z) {
        int iColorUtilsCompanion = BufferChainOutputStream.ColorUtilsCompanion(bufferChainOutputStream);
        this.ToggleMessageCompanion.clear();
        this.ToggleMessageCompanion.put(z ? (byte) 1 : (byte) 0).putInt(iColorUtilsCompanion);
        WritableBuffer writableBufferColorUtils = this.IsEnabledMessage.ColorUtils(5);
        writableBufferColorUtils.IsEnabledMessageCompanion(this.ToggleMessageCompanion.array(), 0, this.ToggleMessageCompanion.position());
        if (iColorUtilsCompanion == 0) {
            this.ColorUtils = writableBufferColorUtils;
            return;
        }
        this.ArtificialStackFrames.IsEnabledMessageCompanion(writableBufferColorUtils, false, false, this.Messages_gKt - 1);
        this.Messages_gKt = 1;
        List list = bufferChainOutputStream.IsEnabledMessageCompanion;
        for (int i = 0; i < list.size() - 1; i++) {
            this.ArtificialStackFrames.IsEnabledMessageCompanion((WritableBuffer) list.get(i), false, false, 0);
        }
        this.ColorUtils = (WritableBuffer) list.get(list.size() - 1);
        this.WakelockPlusApi = iColorUtilsCompanion;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int ColorUtilsCompanion(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (inputStream instanceof Drainable) {
            return ((Drainable) inputStream).FlutterError(outputStream);
        }
        long jCopy = ByteStreams.copy(inputStream, outputStream);
        Preconditions.checkArgument(jCopy <= 2147483647L, "Message size overflow: %s", jCopy);
        return (int) jCopy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void FlutterError(byte[] bArr, int i, int i2) {
        while (i2 > 0) {
            WritableBuffer writableBuffer = this.ColorUtils;
            if (writableBuffer != null && writableBuffer.ColorUtils() == 0) {
                FlutterError(false, false);
            }
            if (this.ColorUtils == null) {
                this.ColorUtils = this.IsEnabledMessage.ColorUtils(i2);
            }
            int iMin = Math.min(i2, this.ColorUtils.ColorUtils());
            this.ColorUtils.IsEnabledMessageCompanion(bArr, i, iMin);
            i += iMin;
            i2 -= iMin;
        }
    }

    @Override // io.grpc.internal.Framer
    public final void ColorUtilsCompanion() {
        WritableBuffer writableBuffer = this.ColorUtils;
        if (writableBuffer == null || writableBuffer.IsEnabledMessageCompanion() <= 0) {
            return;
        }
        FlutterError(false, true);
    }

    private void FlutterError(boolean z, boolean z2) {
        WritableBuffer writableBuffer = this.ColorUtils;
        this.ColorUtils = null;
        this.ArtificialStackFrames.IsEnabledMessageCompanion(writableBuffer, z, z2, this.Messages_gKt);
        this.Messages_gKt = 0;
    }

    class OutputStreamAdapter extends OutputStream {
        private OutputStreamAdapter() {
        }

        /* synthetic */ OutputStreamAdapter(MessageFramer messageFramer, byte b) {
            this();
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            write(new byte[]{(byte) i}, 0, 1);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            MessageFramer.this.FlutterError(bArr, i, i2);
        }
    }

    final class BufferChainOutputStream extends OutputStream {
        private WritableBuffer ColorUtils;
        private final List<WritableBuffer> IsEnabledMessageCompanion;

        private BufferChainOutputStream() {
            this.IsEnabledMessageCompanion = new ArrayList();
        }

        /* synthetic */ BufferChainOutputStream(MessageFramer messageFramer, byte b) {
            this();
        }

        static /* synthetic */ int ColorUtilsCompanion(BufferChainOutputStream bufferChainOutputStream) {
            Iterator<WritableBuffer> it = bufferChainOutputStream.IsEnabledMessageCompanion.iterator();
            int iIsEnabledMessageCompanion = 0;
            while (it.hasNext()) {
                iIsEnabledMessageCompanion += it.next().IsEnabledMessageCompanion();
            }
            return iIsEnabledMessageCompanion;
        }

        @Override // java.io.OutputStream
        public final void write(int i) throws IOException {
            WritableBuffer writableBuffer = this.ColorUtils;
            if (writableBuffer != null && writableBuffer.ColorUtils() > 0) {
                this.ColorUtils.FlutterError((byte) i);
            } else {
                write(new byte[]{(byte) i}, 0, 1);
            }
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr, int i, int i2) {
            if (this.ColorUtils == null) {
                WritableBuffer writableBufferColorUtils = MessageFramer.this.IsEnabledMessage.ColorUtils(i2);
                this.ColorUtils = writableBufferColorUtils;
                this.IsEnabledMessageCompanion.add(writableBufferColorUtils);
            }
            while (i2 > 0) {
                int iMin = Math.min(i2, this.ColorUtils.ColorUtils());
                if (iMin == 0) {
                    WritableBuffer writableBufferColorUtils2 = MessageFramer.this.IsEnabledMessage.ColorUtils(Math.max(i2, this.ColorUtils.IsEnabledMessageCompanion() * 2));
                    this.ColorUtils = writableBufferColorUtils2;
                    this.IsEnabledMessageCompanion.add(writableBufferColorUtils2);
                } else {
                    this.ColorUtils.IsEnabledMessageCompanion(bArr, i, iMin);
                    i += iMin;
                    i2 -= iMin;
                }
            }
        }
    }

    @Override // io.grpc.internal.Framer
    public final void ColorUtils() {
        if (this.ColorUtilsCompanion) {
            return;
        }
        this.ColorUtilsCompanion = true;
        WritableBuffer writableBuffer = this.ColorUtils;
        if (writableBuffer != null && writableBuffer.IsEnabledMessageCompanion() == 0 && this.ColorUtils != null) {
            this.ColorUtils = null;
        }
        FlutterError(true, true);
    }

    @Override // io.grpc.internal.Framer
    public final /* synthetic */ Framer IsEnabledMessageCompanion(Compressor compressor) {
        this.FlutterError = (Compressor) Preconditions.checkNotNull(compressor, "Can't pass an empty compressor");
        return this;
    }

    @Override // io.grpc.internal.Framer
    public final /* bridge */ /* synthetic */ Framer FlutterError(boolean z) {
        this.WakelockPlusApiCompanion = z;
        return this;
    }

    @Override // io.grpc.internal.Framer
    public final boolean IsEnabledMessage() {
        return this.ColorUtilsCompanion;
    }
}

package androidx.emoji2.text.flatbuffer;

import java.io.IOException;
import java.io.InputStream;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes6.dex */
public class FlatBufferBuilder {
    boolean ColorUtils;
    ByteBufferFactory ColorUtilsCompanion;
    ByteBuffer FlutterError;
    boolean IsEnabledMessage;
    int IsEnabledMessageCompanion;
    boolean Messages_gKt;
    final Utf8 ToggleMessage;
    int ToggleMessageCompanion;
    int WakelockPlusApi;
    int WakelockPlusApiCodec;
    int WakelockPlusApiCompanion;
    int[] WakelockPlusApiCompanionExternalSyntheticLambda0;
    int[] WakelockPlusApiCompanioncodec2;

    public static abstract class ByteBufferFactory {
        public abstract ByteBuffer ColorUtils(int i);
    }

    private FlatBufferBuilder(int i, ByteBufferFactory byteBufferFactory, Utf8 utf8) {
        this.IsEnabledMessageCompanion = 1;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
        this.WakelockPlusApiCodec = 0;
        this.Messages_gKt = false;
        this.IsEnabledMessage = false;
        this.WakelockPlusApiCompanioncodec2 = new int[16];
        this.WakelockPlusApi = 0;
        this.WakelockPlusApiCompanion = 0;
        this.ColorUtils = false;
        this.ColorUtilsCompanion = byteBufferFactory;
        ByteBuffer byteBufferColorUtils = byteBufferFactory.ColorUtils(1024);
        this.FlutterError = byteBufferColorUtils;
        this.ToggleMessage = utf8;
        this.ToggleMessageCompanion = byteBufferColorUtils.capacity();
    }

    private FlatBufferBuilder(byte b) {
        this(1024, HeapByteBufferFactory.ColorUtils, Utf8.ColorUtils());
    }

    public FlatBufferBuilder() {
        this((byte) 0);
    }

    public static final class HeapByteBufferFactory extends ByteBufferFactory {
        public static final HeapByteBufferFactory ColorUtils = new HeapByteBufferFactory();

        @Override // androidx.emoji2.text.flatbuffer.FlatBufferBuilder.ByteBufferFactory
        public final ByteBuffer ColorUtils(int i) {
            return ByteBuffer.allocate(i).order(ByteOrder.LITTLE_ENDIAN);
        }
    }

    static class ByteBufferBackedInputStream extends InputStream {
        ByteBuffer ColorUtils;

        @Override // java.io.InputStream
        public int read() throws IOException {
            try {
                return this.ColorUtils.get() & 255;
            } catch (BufferUnderflowException unused) {
                return -1;
            }
        }
    }
}

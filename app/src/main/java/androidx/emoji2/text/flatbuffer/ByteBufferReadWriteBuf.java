package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public class ByteBufferReadWriteBuf implements ReadWriteBuf {
    private final ByteBuffer FlutterError;

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public final byte ColorUtils(int i) {
        return this.FlutterError.get(i);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public final short WakelockPlusApiCompanion(int i) {
        return this.FlutterError.getShort(i);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public final int ColorUtilsCompanion(int i) {
        return this.FlutterError.getInt(i);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public final long IsEnabledMessageCompanion(int i) {
        return this.FlutterError.getLong(i);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public final float FlutterError(int i) {
        return this.FlutterError.getFloat(i);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public final double IsEnabledMessage(int i) {
        return this.FlutterError.getDouble(i);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public final String ColorUtils(int i, int i2) {
        return Utf8Safe.FlutterError(this.FlutterError, i, i2);
    }
}

package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.ByteString;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.InvalidMarkException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
final class NioByteString extends ByteString.LeafByteString {
    private final ByteBuffer IsEnabledMessageCompanion;

    NioByteString(ByteBuffer byteBuffer) {
        Internal.FlutterError(byteBuffer, "buffer");
        this.IsEnabledMessageCompanion = byteBuffer.slice().order(ByteOrder.nativeOrder());
    }

    private Object writeReplace() {
        ByteBuffer byteBufferSlice = this.IsEnabledMessageCompanion.slice();
        int iRemaining = byteBufferSlice.remaining();
        ByteString.ColorUtils(0, iRemaining, byteBufferSlice.remaining());
        byte[] bArr = new byte[iRemaining];
        byteBufferSlice.get(bArr);
        return new ByteString.LiteralByteString(bArr);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("NioByteString instances are not to be serialized directly");
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    public final byte FlutterError(int i) {
        try {
            return this.IsEnabledMessageCompanion.get(i);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw e;
        } catch (IndexOutOfBoundsException e2) {
            throw new ArrayIndexOutOfBoundsException(e2.getMessage());
        }
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    public final byte IsEnabledMessage(int i) {
        return FlutterError(i);
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    public final int Messages_gKt() {
        return this.IsEnabledMessageCompanion.remaining();
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    public final ByteString IsEnabledMessage(int i, int i2) {
        try {
            if (i < this.IsEnabledMessageCompanion.position() || i2 > this.IsEnabledMessageCompanion.limit() || i > i2) {
                throw new IllegalArgumentException(String.format("Invalid indices [%d, %d]", Integer.valueOf(i), Integer.valueOf(i2)));
            }
            ByteBuffer byteBufferSlice = this.IsEnabledMessageCompanion.slice();
            byteBufferSlice.position(i - this.IsEnabledMessageCompanion.position());
            byteBufferSlice.limit(i2 - this.IsEnabledMessageCompanion.position());
            return new NioByteString(byteBufferSlice);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw e;
        } catch (IndexOutOfBoundsException e2) {
            throw new ArrayIndexOutOfBoundsException(e2.getMessage());
        }
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    protected final void ColorUtilsCompanion(byte[] bArr, int i, int i2, int i3) {
        ByteBuffer byteBufferSlice = this.IsEnabledMessageCompanion.slice();
        byteBufferSlice.position(i);
        byteBufferSlice.get(bArr, i2, i3);
    }

    @Override // androidx.datastore.preferences.protobuf.ByteString.LeafByteString
    final boolean FlutterError(ByteString byteString, int i, int i2) {
        return IsEnabledMessage(0, i2).equals(byteString.IsEnabledMessage(i, i2 + i));
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    final void FlutterError(ByteOutput byteOutput) throws IOException {
        byteOutput.ColorUtils(this.IsEnabledMessageCompanion.slice());
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    public final ByteBuffer ColorUtils() {
        return this.IsEnabledMessageCompanion.asReadOnlyBuffer();
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    protected final String ColorUtils(Charset charset) {
        byte[] bArrWakelockPlusApiCompanion;
        int length;
        int iArrayOffset;
        if (this.IsEnabledMessageCompanion.hasArray()) {
            bArrWakelockPlusApiCompanion = this.IsEnabledMessageCompanion.array();
            iArrayOffset = this.IsEnabledMessageCompanion.arrayOffset() + this.IsEnabledMessageCompanion.position();
            length = this.IsEnabledMessageCompanion.remaining();
        } else {
            bArrWakelockPlusApiCompanion = WakelockPlusApiCompanion();
            length = bArrWakelockPlusApiCompanion.length;
            iArrayOffset = 0;
        }
        return new String(bArrWakelockPlusApiCompanion, iArrayOffset, length, charset);
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    public final boolean ColorUtilsCompanion() {
        return Utf8.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    protected final int FlutterError(int i, int i2, int i3) {
        return Utf8.IsEnabledMessageCompanion(i, this.IsEnabledMessageCompanion, i2, i3 + i2);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString)) {
            return false;
        }
        ByteString byteString = (ByteString) obj;
        if (this.IsEnabledMessageCompanion.remaining() != byteString.Messages_gKt()) {
            return false;
        }
        if (this.IsEnabledMessageCompanion.remaining() == 0) {
            return true;
        }
        if (obj instanceof NioByteString) {
            return this.IsEnabledMessageCompanion.equals(((NioByteString) obj).IsEnabledMessageCompanion);
        }
        if (obj instanceof RopeByteString) {
            return obj.equals(this);
        }
        return this.IsEnabledMessageCompanion.equals(byteString.ColorUtils());
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    protected final int IsEnabledMessageCompanion(int i, int i2, int i3) {
        for (int i4 = i2; i4 < i2 + i3; i4++) {
            i = (i * 31) + this.IsEnabledMessageCompanion.get(i4);
        }
        return i;
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.NioByteString$1 */
    class AnonymousClass1 extends InputStream {
        private final ByteBuffer IsEnabledMessageCompanion;

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public void mark(int i) {
            this.IsEnabledMessageCompanion.mark();
        }

        @Override // java.io.InputStream
        public void reset() throws IOException {
            try {
                this.IsEnabledMessageCompanion.reset();
            } catch (InvalidMarkException e) {
                throw new IOException(e);
            }
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.IsEnabledMessageCompanion.remaining();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.IsEnabledMessageCompanion.hasRemaining()) {
                return this.IsEnabledMessageCompanion.get() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            if (!this.IsEnabledMessageCompanion.hasRemaining()) {
                return -1;
            }
            int iMin = Math.min(i2, this.IsEnabledMessageCompanion.remaining());
            this.IsEnabledMessageCompanion.get(bArr, i, iMin);
            return iMin;
        }
    }

    @Override // androidx.content.preferences.protobuf.ByteString
    public final CodedInputStream FlutterError() {
        return CodedInputStream.IsEnabledMessage(this.IsEnabledMessageCompanion);
    }
}

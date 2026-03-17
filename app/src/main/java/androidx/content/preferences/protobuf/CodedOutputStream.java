package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.Utf8;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CodedOutputStream extends ByteOutput {
    private static final Logger FlutterError = Logger.getLogger(CodedOutputStream.class.getName());
    private static final boolean IsEnabledMessage = UnsafeUtil.ColorUtilsCompanion();
    CodedOutputStreamWriter ColorUtilsCompanion;
    boolean IsEnabledMessageCompanion;

    public static int ColorUtils() {
        return 8;
    }

    public static int ColorUtilsCompanion() {
        return 1;
    }

    public static long ColorUtilsCompanion(long j) {
        return (j << 1) ^ (j >> 63);
    }

    public static int CoroutineDebuggingKt(int i) {
        return (i << 1) ^ (i >> 31);
    }

    public static int FlutterError() {
        return 4;
    }

    public static int FlutterError(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public static int IsEnabledMessage() {
        return 8;
    }

    public static int ToggleMessage() {
        return 8;
    }

    public static int WakelockPlusApi() {
        return 4;
    }

    public static int WakelockPlusApiCompanion() {
        return 4;
    }

    static int WakelockPlusApiCompanion(int i) {
        if (i > 4096) {
            return 4096;
        }
        return i;
    }

    public static int WakelockPlusApiCompanionExternalSyntheticLambda0(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public abstract void ColorUtils(int i, long j) throws IOException;

    public abstract void ColorUtils(String str) throws IOException;

    public abstract void ColorUtilsCompanion(int i, ByteString byteString) throws IOException;

    public abstract void ColorUtilsCompanion(int i, MessageLite messageLite) throws IOException;

    public abstract void ColorUtilsCompanion(int i, String str) throws IOException;

    public abstract void FlutterError(byte b) throws IOException;

    public abstract void FlutterError(int i, int i2) throws IOException;

    public abstract void FlutterError(int i, long j) throws IOException;

    public abstract void FlutterError(int i, MessageLite messageLite) throws IOException;

    public abstract void ICustomTabsCallback(int i) throws IOException;

    public abstract void ICustomTabsCallbackDefault(int i) throws IOException;

    abstract void IsEnabledMessage(int i, MessageLite messageLite, Schema schema) throws IOException;

    public abstract void IsEnabledMessage(int i, boolean z) throws IOException;

    public abstract void IsEnabledMessage(long j) throws IOException;

    public abstract void IsEnabledMessageCompanion(int i, ByteString byteString) throws IOException;

    public abstract void IsEnabledMessageCompanion(ByteString byteString) throws IOException;

    public abstract void IsEnabledMessageCompanion(MessageLite messageLite) throws IOException;

    abstract void IsEnabledMessageCompanion(byte[] bArr, int i) throws IOException;

    public abstract void Messages_gKt() throws IOException;

    public abstract void Messages_gKt(int i, int i2) throws IOException;

    public abstract void ToggleMessage(int i, int i2) throws IOException;

    public abstract void ToggleMessage(long j) throws IOException;

    public abstract int ToggleMessageCompanion();

    public abstract void WakelockPlusApiCompanion(int i, int i2) throws IOException;

    public abstract void _CREATION(int i) throws IOException;

    /* synthetic */ CodedOutputStream(byte b) {
        this();
    }

    public static CodedOutputStream IsEnabledMessageCompanion(OutputStream outputStream, int i) {
        return new OutputStreamEncoder(outputStream, i);
    }

    public static CodedOutputStream IsEnabledMessage(byte[] bArr) {
        return new ArrayEncoder(bArr, 0, bArr.length);
    }

    private CodedOutputStream() {
    }

    public static int WakelockPlusApiCompanioncodec2(int i) {
        return WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(i, 0));
    }

    public static int WakelockPlusApi(int i) {
        if (i >= 0) {
            return WakelockPlusApiCompanionExternalSyntheticLambda0(i);
        }
        return 10;
    }

    public static int ArtificialStackFrames(int i) {
        return WakelockPlusApiCompanionExternalSyntheticLambda0((i << 1) ^ (i >> 31));
    }

    public static int ColorUtils(long j) {
        return FlutterError(j);
    }

    public static int IsEnabledMessageCompanion(long j) {
        return FlutterError((j << 1) ^ (j >> 63));
    }

    public static int IsEnabledMessageCompanion(String str) {
        int length;
        try {
            length = Utf8.IsEnabledMessageCompanion(str);
        } catch (Utf8.UnpairedSurrogateException unused) {
            length = str.getBytes(Internal.IsEnabledMessage).length;
        }
        return WakelockPlusApiCompanionExternalSyntheticLambda0(length) + length;
    }

    public static int ColorUtilsCompanion(LazyFieldLite lazyFieldLite) {
        int iFlutterError = lazyFieldLite.FlutterError();
        return WakelockPlusApiCompanionExternalSyntheticLambda0(iFlutterError) + iFlutterError;
    }

    public static int IsEnabledMessage(ByteString byteString) {
        int iMessages_gKt = byteString.Messages_gKt();
        return WakelockPlusApiCompanionExternalSyntheticLambda0(iMessages_gKt) + iMessages_gKt;
    }

    public static int FlutterError(byte[] bArr) {
        int length = bArr.length;
        return WakelockPlusApiCompanionExternalSyntheticLambda0(length) + length;
    }

    public static int ColorUtils(MessageLite messageLite) {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = messageLite.WakelockPlusApiCompanionExternalSyntheticLambda0();
        return WakelockPlusApiCompanionExternalSyntheticLambda0(iWakelockPlusApiCompanionExternalSyntheticLambda0) + iWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    static int ColorUtils(MessageLite messageLite, Schema schema) {
        int iColorUtilsCompanion = ((AbstractMessageLite) messageLite).ColorUtilsCompanion(schema);
        return WakelockPlusApiCompanionExternalSyntheticLambda0(iColorUtilsCompanion) + iColorUtilsCompanion;
    }

    static int ToggleMessageCompanion(int i) {
        return WakelockPlusApiCompanionExternalSyntheticLambda0(i) + i;
    }

    public static class OutOfSpaceException extends IOException {
        OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        public OutOfSpaceException(String str) {
            StringBuilder sb = new StringBuilder("CodedOutputStream was writing to a flat byte array and ran out of space.: ");
            sb.append(str);
            super(sb.toString());
        }

        OutOfSpaceException(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        public OutOfSpaceException(String str, Throwable th) {
            StringBuilder sb = new StringBuilder("CodedOutputStream was writing to a flat byte array and ran out of space.: ");
            sb.append(str);
            super(sb.toString(), th);
        }
    }

    final void IsEnabledMessage(String str, Utf8.UnpairedSurrogateException unpairedSurrogateException) throws IOException {
        FlutterError.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) unpairedSurrogateException);
        byte[] bytes = str.getBytes(Internal.IsEnabledMessage);
        try {
            ICustomTabsCallbackDefault(bytes.length);
            ColorUtilsCompanion(bytes, 0, bytes.length);
        } catch (OutOfSpaceException e) {
            throw e;
        } catch (IndexOutOfBoundsException e2) {
            throw new OutOfSpaceException(e2);
        }
    }

    @Deprecated
    public static int FlutterError(MessageLite messageLite) {
        return messageLite.WakelockPlusApiCompanionExternalSyntheticLambda0();
    }

    @Deprecated
    public static int Messages_gKt(int i) {
        return WakelockPlusApiCompanionExternalSyntheticLambda0(i);
    }

    static class ArrayEncoder extends CodedOutputStream {
        private final int ColorUtils;
        private final byte[] FlutterError;
        private final int IsEnabledMessage;
        private int ToggleMessage;

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public void Messages_gKt() {
        }

        ArrayEncoder(byte[] bArr, int i, int i2) {
            super((byte) 0);
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            if (((bArr.length - i2) | i2) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i2)));
            }
            this.FlutterError = bArr;
            this.ColorUtils = 0;
            this.ToggleMessage = 0;
            this.IsEnabledMessage = i2;
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void WakelockPlusApiCompanion(int i, int i2) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, i2));
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessageCompanion(ByteString byteString) throws IOException {
            ICustomTabsCallbackDefault(byteString.Messages_gKt());
            byteString.FlutterError(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessageCompanion(byte[] bArr, int i) throws IOException {
            ICustomTabsCallbackDefault(i);
            IsEnabledMessage(bArr, 0, i);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessageCompanion(MessageLite messageLite) throws IOException {
            ICustomTabsCallbackDefault(messageLite.WakelockPlusApiCompanionExternalSyntheticLambda0());
            messageLite.ColorUtils(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void FlutterError(byte b) throws IOException {
            try {
                byte[] bArr = this.FlutterError;
                int i = this.ToggleMessage;
                this.ToggleMessage = i + 1;
                bArr[i] = b;
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.ToggleMessage), Integer.valueOf(this.IsEnabledMessage), 1), e);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ICustomTabsCallback(int i) throws IOException {
            if (i >= 0) {
                ICustomTabsCallbackDefault(i);
            } else {
                ToggleMessage(i);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ICustomTabsCallbackDefault(int i) throws IOException {
            if (CodedOutputStream.IsEnabledMessage && !Android.ColorUtilsCompanion()) {
                int i2 = this.IsEnabledMessage;
                int i3 = this.ToggleMessage;
                if (i2 - i3 >= 5) {
                    if ((i & (-128)) == 0) {
                        byte[] bArr = this.FlutterError;
                        this.ToggleMessage = i3 + 1;
                        UnsafeUtil.IsEnabledMessageCompanion(bArr, i3, (byte) i);
                        return;
                    }
                    byte[] bArr2 = this.FlutterError;
                    this.ToggleMessage = i3 + 1;
                    UnsafeUtil.IsEnabledMessageCompanion(bArr2, i3, (byte) (i | 128));
                    int i4 = i >>> 7;
                    if ((i4 & (-128)) == 0) {
                        byte[] bArr3 = this.FlutterError;
                        int i5 = this.ToggleMessage;
                        this.ToggleMessage = i5 + 1;
                        UnsafeUtil.IsEnabledMessageCompanion(bArr3, i5, (byte) i4);
                        return;
                    }
                    byte[] bArr4 = this.FlutterError;
                    int i6 = this.ToggleMessage;
                    this.ToggleMessage = i6 + 1;
                    UnsafeUtil.IsEnabledMessageCompanion(bArr4, i6, (byte) (i4 | 128));
                    int i7 = i >>> 14;
                    if ((i7 & (-128)) == 0) {
                        byte[] bArr5 = this.FlutterError;
                        int i8 = this.ToggleMessage;
                        this.ToggleMessage = i8 + 1;
                        UnsafeUtil.IsEnabledMessageCompanion(bArr5, i8, (byte) i7);
                        return;
                    }
                    byte[] bArr6 = this.FlutterError;
                    int i9 = this.ToggleMessage;
                    this.ToggleMessage = i9 + 1;
                    UnsafeUtil.IsEnabledMessageCompanion(bArr6, i9, (byte) (i7 | 128));
                    int i10 = i >>> 21;
                    if ((i10 & (-128)) == 0) {
                        byte[] bArr7 = this.FlutterError;
                        int i11 = this.ToggleMessage;
                        this.ToggleMessage = i11 + 1;
                        UnsafeUtil.IsEnabledMessageCompanion(bArr7, i11, (byte) i10);
                        return;
                    }
                    byte[] bArr8 = this.FlutterError;
                    int i12 = this.ToggleMessage;
                    this.ToggleMessage = i12 + 1;
                    UnsafeUtil.IsEnabledMessageCompanion(bArr8, i12, (byte) (i10 | 128));
                    byte[] bArr9 = this.FlutterError;
                    int i13 = this.ToggleMessage;
                    this.ToggleMessage = i13 + 1;
                    UnsafeUtil.IsEnabledMessageCompanion(bArr9, i13, (byte) (i >>> 28));
                    return;
                }
            }
            while ((i & (-128)) != 0) {
                try {
                    byte[] bArr10 = this.FlutterError;
                    int i14 = this.ToggleMessage;
                    this.ToggleMessage = i14 + 1;
                    bArr10[i14] = (byte) ((i & 127) | 128);
                    i >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.ToggleMessage), Integer.valueOf(this.IsEnabledMessage), 1), e);
                }
            }
            byte[] bArr11 = this.FlutterError;
            int i15 = this.ToggleMessage;
            this.ToggleMessage = i15 + 1;
            bArr11[i15] = (byte) i;
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void _CREATION(int i) throws IOException {
            try {
                byte[] bArr = this.FlutterError;
                int i2 = this.ToggleMessage;
                bArr[i2] = (byte) (i & 255);
                bArr[i2 + 1] = (byte) ((i >> 8) & 255);
                bArr[i2 + 2] = (byte) ((i >> 16) & 255);
                this.ToggleMessage = i2 + 4;
                bArr[i2 + 3] = (byte) ((i >> 24) & 255);
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.ToggleMessage), Integer.valueOf(this.IsEnabledMessage), 1), e);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ToggleMessage(long j) throws IOException {
            if (CodedOutputStream.IsEnabledMessage && this.IsEnabledMessage - this.ToggleMessage >= 10) {
                while ((j & (-128)) != 0) {
                    byte[] bArr = this.FlutterError;
                    int i = this.ToggleMessage;
                    this.ToggleMessage = i + 1;
                    UnsafeUtil.IsEnabledMessageCompanion(bArr, i, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
                byte[] bArr2 = this.FlutterError;
                int i2 = this.ToggleMessage;
                this.ToggleMessage = i2 + 1;
                UnsafeUtil.IsEnabledMessageCompanion(bArr2, i2, (byte) j);
                return;
            }
            while ((j & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.FlutterError;
                    int i3 = this.ToggleMessage;
                    this.ToggleMessage = i3 + 1;
                    bArr3[i3] = (byte) ((((int) j) & 127) | 128);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.ToggleMessage), Integer.valueOf(this.IsEnabledMessage), 1), e);
                }
            }
            byte[] bArr4 = this.FlutterError;
            int i4 = this.ToggleMessage;
            this.ToggleMessage = i4 + 1;
            bArr4[i4] = (byte) j;
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessage(long j) throws IOException {
            try {
                byte[] bArr = this.FlutterError;
                int i = this.ToggleMessage;
                bArr[i] = (byte) (((int) j) & 255);
                bArr[i + 1] = (byte) (((int) (j >> 8)) & 255);
                bArr[i + 2] = (byte) (((int) (j >> 16)) & 255);
                bArr[i + 3] = (byte) (((int) (j >> 24)) & 255);
                bArr[i + 4] = (byte) (((int) (j >> 32)) & 255);
                bArr[i + 5] = (byte) (((int) (j >> 40)) & 255);
                bArr[i + 6] = (byte) (((int) (j >> 48)) & 255);
                this.ToggleMessage = i + 8;
                bArr[i + 7] = (byte) (((int) (j >> 56)) & 255);
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.ToggleMessage), Integer.valueOf(this.IsEnabledMessage), 1), e);
            }
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void IsEnabledMessage(byte[] bArr, int i, int i2) throws IOException {
            try {
                System.arraycopy(bArr, i, this.FlutterError, this.ToggleMessage, i2);
                this.ToggleMessage += i2;
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.ToggleMessage), Integer.valueOf(this.IsEnabledMessage), Integer.valueOf(i2)), e);
            }
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void ColorUtilsCompanion(byte[] bArr, int i, int i2) throws IOException {
            IsEnabledMessage(bArr, i, i2);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtils(String str) throws IOException {
            int i = this.ToggleMessage;
            try {
                int iWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(str.length() * 3);
                int iWakelockPlusApiCompanionExternalSyntheticLambda02 = WakelockPlusApiCompanionExternalSyntheticLambda0(str.length());
                if (iWakelockPlusApiCompanionExternalSyntheticLambda02 == iWakelockPlusApiCompanionExternalSyntheticLambda0) {
                    int i2 = i + iWakelockPlusApiCompanionExternalSyntheticLambda02;
                    this.ToggleMessage = i2;
                    int iColorUtilsCompanion = Utf8.ColorUtilsCompanion(str, this.FlutterError, i2, this.IsEnabledMessage - i2);
                    this.ToggleMessage = i;
                    ICustomTabsCallbackDefault((iColorUtilsCompanion - i) - iWakelockPlusApiCompanionExternalSyntheticLambda02);
                    this.ToggleMessage = iColorUtilsCompanion;
                    return;
                }
                ICustomTabsCallbackDefault(Utf8.IsEnabledMessageCompanion(str));
                byte[] bArr = this.FlutterError;
                int i3 = this.ToggleMessage;
                this.ToggleMessage = Utf8.ColorUtilsCompanion(str, bArr, i3, this.IsEnabledMessage - i3);
            } catch (Utf8.UnpairedSurrogateException e) {
                this.ToggleMessage = i;
                IsEnabledMessage(str, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new OutOfSpaceException(e2);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessage(int i, boolean z) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 0));
            FlutterError(z ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtilsCompanion(int i, ByteString byteString) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 2));
            ICustomTabsCallbackDefault(byteString.Messages_gKt());
            byteString.FlutterError(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void FlutterError(int i, int i2) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 5));
            _CREATION(i2);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtils(int i, long j) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 1));
            IsEnabledMessage(j);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ToggleMessage(int i, int i2) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 0));
            if (i2 >= 0) {
                ICustomTabsCallbackDefault(i2);
            } else {
                ToggleMessage(i2);
            }
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void ColorUtils(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            try {
                byteBuffer.get(this.FlutterError, this.ToggleMessage, iRemaining);
                this.ToggleMessage += iRemaining;
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.ToggleMessage), Integer.valueOf(this.IsEnabledMessage), Integer.valueOf(iRemaining)), e);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtilsCompanion(int i, MessageLite messageLite) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 2));
            ICustomTabsCallbackDefault(messageLite.WakelockPlusApiCompanionExternalSyntheticLambda0());
            messageLite.ColorUtils(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        final void IsEnabledMessage(int i, MessageLite messageLite, Schema schema) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 2));
            ICustomTabsCallbackDefault(((AbstractMessageLite) messageLite).ColorUtilsCompanion(schema));
            schema.IsEnabledMessage(messageLite, this.ColorUtilsCompanion);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void FlutterError(int i, MessageLite messageLite) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(1, 3));
            WakelockPlusApiCompanion(2, 0);
            ICustomTabsCallbackDefault(i);
            ColorUtilsCompanion(3, messageLite);
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(1, 4));
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessageCompanion(int i, ByteString byteString) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(1, 3));
            WakelockPlusApiCompanion(2, 0);
            ICustomTabsCallbackDefault(i);
            ColorUtilsCompanion(3, byteString);
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(1, 4));
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtilsCompanion(int i, String str) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 2));
            ColorUtils(str);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void Messages_gKt(int i, int i2) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 0));
            ICustomTabsCallbackDefault(i2);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void FlutterError(int i, long j) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 0));
            ToggleMessage(j);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final int ToggleMessageCompanion() {
            return this.IsEnabledMessage - this.ToggleMessage;
        }

        public final int WakelockPlusApiCompanionExternalSyntheticLambda0() {
            return this.ToggleMessage - this.ColorUtils;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class HeapNioEncoder extends ArrayEncoder {
        private final ByteBuffer ColorUtils;
        private int FlutterError;

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream.ArrayEncoder, androidx.content.preferences.protobuf.CodedOutputStream
        public final void Messages_gKt() {
            this.ColorUtils.position(this.FlutterError + WakelockPlusApiCompanionExternalSyntheticLambda0());
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class SafeDirectNioEncoder extends CodedOutputStream {
        private final ByteBuffer ColorUtils;
        private final ByteBuffer FlutterError;

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void WakelockPlusApiCompanion(int i, int i2) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, i2));
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessageCompanion(MessageLite messageLite) throws IOException {
            ICustomTabsCallbackDefault(messageLite.WakelockPlusApiCompanionExternalSyntheticLambda0());
            messageLite.ColorUtils(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void FlutterError(byte b) throws IOException {
            try {
                this.ColorUtils.put(b);
            } catch (BufferOverflowException e) {
                throw new OutOfSpaceException(e);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessageCompanion(ByteString byteString) throws IOException {
            ICustomTabsCallbackDefault(byteString.Messages_gKt());
            byteString.FlutterError(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessageCompanion(byte[] bArr, int i) throws IOException {
            ICustomTabsCallbackDefault(i);
            IsEnabledMessage(bArr, 0, i);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ICustomTabsCallback(int i) throws IOException {
            if (i >= 0) {
                ICustomTabsCallbackDefault(i);
            } else {
                ToggleMessage(i);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ICustomTabsCallbackDefault(int i) throws IOException {
            while ((i & (-128)) != 0) {
                try {
                    this.ColorUtils.put((byte) ((i & 127) | 128));
                    i >>>= 7;
                } catch (BufferOverflowException e) {
                    throw new OutOfSpaceException(e);
                }
            }
            this.ColorUtils.put((byte) i);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void _CREATION(int i) throws IOException {
            try {
                this.ColorUtils.putInt(i);
            } catch (BufferOverflowException e) {
                throw new OutOfSpaceException(e);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ToggleMessage(long j) throws IOException {
            while (((-128) & j) != 0) {
                try {
                    this.ColorUtils.put((byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                } catch (BufferOverflowException e) {
                    throw new OutOfSpaceException(e);
                }
            }
            this.ColorUtils.put((byte) j);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessage(long j) throws IOException {
            try {
                this.ColorUtils.putLong(j);
            } catch (BufferOverflowException e) {
                throw new OutOfSpaceException(e);
            }
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void IsEnabledMessage(byte[] bArr, int i, int i2) throws IOException {
            try {
                this.ColorUtils.put(bArr, i, i2);
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(e);
            } catch (BufferOverflowException e2) {
                throw new OutOfSpaceException(e2);
            }
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void ColorUtilsCompanion(byte[] bArr, int i, int i2) throws IOException {
            IsEnabledMessage(bArr, i, i2);
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void ColorUtils(ByteBuffer byteBuffer) throws IOException {
            try {
                this.ColorUtils.put(byteBuffer);
            } catch (BufferOverflowException e) {
                throw new OutOfSpaceException(e);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtils(String str) throws IOException {
            int iPosition = this.ColorUtils.position();
            try {
                int iWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(str.length() * 3);
                int iWakelockPlusApiCompanionExternalSyntheticLambda02 = WakelockPlusApiCompanionExternalSyntheticLambda0(str.length());
                if (iWakelockPlusApiCompanionExternalSyntheticLambda02 == iWakelockPlusApiCompanionExternalSyntheticLambda0) {
                    int iPosition2 = this.ColorUtils.position() + iWakelockPlusApiCompanionExternalSyntheticLambda02;
                    this.ColorUtils.position(iPosition2);
                    try {
                        Utf8.ColorUtils(str, this.ColorUtils);
                        int iPosition3 = this.ColorUtils.position();
                        this.ColorUtils.position(iPosition);
                        ICustomTabsCallbackDefault(iPosition3 - iPosition2);
                        this.ColorUtils.position(iPosition3);
                        return;
                    } catch (IndexOutOfBoundsException e) {
                        throw new OutOfSpaceException(e);
                    }
                }
                ICustomTabsCallbackDefault(Utf8.IsEnabledMessageCompanion(str));
                try {
                    Utf8.ColorUtils(str, this.ColorUtils);
                } catch (IndexOutOfBoundsException e2) {
                    throw new OutOfSpaceException(e2);
                }
            } catch (Utf8.UnpairedSurrogateException e3) {
                this.ColorUtils.position(iPosition);
                IsEnabledMessage(str, e3);
            } catch (IllegalArgumentException e4) {
                throw new OutOfSpaceException(e4);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void Messages_gKt() {
            this.FlutterError.position(this.ColorUtils.position());
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final int ToggleMessageCompanion() {
            return this.ColorUtils.remaining();
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessage(int i, boolean z) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 0));
            try {
                this.ColorUtils.put(z ? (byte) 1 : (byte) 0);
            } catch (BufferOverflowException e) {
                throw new OutOfSpaceException(e);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtilsCompanion(int i, ByteString byteString) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 2));
            ICustomTabsCallbackDefault(byteString.Messages_gKt());
            byteString.FlutterError(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void FlutterError(int i, int i2) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 5));
            try {
                this.ColorUtils.putInt(i2);
            } catch (BufferOverflowException e) {
                throw new OutOfSpaceException(e);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtils(int i, long j) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 1));
            try {
                this.ColorUtils.putLong(j);
            } catch (BufferOverflowException e) {
                throw new OutOfSpaceException(e);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ToggleMessage(int i, int i2) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 0));
            if (i2 >= 0) {
                ICustomTabsCallbackDefault(i2);
            } else {
                ToggleMessage(i2);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtilsCompanion(int i, MessageLite messageLite) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 2));
            ICustomTabsCallbackDefault(messageLite.WakelockPlusApiCompanionExternalSyntheticLambda0());
            messageLite.ColorUtils(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        final void IsEnabledMessage(int i, MessageLite messageLite, Schema schema) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 2));
            ICustomTabsCallbackDefault(((AbstractMessageLite) messageLite).ColorUtilsCompanion(schema));
            schema.IsEnabledMessage(messageLite, this.ColorUtilsCompanion);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void FlutterError(int i, MessageLite messageLite) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(1, 3));
            WakelockPlusApiCompanion(2, 0);
            ICustomTabsCallbackDefault(i);
            ColorUtilsCompanion(3, messageLite);
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(1, 4));
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessageCompanion(int i, ByteString byteString) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(1, 3));
            WakelockPlusApiCompanion(2, 0);
            ICustomTabsCallbackDefault(i);
            ColorUtilsCompanion(3, byteString);
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(1, 4));
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtilsCompanion(int i, String str) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 2));
            ColorUtils(str);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void Messages_gKt(int i, int i2) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 0));
            ICustomTabsCallbackDefault(i2);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void FlutterError(int i, long j) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 0));
            ToggleMessage(j);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class UnsafeDirectNioEncoder extends CodedOutputStream {
        private final long ColorUtils;
        private final ByteBuffer FlutterError;
        private final long IsEnabledMessage;
        private long ToggleMessage;
        private final long ToggleMessageCompanion;
        private final ByteBuffer WakelockPlusApiCompanion;

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void WakelockPlusApiCompanion(int i, int i2) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, i2));
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessageCompanion(MessageLite messageLite) throws IOException {
            ICustomTabsCallbackDefault(messageLite.WakelockPlusApiCompanionExternalSyntheticLambda0());
            messageLite.ColorUtils(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void FlutterError(byte b) throws IOException {
            long j = this.ToggleMessage;
            if (j >= this.IsEnabledMessage) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(j), Long.valueOf(this.IsEnabledMessage), 1));
            }
            this.ToggleMessage = 1 + j;
            UnsafeUtil.ColorUtilsCompanion(j, b);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessageCompanion(ByteString byteString) throws IOException {
            ICustomTabsCallbackDefault(byteString.Messages_gKt());
            byteString.FlutterError(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessageCompanion(byte[] bArr, int i) throws IOException {
            ICustomTabsCallbackDefault(i);
            IsEnabledMessage(bArr, 0, i);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ICustomTabsCallback(int i) throws IOException {
            if (i >= 0) {
                ICustomTabsCallbackDefault(i);
            } else {
                ToggleMessage(i);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ICustomTabsCallbackDefault(int i) throws IOException {
            if (this.ToggleMessage <= this.ToggleMessageCompanion) {
                while ((i & (-128)) != 0) {
                    long j = this.ToggleMessage;
                    this.ToggleMessage = j + 1;
                    UnsafeUtil.ColorUtilsCompanion(j, (byte) ((i & 127) | 128));
                    i >>>= 7;
                }
                long j2 = this.ToggleMessage;
                this.ToggleMessage = 1 + j2;
                UnsafeUtil.ColorUtilsCompanion(j2, (byte) i);
                return;
            }
            while (true) {
                long j3 = this.ToggleMessage;
                if (j3 >= this.IsEnabledMessage) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(j3), Long.valueOf(this.IsEnabledMessage), 1));
                }
                if ((i & (-128)) == 0) {
                    this.ToggleMessage = 1 + j3;
                    UnsafeUtil.ColorUtilsCompanion(j3, (byte) i);
                    return;
                } else {
                    this.ToggleMessage = j3 + 1;
                    UnsafeUtil.ColorUtilsCompanion(j3, (byte) ((i & 127) | 128));
                    i >>>= 7;
                }
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ToggleMessage(long j) throws IOException {
            if (this.ToggleMessage <= this.ToggleMessageCompanion) {
                while ((j & (-128)) != 0) {
                    long j2 = this.ToggleMessage;
                    this.ToggleMessage = j2 + 1;
                    UnsafeUtil.ColorUtilsCompanion(j2, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
                long j3 = this.ToggleMessage;
                this.ToggleMessage = 1 + j3;
                UnsafeUtil.ColorUtilsCompanion(j3, (byte) j);
                return;
            }
            while (true) {
                long j4 = this.ToggleMessage;
                if (j4 >= this.IsEnabledMessage) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(j4), Long.valueOf(this.IsEnabledMessage), 1));
                }
                if ((j & (-128)) == 0) {
                    this.ToggleMessage = 1 + j4;
                    UnsafeUtil.ColorUtilsCompanion(j4, (byte) j);
                    return;
                } else {
                    this.ToggleMessage = j4 + 1;
                    UnsafeUtil.ColorUtilsCompanion(j4, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
            }
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void IsEnabledMessage(byte[] bArr, int i, int i2) throws IOException {
            if (bArr != null && i >= 0 && i2 >= 0 && bArr.length - i2 >= i) {
                long j = this.IsEnabledMessage;
                long j2 = i2;
                long j3 = this.ToggleMessage;
                if (j - j2 >= j3) {
                    UnsafeUtil.IsEnabledMessageCompanion(bArr, i, j3, j2);
                    this.ToggleMessage += j2;
                    return;
                }
            }
            if (bArr != null) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.ToggleMessage), Long.valueOf(this.IsEnabledMessage), Integer.valueOf(i2)));
            }
            throw new NullPointerException("value");
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void ColorUtilsCompanion(byte[] bArr, int i, int i2) throws IOException {
            IsEnabledMessage(bArr, i, i2);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtils(String str) throws IOException {
            long j = this.ToggleMessage;
            try {
                int iWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(str.length() * 3);
                int iWakelockPlusApiCompanionExternalSyntheticLambda02 = WakelockPlusApiCompanionExternalSyntheticLambda0(str.length());
                if (iWakelockPlusApiCompanionExternalSyntheticLambda02 != iWakelockPlusApiCompanionExternalSyntheticLambda0) {
                    int iIsEnabledMessageCompanion = Utf8.IsEnabledMessageCompanion(str);
                    ICustomTabsCallbackDefault(iIsEnabledMessageCompanion);
                    this.FlutterError.position((int) (this.ToggleMessage - this.ColorUtils));
                    Utf8.ColorUtils(str, this.FlutterError);
                    this.ToggleMessage += (long) iIsEnabledMessageCompanion;
                    return;
                }
                int i = ((int) (this.ToggleMessage - this.ColorUtils)) + iWakelockPlusApiCompanionExternalSyntheticLambda02;
                this.FlutterError.position(i);
                Utf8.ColorUtils(str, this.FlutterError);
                int iPosition = this.FlutterError.position() - i;
                ICustomTabsCallbackDefault(iPosition);
                this.ToggleMessage += (long) iPosition;
            } catch (Utf8.UnpairedSurrogateException e) {
                this.ToggleMessage = j;
                this.FlutterError.position((int) (j - this.ColorUtils));
                IsEnabledMessage(str, e);
            } catch (IllegalArgumentException e2) {
                throw new OutOfSpaceException(e2);
            } catch (IndexOutOfBoundsException e3) {
                throw new OutOfSpaceException(e3);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void Messages_gKt() {
            this.WakelockPlusApiCompanion.position((int) (this.ToggleMessage - this.ColorUtils));
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessage(int i, boolean z) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 0));
            FlutterError(z ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtilsCompanion(int i, ByteString byteString) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 2));
            ICustomTabsCallbackDefault(byteString.Messages_gKt());
            byteString.FlutterError(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void _CREATION(int i) throws IOException {
            this.FlutterError.putInt((int) (this.ToggleMessage - this.ColorUtils), i);
            this.ToggleMessage += 4;
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void FlutterError(int i, int i2) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 5));
            _CREATION(i2);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessage(long j) throws IOException {
            this.FlutterError.putLong((int) (this.ToggleMessage - this.ColorUtils), j);
            this.ToggleMessage += 8;
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtils(int i, long j) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 1));
            IsEnabledMessage(j);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ToggleMessage(int i, int i2) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 0));
            if (i2 >= 0) {
                ICustomTabsCallbackDefault(i2);
            } else {
                ToggleMessage(i2);
            }
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void ColorUtils(ByteBuffer byteBuffer) throws IOException {
            try {
                int iRemaining = byteBuffer.remaining();
                this.FlutterError.position((int) (this.ToggleMessage - this.ColorUtils));
                this.FlutterError.put(byteBuffer);
                this.ToggleMessage += (long) iRemaining;
            } catch (BufferOverflowException e) {
                throw new OutOfSpaceException(e);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtilsCompanion(int i, MessageLite messageLite) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 2));
            ICustomTabsCallbackDefault(messageLite.WakelockPlusApiCompanionExternalSyntheticLambda0());
            messageLite.ColorUtils(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        final void IsEnabledMessage(int i, MessageLite messageLite, Schema schema) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 2));
            ICustomTabsCallbackDefault(((AbstractMessageLite) messageLite).ColorUtilsCompanion(schema));
            schema.IsEnabledMessage(messageLite, this.ColorUtilsCompanion);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void FlutterError(int i, MessageLite messageLite) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(1, 3));
            WakelockPlusApiCompanion(2, 0);
            ICustomTabsCallbackDefault(i);
            ColorUtilsCompanion(3, messageLite);
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(1, 4));
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessageCompanion(int i, ByteString byteString) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(1, 3));
            WakelockPlusApiCompanion(2, 0);
            ICustomTabsCallbackDefault(i);
            ColorUtilsCompanion(3, byteString);
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(1, 4));
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtilsCompanion(int i, String str) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 2));
            ColorUtils(str);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void Messages_gKt(int i, int i2) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 0));
            ICustomTabsCallbackDefault(i2);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void FlutterError(int i, long j) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 0));
            ToggleMessage(j);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final int ToggleMessageCompanion() {
            return (int) (this.IsEnabledMessage - this.ToggleMessage);
        }
    }

    static abstract class AbstractBufferedEncoder extends CodedOutputStream {
        final byte[] ColorUtils;
        int FlutterError;
        final int IsEnabledMessage;
        int ToggleMessageCompanion;

        AbstractBufferedEncoder(int i) {
            super((byte) 0);
            if (i < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            int iMax = Math.max(i, 20);
            this.ColorUtils = new byte[iMax];
            this.IsEnabledMessage = iMax;
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final int ToggleMessageCompanion() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }

        final void ICustomTabsService(int i) {
            if (CodedOutputStream.IsEnabledMessage) {
                long j = this.FlutterError;
                while ((i & (-128)) != 0) {
                    byte[] bArr = this.ColorUtils;
                    int i2 = this.FlutterError;
                    this.FlutterError = i2 + 1;
                    UnsafeUtil.IsEnabledMessageCompanion(bArr, i2, (byte) ((i & 127) | 128));
                    i >>>= 7;
                }
                byte[] bArr2 = this.ColorUtils;
                int i3 = this.FlutterError;
                this.FlutterError = i3 + 1;
                UnsafeUtil.IsEnabledMessageCompanion(bArr2, i3, (byte) i);
                this.ToggleMessageCompanion += (int) (((long) this.FlutterError) - j);
                return;
            }
            while ((i & (-128)) != 0) {
                byte[] bArr3 = this.ColorUtils;
                int i4 = this.FlutterError;
                this.FlutterError = i4 + 1;
                bArr3[i4] = (byte) ((i & 127) | 128);
                this.ToggleMessageCompanion++;
                i >>>= 7;
            }
            byte[] bArr4 = this.ColorUtils;
            int i5 = this.FlutterError;
            this.FlutterError = i5 + 1;
            bArr4[i5] = (byte) i;
            this.ToggleMessageCompanion++;
        }

        final void Messages_gKt(long j) {
            if (CodedOutputStream.IsEnabledMessage) {
                long j2 = this.FlutterError;
                while ((j & (-128)) != 0) {
                    byte[] bArr = this.ColorUtils;
                    int i = this.FlutterError;
                    this.FlutterError = i + 1;
                    UnsafeUtil.IsEnabledMessageCompanion(bArr, i, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
                byte[] bArr2 = this.ColorUtils;
                int i2 = this.FlutterError;
                this.FlutterError = i2 + 1;
                UnsafeUtil.IsEnabledMessageCompanion(bArr2, i2, (byte) j);
                this.ToggleMessageCompanion += (int) (((long) this.FlutterError) - j2);
                return;
            }
            while ((j & (-128)) != 0) {
                byte[] bArr3 = this.ColorUtils;
                int i3 = this.FlutterError;
                this.FlutterError = i3 + 1;
                bArr3[i3] = (byte) ((((int) j) & 127) | 128);
                this.ToggleMessageCompanion++;
                j >>>= 7;
            }
            byte[] bArr4 = this.ColorUtils;
            int i4 = this.FlutterError;
            this.FlutterError = i4 + 1;
            bArr4[i4] = (byte) j;
            this.ToggleMessageCompanion++;
        }

        final void _BOUNDARY(int i) {
            byte[] bArr = this.ColorUtils;
            int i2 = this.FlutterError;
            bArr[i2] = (byte) (i & 255);
            bArr[i2 + 1] = (byte) ((i >> 8) & 255);
            bArr[i2 + 2] = (byte) ((i >> 16) & 255);
            this.FlutterError = i2 + 4;
            bArr[i2 + 3] = (byte) ((i >> 24) & 255);
            this.ToggleMessageCompanion += 4;
        }

        final void WakelockPlusApiCompanion(long j) {
            byte[] bArr = this.ColorUtils;
            int i = this.FlutterError;
            bArr[i] = (byte) (j & 255);
            bArr[i + 1] = (byte) ((j >> 8) & 255);
            bArr[i + 2] = (byte) ((j >> 16) & 255);
            bArr[i + 3] = (byte) (255 & (j >> 24));
            bArr[i + 4] = (byte) (((int) (j >> 32)) & 255);
            bArr[i + 5] = (byte) (((int) (j >> 40)) & 255);
            bArr[i + 6] = (byte) (((int) (j >> 48)) & 255);
            this.FlutterError = i + 8;
            bArr[i + 7] = (byte) (((int) (j >> 56)) & 255);
            this.ToggleMessageCompanion += 8;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class ByteOutputEncoder extends AbstractBufferedEncoder {
        private final ByteOutput WakelockPlusApiCompanion;

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void WakelockPlusApiCompanion(int i, int i2) throws IOException {
            int iColorUtils = WireFormat.ColorUtils(i, i2);
            ICustomTabsCallbackStubProxy(5);
            ICustomTabsService(iColorUtils);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ToggleMessage(int i, int i2) throws IOException {
            ICustomTabsCallbackStubProxy(20);
            ICustomTabsService(WireFormat.ColorUtils(i, 0));
            if (i2 >= 0) {
                ICustomTabsService(i2);
            } else {
                Messages_gKt(i2);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void Messages_gKt(int i, int i2) throws IOException {
            ICustomTabsCallbackStubProxy(20);
            ICustomTabsService(WireFormat.ColorUtils(i, 0));
            ICustomTabsService(i2);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void FlutterError(int i, int i2) throws IOException {
            ICustomTabsCallbackStubProxy(14);
            ICustomTabsService(WireFormat.ColorUtils(i, 5));
            _BOUNDARY(i2);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void FlutterError(int i, long j) throws IOException {
            ICustomTabsCallbackStubProxy(20);
            ICustomTabsService(WireFormat.ColorUtils(i, 0));
            Messages_gKt(j);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtils(int i, long j) throws IOException {
            ICustomTabsCallbackStubProxy(18);
            ICustomTabsService(WireFormat.ColorUtils(i, 1));
            WakelockPlusApiCompanion(j);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessage(int i, boolean z) throws IOException {
            ICustomTabsCallbackStubProxy(11);
            ICustomTabsService(WireFormat.ColorUtils(i, 0));
            byte b = z ? (byte) 1 : (byte) 0;
            byte[] bArr = this.ColorUtils;
            int i2 = this.FlutterError;
            this.FlutterError = i2 + 1;
            bArr[i2] = b;
            this.ToggleMessageCompanion++;
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessageCompanion(ByteString byteString) throws IOException {
            int iMessages_gKt = byteString.Messages_gKt();
            ICustomTabsCallbackStubProxy(5);
            ICustomTabsService(iMessages_gKt);
            byteString.FlutterError(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessageCompanion(MessageLite messageLite) throws IOException {
            int iWakelockPlusApiCompanionExternalSyntheticLambda0 = messageLite.WakelockPlusApiCompanionExternalSyntheticLambda0();
            ICustomTabsCallbackStubProxy(5);
            ICustomTabsService(iWakelockPlusApiCompanionExternalSyntheticLambda0);
            messageLite.ColorUtils(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void FlutterError(byte b) throws IOException {
            if (this.FlutterError == this.IsEnabledMessage) {
                this.WakelockPlusApiCompanion.IsEnabledMessage(this.ColorUtils, 0, this.FlutterError);
                this.FlutterError = 0;
            }
            byte[] bArr = this.ColorUtils;
            int i = this.FlutterError;
            this.FlutterError = i + 1;
            bArr[i] = b;
            this.ToggleMessageCompanion++;
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ICustomTabsCallbackDefault(int i) throws IOException {
            ICustomTabsCallbackStubProxy(5);
            ICustomTabsService(i);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void _CREATION(int i) throws IOException {
            ICustomTabsCallbackStubProxy(4);
            _BOUNDARY(i);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ToggleMessage(long j) throws IOException {
            ICustomTabsCallbackStubProxy(10);
            Messages_gKt(j);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessage(long j) throws IOException {
            ICustomTabsCallbackStubProxy(8);
            WakelockPlusApiCompanion(j);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtils(String str) throws IOException {
            int length = str.length() * 3;
            int iWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(length);
            int i = iWakelockPlusApiCompanionExternalSyntheticLambda0 + length;
            if (i > this.IsEnabledMessage) {
                byte[] bArr = new byte[length];
                int iColorUtilsCompanion = Utf8.ColorUtilsCompanion(str, bArr, 0, length);
                ICustomTabsCallbackStubProxy(5);
                ICustomTabsService(iColorUtilsCompanion);
                Messages_gKt();
                this.WakelockPlusApiCompanion.ColorUtilsCompanion(bArr, 0, iColorUtilsCompanion);
                this.ToggleMessageCompanion += iColorUtilsCompanion;
                return;
            }
            if (i > this.IsEnabledMessage - this.FlutterError) {
                this.WakelockPlusApiCompanion.IsEnabledMessage(this.ColorUtils, 0, this.FlutterError);
                this.FlutterError = 0;
            }
            int i2 = this.FlutterError;
            try {
                int iWakelockPlusApiCompanionExternalSyntheticLambda02 = WakelockPlusApiCompanionExternalSyntheticLambda0(str.length());
                if (iWakelockPlusApiCompanionExternalSyntheticLambda02 == iWakelockPlusApiCompanionExternalSyntheticLambda0) {
                    this.FlutterError = i2 + iWakelockPlusApiCompanionExternalSyntheticLambda02;
                    int iColorUtilsCompanion2 = Utf8.ColorUtilsCompanion(str, this.ColorUtils, this.FlutterError, this.IsEnabledMessage - this.FlutterError);
                    this.FlutterError = i2;
                    int i3 = (iColorUtilsCompanion2 - i2) - iWakelockPlusApiCompanionExternalSyntheticLambda02;
                    ICustomTabsService(i3);
                    this.FlutterError = iColorUtilsCompanion2;
                    this.ToggleMessageCompanion += i3;
                    return;
                }
                int iIsEnabledMessageCompanion = Utf8.IsEnabledMessageCompanion(str);
                ICustomTabsService(iIsEnabledMessageCompanion);
                this.FlutterError = Utf8.ColorUtilsCompanion(str, this.ColorUtils, this.FlutterError, iIsEnabledMessageCompanion);
                this.ToggleMessageCompanion += iIsEnabledMessageCompanion;
            } catch (Utf8.UnpairedSurrogateException e) {
                this.ToggleMessageCompanion -= this.FlutterError - i2;
                this.FlutterError = i2;
                IsEnabledMessage(str, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new OutOfSpaceException(e2);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void Messages_gKt() throws IOException {
            if (this.FlutterError > 0) {
                this.WakelockPlusApiCompanion.IsEnabledMessage(this.ColorUtils, 0, this.FlutterError);
                this.FlutterError = 0;
            }
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void IsEnabledMessage(byte[] bArr, int i, int i2) throws IOException {
            Messages_gKt();
            this.WakelockPlusApiCompanion.IsEnabledMessage(bArr, i, i2);
            this.ToggleMessageCompanion += i2;
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void ColorUtilsCompanion(byte[] bArr, int i, int i2) throws IOException {
            Messages_gKt();
            this.WakelockPlusApiCompanion.ColorUtilsCompanion(bArr, i, i2);
            this.ToggleMessageCompanion += i2;
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void ColorUtils(ByteBuffer byteBuffer) throws IOException {
            Messages_gKt();
            int iRemaining = byteBuffer.remaining();
            this.WakelockPlusApiCompanion.ColorUtils(byteBuffer);
            this.ToggleMessageCompanion += iRemaining;
        }

        private void ICustomTabsCallbackStubProxy(int i) throws IOException {
            if (this.IsEnabledMessage - this.FlutterError < i) {
                this.WakelockPlusApiCompanion.IsEnabledMessage(this.ColorUtils, 0, this.FlutterError);
                this.FlutterError = 0;
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessageCompanion(byte[] bArr, int i) throws IOException {
            ICustomTabsCallbackStubProxy(5);
            ICustomTabsService(i);
            Messages_gKt();
            this.WakelockPlusApiCompanion.IsEnabledMessage(bArr, 0, i);
            this.ToggleMessageCompanion += i;
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtilsCompanion(int i, ByteString byteString) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 2));
            ICustomTabsCallbackDefault(byteString.Messages_gKt());
            byteString.FlutterError(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ICustomTabsCallback(int i) throws IOException {
            if (i >= 0) {
                ICustomTabsCallbackStubProxy(5);
                ICustomTabsService(i);
            } else {
                ICustomTabsCallbackStubProxy(10);
                Messages_gKt(i);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtilsCompanion(int i, MessageLite messageLite) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 2));
            ICustomTabsCallbackDefault(messageLite.WakelockPlusApiCompanionExternalSyntheticLambda0());
            messageLite.ColorUtils(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        final void IsEnabledMessage(int i, MessageLite messageLite, Schema schema) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 2));
            ICustomTabsCallbackDefault(((AbstractMessageLite) messageLite).ColorUtilsCompanion(schema));
            schema.IsEnabledMessage(messageLite, this.ColorUtilsCompanion);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void FlutterError(int i, MessageLite messageLite) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(1, 3));
            ICustomTabsCallbackStubProxy(20);
            ICustomTabsService(WireFormat.ColorUtils(2, 0));
            ICustomTabsService(i);
            ColorUtilsCompanion(3, messageLite);
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(1, 4));
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessageCompanion(int i, ByteString byteString) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(1, 3));
            ICustomTabsCallbackStubProxy(20);
            ICustomTabsService(WireFormat.ColorUtils(2, 0));
            ICustomTabsService(i);
            ColorUtilsCompanion(3, byteString);
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(1, 4));
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtilsCompanion(int i, String str) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 2));
            ColorUtils(str);
        }
    }

    public static int FlutterError(int i) {
        return WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(i, 0)) + 1;
    }

    static final class OutputStreamEncoder extends AbstractBufferedEncoder {
        private final OutputStream Messages_gKt;

        OutputStreamEncoder(OutputStream outputStream, int i) {
            super(i);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.Messages_gKt = outputStream;
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void WakelockPlusApiCompanion(int i, int i2) throws IOException {
            int iColorUtils = WireFormat.ColorUtils(i, i2);
            ICustomTabsCallbackStubProxy(5);
            ICustomTabsService(iColorUtils);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ToggleMessage(int i, int i2) throws IOException {
            ICustomTabsCallbackStubProxy(20);
            ICustomTabsService(WireFormat.ColorUtils(i, 0));
            if (i2 >= 0) {
                ICustomTabsService(i2);
            } else {
                Messages_gKt(i2);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void Messages_gKt(int i, int i2) throws IOException {
            ICustomTabsCallbackStubProxy(20);
            ICustomTabsService(WireFormat.ColorUtils(i, 0));
            ICustomTabsService(i2);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void FlutterError(int i, int i2) throws IOException {
            ICustomTabsCallbackStubProxy(14);
            ICustomTabsService(WireFormat.ColorUtils(i, 5));
            _BOUNDARY(i2);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void FlutterError(int i, long j) throws IOException {
            ICustomTabsCallbackStubProxy(20);
            ICustomTabsService(WireFormat.ColorUtils(i, 0));
            Messages_gKt(j);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtils(int i, long j) throws IOException {
            ICustomTabsCallbackStubProxy(18);
            ICustomTabsService(WireFormat.ColorUtils(i, 1));
            WakelockPlusApiCompanion(j);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessage(int i, boolean z) throws IOException {
            ICustomTabsCallbackStubProxy(11);
            ICustomTabsService(WireFormat.ColorUtils(i, 0));
            byte b = z ? (byte) 1 : (byte) 0;
            byte[] bArr = this.ColorUtils;
            int i2 = this.FlutterError;
            this.FlutterError = i2 + 1;
            bArr[i2] = b;
            this.ToggleMessageCompanion++;
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessageCompanion(ByteString byteString) throws IOException {
            int iMessages_gKt = byteString.Messages_gKt();
            ICustomTabsCallbackStubProxy(5);
            ICustomTabsService(iMessages_gKt);
            byteString.FlutterError(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessageCompanion(MessageLite messageLite) throws IOException {
            int iWakelockPlusApiCompanionExternalSyntheticLambda0 = messageLite.WakelockPlusApiCompanionExternalSyntheticLambda0();
            ICustomTabsCallbackStubProxy(5);
            ICustomTabsService(iWakelockPlusApiCompanionExternalSyntheticLambda0);
            messageLite.ColorUtils(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void FlutterError(byte b) throws IOException {
            if (this.FlutterError == this.IsEnabledMessage) {
                this.Messages_gKt.write(this.ColorUtils, 0, this.FlutterError);
                this.FlutterError = 0;
            }
            byte[] bArr = this.ColorUtils;
            int i = this.FlutterError;
            this.FlutterError = i + 1;
            bArr[i] = b;
            this.ToggleMessageCompanion++;
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ICustomTabsCallbackDefault(int i) throws IOException {
            ICustomTabsCallbackStubProxy(5);
            ICustomTabsService(i);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void _CREATION(int i) throws IOException {
            ICustomTabsCallbackStubProxy(4);
            _BOUNDARY(i);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ToggleMessage(long j) throws IOException {
            ICustomTabsCallbackStubProxy(10);
            Messages_gKt(j);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessage(long j) throws IOException {
            ICustomTabsCallbackStubProxy(8);
            WakelockPlusApiCompanion(j);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtils(String str) throws IOException {
            int iIsEnabledMessageCompanion;
            try {
                int length = str.length() * 3;
                int iWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(length);
                int i = iWakelockPlusApiCompanionExternalSyntheticLambda0 + length;
                if (i > this.IsEnabledMessage) {
                    byte[] bArr = new byte[length];
                    int iColorUtilsCompanion = Utf8.ColorUtilsCompanion(str, bArr, 0, length);
                    ICustomTabsCallbackStubProxy(5);
                    ICustomTabsService(iColorUtilsCompanion);
                    IsEnabledMessage(bArr, 0, iColorUtilsCompanion);
                    return;
                }
                if (i > this.IsEnabledMessage - this.FlutterError) {
                    this.Messages_gKt.write(this.ColorUtils, 0, this.FlutterError);
                    this.FlutterError = 0;
                }
                int iWakelockPlusApiCompanionExternalSyntheticLambda02 = WakelockPlusApiCompanionExternalSyntheticLambda0(str.length());
                int i2 = this.FlutterError;
                try {
                    if (iWakelockPlusApiCompanionExternalSyntheticLambda02 == iWakelockPlusApiCompanionExternalSyntheticLambda0) {
                        this.FlutterError = i2 + iWakelockPlusApiCompanionExternalSyntheticLambda02;
                        int iColorUtilsCompanion2 = Utf8.ColorUtilsCompanion(str, this.ColorUtils, this.FlutterError, this.IsEnabledMessage - this.FlutterError);
                        this.FlutterError = i2;
                        iIsEnabledMessageCompanion = (iColorUtilsCompanion2 - i2) - iWakelockPlusApiCompanionExternalSyntheticLambda02;
                        ICustomTabsService(iIsEnabledMessageCompanion);
                        this.FlutterError = iColorUtilsCompanion2;
                    } else {
                        iIsEnabledMessageCompanion = Utf8.IsEnabledMessageCompanion(str);
                        ICustomTabsService(iIsEnabledMessageCompanion);
                        this.FlutterError = Utf8.ColorUtilsCompanion(str, this.ColorUtils, this.FlutterError, iIsEnabledMessageCompanion);
                    }
                    this.ToggleMessageCompanion += iIsEnabledMessageCompanion;
                } catch (Utf8.UnpairedSurrogateException e) {
                    this.ToggleMessageCompanion -= this.FlutterError - i2;
                    this.FlutterError = i2;
                    throw e;
                } catch (ArrayIndexOutOfBoundsException e2) {
                    throw new OutOfSpaceException(e2);
                }
            } catch (Utf8.UnpairedSurrogateException e3) {
                IsEnabledMessage(str, e3);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void Messages_gKt() throws IOException {
            if (this.FlutterError > 0) {
                this.Messages_gKt.write(this.ColorUtils, 0, this.FlutterError);
                this.FlutterError = 0;
            }
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void IsEnabledMessage(byte[] bArr, int i, int i2) throws IOException {
            if (this.IsEnabledMessage - this.FlutterError >= i2) {
                System.arraycopy(bArr, i, this.ColorUtils, this.FlutterError, i2);
                this.FlutterError += i2;
            } else {
                int i3 = this.IsEnabledMessage - this.FlutterError;
                System.arraycopy(bArr, i, this.ColorUtils, this.FlutterError, i3);
                int i4 = i + i3;
                i2 -= i3;
                this.FlutterError = this.IsEnabledMessage;
                this.ToggleMessageCompanion += i3;
                this.Messages_gKt.write(this.ColorUtils, 0, this.FlutterError);
                this.FlutterError = 0;
                if (i2 <= this.IsEnabledMessage) {
                    System.arraycopy(bArr, i4, this.ColorUtils, 0, i2);
                    this.FlutterError = i2;
                } else {
                    this.Messages_gKt.write(bArr, i4, i2);
                }
            }
            this.ToggleMessageCompanion += i2;
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void ColorUtilsCompanion(byte[] bArr, int i, int i2) throws IOException {
            IsEnabledMessage(bArr, i, i2);
        }

        private void ICustomTabsCallbackStubProxy(int i) throws IOException {
            if (this.IsEnabledMessage - this.FlutterError < i) {
                this.Messages_gKt.write(this.ColorUtils, 0, this.FlutterError);
                this.FlutterError = 0;
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessageCompanion(byte[] bArr, int i) throws IOException {
            ICustomTabsCallbackStubProxy(5);
            ICustomTabsService(i);
            IsEnabledMessage(bArr, 0, i);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtilsCompanion(int i, ByteString byteString) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 2));
            ICustomTabsCallbackDefault(byteString.Messages_gKt());
            byteString.FlutterError(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ICustomTabsCallback(int i) throws IOException {
            if (i >= 0) {
                ICustomTabsCallbackStubProxy(5);
                ICustomTabsService(i);
            } else {
                ICustomTabsCallbackStubProxy(10);
                Messages_gKt(i);
            }
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void ColorUtils(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            if (this.IsEnabledMessage - this.FlutterError >= iRemaining) {
                byteBuffer.get(this.ColorUtils, this.FlutterError, iRemaining);
                this.FlutterError += iRemaining;
                this.ToggleMessageCompanion += iRemaining;
                return;
            }
            int i = this.IsEnabledMessage - this.FlutterError;
            byteBuffer.get(this.ColorUtils, this.FlutterError, i);
            int i2 = iRemaining - i;
            this.FlutterError = this.IsEnabledMessage;
            this.ToggleMessageCompanion += i;
            this.Messages_gKt.write(this.ColorUtils, 0, this.FlutterError);
            this.FlutterError = 0;
            while (i2 > this.IsEnabledMessage) {
                byteBuffer.get(this.ColorUtils, 0, this.IsEnabledMessage);
                this.Messages_gKt.write(this.ColorUtils, 0, this.IsEnabledMessage);
                i2 -= this.IsEnabledMessage;
                this.ToggleMessageCompanion += this.IsEnabledMessage;
            }
            byteBuffer.get(this.ColorUtils, 0, i2);
            this.FlutterError = i2;
            this.ToggleMessageCompanion += i2;
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtilsCompanion(int i, MessageLite messageLite) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 2));
            ICustomTabsCallbackDefault(messageLite.WakelockPlusApiCompanionExternalSyntheticLambda0());
            messageLite.ColorUtils(this);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        final void IsEnabledMessage(int i, MessageLite messageLite, Schema schema) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 2));
            ICustomTabsCallbackDefault(((AbstractMessageLite) messageLite).ColorUtilsCompanion(schema));
            schema.IsEnabledMessage(messageLite, this.ColorUtilsCompanion);
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void FlutterError(int i, MessageLite messageLite) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(1, 3));
            ICustomTabsCallbackStubProxy(20);
            ICustomTabsService(WireFormat.ColorUtils(2, 0));
            ICustomTabsService(i);
            ColorUtilsCompanion(3, messageLite);
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(1, 4));
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void IsEnabledMessageCompanion(int i, ByteString byteString) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(1, 3));
            ICustomTabsCallbackStubProxy(20);
            ICustomTabsService(WireFormat.ColorUtils(2, 0));
            ICustomTabsService(i);
            ColorUtilsCompanion(3, byteString);
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(1, 4));
        }

        @Override // androidx.content.preferences.protobuf.CodedOutputStream
        public final void ColorUtilsCompanion(int i, String str) throws IOException {
            ICustomTabsCallbackDefault(WireFormat.ColorUtils(i, 2));
            ColorUtils(str);
        }
    }

    public static int ColorUtils(int i, ByteString byteString) {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(i, 0));
        int iMessages_gKt = byteString.Messages_gKt();
        return iWakelockPlusApiCompanionExternalSyntheticLambda0 + WakelockPlusApiCompanionExternalSyntheticLambda0(iMessages_gKt) + iMessages_gKt;
    }

    public static int ColorUtils(int i) {
        return WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(i, 0)) + 8;
    }

    public static int IsEnabledMessageCompanion(int i, int i2) {
        return WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(i, 0)) + (i2 >= 0 ? WakelockPlusApiCompanionExternalSyntheticLambda0(i2) : 10);
    }

    public static int ColorUtilsCompanion(int i) {
        if (i >= 0) {
            return WakelockPlusApiCompanionExternalSyntheticLambda0(i);
        }
        return 10;
    }

    public static int IsEnabledMessageCompanion(int i) {
        return WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(i, 0)) + 4;
    }

    public static int IsEnabledMessage(int i) {
        return WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(i, 0)) + 8;
    }

    public static int ToggleMessage(int i) {
        return WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(i, 0)) + 4;
    }

    @Deprecated
    static int IsEnabledMessageCompanion(int i, MessageLite messageLite, Schema schema) {
        return (WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(i, 0)) * 2) + ((AbstractMessageLite) messageLite).ColorUtilsCompanion(schema);
    }

    public static int ColorUtilsCompanion(int i, int i2) {
        return WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(i, 0)) + (i2 >= 0 ? WakelockPlusApiCompanionExternalSyntheticLambda0(i2) : 10);
    }

    public static int ColorUtilsCompanion(int i, long j) {
        return WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(i, 0)) + FlutterError(j);
    }

    public static int IsEnabledMessage(int i, LazyFieldLite lazyFieldLite) {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = (WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(1, 0)) * 2) + WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(2, 0)) + WakelockPlusApiCompanionExternalSyntheticLambda0(i);
        int iWakelockPlusApiCompanionExternalSyntheticLambda02 = WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(3, 0));
        int iFlutterError = lazyFieldLite.FlutterError();
        return iWakelockPlusApiCompanionExternalSyntheticLambda0 + iWakelockPlusApiCompanionExternalSyntheticLambda02 + WakelockPlusApiCompanionExternalSyntheticLambda0(iFlutterError) + iFlutterError;
    }

    public static int ColorUtilsCompanion(int i, LazyFieldLite lazyFieldLite) {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(i, 0));
        int iFlutterError = lazyFieldLite.FlutterError();
        return iWakelockPlusApiCompanionExternalSyntheticLambda0 + WakelockPlusApiCompanionExternalSyntheticLambda0(iFlutterError) + iFlutterError;
    }

    public static int IsEnabledMessage(int i, MessageLite messageLite) {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = (WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(1, 0)) * 2) + WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(2, 0)) + WakelockPlusApiCompanionExternalSyntheticLambda0(i);
        int iWakelockPlusApiCompanionExternalSyntheticLambda02 = WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(3, 0));
        int iWakelockPlusApiCompanionExternalSyntheticLambda03 = messageLite.WakelockPlusApiCompanionExternalSyntheticLambda0();
        return iWakelockPlusApiCompanionExternalSyntheticLambda0 + iWakelockPlusApiCompanionExternalSyntheticLambda02 + WakelockPlusApiCompanionExternalSyntheticLambda0(iWakelockPlusApiCompanionExternalSyntheticLambda03) + iWakelockPlusApiCompanionExternalSyntheticLambda03;
    }

    static int ColorUtilsCompanion(int i, MessageLite messageLite, Schema schema) {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(i, 0));
        int iColorUtilsCompanion = ((AbstractMessageLite) messageLite).ColorUtilsCompanion(schema);
        return iWakelockPlusApiCompanionExternalSyntheticLambda0 + WakelockPlusApiCompanionExternalSyntheticLambda0(iColorUtilsCompanion) + iColorUtilsCompanion;
    }

    public static int FlutterError(int i, ByteString byteString) {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = (WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(1, 0)) * 2) + WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(2, 0)) + WakelockPlusApiCompanionExternalSyntheticLambda0(i);
        int iWakelockPlusApiCompanionExternalSyntheticLambda02 = WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(3, 0));
        int iMessages_gKt = byteString.Messages_gKt();
        return iWakelockPlusApiCompanionExternalSyntheticLambda0 + iWakelockPlusApiCompanionExternalSyntheticLambda02 + WakelockPlusApiCompanionExternalSyntheticLambda0(iMessages_gKt) + iMessages_gKt;
    }

    public static int WakelockPlusApiCodec(int i) {
        return WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(i, 0)) + 4;
    }

    public static int WakelockPlusApiCompanionExternalSyntheticLambda1(int i) {
        return WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(i, 0)) + 8;
    }

    public static int IsEnabledMessage(int i, int i2) {
        return WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(i, 0)) + WakelockPlusApiCompanionExternalSyntheticLambda0((i2 << 1) ^ (i2 >> 31));
    }

    public static int IsEnabledMessage(int i, long j) {
        return WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(i, 0)) + FlutterError((j << 1) ^ (j >> 63));
    }

    public static int IsEnabledMessage(int i, String str) {
        return WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(i, 0)) + IsEnabledMessageCompanion(str);
    }

    public static int ColorUtils(int i, int i2) {
        return WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(i, 0)) + WakelockPlusApiCompanionExternalSyntheticLambda0(i2);
    }

    public static int IsEnabledMessageCompanion(int i, long j) {
        return WakelockPlusApiCompanionExternalSyntheticLambda0(WireFormat.ColorUtils(i, 0)) + FlutterError(j);
    }
}

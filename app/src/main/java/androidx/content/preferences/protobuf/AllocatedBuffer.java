package androidx.content.preferences.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
abstract class AllocatedBuffer {
    public abstract int ColorUtils();

    public abstract AllocatedBuffer ColorUtilsCompanion(int i);

    public abstract boolean ColorUtilsCompanion();

    public abstract int FlutterError();

    public abstract byte[] IsEnabledMessage();

    public abstract boolean IsEnabledMessageCompanion();

    public abstract ByteBuffer ToggleMessageCompanion();

    public abstract int WakelockPlusApi();

    AllocatedBuffer() {
    }

    public static AllocatedBuffer IsEnabledMessage(byte[] bArr) {
        return new AnonymousClass2(bArr, 0, bArr.length);
    }

    public static AllocatedBuffer ColorUtils(byte[] bArr, int i, int i2) {
        if (i < 0 || i2 < 0 || i + i2 > bArr.length) {
            throw new IndexOutOfBoundsException(String.format("bytes.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
        }
        return new AnonymousClass2(bArr, i, i2);
    }

    public static AllocatedBuffer IsEnabledMessage(final ByteBuffer byteBuffer) {
        Internal.FlutterError(byteBuffer, "buffer");
        return new AllocatedBuffer() { // from class: androidx.datastore.preferences.protobuf.AllocatedBuffer.1
            @Override // androidx.content.preferences.protobuf.AllocatedBuffer
            public final boolean IsEnabledMessageCompanion() {
                return true;
            }

            @Override // androidx.content.preferences.protobuf.AllocatedBuffer
            public final boolean ColorUtilsCompanion() {
                return byteBuffer.hasArray();
            }

            @Override // androidx.content.preferences.protobuf.AllocatedBuffer
            public final byte[] IsEnabledMessage() {
                return byteBuffer.array();
            }

            @Override // androidx.content.preferences.protobuf.AllocatedBuffer
            public final int FlutterError() {
                return byteBuffer.arrayOffset();
            }

            @Override // androidx.content.preferences.protobuf.AllocatedBuffer
            public final int WakelockPlusApi() {
                return byteBuffer.position();
            }

            @Override // androidx.content.preferences.protobuf.AllocatedBuffer
            public final AllocatedBuffer ColorUtilsCompanion(int i) {
                byteBuffer.position(i);
                return this;
            }

            @Override // androidx.content.preferences.protobuf.AllocatedBuffer
            public final int ColorUtils() {
                return byteBuffer.limit();
            }

            @Override // androidx.content.preferences.protobuf.AllocatedBuffer
            public final ByteBuffer ToggleMessageCompanion() {
                return byteBuffer;
            }
        };
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.AllocatedBuffer$2, reason: invalid class name */
    static final class AnonymousClass2 extends AllocatedBuffer {
        final /* synthetic */ byte[] ColorUtils;
        final /* synthetic */ int ColorUtilsCompanion;
        final /* synthetic */ int FlutterError;
        private int IsEnabledMessageCompanion;

        @Override // androidx.content.preferences.protobuf.AllocatedBuffer
        public final boolean ColorUtilsCompanion() {
            return true;
        }

        @Override // androidx.content.preferences.protobuf.AllocatedBuffer
        public final boolean IsEnabledMessageCompanion() {
            return false;
        }

        AnonymousClass2(byte[] bArr, int i, int i2) {
            this.ColorUtils = bArr;
            this.FlutterError = i;
            this.ColorUtilsCompanion = i2;
        }

        @Override // androidx.content.preferences.protobuf.AllocatedBuffer
        public final ByteBuffer ToggleMessageCompanion() {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.content.preferences.protobuf.AllocatedBuffer
        public final AllocatedBuffer ColorUtilsCompanion(int i) {
            if (i >= 0 && i <= this.ColorUtilsCompanion) {
                this.IsEnabledMessageCompanion = i;
                return this;
            }
            StringBuilder sb = new StringBuilder("Invalid position: ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }

        @Override // androidx.content.preferences.protobuf.AllocatedBuffer
        public final int WakelockPlusApi() {
            return this.IsEnabledMessageCompanion;
        }

        @Override // androidx.content.preferences.protobuf.AllocatedBuffer
        public final int ColorUtils() {
            return this.ColorUtilsCompanion;
        }

        @Override // androidx.content.preferences.protobuf.AllocatedBuffer
        public final int FlutterError() {
            return this.FlutterError;
        }

        @Override // androidx.content.preferences.protobuf.AllocatedBuffer
        public final byte[] IsEnabledMessage() {
            return this.ColorUtils;
        }
    }
}

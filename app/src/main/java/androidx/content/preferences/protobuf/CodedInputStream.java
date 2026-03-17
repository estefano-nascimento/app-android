package androidx.content.preferences.protobuf;

import com.google.common.base.Ascii;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CodedInputStream {
    private boolean ColorUtils;
    int ColorUtilsCompanion;
    int FlutterError;
    CodedInputStreamReader IsEnabledMessage;
    int IsEnabledMessageCompanion;

    public static int ColorUtils(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }

    public static long ColorUtils(long j) {
        return (j >>> 1) ^ (-(1 & j));
    }

    abstract long ArtificialStackFrames() throws IOException;

    public abstract boolean ColorUtils() throws IOException;

    public abstract ByteString ColorUtilsCompanion() throws IOException;

    public abstract boolean ColorUtilsCompanion(int i) throws IOException;

    public abstract int CoroutineDebuggingKt() throws IOException;

    public abstract void FlutterError(int i);

    public abstract boolean FlutterError() throws IOException;

    public abstract String ICustomTabsCallback() throws IOException;

    public abstract String ICustomTabsCallbackDefault() throws IOException;

    public abstract long ICustomTabsCallbackStub() throws IOException;

    public abstract double IsEnabledMessage() throws IOException;

    public abstract void IsEnabledMessage(int i) throws InvalidProtocolBufferException;

    public abstract int IsEnabledMessageCompanion();

    public abstract int IsEnabledMessageCompanion(int i) throws InvalidProtocolBufferException;

    public abstract int Messages_gKt() throws IOException;

    public abstract float ToggleMessage() throws IOException;

    public abstract int ToggleMessageCompanion() throws IOException;

    public abstract long WakelockPlusApi() throws IOException;

    public abstract int WakelockPlusApiCodec() throws IOException;

    public abstract int WakelockPlusApiCompanion() throws IOException;

    public abstract long WakelockPlusApiCompanionExternalSyntheticLambda0() throws IOException;

    public abstract int WakelockPlusApiCompanionExternalSyntheticLambda1() throws IOException;

    public abstract long WakelockPlusApiCompanioncodec2() throws IOException;

    public abstract int _BOUNDARY() throws IOException;

    public abstract long _CREATION() throws IOException;

    /* synthetic */ CodedInputStream(byte b) {
        this();
    }

    public static CodedInputStream ColorUtilsCompanion(byte[] bArr) {
        int length = bArr.length;
        return FlutterError(bArr, 0, 0, false);
    }

    public static CodedInputStream ColorUtils(byte[] bArr, int i, int i2) {
        return FlutterError(bArr, i, i2, false);
    }

    static CodedInputStream FlutterError(byte[] bArr, int i, int i2, boolean z) {
        ArrayDecoder arrayDecoder = new ArrayDecoder(bArr, i, i2, z, (byte) 0);
        try {
            arrayDecoder.IsEnabledMessageCompanion(i2);
            return arrayDecoder;
        } catch (InvalidProtocolBufferException e) {
            throw new IllegalArgumentException(e);
        }
    }

    static CodedInputStream IsEnabledMessage(ByteBuffer byteBuffer) {
        boolean z = true;
        if (byteBuffer.hasArray()) {
            return FlutterError(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), true);
        }
        byte b = 0;
        if (byteBuffer.isDirect() && UnsafeDirectNioDecoder.ICustomTabsCallback_Parcel()) {
            return new UnsafeDirectNioDecoder(byteBuffer, z, b);
        }
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.duplicate().get(bArr);
        return FlutterError(bArr, 0, iRemaining, true);
    }

    private CodedInputStream() {
        this.IsEnabledMessageCompanion = 100;
        this.FlutterError = Integer.MAX_VALUE;
        this.ColorUtils = false;
    }

    static final class ArrayDecoder extends CodedInputStream {
        private final byte[] ColorUtils;
        private final boolean Messages_gKt;
        private int ToggleMessage;
        private int ToggleMessageCompanion;
        private boolean WakelockPlusApi;
        private int WakelockPlusApiCompanion;
        private int WakelockPlusApiCompanionExternalSyntheticLambda0;
        private int WakelockPlusApiCompanionExternalSyntheticLambda1;
        private int WakelockPlusApiCompanioncodec2;

        /* synthetic */ ArrayDecoder(byte[] bArr, int i, int i2, boolean z, byte b) {
            this(bArr, i, i2, z);
        }

        private ArrayDecoder(byte[] bArr, int i, int i2, boolean z) {
            super((byte) 0);
            this.ToggleMessage = Integer.MAX_VALUE;
            this.ColorUtils = bArr;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 + i;
            this.WakelockPlusApiCompanioncodec2 = i;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i;
            this.Messages_gKt = z;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final void IsEnabledMessage(int i) throws InvalidProtocolBufferException {
            if (this.ToggleMessageCompanion != 0) {
                throw InvalidProtocolBufferException.ColorUtils();
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final boolean ColorUtilsCompanion(int i) throws IOException {
            int i_BOUNDARY;
            int iFlutterError = WireFormat.FlutterError(i);
            int i2 = 0;
            if (iFlutterError == 0) {
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 - this.WakelockPlusApiCompanioncodec2 >= 10) {
                    while (i2 < 10) {
                        byte[] bArr = this.ColorUtils;
                        int i3 = this.WakelockPlusApiCompanioncodec2;
                        this.WakelockPlusApiCompanioncodec2 = i3 + 1;
                        if (bArr[i3] < 0) {
                            i2++;
                        }
                    }
                    throw InvalidProtocolBufferException.IsEnabledMessage();
                }
                while (i2 < 10) {
                    if (ICustomTabsCallback_Parcel() < 0) {
                        i2++;
                    }
                }
                throw InvalidProtocolBufferException.IsEnabledMessage();
                return true;
            }
            if (iFlutterError == 1) {
                WakelockPlusApiCompanion(8);
                return true;
            }
            if (iFlutterError == 2) {
                WakelockPlusApiCompanion(IEngagementSignalsCallbackDefault());
                return true;
            }
            if (iFlutterError != 3) {
                if (iFlutterError == 4) {
                    return false;
                }
                if (iFlutterError == 5) {
                    WakelockPlusApiCompanion(4);
                    return true;
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            do {
                i_BOUNDARY = _BOUNDARY();
                if (i_BOUNDARY == 0) {
                    break;
                }
            } while (ColorUtilsCompanion(i_BOUNDARY));
            if (this.ToggleMessageCompanion == WireFormat.ColorUtils(WireFormat.IsEnabledMessage(i), 4)) {
                return true;
            }
            throw InvalidProtocolBufferException.ColorUtils();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final double IsEnabledMessage() throws IOException {
            return Double.longBitsToDouble(ICustomTabsServiceDefault());
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final float ToggleMessage() throws IOException {
            return Float.intBitsToFloat(ICustomTabsService());
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final long ICustomTabsCallbackStub() throws IOException {
            return IEngagementSignalsCallback();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final long WakelockPlusApiCompanioncodec2() throws IOException {
            return IEngagementSignalsCallback();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int ToggleMessageCompanion() throws IOException {
            return IEngagementSignalsCallbackDefault();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final long WakelockPlusApi() throws IOException {
            return ICustomTabsServiceDefault();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int WakelockPlusApiCompanion() throws IOException {
            return ICustomTabsService();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final boolean ColorUtils() throws IOException {
            return IEngagementSignalsCallback() != 0;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final String ICustomTabsCallback() throws IOException {
            int iIEngagementSignalsCallbackDefault = IEngagementSignalsCallbackDefault();
            if (iIEngagementSignalsCallbackDefault > 0) {
                int i = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                int i2 = this.WakelockPlusApiCompanioncodec2;
                if (iIEngagementSignalsCallbackDefault <= i - i2) {
                    String str = new String(this.ColorUtils, i2, iIEngagementSignalsCallbackDefault, Internal.IsEnabledMessage);
                    this.WakelockPlusApiCompanioncodec2 += iIEngagementSignalsCallbackDefault;
                    return str;
                }
            }
            if (iIEngagementSignalsCallbackDefault == 0) {
                return "";
            }
            if (iIEngagementSignalsCallbackDefault < 0) {
                throw InvalidProtocolBufferException.WakelockPlusApi();
            }
            throw InvalidProtocolBufferException.Messages_gKt();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final String ICustomTabsCallbackDefault() throws IOException {
            int iIEngagementSignalsCallbackDefault = IEngagementSignalsCallbackDefault();
            if (iIEngagementSignalsCallbackDefault > 0) {
                int i = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                int i2 = this.WakelockPlusApiCompanioncodec2;
                if (iIEngagementSignalsCallbackDefault <= i - i2) {
                    String strFlutterError = Utf8.FlutterError(this.ColorUtils, i2, iIEngagementSignalsCallbackDefault);
                    this.WakelockPlusApiCompanioncodec2 += iIEngagementSignalsCallbackDefault;
                    return strFlutterError;
                }
            }
            if (iIEngagementSignalsCallbackDefault == 0) {
                return "";
            }
            if (iIEngagementSignalsCallbackDefault <= 0) {
                throw InvalidProtocolBufferException.WakelockPlusApi();
            }
            throw InvalidProtocolBufferException.Messages_gKt();
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final androidx.content.preferences.protobuf.ByteString ColorUtilsCompanion() throws java.io.IOException {
            /*
                r3 = this;
                int r0 = r3.IEngagementSignalsCallbackDefault()
                if (r0 <= 0) goto L28
                int r1 = r3.WakelockPlusApiCompanionExternalSyntheticLambda1
                int r2 = r3.WakelockPlusApiCompanioncodec2
                int r1 = r1 - r2
                if (r0 > r1) goto L28
                boolean r1 = r3.Messages_gKt
                if (r1 == 0) goto L1c
                boolean r1 = r3.WakelockPlusApi
                if (r1 == 0) goto L1c
                byte[] r1 = r3.ColorUtils
                androidx.datastore.preferences.protobuf.ByteString r1 = androidx.content.preferences.protobuf.ByteString.IsEnabledMessage(r1, r2, r0)
                goto L22
            L1c:
                byte[] r1 = r3.ColorUtils
                androidx.datastore.preferences.protobuf.ByteString r1 = androidx.content.preferences.protobuf.ByteString.FlutterError(r1, r2, r0)
            L22:
                int r2 = r3.WakelockPlusApiCompanioncodec2
                int r2 = r2 + r0
                r3.WakelockPlusApiCompanioncodec2 = r2
                return r1
            L28:
                if (r0 != 0) goto L2d
                androidx.datastore.preferences.protobuf.ByteString r0 = androidx.content.preferences.protobuf.ByteString.ColorUtils
                return r0
            L2d:
                if (r0 <= 0) goto L40
                int r1 = r3.WakelockPlusApiCompanionExternalSyntheticLambda1
                int r2 = r3.WakelockPlusApiCompanioncodec2
                int r1 = r1 - r2
                if (r0 > r1) goto L40
                int r0 = r0 + r2
                r3.WakelockPlusApiCompanioncodec2 = r0
                byte[] r1 = r3.ColorUtils
                byte[] r0 = java.util.Arrays.copyOfRange(r1, r2, r0)
                goto L46
            L40:
                if (r0 > 0) goto L50
                if (r0 != 0) goto L4b
                byte[] r0 = androidx.content.preferences.protobuf.Internal.ColorUtils
            L46:
                androidx.datastore.preferences.protobuf.ByteString r0 = androidx.content.preferences.protobuf.ByteString.IsEnabledMessage(r0)
                return r0
            L4b:
                androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r0 = androidx.content.preferences.protobuf.InvalidProtocolBufferException.WakelockPlusApi()
                throw r0
            L50:
                androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r0 = androidx.content.preferences.protobuf.InvalidProtocolBufferException.Messages_gKt()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.CodedInputStream.ArrayDecoder.ColorUtilsCompanion():androidx.datastore.preferences.protobuf.ByteString");
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int CoroutineDebuggingKt() throws IOException {
            return IEngagementSignalsCallbackDefault();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int Messages_gKt() throws IOException {
            return IEngagementSignalsCallbackDefault();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int WakelockPlusApiCodec() throws IOException {
            return ICustomTabsService();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final long WakelockPlusApiCompanionExternalSyntheticLambda0() throws IOException {
            return ICustomTabsServiceDefault();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int WakelockPlusApiCompanionExternalSyntheticLambda1() throws IOException {
            int iIEngagementSignalsCallbackDefault = IEngagementSignalsCallbackDefault();
            return (iIEngagementSignalsCallbackDefault >>> 1) ^ (-(iIEngagementSignalsCallbackDefault & 1));
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final long _CREATION() throws IOException {
            long jIEngagementSignalsCallback = IEngagementSignalsCallback();
            return (jIEngagementSignalsCallback >>> 1) ^ (-(1 & jIEngagementSignalsCallback));
        }

        private int IEngagementSignalsCallbackDefault() throws IOException {
            int i;
            int i2 = this.WakelockPlusApiCompanioncodec2;
            int i3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (i3 != i2) {
                byte[] bArr = this.ColorUtils;
                int i4 = i2 + 1;
                byte b = bArr[i2];
                if (b >= 0) {
                    this.WakelockPlusApiCompanioncodec2 = i4;
                    return b;
                }
                if (i3 - i4 >= 9) {
                    int i5 = i2 + 2;
                    int i6 = (bArr[i4] << 7) ^ b;
                    if (i6 < 0) {
                        i = i6 ^ (-128);
                    } else {
                        int i7 = i2 + 3;
                        int i8 = (bArr[i5] << Ascii.SO) ^ i6;
                        if (i8 >= 0) {
                            i = i8 ^ 16256;
                        } else {
                            int i9 = i2 + 4;
                            int i10 = i8 ^ (bArr[i7] << Ascii.NAK);
                            if (i10 < 0) {
                                i = (-2080896) ^ i10;
                            } else {
                                i7 = i2 + 5;
                                byte b2 = bArr[i9];
                                int i11 = (i10 ^ (b2 << Ascii.FS)) ^ 266354560;
                                if (b2 < 0) {
                                    i9 = i2 + 6;
                                    if (bArr[i7] < 0) {
                                        i7 = i2 + 7;
                                        if (bArr[i9] < 0) {
                                            i9 = i2 + 8;
                                            if (bArr[i7] < 0) {
                                                i7 = i2 + 9;
                                                if (bArr[i9] < 0) {
                                                    if (bArr[i7] >= 0) {
                                                        i5 = i2 + 10;
                                                        i = i11;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i = i11;
                                }
                                i = i11;
                            }
                            i5 = i9;
                        }
                        i5 = i7;
                    }
                    this.WakelockPlusApiCompanioncodec2 = i5;
                    return i;
                }
            }
            return (int) ArtificialStackFrames();
        }

        private long IEngagementSignalsCallback() throws IOException {
            long j;
            long j2;
            long j3;
            int i = this.WakelockPlusApiCompanioncodec2;
            int i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (i2 != i) {
                byte[] bArr = this.ColorUtils;
                int i3 = i + 1;
                byte b = bArr[i];
                if (b >= 0) {
                    this.WakelockPlusApiCompanioncodec2 = i3;
                    return b;
                }
                if (i2 - i3 >= 9) {
                    int i4 = i + 2;
                    int i5 = (bArr[i3] << 7) ^ b;
                    if (i5 < 0) {
                        j = i5 ^ (-128);
                    } else {
                        int i6 = i + 3;
                        int i7 = (bArr[i4] << Ascii.SO) ^ i5;
                        if (i7 >= 0) {
                            j = i7 ^ 16256;
                            i4 = i6;
                        } else {
                            int i8 = i + 4;
                            int i9 = i7 ^ (bArr[i6] << Ascii.NAK);
                            if (i9 < 0) {
                                long j4 = (-2080896) ^ i9;
                                i4 = i8;
                                j = j4;
                            } else {
                                long j5 = i9;
                                i4 = i + 5;
                                long j6 = j5 ^ (((long) bArr[i8]) << 28);
                                if (j6 >= 0) {
                                    j3 = 266354560;
                                } else {
                                    int i10 = i + 6;
                                    long j7 = j6 ^ (((long) bArr[i4]) << 35);
                                    if (j7 < 0) {
                                        j2 = -34093383808L;
                                    } else {
                                        i4 = i + 7;
                                        j6 = j7 ^ (((long) bArr[i10]) << 42);
                                        if (j6 >= 0) {
                                            j3 = 4363953127296L;
                                        } else {
                                            i10 = i + 8;
                                            j7 = j6 ^ (((long) bArr[i4]) << 49);
                                            if (j7 < 0) {
                                                j2 = -558586000294016L;
                                            } else {
                                                i4 = i + 9;
                                                long j8 = (j7 ^ (((long) bArr[i10]) << 56)) ^ 71499008037633920L;
                                                if (j8 < 0) {
                                                    if (bArr[i4] >= 0) {
                                                        i4 = i + 10;
                                                    }
                                                }
                                                j = j8;
                                            }
                                        }
                                    }
                                    j = j7 ^ j2;
                                    i4 = i10;
                                }
                                j = j6 ^ j3;
                            }
                        }
                    }
                    this.WakelockPlusApiCompanioncodec2 = i4;
                    return j;
                }
            }
            return ArtificialStackFrames();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        final long ArtificialStackFrames() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte bICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel();
                j |= ((long) (bICustomTabsCallback_Parcel & 127)) << i;
                if ((bICustomTabsCallback_Parcel & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.IsEnabledMessage();
        }

        private int ICustomTabsService() throws IOException {
            int i = this.WakelockPlusApiCompanioncodec2;
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 - i < 4) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            byte[] bArr = this.ColorUtils;
            this.WakelockPlusApiCompanioncodec2 = i + 4;
            return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        }

        private long ICustomTabsServiceDefault() throws IOException {
            int i = this.WakelockPlusApiCompanioncodec2;
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 - i < 8) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            byte[] bArr = this.ColorUtils;
            this.WakelockPlusApiCompanioncodec2 = i + 8;
            return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final void FlutterError(int i) {
            this.ToggleMessage = i;
            ICustomTabsCallbackStubProxy();
        }

        private byte ICustomTabsCallback_Parcel() throws IOException {
            int i = this.WakelockPlusApiCompanioncodec2;
            if (i == this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            byte[] bArr = this.ColorUtils;
            this.WakelockPlusApiCompanioncodec2 = i + 1;
            return bArr[i];
        }

        private void WakelockPlusApiCompanion(int i) throws IOException {
            if (i >= 0) {
                int i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                int i3 = this.WakelockPlusApiCompanioncodec2;
                if (i <= i2 - i3) {
                    this.WakelockPlusApiCompanioncodec2 = i3 + i;
                    return;
                }
            }
            if (i < 0) {
                throw InvalidProtocolBufferException.WakelockPlusApi();
            }
            throw InvalidProtocolBufferException.Messages_gKt();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int IsEnabledMessageCompanion(int i) throws InvalidProtocolBufferException {
            if (i < 0) {
                throw InvalidProtocolBufferException.WakelockPlusApi();
            }
            int i2 = i + (this.WakelockPlusApiCompanioncodec2 - this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            int i3 = this.ToggleMessage;
            if (i2 > i3) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            this.ToggleMessage = i2;
            ICustomTabsCallbackStubProxy();
            return i3;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int _BOUNDARY() throws IOException {
            if (this.WakelockPlusApiCompanioncodec2 == this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                this.ToggleMessageCompanion = 0;
                return 0;
            }
            int iIEngagementSignalsCallbackDefault = IEngagementSignalsCallbackDefault();
            this.ToggleMessageCompanion = iIEngagementSignalsCallbackDefault;
            if (WireFormat.IsEnabledMessage(iIEngagementSignalsCallbackDefault) != 0) {
                return this.ToggleMessageCompanion;
            }
            throw InvalidProtocolBufferException.ColorUtilsCompanion();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final boolean FlutterError() throws IOException {
            return this.WakelockPlusApiCompanioncodec2 == this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int IsEnabledMessageCompanion() {
            return this.WakelockPlusApiCompanioncodec2 - this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }

        private void ICustomTabsCallbackStubProxy() {
            int i = this.WakelockPlusApiCompanionExternalSyntheticLambda1 + this.WakelockPlusApiCompanion;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i;
            int i2 = i - this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            int i3 = this.ToggleMessage;
            if (i2 <= i3) {
                this.WakelockPlusApiCompanion = 0;
                return;
            }
            int i4 = i2 - i3;
            this.WakelockPlusApiCompanion = i4;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i - i4;
        }
    }

    public static CodedInputStream IsEnabledMessageCompanion(InputStream inputStream) {
        byte b = 0;
        if (inputStream == null) {
            byte[] bArr = Internal.ColorUtils;
            return FlutterError(bArr, 0, bArr.length, false);
        }
        return new StreamDecoder(inputStream, 4096, b);
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class UnsafeDirectNioDecoder extends CodedInputStream {
        private long ArtificialStackFrames;
        private final long ColorUtils;
        private int Messages_gKt;
        private boolean ToggleMessage;
        private int ToggleMessageCompanion;
        private final ByteBuffer WakelockPlusApi;
        private int WakelockPlusApiCodec;
        private final boolean WakelockPlusApiCompanion;
        private long WakelockPlusApiCompanionExternalSyntheticLambda0;
        private long WakelockPlusApiCompanioncodec2;

        /* synthetic */ UnsafeDirectNioDecoder(ByteBuffer byteBuffer, boolean z, byte b) {
            this(byteBuffer, true);
        }

        static boolean ICustomTabsCallback_Parcel() {
            return UnsafeUtil.FlutterError();
        }

        private UnsafeDirectNioDecoder(ByteBuffer byteBuffer, boolean z) {
            super((byte) 0);
            this.ToggleMessageCompanion = Integer.MAX_VALUE;
            this.WakelockPlusApi = byteBuffer;
            long jFlutterError = UnsafeUtil.FlutterError(byteBuffer);
            this.ColorUtils = jFlutterError;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = ((long) byteBuffer.limit()) + jFlutterError;
            long jPosition = jFlutterError + ((long) byteBuffer.position());
            this.WakelockPlusApiCompanioncodec2 = jPosition;
            this.ArtificialStackFrames = jPosition;
            this.WakelockPlusApiCompanion = z;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final void IsEnabledMessage(int i) throws InvalidProtocolBufferException {
            if (this.WakelockPlusApiCodec != 0) {
                throw InvalidProtocolBufferException.ColorUtils();
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final boolean ColorUtilsCompanion(int i) throws IOException {
            int i_BOUNDARY;
            int iFlutterError = WireFormat.FlutterError(i);
            int i2 = 0;
            if (iFlutterError == 0) {
                if (((int) (this.WakelockPlusApiCompanionExternalSyntheticLambda0 - this.WakelockPlusApiCompanioncodec2)) >= 10) {
                    while (i2 < 10) {
                        long j = this.WakelockPlusApiCompanioncodec2;
                        this.WakelockPlusApiCompanioncodec2 = j + 1;
                        if (UnsafeUtil.ColorUtils(j) < 0) {
                            i2++;
                        }
                    }
                    throw InvalidProtocolBufferException.IsEnabledMessage();
                }
                while (i2 < 10) {
                    long j2 = this.WakelockPlusApiCompanioncodec2;
                    if (j2 == this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                        throw InvalidProtocolBufferException.Messages_gKt();
                    }
                    this.WakelockPlusApiCompanioncodec2 = j2 + 1;
                    if (UnsafeUtil.ColorUtils(j2) < 0) {
                        i2++;
                    }
                }
                throw InvalidProtocolBufferException.IsEnabledMessage();
                return true;
            }
            if (iFlutterError == 1) {
                ToggleMessageCompanion(8);
                return true;
            }
            if (iFlutterError == 2) {
                ToggleMessageCompanion(ICustomTabsServiceStub());
                return true;
            }
            if (iFlutterError != 3) {
                if (iFlutterError == 4) {
                    return false;
                }
                if (iFlutterError == 5) {
                    ToggleMessageCompanion(4);
                    return true;
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            do {
                i_BOUNDARY = _BOUNDARY();
                if (i_BOUNDARY == 0) {
                    break;
                }
            } while (ColorUtilsCompanion(i_BOUNDARY));
            if (this.WakelockPlusApiCodec == WireFormat.ColorUtils(WireFormat.IsEnabledMessage(i), 4)) {
                return true;
            }
            throw InvalidProtocolBufferException.ColorUtils();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final double IsEnabledMessage() throws IOException {
            return Double.longBitsToDouble(ICustomTabsServiceDefault());
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final float ToggleMessage() throws IOException {
            return Float.intBitsToFloat(ICustomTabsService());
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final long ICustomTabsCallbackStub() throws IOException {
            return IEngagementSignalsCallback();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final long WakelockPlusApiCompanioncodec2() throws IOException {
            return IEngagementSignalsCallback();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int ToggleMessageCompanion() throws IOException {
            return ICustomTabsServiceStub();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final long WakelockPlusApi() throws IOException {
            return ICustomTabsServiceDefault();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int WakelockPlusApiCompanion() throws IOException {
            return ICustomTabsService();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final boolean ColorUtils() throws IOException {
            return IEngagementSignalsCallback() != 0;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final String ICustomTabsCallback() throws IOException {
            int iICustomTabsServiceStub = ICustomTabsServiceStub();
            if (iICustomTabsServiceStub > 0) {
                long j = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                long j2 = this.WakelockPlusApiCompanioncodec2;
                if (iICustomTabsServiceStub <= ((int) (j - j2))) {
                    byte[] bArr = new byte[iICustomTabsServiceStub];
                    long j3 = iICustomTabsServiceStub;
                    UnsafeUtil.FlutterError(j2, bArr, 0L, j3);
                    String str = new String(bArr, Internal.IsEnabledMessage);
                    this.WakelockPlusApiCompanioncodec2 += j3;
                    return str;
                }
            }
            if (iICustomTabsServiceStub == 0) {
                return "";
            }
            if (iICustomTabsServiceStub < 0) {
                throw InvalidProtocolBufferException.WakelockPlusApi();
            }
            throw InvalidProtocolBufferException.Messages_gKt();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final String ICustomTabsCallbackDefault() throws IOException {
            int iICustomTabsServiceStub = ICustomTabsServiceStub();
            if (iICustomTabsServiceStub > 0) {
                long j = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                long j2 = this.WakelockPlusApiCompanioncodec2;
                if (iICustomTabsServiceStub <= ((int) (j - j2))) {
                    String strColorUtils = Utf8.ColorUtils(this.WakelockPlusApi, (int) (j2 - this.ColorUtils), iICustomTabsServiceStub);
                    this.WakelockPlusApiCompanioncodec2 += (long) iICustomTabsServiceStub;
                    return strColorUtils;
                }
            }
            if (iICustomTabsServiceStub == 0) {
                return "";
            }
            if (iICustomTabsServiceStub <= 0) {
                throw InvalidProtocolBufferException.WakelockPlusApi();
            }
            throw InvalidProtocolBufferException.Messages_gKt();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final ByteString ColorUtilsCompanion() throws IOException {
            int iICustomTabsServiceStub = ICustomTabsServiceStub();
            if (iICustomTabsServiceStub > 0) {
                long j = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                long j2 = this.WakelockPlusApiCompanioncodec2;
                if (iICustomTabsServiceStub <= ((int) (j - j2))) {
                    if (this.WakelockPlusApiCompanion && this.ToggleMessage) {
                        long j3 = iICustomTabsServiceStub;
                        ByteBuffer byteBufferIsEnabledMessageCompanion = IsEnabledMessageCompanion(j2, j2 + j3);
                        this.WakelockPlusApiCompanioncodec2 += j3;
                        return ByteString.ColorUtilsCompanion(byteBufferIsEnabledMessageCompanion);
                    }
                    byte[] bArr = new byte[iICustomTabsServiceStub];
                    long j4 = iICustomTabsServiceStub;
                    UnsafeUtil.FlutterError(j2, bArr, 0L, j4);
                    this.WakelockPlusApiCompanioncodec2 += j4;
                    return ByteString.IsEnabledMessage(bArr);
                }
            }
            if (iICustomTabsServiceStub == 0) {
                return ByteString.ColorUtils;
            }
            if (iICustomTabsServiceStub < 0) {
                throw InvalidProtocolBufferException.WakelockPlusApi();
            }
            throw InvalidProtocolBufferException.Messages_gKt();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int CoroutineDebuggingKt() throws IOException {
            return ICustomTabsServiceStub();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int Messages_gKt() throws IOException {
            return ICustomTabsServiceStub();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int WakelockPlusApiCodec() throws IOException {
            return ICustomTabsService();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final long WakelockPlusApiCompanionExternalSyntheticLambda0() throws IOException {
            return ICustomTabsServiceDefault();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int WakelockPlusApiCompanionExternalSyntheticLambda1() throws IOException {
            int iICustomTabsServiceStub = ICustomTabsServiceStub();
            return (iICustomTabsServiceStub >>> 1) ^ (-(iICustomTabsServiceStub & 1));
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final long _CREATION() throws IOException {
            long jIEngagementSignalsCallback = IEngagementSignalsCallback();
            return (jIEngagementSignalsCallback >>> 1) ^ (-(1 & jIEngagementSignalsCallback));
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x0087, code lost:
        
            if (androidx.content.preferences.protobuf.UnsafeUtil.ColorUtils(r3) < 0) goto L37;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private int ICustomTabsServiceStub() throws java.io.IOException {
            /*
                r9 = this;
                long r0 = r9.WakelockPlusApiCompanioncodec2
                long r2 = r9.WakelockPlusApiCompanionExternalSyntheticLambda0
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 == 0) goto L91
                r2 = 1
                long r2 = r2 + r0
                byte r4 = androidx.content.preferences.protobuf.UnsafeUtil.ColorUtils(r0)
                if (r4 < 0) goto L14
                r9.WakelockPlusApiCompanioncodec2 = r2
                return r4
            L14:
                long r5 = r9.WakelockPlusApiCompanionExternalSyntheticLambda0
                long r5 = r5 - r2
                r7 = 9
                int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r5 < 0) goto L91
                r5 = 2
                long r5 = r5 + r0
                byte r2 = androidx.content.preferences.protobuf.UnsafeUtil.ColorUtils(r2)
                int r2 = r2 << 7
                r2 = r2 ^ r4
                if (r2 >= 0) goto L2c
                r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L8e
            L2c:
                r3 = 3
                long r3 = r3 + r0
                byte r5 = androidx.content.preferences.protobuf.UnsafeUtil.ColorUtils(r5)
                int r5 = r5 << 14
                r2 = r2 ^ r5
                if (r2 < 0) goto L3c
                r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
            L3a:
                r5 = r3
                goto L8e
            L3c:
                r5 = 4
                long r5 = r5 + r0
                byte r3 = androidx.content.preferences.protobuf.UnsafeUtil.ColorUtils(r3)
                int r3 = r3 << 21
                r2 = r2 ^ r3
                if (r2 >= 0) goto L4d
                r0 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L8e
            L4d:
                r3 = 5
                long r3 = r3 + r0
                byte r5 = androidx.content.preferences.protobuf.UnsafeUtil.ColorUtils(r5)
                int r6 = r5 << 28
                r2 = r2 ^ r6
                r6 = 266354560(0xfe03f80, float:2.2112565E-29)
                r2 = r2 ^ r6
                if (r5 >= 0) goto L8c
                r5 = 6
                long r5 = r5 + r0
                byte r3 = androidx.content.preferences.protobuf.UnsafeUtil.ColorUtils(r3)
                if (r3 >= 0) goto L8a
                r3 = 7
                long r3 = r3 + r0
                byte r5 = androidx.content.preferences.protobuf.UnsafeUtil.ColorUtils(r5)
                if (r5 >= 0) goto L8c
                r5 = 8
                long r5 = r5 + r0
                byte r3 = androidx.content.preferences.protobuf.UnsafeUtil.ColorUtils(r3)
                if (r3 >= 0) goto L8a
                long r3 = r0 + r7
                byte r5 = androidx.content.preferences.protobuf.UnsafeUtil.ColorUtils(r5)
                if (r5 >= 0) goto L8c
                r5 = 10
                long r5 = r5 + r0
                byte r0 = androidx.content.preferences.protobuf.UnsafeUtil.ColorUtils(r3)
                if (r0 >= 0) goto L8a
                goto L91
            L8a:
                r0 = r2
                goto L8e
            L8c:
                r0 = r2
                goto L3a
            L8e:
                r9.WakelockPlusApiCompanioncodec2 = r5
                return r0
            L91:
                long r0 = r9.ArtificialStackFrames()
                int r0 = (int) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.CodedInputStream.UnsafeDirectNioDecoder.ICustomTabsServiceStub():int");
        }

        private long IEngagementSignalsCallback() throws IOException {
            long j;
            long j2;
            long j3;
            long j4;
            int i;
            long j5 = this.WakelockPlusApiCompanioncodec2;
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 != j5) {
                long j6 = 1 + j5;
                byte bColorUtils = UnsafeUtil.ColorUtils(j5);
                if (bColorUtils >= 0) {
                    this.WakelockPlusApiCompanioncodec2 = j6;
                    return bColorUtils;
                }
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 - j6 >= 9) {
                    long j7 = 2 + j5;
                    int iColorUtils = (UnsafeUtil.ColorUtils(j6) << 7) ^ bColorUtils;
                    if (iColorUtils >= 0) {
                        j = 3 + j5;
                        int iColorUtils2 = iColorUtils ^ (UnsafeUtil.ColorUtils(j7) << Ascii.SO);
                        if (iColorUtils2 >= 0) {
                            j2 = iColorUtils2 ^ 16256;
                        } else {
                            j7 = 4 + j5;
                            int iColorUtils3 = iColorUtils2 ^ (UnsafeUtil.ColorUtils(j) << Ascii.NAK);
                            if (iColorUtils3 < 0) {
                                i = (-2080896) ^ iColorUtils3;
                            } else {
                                long j8 = 5 + j5;
                                long jColorUtils = ((long) iColorUtils3) ^ (((long) UnsafeUtil.ColorUtils(j7)) << 28);
                                if (jColorUtils >= 0) {
                                    j4 = 266354560;
                                } else {
                                    long j9 = 6 + j5;
                                    long jColorUtils2 = jColorUtils ^ (((long) UnsafeUtil.ColorUtils(j8)) << 35);
                                    if (jColorUtils2 < 0) {
                                        j3 = -34093383808L;
                                    } else {
                                        j8 = 7 + j5;
                                        jColorUtils = jColorUtils2 ^ (((long) UnsafeUtil.ColorUtils(j9)) << 42);
                                        if (jColorUtils >= 0) {
                                            j4 = 4363953127296L;
                                        } else {
                                            j9 = 8 + j5;
                                            jColorUtils2 = jColorUtils ^ (((long) UnsafeUtil.ColorUtils(j8)) << 49);
                                            if (jColorUtils2 < 0) {
                                                j3 = -558586000294016L;
                                            } else {
                                                long j10 = j5 + 9;
                                                long jColorUtils3 = (jColorUtils2 ^ (((long) UnsafeUtil.ColorUtils(j9)) << 56)) ^ 71499008037633920L;
                                                if (jColorUtils3 >= 0) {
                                                    j2 = jColorUtils3;
                                                    j = j10;
                                                } else if (UnsafeUtil.ColorUtils(j10) >= 0) {
                                                    long j11 = j5 + 10;
                                                    j2 = jColorUtils3;
                                                    j = j11;
                                                }
                                            }
                                        }
                                    }
                                    j2 = j3 ^ jColorUtils2;
                                    j = j9;
                                }
                                j2 = j4 ^ jColorUtils;
                                j = j8;
                            }
                        }
                        this.WakelockPlusApiCompanioncodec2 = j;
                        return j2;
                    }
                    i = iColorUtils ^ (-128);
                    j2 = i;
                    j = j7;
                    this.WakelockPlusApiCompanioncodec2 = j;
                    return j2;
                }
            }
            return ArtificialStackFrames();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        final long ArtificialStackFrames() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                long j2 = this.WakelockPlusApiCompanioncodec2;
                if (j2 == this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                    throw InvalidProtocolBufferException.Messages_gKt();
                }
                this.WakelockPlusApiCompanioncodec2 = 1 + j2;
                byte bColorUtils = UnsafeUtil.ColorUtils(j2);
                j |= ((long) (bColorUtils & 127)) << i;
                if ((bColorUtils & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.IsEnabledMessage();
        }

        private int ICustomTabsService() throws IOException {
            long j = this.WakelockPlusApiCompanioncodec2;
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 - j < 4) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            this.WakelockPlusApiCompanioncodec2 = 4 + j;
            return ((UnsafeUtil.ColorUtils(j + 3) & 255) << 24) | (UnsafeUtil.ColorUtils(j) & 255) | ((UnsafeUtil.ColorUtils(1 + j) & 255) << 8) | ((UnsafeUtil.ColorUtils(2 + j) & 255) << 16);
        }

        private long ICustomTabsServiceDefault() throws IOException {
            long j = this.WakelockPlusApiCompanioncodec2;
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 - j < 8) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            this.WakelockPlusApiCompanioncodec2 = 8 + j;
            return ((((long) UnsafeUtil.ColorUtils(j + 7)) & 255) << 56) | (((long) UnsafeUtil.ColorUtils(j)) & 255) | ((((long) UnsafeUtil.ColorUtils(1 + j)) & 255) << 8) | ((((long) UnsafeUtil.ColorUtils(2 + j)) & 255) << 16) | ((((long) UnsafeUtil.ColorUtils(3 + j)) & 255) << 24) | ((((long) UnsafeUtil.ColorUtils(4 + j)) & 255) << 32) | ((((long) UnsafeUtil.ColorUtils(5 + j)) & 255) << 40) | ((((long) UnsafeUtil.ColorUtils(6 + j)) & 255) << 48);
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final void FlutterError(int i) {
            this.ToggleMessageCompanion = i;
            ICustomTabsCallbackStubProxy();
        }

        private ByteBuffer IsEnabledMessageCompanion(long j, long j2) throws IOException {
            int iPosition = this.WakelockPlusApi.position();
            int iLimit = this.WakelockPlusApi.limit();
            try {
                try {
                    this.WakelockPlusApi.position((int) (j - this.ColorUtils));
                    this.WakelockPlusApi.limit((int) (j2 - this.ColorUtils));
                    return this.WakelockPlusApi.slice();
                } catch (IllegalArgumentException unused) {
                    throw InvalidProtocolBufferException.Messages_gKt();
                }
            } finally {
                this.WakelockPlusApi.position(iPosition);
                this.WakelockPlusApi.limit(iLimit);
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int IsEnabledMessageCompanion(int i) throws InvalidProtocolBufferException {
            if (i < 0) {
                throw InvalidProtocolBufferException.WakelockPlusApi();
            }
            int i2 = i + ((int) (this.WakelockPlusApiCompanioncodec2 - this.ArtificialStackFrames));
            int i3 = this.ToggleMessageCompanion;
            if (i2 > i3) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            this.ToggleMessageCompanion = i2;
            ICustomTabsCallbackStubProxy();
            return i3;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int _BOUNDARY() throws IOException {
            if (this.WakelockPlusApiCompanioncodec2 == this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                this.WakelockPlusApiCodec = 0;
                return 0;
            }
            int iICustomTabsServiceStub = ICustomTabsServiceStub();
            this.WakelockPlusApiCodec = iICustomTabsServiceStub;
            if (WireFormat.IsEnabledMessage(iICustomTabsServiceStub) != 0) {
                return this.WakelockPlusApiCodec;
            }
            throw InvalidProtocolBufferException.ColorUtilsCompanion();
        }

        private void ToggleMessageCompanion(int i) throws IOException {
            if (i >= 0) {
                long j = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                long j2 = this.WakelockPlusApiCompanioncodec2;
                if (i <= ((int) (j - j2))) {
                    this.WakelockPlusApiCompanioncodec2 = j2 + ((long) i);
                    return;
                }
            }
            if (i < 0) {
                throw InvalidProtocolBufferException.WakelockPlusApi();
            }
            throw InvalidProtocolBufferException.Messages_gKt();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final boolean FlutterError() throws IOException {
            return this.WakelockPlusApiCompanioncodec2 == this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int IsEnabledMessageCompanion() {
            return (int) (this.WakelockPlusApiCompanioncodec2 - this.ArtificialStackFrames);
        }

        private void ICustomTabsCallbackStubProxy() {
            long j = this.WakelockPlusApiCompanionExternalSyntheticLambda0 + ((long) this.Messages_gKt);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = j;
            int i = (int) (j - this.ArtificialStackFrames);
            int i2 = this.ToggleMessageCompanion;
            if (i <= i2) {
                this.Messages_gKt = 0;
                return;
            }
            int i3 = i - i2;
            this.Messages_gKt = i3;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = j - ((long) i3);
        }
    }

    static final class StreamDecoder extends CodedInputStream {
        private final byte[] ColorUtils;
        private final InputStream Messages_gKt;
        private int ToggleMessage;
        private int ToggleMessageCompanion;
        private int WakelockPlusApi;
        private int WakelockPlusApiCompanion;
        private int WakelockPlusApiCompanionExternalSyntheticLambda0;
        private int WakelockPlusApiCompanionExternalSyntheticLambda1;
        private RefillCallback WakelockPlusApiCompanioncodec2;

        interface RefillCallback {
            void FlutterError();
        }

        /* synthetic */ StreamDecoder(InputStream inputStream, int i, byte b) {
            this(inputStream, 4096);
        }

        private StreamDecoder(InputStream inputStream, int i) {
            super((byte) 0);
            this.ToggleMessageCompanion = Integer.MAX_VALUE;
            this.WakelockPlusApiCompanioncodec2 = null;
            Internal.FlutterError(inputStream, "input");
            this.Messages_gKt = inputStream;
            this.ColorUtils = new byte[i];
            this.ToggleMessage = 0;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int _BOUNDARY() throws IOException {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 == this.ToggleMessage && !WakelockPlusApiCompanioncodec2(1)) {
                this.WakelockPlusApi = 0;
                return 0;
            }
            int iIEngagementSignalsCallbackDefault = IEngagementSignalsCallbackDefault();
            this.WakelockPlusApi = iIEngagementSignalsCallbackDefault;
            if (WireFormat.IsEnabledMessage(iIEngagementSignalsCallbackDefault) != 0) {
                return this.WakelockPlusApi;
            }
            throw InvalidProtocolBufferException.ColorUtilsCompanion();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final void IsEnabledMessage(int i) throws InvalidProtocolBufferException {
            if (this.WakelockPlusApi != 0) {
                throw InvalidProtocolBufferException.ColorUtils();
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final boolean ColorUtilsCompanion(int i) throws IOException {
            int i_BOUNDARY;
            int iFlutterError = WireFormat.FlutterError(i);
            int i2 = 0;
            if (iFlutterError == 0) {
                if (this.ToggleMessage - this.WakelockPlusApiCompanionExternalSyntheticLambda1 >= 10) {
                    while (i2 < 10) {
                        byte[] bArr = this.ColorUtils;
                        int i3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 + 1;
                        if (bArr[i3] < 0) {
                            i2++;
                        }
                    }
                    throw InvalidProtocolBufferException.IsEnabledMessage();
                }
                while (i2 < 10) {
                    if (ICustomTabsCallback_Parcel() < 0) {
                        i2++;
                    }
                }
                throw InvalidProtocolBufferException.IsEnabledMessage();
                return true;
            }
            if (iFlutterError == 1) {
                WakelockPlusApiCompanionExternalSyntheticLambda0(8);
                return true;
            }
            if (iFlutterError == 2) {
                WakelockPlusApiCompanionExternalSyntheticLambda0(IEngagementSignalsCallbackDefault());
                return true;
            }
            if (iFlutterError != 3) {
                if (iFlutterError == 4) {
                    return false;
                }
                if (iFlutterError == 5) {
                    WakelockPlusApiCompanionExternalSyntheticLambda0(4);
                    return true;
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            do {
                i_BOUNDARY = _BOUNDARY();
                if (i_BOUNDARY == 0) {
                    break;
                }
            } while (ColorUtilsCompanion(i_BOUNDARY));
            if (this.WakelockPlusApi == WireFormat.ColorUtils(WireFormat.IsEnabledMessage(i), 4)) {
                return true;
            }
            throw InvalidProtocolBufferException.ColorUtils();
        }

        /* JADX INFO: loaded from: classes6.dex */
        class SkippedDataSink implements RefillCallback {
            final /* synthetic */ StreamDecoder ColorUtils;
            private ByteArrayOutputStream IsEnabledMessage;
            private int IsEnabledMessageCompanion;

            @Override // androidx.datastore.preferences.protobuf.CodedInputStream.StreamDecoder.RefillCallback
            public final void FlutterError() throws IOException {
                if (this.IsEnabledMessage == null) {
                    this.IsEnabledMessage = new ByteArrayOutputStream();
                }
                this.IsEnabledMessage.write(this.ColorUtils.ColorUtils, this.IsEnabledMessageCompanion, this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1 - this.IsEnabledMessageCompanion);
                this.IsEnabledMessageCompanion = 0;
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final double IsEnabledMessage() throws IOException {
            return Double.longBitsToDouble(ICustomTabsServiceDefault());
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final float ToggleMessage() throws IOException {
            return Float.intBitsToFloat(ICustomTabsCallbackStubProxy());
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final long ICustomTabsCallbackStub() throws IOException {
            return ICustomTabsServiceStubProxy();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final long WakelockPlusApiCompanioncodec2() throws IOException {
            return ICustomTabsServiceStubProxy();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int ToggleMessageCompanion() throws IOException {
            return IEngagementSignalsCallbackDefault();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final long WakelockPlusApi() throws IOException {
            return ICustomTabsServiceDefault();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int WakelockPlusApiCompanion() throws IOException {
            return ICustomTabsCallbackStubProxy();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final boolean ColorUtils() throws IOException {
            return ICustomTabsServiceStubProxy() != 0;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final String ICustomTabsCallback() throws IOException {
            int iIEngagementSignalsCallbackDefault = IEngagementSignalsCallbackDefault();
            if (iIEngagementSignalsCallbackDefault > 0) {
                int i = this.ToggleMessage;
                int i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                if (iIEngagementSignalsCallbackDefault <= i - i2) {
                    String str = new String(this.ColorUtils, i2, iIEngagementSignalsCallbackDefault, Internal.IsEnabledMessage);
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1 += iIEngagementSignalsCallbackDefault;
                    return str;
                }
            }
            if (iIEngagementSignalsCallbackDefault == 0) {
                return "";
            }
            if (iIEngagementSignalsCallbackDefault <= this.ToggleMessage) {
                WakelockPlusApiCompanion(iIEngagementSignalsCallbackDefault);
                String str2 = new String(this.ColorUtils, this.WakelockPlusApiCompanionExternalSyntheticLambda1, iIEngagementSignalsCallbackDefault, Internal.IsEnabledMessage);
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 += iIEngagementSignalsCallbackDefault;
                return str2;
            }
            return new String(Messages_gKt(iIEngagementSignalsCallbackDefault), Internal.IsEnabledMessage);
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final String ICustomTabsCallbackDefault() throws IOException {
            byte[] bArrMessages_gKt;
            int iIEngagementSignalsCallbackDefault = IEngagementSignalsCallbackDefault();
            int i = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i2 = this.ToggleMessage;
            if (iIEngagementSignalsCallbackDefault <= i2 - i && iIEngagementSignalsCallbackDefault > 0) {
                bArrMessages_gKt = this.ColorUtils;
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i + iIEngagementSignalsCallbackDefault;
            } else {
                if (iIEngagementSignalsCallbackDefault == 0) {
                    return "";
                }
                i = 0;
                if (iIEngagementSignalsCallbackDefault <= i2) {
                    WakelockPlusApiCompanion(iIEngagementSignalsCallbackDefault);
                    bArrMessages_gKt = this.ColorUtils;
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1 = iIEngagementSignalsCallbackDefault;
                } else {
                    bArrMessages_gKt = Messages_gKt(iIEngagementSignalsCallbackDefault);
                }
            }
            return Utf8.FlutterError(bArrMessages_gKt, i, iIEngagementSignalsCallbackDefault);
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final ByteString ColorUtilsCompanion() throws IOException {
            int iIEngagementSignalsCallbackDefault = IEngagementSignalsCallbackDefault();
            int i = this.ToggleMessage;
            int i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (iIEngagementSignalsCallbackDefault <= i - i2 && iIEngagementSignalsCallbackDefault > 0) {
                ByteString byteStringFlutterError = ByteString.FlutterError(this.ColorUtils, i2, iIEngagementSignalsCallbackDefault);
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 += iIEngagementSignalsCallbackDefault;
                return byteStringFlutterError;
            }
            if (iIEngagementSignalsCallbackDefault == 0) {
                return ByteString.ColorUtils;
            }
            byte[] bArrToggleMessageCompanion = ToggleMessageCompanion(iIEngagementSignalsCallbackDefault);
            if (bArrToggleMessageCompanion != null) {
                return ByteString.FlutterError(bArrToggleMessageCompanion);
            }
            int i3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i4 = this.ToggleMessage;
            int length = i4 - i3;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 += i4;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
            this.ToggleMessage = 0;
            List<byte[]> listToggleMessage = ToggleMessage(iIEngagementSignalsCallbackDefault - length);
            byte[] bArr = new byte[iIEngagementSignalsCallbackDefault];
            System.arraycopy(this.ColorUtils, i3, bArr, 0, length);
            for (byte[] bArr2 : listToggleMessage) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return ByteString.IsEnabledMessage(bArr);
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int CoroutineDebuggingKt() throws IOException {
            return IEngagementSignalsCallbackDefault();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int Messages_gKt() throws IOException {
            return IEngagementSignalsCallbackDefault();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int WakelockPlusApiCodec() throws IOException {
            return ICustomTabsCallbackStubProxy();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final long WakelockPlusApiCompanionExternalSyntheticLambda0() throws IOException {
            return ICustomTabsServiceDefault();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int WakelockPlusApiCompanionExternalSyntheticLambda1() throws IOException {
            int iIEngagementSignalsCallbackDefault = IEngagementSignalsCallbackDefault();
            return (iIEngagementSignalsCallbackDefault >>> 1) ^ (-(iIEngagementSignalsCallbackDefault & 1));
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final long _CREATION() throws IOException {
            long jICustomTabsServiceStubProxy = ICustomTabsServiceStubProxy();
            return (jICustomTabsServiceStubProxy >>> 1) ^ (-(1 & jICustomTabsServiceStubProxy));
        }

        private int IEngagementSignalsCallbackDefault() throws IOException {
            int i;
            int i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i3 = this.ToggleMessage;
            if (i3 != i2) {
                byte[] bArr = this.ColorUtils;
                int i4 = i2 + 1;
                byte b = bArr[i2];
                if (b >= 0) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i4;
                    return b;
                }
                if (i3 - i4 >= 9) {
                    int i5 = i2 + 2;
                    int i6 = (bArr[i4] << 7) ^ b;
                    if (i6 < 0) {
                        i = i6 ^ (-128);
                    } else {
                        int i7 = i2 + 3;
                        int i8 = (bArr[i5] << Ascii.SO) ^ i6;
                        if (i8 >= 0) {
                            i = i8 ^ 16256;
                        } else {
                            int i9 = i2 + 4;
                            int i10 = i8 ^ (bArr[i7] << Ascii.NAK);
                            if (i10 < 0) {
                                i = (-2080896) ^ i10;
                            } else {
                                i7 = i2 + 5;
                                byte b2 = bArr[i9];
                                int i11 = (i10 ^ (b2 << Ascii.FS)) ^ 266354560;
                                if (b2 < 0) {
                                    i9 = i2 + 6;
                                    if (bArr[i7] < 0) {
                                        i7 = i2 + 7;
                                        if (bArr[i9] < 0) {
                                            i9 = i2 + 8;
                                            if (bArr[i7] < 0) {
                                                i7 = i2 + 9;
                                                if (bArr[i9] < 0) {
                                                    if (bArr[i7] >= 0) {
                                                        i5 = i2 + 10;
                                                        i = i11;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i = i11;
                                }
                                i = i11;
                            }
                            i5 = i9;
                        }
                        i5 = i7;
                    }
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i5;
                    return i;
                }
            }
            return (int) ArtificialStackFrames();
        }

        private long ICustomTabsServiceStubProxy() throws IOException {
            long j;
            long j2;
            long j3;
            int i = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i2 = this.ToggleMessage;
            if (i2 != i) {
                byte[] bArr = this.ColorUtils;
                int i3 = i + 1;
                byte b = bArr[i];
                if (b >= 0) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
                    return b;
                }
                if (i2 - i3 >= 9) {
                    int i4 = i + 2;
                    int i5 = (bArr[i3] << 7) ^ b;
                    if (i5 < 0) {
                        j = i5 ^ (-128);
                    } else {
                        int i6 = i + 3;
                        int i7 = (bArr[i4] << Ascii.SO) ^ i5;
                        if (i7 >= 0) {
                            j = i7 ^ 16256;
                            i4 = i6;
                        } else {
                            int i8 = i + 4;
                            int i9 = i7 ^ (bArr[i6] << Ascii.NAK);
                            if (i9 < 0) {
                                long j4 = (-2080896) ^ i9;
                                i4 = i8;
                                j = j4;
                            } else {
                                long j5 = i9;
                                i4 = i + 5;
                                long j6 = j5 ^ (((long) bArr[i8]) << 28);
                                if (j6 >= 0) {
                                    j3 = 266354560;
                                } else {
                                    int i10 = i + 6;
                                    long j7 = j6 ^ (((long) bArr[i4]) << 35);
                                    if (j7 < 0) {
                                        j2 = -34093383808L;
                                    } else {
                                        i4 = i + 7;
                                        j6 = j7 ^ (((long) bArr[i10]) << 42);
                                        if (j6 >= 0) {
                                            j3 = 4363953127296L;
                                        } else {
                                            i10 = i + 8;
                                            j7 = j6 ^ (((long) bArr[i4]) << 49);
                                            if (j7 < 0) {
                                                j2 = -558586000294016L;
                                            } else {
                                                i4 = i + 9;
                                                long j8 = (j7 ^ (((long) bArr[i10]) << 56)) ^ 71499008037633920L;
                                                if (j8 < 0) {
                                                    if (bArr[i4] >= 0) {
                                                        i4 = i + 10;
                                                    }
                                                }
                                                j = j8;
                                            }
                                        }
                                    }
                                    j = j7 ^ j2;
                                    i4 = i10;
                                }
                                j = j6 ^ j3;
                            }
                        }
                    }
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i4;
                    return j;
                }
            }
            return ArtificialStackFrames();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        final long ArtificialStackFrames() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte bICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel();
                j |= ((long) (bICustomTabsCallback_Parcel & 127)) << i;
                if ((bICustomTabsCallback_Parcel & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.IsEnabledMessage();
        }

        private int ICustomTabsCallbackStubProxy() throws IOException {
            int i = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (this.ToggleMessage - i < 4) {
                WakelockPlusApiCompanion(4);
                i = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            }
            byte[] bArr = this.ColorUtils;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i + 4;
            return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        }

        private long ICustomTabsServiceDefault() throws IOException {
            int i = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (this.ToggleMessage - i < 8) {
                WakelockPlusApiCompanion(8);
                i = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            }
            byte[] bArr = this.ColorUtils;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i + 8;
            return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int IsEnabledMessageCompanion(int i) throws InvalidProtocolBufferException {
            if (i < 0) {
                throw InvalidProtocolBufferException.WakelockPlusApi();
            }
            int i2 = i + this.WakelockPlusApiCompanionExternalSyntheticLambda0 + this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i3 = this.ToggleMessageCompanion;
            if (i2 > i3) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            this.ToggleMessageCompanion = i2;
            ICustomTabsService();
            return i3;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final void FlutterError(int i) {
            this.ToggleMessageCompanion = i;
            ICustomTabsService();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final boolean FlutterError() throws IOException {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1 == this.ToggleMessage && !WakelockPlusApiCompanioncodec2(1);
        }

        private void WakelockPlusApiCompanion(int i) throws IOException {
            if (WakelockPlusApiCompanioncodec2(i)) {
                return;
            }
            if (i > (this.FlutterError - this.WakelockPlusApiCompanionExternalSyntheticLambda0) - this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                throw InvalidProtocolBufferException.ToggleMessageCompanion();
            }
            throw InvalidProtocolBufferException.Messages_gKt();
        }

        private boolean WakelockPlusApiCompanioncodec2(int i) throws IOException {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 + i <= this.ToggleMessage) {
                StringBuilder sb = new StringBuilder("refillBuffer() called when ");
                sb.append(i);
                sb.append(" bytes were already available in buffer");
                throw new IllegalStateException(sb.toString());
            }
            int i2 = this.FlutterError;
            int i3 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            int i4 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (i > (i2 - i3) - i4 || i3 + i4 + i > this.ToggleMessageCompanion) {
                return false;
            }
            RefillCallback refillCallback = this.WakelockPlusApiCompanioncodec2;
            if (refillCallback != null) {
                refillCallback.FlutterError();
            }
            int i5 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (i5 > 0) {
                int i6 = this.ToggleMessage;
                if (i6 > i5) {
                    byte[] bArr = this.ColorUtils;
                    System.arraycopy(bArr, i5, bArr, 0, i6 - i5);
                }
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 += i5;
                this.ToggleMessage -= i5;
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
            }
            InputStream inputStream = this.Messages_gKt;
            byte[] bArr2 = this.ColorUtils;
            int i7 = this.ToggleMessage;
            int i8 = inputStream.read(bArr2, i7, Math.min(bArr2.length - i7, (this.FlutterError - this.WakelockPlusApiCompanionExternalSyntheticLambda0) - this.ToggleMessage));
            if (i8 == 0 || i8 < -1 || i8 > this.ColorUtils.length) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.Messages_gKt.getClass());
                sb2.append("#read(byte[]) returned invalid result: ");
                sb2.append(i8);
                sb2.append("\nThe InputStream implementation is buggy.");
                throw new IllegalStateException(sb2.toString());
            }
            if (i8 <= 0) {
                return false;
            }
            this.ToggleMessage += i8;
            ICustomTabsService();
            if (this.ToggleMessage >= i) {
                return true;
            }
            return WakelockPlusApiCompanioncodec2(i);
        }

        private byte ICustomTabsCallback_Parcel() throws IOException {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 == this.ToggleMessage) {
                WakelockPlusApiCompanion(1);
            }
            byte[] bArr = this.ColorUtils;
            int i = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i + 1;
            return bArr[i];
        }

        private byte[] Messages_gKt(int i) throws IOException {
            byte[] bArrToggleMessageCompanion = ToggleMessageCompanion(i);
            if (bArrToggleMessageCompanion != null) {
                return bArrToggleMessageCompanion;
            }
            int i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i3 = this.ToggleMessage;
            int length = i3 - i2;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 += i3;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
            this.ToggleMessage = 0;
            List<byte[]> listToggleMessage = ToggleMessage(i - length);
            byte[] bArr = new byte[i];
            System.arraycopy(this.ColorUtils, i2, bArr, 0, length);
            for (byte[] bArr2 : listToggleMessage) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        private byte[] ToggleMessageCompanion(int i) throws IOException {
            if (i == 0) {
                return Internal.ColorUtils;
            }
            if (i < 0) {
                throw InvalidProtocolBufferException.WakelockPlusApi();
            }
            int i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0 + this.WakelockPlusApiCompanionExternalSyntheticLambda1 + i;
            if (i2 - this.FlutterError > 0) {
                throw InvalidProtocolBufferException.ToggleMessageCompanion();
            }
            int i3 = this.ToggleMessageCompanion;
            if (i2 > i3) {
                WakelockPlusApiCompanionExternalSyntheticLambda0((i3 - this.WakelockPlusApiCompanionExternalSyntheticLambda0) - this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            int i4 = this.ToggleMessage - this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i5 = i - i4;
            if (i5 >= 4096 && i5 > this.Messages_gKt.available()) {
                return null;
            }
            byte[] bArr = new byte[i];
            System.arraycopy(this.ColorUtils, this.WakelockPlusApiCompanionExternalSyntheticLambda1, bArr, 0, i4);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 += this.ToggleMessage;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
            this.ToggleMessage = 0;
            while (i4 < i) {
                int i6 = this.Messages_gKt.read(bArr, i4, i - i4);
                if (i6 == -1) {
                    throw InvalidProtocolBufferException.Messages_gKt();
                }
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 += i6;
                i4 += i6;
            }
            return bArr;
        }

        private List<byte[]> ToggleMessage(int i) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i > 0) {
                int iMin = Math.min(i, 4096);
                byte[] bArr = new byte[iMin];
                int i2 = 0;
                while (i2 < iMin) {
                    int i3 = this.Messages_gKt.read(bArr, i2, iMin - i2);
                    if (i3 == -1) {
                        throw InvalidProtocolBufferException.Messages_gKt();
                    }
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0 += i3;
                    i2 += i3;
                }
                i -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void WakelockPlusApiCompanionExternalSyntheticLambda0(int i) throws IOException {
            int i2 = this.ToggleMessage;
            int i3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (i > i2 - i3 || i < 0) {
                WakelockPlusApi(i);
            } else {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 + i;
            }
        }

        private void WakelockPlusApi(int i) throws IOException {
            if (i < 0) {
                throw InvalidProtocolBufferException.WakelockPlusApi();
            }
            int i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            int i3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i4 = this.ToggleMessageCompanion;
            int i5 = i2 + i3;
            if (i5 + i > i4) {
                WakelockPlusApiCompanionExternalSyntheticLambda0((i4 - i2) - i3);
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            int i6 = 0;
            if (this.WakelockPlusApiCompanioncodec2 == null) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i5;
                int i7 = this.ToggleMessage;
                this.ToggleMessage = 0;
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
                i6 = i7 - i3;
                while (i6 < i) {
                    try {
                        long j = i - i6;
                        long jSkip = this.Messages_gKt.skip(j);
                        if (jSkip >= 0 && jSkip <= j) {
                            if (jSkip == 0) {
                                break;
                            } else {
                                i6 += (int) jSkip;
                            }
                        } else {
                            StringBuilder sb = new StringBuilder();
                            sb.append(this.Messages_gKt.getClass());
                            sb.append("#skip returned invalid result: ");
                            sb.append(jSkip);
                            sb.append("\nThe InputStream implementation is buggy.");
                            throw new IllegalStateException(sb.toString());
                        }
                    } finally {
                        this.WakelockPlusApiCompanionExternalSyntheticLambda0 += i6;
                        ICustomTabsService();
                    }
                }
            }
            if (i6 >= i) {
                return;
            }
            int i8 = this.ToggleMessage;
            int i9 = i8 - this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i8;
            WakelockPlusApiCompanion(1);
            while (true) {
                int i10 = i - i9;
                int i11 = this.ToggleMessage;
                if (i10 <= i11) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i10;
                    return;
                } else {
                    i9 += i11;
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i11;
                    WakelockPlusApiCompanion(1);
                }
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int IsEnabledMessageCompanion() {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda0 + this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }

        private void ICustomTabsService() {
            int i = this.ToggleMessage + this.WakelockPlusApiCompanion;
            this.ToggleMessage = i;
            int i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0 + i;
            int i3 = this.ToggleMessageCompanion;
            if (i2 <= i3) {
                this.WakelockPlusApiCompanion = 0;
                return;
            }
            int i4 = i2 - i3;
            this.WakelockPlusApiCompanion = i4;
            this.ToggleMessage = i - i4;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class IterableDirectByteBufferDecoder extends CodedInputStream {
        private Iterator<ByteBuffer> ArtificialStackFrames;
        private int ColorUtils;
        private int CoroutineDebuggingKt;
        private long Messages_gKt;
        private long ToggleMessage;
        private ByteBuffer ToggleMessageCompanion;
        private long WakelockPlusApi;
        private boolean WakelockPlusApiCodec;
        private long WakelockPlusApiCompanion;
        private int WakelockPlusApiCompanionExternalSyntheticLambda0;
        private int WakelockPlusApiCompanionExternalSyntheticLambda1;
        private boolean WakelockPlusApiCompanioncodec2;
        private int _BOUNDARY;
        private int _CREATION;

        private void ICustomTabsCallback_Parcel() throws InvalidProtocolBufferException {
            if (!this.ArtificialStackFrames.hasNext()) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            ByteBuffer next = this.ArtificialStackFrames.next();
            this.ToggleMessageCompanion = next;
            this.CoroutineDebuggingKt += (int) (this.ToggleMessage - this.WakelockPlusApiCompanion);
            long jPosition = next.position();
            this.ToggleMessage = jPosition;
            this.WakelockPlusApiCompanion = jPosition;
            this.WakelockPlusApi = this.ToggleMessageCompanion.limit();
            long jFlutterError = UnsafeUtil.FlutterError(this.ToggleMessageCompanion);
            this.Messages_gKt = jFlutterError;
            this.ToggleMessage += jFlutterError;
            this.WakelockPlusApiCompanion += jFlutterError;
            this.WakelockPlusApi += jFlutterError;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int _BOUNDARY() throws IOException {
            if (FlutterError()) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
                return 0;
            }
            int iICustomTabsService_Parcel = ICustomTabsService_Parcel();
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = iICustomTabsService_Parcel;
            if (WireFormat.IsEnabledMessage(iICustomTabsService_Parcel) != 0) {
                return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            }
            throw InvalidProtocolBufferException.ColorUtilsCompanion();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final void IsEnabledMessage(int i) throws InvalidProtocolBufferException {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 != 0) {
                throw InvalidProtocolBufferException.ColorUtils();
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final boolean ColorUtilsCompanion(int i) throws IOException {
            int i_BOUNDARY;
            int iFlutterError = WireFormat.FlutterError(i);
            if (iFlutterError == 0) {
                for (int i2 = 0; i2 < 10; i2++) {
                    if (ICustomTabsCallbackStubProxy() >= 0) {
                        return true;
                    }
                }
                throw InvalidProtocolBufferException.IsEnabledMessage();
            }
            if (iFlutterError == 1) {
                ToggleMessageCompanion(8);
                return true;
            }
            if (iFlutterError == 2) {
                ToggleMessageCompanion(ICustomTabsService_Parcel());
                return true;
            }
            if (iFlutterError != 3) {
                if (iFlutterError == 4) {
                    return false;
                }
                if (iFlutterError == 5) {
                    ToggleMessageCompanion(4);
                    return true;
                }
                throw InvalidProtocolBufferException.FlutterError();
            }
            do {
                i_BOUNDARY = _BOUNDARY();
                if (i_BOUNDARY == 0) {
                    break;
                }
            } while (ColorUtilsCompanion(i_BOUNDARY));
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 == WireFormat.ColorUtils(WireFormat.IsEnabledMessage(i), 4)) {
                return true;
            }
            throw InvalidProtocolBufferException.ColorUtils();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final double IsEnabledMessage() throws IOException {
            return Double.longBitsToDouble(ICustomTabsServiceStubProxy());
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final float ToggleMessage() throws IOException {
            return Float.intBitsToFloat(ICustomTabsServiceDefault());
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final long ICustomTabsCallbackStub() throws IOException {
            return IEngagementSignalsCallbackDefault();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final long WakelockPlusApiCompanioncodec2() throws IOException {
            return IEngagementSignalsCallbackDefault();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int ToggleMessageCompanion() throws IOException {
            return ICustomTabsService_Parcel();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final long WakelockPlusApi() throws IOException {
            return ICustomTabsServiceStubProxy();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int WakelockPlusApiCompanion() throws IOException {
            return ICustomTabsServiceDefault();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final boolean ColorUtils() throws IOException {
            return IEngagementSignalsCallbackDefault() != 0;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final String ICustomTabsCallback() throws IOException {
            int iICustomTabsService_Parcel = ICustomTabsService_Parcel();
            if (iICustomTabsService_Parcel > 0) {
                long j = iICustomTabsService_Parcel;
                long j2 = this.WakelockPlusApi;
                long j3 = this.ToggleMessage;
                if (j <= j2 - j3) {
                    byte[] bArr = new byte[iICustomTabsService_Parcel];
                    UnsafeUtil.FlutterError(j3, bArr, 0L, j);
                    String str = new String(bArr, Internal.IsEnabledMessage);
                    this.ToggleMessage += j;
                    return str;
                }
            }
            if (iICustomTabsService_Parcel > 0 && iICustomTabsService_Parcel <= ((int) ((((long) (this._CREATION - this.CoroutineDebuggingKt)) - this.ToggleMessage) + this.WakelockPlusApiCompanion))) {
                byte[] bArr2 = new byte[iICustomTabsService_Parcel];
                ColorUtils(bArr2, iICustomTabsService_Parcel);
                return new String(bArr2, Internal.IsEnabledMessage);
            }
            if (iICustomTabsService_Parcel == 0) {
                return "";
            }
            if (iICustomTabsService_Parcel < 0) {
                throw InvalidProtocolBufferException.WakelockPlusApi();
            }
            throw InvalidProtocolBufferException.Messages_gKt();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final String ICustomTabsCallbackDefault() throws IOException {
            int iICustomTabsService_Parcel = ICustomTabsService_Parcel();
            if (iICustomTabsService_Parcel > 0) {
                long j = iICustomTabsService_Parcel;
                long j2 = this.WakelockPlusApi;
                long j3 = this.ToggleMessage;
                if (j <= j2 - j3) {
                    String strColorUtils = Utf8.ColorUtils(this.ToggleMessageCompanion, (int) (j3 - this.WakelockPlusApiCompanion), iICustomTabsService_Parcel);
                    this.ToggleMessage += j;
                    return strColorUtils;
                }
            }
            if (iICustomTabsService_Parcel >= 0 && iICustomTabsService_Parcel <= ((int) ((((long) (this._CREATION - this.CoroutineDebuggingKt)) - this.ToggleMessage) + this.WakelockPlusApiCompanion))) {
                byte[] bArr = new byte[iICustomTabsService_Parcel];
                ColorUtils(bArr, iICustomTabsService_Parcel);
                return Utf8.FlutterError(bArr, 0, iICustomTabsService_Parcel);
            }
            if (iICustomTabsService_Parcel == 0) {
                return "";
            }
            if (iICustomTabsService_Parcel <= 0) {
                throw InvalidProtocolBufferException.WakelockPlusApi();
            }
            throw InvalidProtocolBufferException.Messages_gKt();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final ByteString ColorUtilsCompanion() throws IOException {
            int iICustomTabsService_Parcel = ICustomTabsService_Parcel();
            if (iICustomTabsService_Parcel > 0) {
                long j = iICustomTabsService_Parcel;
                long j2 = this.WakelockPlusApi;
                long j3 = this.ToggleMessage;
                if (j <= j2 - j3) {
                    if (this.WakelockPlusApiCodec && this.WakelockPlusApiCompanioncodec2) {
                        int i = (int) (j3 - this.Messages_gKt);
                        ByteString byteStringColorUtilsCompanion = ByteString.ColorUtilsCompanion(IsEnabledMessage(i, iICustomTabsService_Parcel + i));
                        this.ToggleMessage += j;
                        return byteStringColorUtilsCompanion;
                    }
                    byte[] bArr = new byte[iICustomTabsService_Parcel];
                    UnsafeUtil.FlutterError(j3, bArr, 0L, j);
                    this.ToggleMessage += j;
                    return ByteString.IsEnabledMessage(bArr);
                }
            }
            if (iICustomTabsService_Parcel > 0 && iICustomTabsService_Parcel <= ((int) ((((long) (this._CREATION - this.CoroutineDebuggingKt)) - this.ToggleMessage) + this.WakelockPlusApiCompanion))) {
                byte[] bArr2 = new byte[iICustomTabsService_Parcel];
                ColorUtils(bArr2, iICustomTabsService_Parcel);
                return ByteString.IsEnabledMessage(bArr2);
            }
            if (iICustomTabsService_Parcel == 0) {
                return ByteString.ColorUtils;
            }
            if (iICustomTabsService_Parcel < 0) {
                throw InvalidProtocolBufferException.WakelockPlusApi();
            }
            throw InvalidProtocolBufferException.Messages_gKt();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int CoroutineDebuggingKt() throws IOException {
            return ICustomTabsService_Parcel();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int Messages_gKt() throws IOException {
            return ICustomTabsService_Parcel();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int WakelockPlusApiCodec() throws IOException {
            return ICustomTabsServiceDefault();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final long WakelockPlusApiCompanionExternalSyntheticLambda0() throws IOException {
            return ICustomTabsServiceStubProxy();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int WakelockPlusApiCompanionExternalSyntheticLambda1() throws IOException {
            int iICustomTabsService_Parcel = ICustomTabsService_Parcel();
            return (iICustomTabsService_Parcel >>> 1) ^ (-(iICustomTabsService_Parcel & 1));
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final long _CREATION() throws IOException {
            long jIEngagementSignalsCallbackDefault = IEngagementSignalsCallbackDefault();
            return (jIEngagementSignalsCallbackDefault >>> 1) ^ (-(1 & jIEngagementSignalsCallbackDefault));
        }

        private int ICustomTabsService_Parcel() throws IOException {
            int i;
            long j = this.ToggleMessage;
            if (this.WakelockPlusApi != j) {
                byte bColorUtils = UnsafeUtil.ColorUtils(j);
                if (bColorUtils >= 0) {
                    this.ToggleMessage++;
                    return bColorUtils;
                }
                if (this.WakelockPlusApi - this.ToggleMessage >= 10) {
                    long j2 = 2 + j;
                    int iColorUtils = bColorUtils ^ (UnsafeUtil.ColorUtils(1 + j) << 7);
                    if (iColorUtils < 0) {
                        i = iColorUtils ^ (-128);
                    } else {
                        long j3 = 3 + j;
                        int iColorUtils2 = iColorUtils ^ (UnsafeUtil.ColorUtils(j2) << Ascii.SO);
                        if (iColorUtils2 >= 0) {
                            i = iColorUtils2 ^ 16256;
                        } else {
                            j2 = 4 + j;
                            int iColorUtils3 = iColorUtils2 ^ (UnsafeUtil.ColorUtils(j3) << Ascii.NAK);
                            if (iColorUtils3 < 0) {
                                i = (-2080896) ^ iColorUtils3;
                            } else {
                                j3 = 5 + j;
                                byte bColorUtils2 = UnsafeUtil.ColorUtils(j2);
                                int i2 = (iColorUtils3 ^ (bColorUtils2 << Ascii.FS)) ^ 266354560;
                                if (bColorUtils2 < 0) {
                                    j2 = 6 + j;
                                    if (UnsafeUtil.ColorUtils(j3) < 0) {
                                        j3 = 7 + j;
                                        if (UnsafeUtil.ColorUtils(j2) < 0) {
                                            j2 = 8 + j;
                                            if (UnsafeUtil.ColorUtils(j3) < 0) {
                                                j3 = 9 + j;
                                                if (UnsafeUtil.ColorUtils(j2) < 0) {
                                                    if (UnsafeUtil.ColorUtils(j3) >= 0) {
                                                        j2 = j + 10;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i = i2;
                                }
                                i = i2;
                            }
                        }
                        j2 = j3;
                    }
                    this.ToggleMessage = j2;
                    return i;
                }
            }
            return (int) ArtificialStackFrames();
        }

        private long IEngagementSignalsCallbackDefault() throws IOException {
            long j;
            long j2;
            int i;
            long j3 = this.ToggleMessage;
            if (this.WakelockPlusApi != j3) {
                byte bColorUtils = UnsafeUtil.ColorUtils(j3);
                if (bColorUtils >= 0) {
                    this.ToggleMessage++;
                    return bColorUtils;
                }
                if (this.WakelockPlusApi - this.ToggleMessage >= 10) {
                    long j4 = 2 + j3;
                    int iColorUtils = bColorUtils ^ (UnsafeUtil.ColorUtils(1 + j3) << 7);
                    if (iColorUtils >= 0) {
                        long j5 = 3 + j3;
                        int iColorUtils2 = iColorUtils ^ (UnsafeUtil.ColorUtils(j4) << Ascii.SO);
                        if (iColorUtils2 >= 0) {
                            j = iColorUtils2 ^ 16256;
                            j4 = j5;
                        } else {
                            j4 = 4 + j3;
                            int iColorUtils3 = iColorUtils2 ^ (UnsafeUtil.ColorUtils(j5) << Ascii.NAK);
                            if (iColorUtils3 < 0) {
                                i = (-2080896) ^ iColorUtils3;
                            } else {
                                long j6 = 5 + j3;
                                long jColorUtils = ((long) iColorUtils3) ^ (((long) UnsafeUtil.ColorUtils(j4)) << 28);
                                if (jColorUtils >= 0) {
                                    j2 = 266354560;
                                } else {
                                    long j7 = 6 + j3;
                                    jColorUtils ^= ((long) UnsafeUtil.ColorUtils(j6)) << 35;
                                    if (jColorUtils < 0) {
                                        j2 = -34093383808L;
                                    } else {
                                        j6 = 7 + j3;
                                        jColorUtils ^= ((long) UnsafeUtil.ColorUtils(j7)) << 42;
                                        if (jColorUtils >= 0) {
                                            j2 = 4363953127296L;
                                        } else {
                                            j7 = 8 + j3;
                                            jColorUtils ^= ((long) UnsafeUtil.ColorUtils(j6)) << 49;
                                            if (jColorUtils < 0) {
                                                j2 = -558586000294016L;
                                            } else {
                                                long j8 = 9 + j3;
                                                long jColorUtils2 = (jColorUtils ^ (((long) UnsafeUtil.ColorUtils(j7)) << 56)) ^ 71499008037633920L;
                                                if (jColorUtils2 >= 0) {
                                                    j = jColorUtils2;
                                                    j4 = j8;
                                                } else if (UnsafeUtil.ColorUtils(j8) >= 0) {
                                                    j4 = j3 + 10;
                                                    j = jColorUtils2;
                                                }
                                            }
                                        }
                                    }
                                    j4 = j7;
                                    j = j2 ^ jColorUtils;
                                }
                                j4 = j6;
                                j = j2 ^ jColorUtils;
                            }
                        }
                        this.ToggleMessage = j4;
                        return j;
                    }
                    i = iColorUtils ^ (-128);
                    j = i;
                    this.ToggleMessage = j4;
                    return j;
                }
            }
            return ArtificialStackFrames();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        final long ArtificialStackFrames() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte bICustomTabsCallbackStubProxy = ICustomTabsCallbackStubProxy();
                j |= ((long) (bICustomTabsCallbackStubProxy & 127)) << i;
                if ((bICustomTabsCallbackStubProxy & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.IsEnabledMessage();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final void FlutterError(int i) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i;
            ICustomTabsService();
        }

        private ByteBuffer IsEnabledMessage(int i, int i2) throws IOException {
            int iPosition = this.ToggleMessageCompanion.position();
            int iLimit = this.ToggleMessageCompanion.limit();
            try {
                try {
                    this.ToggleMessageCompanion.position(i);
                    this.ToggleMessageCompanion.limit(i2);
                    return this.ToggleMessageCompanion.slice();
                } catch (IllegalArgumentException unused) {
                    throw InvalidProtocolBufferException.Messages_gKt();
                }
            } finally {
                this.ToggleMessageCompanion.position(iPosition);
                this.ToggleMessageCompanion.limit(iLimit);
            }
        }

        private void ColorUtils(byte[] bArr, int i) throws IOException {
            if (i < 0 || i > ((int) ((((long) (this._CREATION - this.CoroutineDebuggingKt)) - this.ToggleMessage) + this.WakelockPlusApiCompanion))) {
                if (i > 0) {
                    throw InvalidProtocolBufferException.Messages_gKt();
                }
                if (i != 0) {
                    throw InvalidProtocolBufferException.WakelockPlusApi();
                }
                return;
            }
            int i2 = i;
            while (i2 > 0) {
                if (this.WakelockPlusApi - this.ToggleMessage == 0) {
                    ICustomTabsCallback_Parcel();
                }
                int iMin = Math.min(i2, (int) (this.WakelockPlusApi - this.ToggleMessage));
                long j = iMin;
                UnsafeUtil.FlutterError(this.ToggleMessage, bArr, i - i2, j);
                i2 -= iMin;
                this.ToggleMessage += j;
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int IsEnabledMessageCompanion(int i) throws InvalidProtocolBufferException {
            if (i < 0) {
                throw InvalidProtocolBufferException.WakelockPlusApi();
            }
            int i2 = i + ((int) ((((long) (this.CoroutineDebuggingKt - this._BOUNDARY)) + this.ToggleMessage) - this.WakelockPlusApiCompanion));
            int i3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (i2 > i3) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i2;
            ICustomTabsService();
            return i3;
        }

        private byte ICustomTabsCallbackStubProxy() throws IOException {
            if (this.WakelockPlusApi - this.ToggleMessage == 0) {
                ICustomTabsCallback_Parcel();
            }
            long j = this.ToggleMessage;
            this.ToggleMessage = 1 + j;
            return UnsafeUtil.ColorUtils(j);
        }

        private int ICustomTabsServiceDefault() throws IOException {
            long j = this.WakelockPlusApi;
            long j2 = this.ToggleMessage;
            if (j - j2 >= 4) {
                this.ToggleMessage = 4 + j2;
                return (UnsafeUtil.ColorUtils(j2) & 255) | ((UnsafeUtil.ColorUtils(1 + j2) & 255) << 8) | ((UnsafeUtil.ColorUtils(2 + j2) & 255) << 16) | ((UnsafeUtil.ColorUtils(j2 + 3) & 255) << 24);
            }
            return (ICustomTabsCallbackStubProxy() & 255) | ((ICustomTabsCallbackStubProxy() & 255) << 8) | ((ICustomTabsCallbackStubProxy() & 255) << 16) | ((ICustomTabsCallbackStubProxy() & 255) << 24);
        }

        private long ICustomTabsServiceStubProxy() throws IOException {
            long j;
            long jICustomTabsCallbackStubProxy;
            byte bICustomTabsCallbackStubProxy;
            long j2 = this.WakelockPlusApi;
            long j3 = this.ToggleMessage;
            if (j2 - j3 >= 8) {
                this.ToggleMessage = 8 + j3;
                jICustomTabsCallbackStubProxy = ((((long) UnsafeUtil.ColorUtils(j3 + 5)) & 255) << 40) | (UnsafeUtil.ColorUtils(j3) & 255) | ((UnsafeUtil.ColorUtils(1 + j3) & 255) << 8) | ((UnsafeUtil.ColorUtils(j3 + 2) & 255) << 16) | ((UnsafeUtil.ColorUtils(j3 + 3) & 255) << 24) | ((UnsafeUtil.ColorUtils(j3 + 4) & 255) << 32) | ((((long) UnsafeUtil.ColorUtils(j3 + 6)) & 255) << 48);
                bICustomTabsCallbackStubProxy = UnsafeUtil.ColorUtils(j3 + 7);
                j = 255;
            } else {
                j = 255;
                jICustomTabsCallbackStubProxy = (((long) ICustomTabsCallbackStubProxy()) & 255) | ((((long) ICustomTabsCallbackStubProxy()) & 255) << 8) | ((((long) ICustomTabsCallbackStubProxy()) & 255) << 16) | ((((long) ICustomTabsCallbackStubProxy()) & 255) << 24) | ((((long) ICustomTabsCallbackStubProxy()) & 255) << 32) | ((((long) ICustomTabsCallbackStubProxy()) & 255) << 40) | ((((long) ICustomTabsCallbackStubProxy()) & 255) << 48);
                bICustomTabsCallbackStubProxy = ICustomTabsCallbackStubProxy();
            }
            return jICustomTabsCallbackStubProxy | ((((long) bICustomTabsCallbackStubProxy) & j) << 56);
        }

        private void ToggleMessageCompanion(int i) throws IOException {
            if (i < 0 || i > (((long) (this._CREATION - this.CoroutineDebuggingKt)) - this.ToggleMessage) + this.WakelockPlusApiCompanion) {
                if (i < 0) {
                    throw InvalidProtocolBufferException.WakelockPlusApi();
                }
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            while (i > 0) {
                if (this.WakelockPlusApi - this.ToggleMessage == 0) {
                    ICustomTabsCallback_Parcel();
                }
                int iMin = Math.min(i, (int) (this.WakelockPlusApi - this.ToggleMessage));
                i -= iMin;
                this.ToggleMessage += (long) iMin;
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final boolean FlutterError() throws IOException {
            return (((long) this.CoroutineDebuggingKt) + this.ToggleMessage) - this.WakelockPlusApiCompanion == ((long) this._CREATION);
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        public final int IsEnabledMessageCompanion() {
            return (int) ((((long) (this.CoroutineDebuggingKt - this._BOUNDARY)) + this.ToggleMessage) - this.WakelockPlusApiCompanion);
        }

        private void ICustomTabsService() {
            int i = this._CREATION + this.ColorUtils;
            this._CREATION = i;
            int i2 = i - this._BOUNDARY;
            int i3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (i2 <= i3) {
                this.ColorUtils = 0;
                return;
            }
            int i4 = i2 - i3;
            this.ColorUtils = i4;
            this._CREATION = i - i4;
        }
    }
}

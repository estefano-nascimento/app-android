package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.Writer;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class UnknownFieldSetLite {
    private static final UnknownFieldSetLite ToggleMessage = new UnknownFieldSetLite(0, new int[0], new Object[0], false);
    int ColorUtils;
    Object[] ColorUtilsCompanion;
    boolean FlutterError;
    int[] IsEnabledMessage;
    int IsEnabledMessageCompanion;

    static UnknownFieldSetLite FlutterError() {
        return new UnknownFieldSetLite();
    }

    static UnknownFieldSetLite IsEnabledMessage(UnknownFieldSetLite unknownFieldSetLite, UnknownFieldSetLite unknownFieldSetLite2) {
        int i = unknownFieldSetLite.IsEnabledMessageCompanion + unknownFieldSetLite2.IsEnabledMessageCompanion;
        int[] iArrCopyOf = Arrays.copyOf(unknownFieldSetLite.IsEnabledMessage, i);
        System.arraycopy(unknownFieldSetLite2.IsEnabledMessage, 0, iArrCopyOf, unknownFieldSetLite.IsEnabledMessageCompanion, unknownFieldSetLite2.IsEnabledMessageCompanion);
        Object[] objArrCopyOf = Arrays.copyOf(unknownFieldSetLite.ColorUtilsCompanion, i);
        System.arraycopy(unknownFieldSetLite2.ColorUtilsCompanion, 0, objArrCopyOf, unknownFieldSetLite.IsEnabledMessageCompanion, unknownFieldSetLite2.IsEnabledMessageCompanion);
        return new UnknownFieldSetLite(i, iArrCopyOf, objArrCopyOf, true);
    }

    private UnknownFieldSetLite() {
        this(0, new int[8], new Object[8], true);
    }

    private UnknownFieldSetLite(int i, int[] iArr, Object[] objArr, boolean z) {
        this.ColorUtils = -1;
        this.IsEnabledMessageCompanion = i;
        this.IsEnabledMessage = iArr;
        this.ColorUtilsCompanion = objArr;
        this.FlutterError = z;
    }

    public final void FlutterError(Writer writer) throws IOException {
        if (this.IsEnabledMessageCompanion == 0) {
            return;
        }
        if (writer.IsEnabledMessageCompanion() == Writer.FieldOrder.ASCENDING) {
            for (int i = 0; i < this.IsEnabledMessageCompanion; i++) {
                FlutterError(this.IsEnabledMessage[i], this.ColorUtilsCompanion[i], writer);
            }
            return;
        }
        for (int i2 = this.IsEnabledMessageCompanion - 1; i2 >= 0; i2--) {
            FlutterError(this.IsEnabledMessage[i2], this.ColorUtilsCompanion[i2], writer);
        }
    }

    private static void FlutterError(int i, Object obj, Writer writer) throws IOException {
        int iIsEnabledMessage = WireFormat.IsEnabledMessage(i);
        int iFlutterError = WireFormat.FlutterError(i);
        if (iFlutterError == 0) {
            writer.IsEnabledMessage(iIsEnabledMessage, ((Long) obj).longValue());
            return;
        }
        if (iFlutterError == 1) {
            writer.FlutterError(iIsEnabledMessage, ((Long) obj).longValue());
            return;
        }
        if (iFlutterError == 2) {
            writer.FlutterError(iIsEnabledMessage, (ByteString) obj);
            return;
        }
        if (iFlutterError != 3) {
            if (iFlutterError == 5) {
                writer.FlutterError(iIsEnabledMessage, ((Integer) obj).intValue());
                return;
            }
            throw new RuntimeException(InvalidProtocolBufferException.FlutterError());
        }
        if (writer.IsEnabledMessageCompanion() == Writer.FieldOrder.ASCENDING) {
            writer.WakelockPlusApi(iIsEnabledMessage);
            ((UnknownFieldSetLite) obj).FlutterError(writer);
            writer.ToggleMessageCompanion(iIsEnabledMessage);
        } else {
            writer.ToggleMessageCompanion(iIsEnabledMessage);
            ((UnknownFieldSetLite) obj).FlutterError(writer);
            writer.WakelockPlusApi(iIsEnabledMessage);
        }
    }

    public final int IsEnabledMessage() {
        int iIsEnabledMessageCompanion;
        int i = this.ColorUtils;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.IsEnabledMessageCompanion; i3++) {
            int i4 = this.IsEnabledMessage[i3];
            int iIsEnabledMessage = WireFormat.IsEnabledMessage(i4);
            int iFlutterError = WireFormat.FlutterError(i4);
            if (iFlutterError == 0) {
                iIsEnabledMessageCompanion = CodedOutputStream.IsEnabledMessageCompanion(iIsEnabledMessage, ((Long) this.ColorUtilsCompanion[i3]).longValue());
            } else if (iFlutterError == 1) {
                iIsEnabledMessageCompanion = CodedOutputStream.IsEnabledMessage(iIsEnabledMessage);
            } else if (iFlutterError == 2) {
                iIsEnabledMessageCompanion = CodedOutputStream.ColorUtils(iIsEnabledMessage, (ByteString) this.ColorUtilsCompanion[i3]);
            } else if (iFlutterError == 3) {
                iIsEnabledMessageCompanion = (CodedOutputStream.WakelockPlusApiCompanioncodec2(iIsEnabledMessage) * 2) + ((UnknownFieldSetLite) this.ColorUtilsCompanion[i3]).IsEnabledMessage();
            } else if (iFlutterError == 5) {
                iIsEnabledMessageCompanion = CodedOutputStream.IsEnabledMessageCompanion(iIsEnabledMessage);
            } else {
                throw new IllegalStateException(InvalidProtocolBufferException.FlutterError());
            }
            i2 += iIsEnabledMessageCompanion;
        }
        this.ColorUtils = i2;
        return i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof UnknownFieldSetLite)) {
            return false;
        }
        UnknownFieldSetLite unknownFieldSetLite = (UnknownFieldSetLite) obj;
        int i = this.IsEnabledMessageCompanion;
        if (i == unknownFieldSetLite.IsEnabledMessageCompanion) {
            int[] iArr = this.IsEnabledMessage;
            int[] iArr2 = unknownFieldSetLite.IsEnabledMessage;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.ColorUtilsCompanion;
                    Object[] objArr2 = unknownFieldSetLite.ColorUtilsCompanion;
                    int i3 = this.IsEnabledMessageCompanion;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (objArr[i4].equals(objArr2[i4])) {
                        }
                    }
                    return true;
                }
                if (iArr[i2] != iArr2[i2]) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    final void ColorUtils(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.IsEnabledMessageCompanion; i2++) {
            MessageLiteToString.IsEnabledMessage(sb, i, String.valueOf(WireFormat.IsEnabledMessage(this.IsEnabledMessage[i2])), this.ColorUtilsCompanion[i2]);
        }
    }

    final void FlutterError(int i, Object obj) {
        if (this.FlutterError) {
            ColorUtilsCompanion();
            int[] iArr = this.IsEnabledMessage;
            int i2 = this.IsEnabledMessageCompanion;
            iArr[i2] = i;
            this.ColorUtilsCompanion[i2] = obj;
            this.IsEnabledMessageCompanion = i2 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    private void ColorUtilsCompanion() {
        int i = this.IsEnabledMessageCompanion;
        int[] iArr = this.IsEnabledMessage;
        if (i == iArr.length) {
            int i2 = i + (i < 4 ? 8 : i >> 1);
            this.IsEnabledMessage = Arrays.copyOf(iArr, i2);
            this.ColorUtilsCompanion = Arrays.copyOf(this.ColorUtilsCompanion, i2);
        }
    }

    public final int hashCode() {
        int i = this.IsEnabledMessageCompanion;
        int[] iArr = this.IsEnabledMessage;
        int iHashCode = 17;
        int i2 = 17;
        for (int i3 = 0; i3 < i; i3++) {
            i2 = (i2 * 31) + iArr[i3];
        }
        Object[] objArr = this.ColorUtilsCompanion;
        int i4 = this.IsEnabledMessageCompanion;
        int i5 = (((i + 527) * 31) + i2) * 31;
        for (int i6 = 0; i6 < i4; i6++) {
            iHashCode = (iHashCode * 31) + objArr[i6].hashCode();
        }
        return i5 + iHashCode;
    }

    public static UnknownFieldSetLite IsEnabledMessageCompanion() {
        return ToggleMessage;
    }
}

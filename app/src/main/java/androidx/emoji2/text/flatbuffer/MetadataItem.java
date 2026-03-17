package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class MetadataItem extends Table {

    /* JADX INFO: loaded from: classes6.dex */
    public static final class Vector extends BaseVector {
    }

    public final int ColorUtils() {
        int iIsEnabledMessage = IsEnabledMessage(4);
        if (iIsEnabledMessage != 0) {
            return this.FlutterError.getInt(iIsEnabledMessage + this.IsEnabledMessageCompanion);
        }
        return 0;
    }

    public final boolean ColorUtilsCompanion() {
        int iIsEnabledMessage = IsEnabledMessage(6);
        return (iIsEnabledMessage == 0 || this.FlutterError.get(iIsEnabledMessage + this.IsEnabledMessageCompanion) == 0) ? false : true;
    }

    public final short FlutterError() {
        int iIsEnabledMessage = IsEnabledMessage(8);
        if (iIsEnabledMessage != 0) {
            return this.FlutterError.getShort(iIsEnabledMessage + this.IsEnabledMessageCompanion);
        }
        return (short) 0;
    }

    public final short WakelockPlusApi() {
        int iIsEnabledMessage = IsEnabledMessage(12);
        if (iIsEnabledMessage != 0) {
            return this.FlutterError.getShort(iIsEnabledMessage + this.IsEnabledMessageCompanion);
        }
        return (short) 0;
    }

    public final short IsEnabledMessageCompanion() {
        int iIsEnabledMessage = IsEnabledMessage(14);
        if (iIsEnabledMessage != 0) {
            return this.FlutterError.getShort(iIsEnabledMessage + this.IsEnabledMessageCompanion);
        }
        return (short) 0;
    }

    public final int ColorUtils(int i) {
        int iIsEnabledMessage = IsEnabledMessage(16);
        if (iIsEnabledMessage != 0) {
            return this.FlutterError.getInt(ColorUtilsCompanion(iIsEnabledMessage) + (i * 4));
        }
        return 0;
    }

    public final int IsEnabledMessage() {
        int iIsEnabledMessage = IsEnabledMessage(16);
        if (iIsEnabledMessage != 0) {
            return FlutterError(iIsEnabledMessage);
        }
        return 0;
    }

    public final MetadataItem ColorUtils(int i, ByteBuffer byteBuffer) {
        ColorUtilsCompanion(i, byteBuffer);
        return this;
    }
}

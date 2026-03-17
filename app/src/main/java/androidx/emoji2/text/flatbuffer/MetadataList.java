package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
public final class MetadataList extends Table {

    /* JADX INFO: loaded from: classes6.dex */
    public static final class Vector extends BaseVector {
    }

    public static MetadataList FlutterError(ByteBuffer byteBuffer) {
        MetadataList metadataList = new MetadataList();
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        metadataList.ColorUtilsCompanion(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
        return metadataList;
    }

    public final int IsEnabledMessageCompanion() {
        int iIsEnabledMessage = IsEnabledMessage(4);
        if (iIsEnabledMessage != 0) {
            return this.FlutterError.getInt(iIsEnabledMessage + this.IsEnabledMessageCompanion);
        }
        return 0;
    }

    public final MetadataItem ColorUtils(MetadataItem metadataItem, int i) {
        int iIsEnabledMessage = IsEnabledMessage(6);
        if (iIsEnabledMessage != 0) {
            return metadataItem.ColorUtils(IsEnabledMessageCompanion(ColorUtilsCompanion(iIsEnabledMessage) + (i * 4)), this.FlutterError);
        }
        return null;
    }

    public final int ColorUtilsCompanion() {
        int iIsEnabledMessage = IsEnabledMessage(6);
        if (iIsEnabledMessage != 0) {
            return FlutterError(iIsEnabledMessage);
        }
        return 0;
    }
}

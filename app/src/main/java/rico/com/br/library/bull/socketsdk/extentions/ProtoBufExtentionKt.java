package rico.com.br.library.bull.socketsdk.extentions;

import com.google.common.base.Ascii;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0005\u001a\u00020\u0007*\u00020\u0001¢\u0006\u0004\b\u0005\u0010\b\u001a\u0011\u0010\t\u001a\u00020\u0007*\u00020\u0001¢\u0006\u0004\b\t\u0010\b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "", "p0", "", "p1", "IsEnabledMessageCompanion", "(Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;[BZ)[B", "", "([B)I", "IsEnabledMessage"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ProtoBufExtentionKt {
    public static final byte[] IsEnabledMessageCompanion(MessageType messageType, byte[] bArr, boolean z) throws IOException {
        Intrinsics.checkNotNullParameter(messageType, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (z) {
            int length = bArr.length;
            byteArrayOutputStream.write(new byte[]{(byte) length, (byte) (length >> 8), (byte) (length >> 16), (byte) (length >> 24)});
        }
        int i = messageType.FlutterError;
        byteArrayOutputStream.write(new byte[]{(byte) i, (byte) (i >> 8)});
        byteArrayOutputStream.write(bArr);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "");
        return byteArray;
    }

    public static final int IsEnabledMessageCompanion(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "");
        return (bArr[0] & 255) | ((bArr[1] & 255) << 8);
    }

    public static final int IsEnabledMessage(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "");
        return (bArr[0] & 255) | (bArr[3] << Ascii.CAN) | ((bArr[2] & 255) << 16) | ((bArr[1] & 255) << 8);
    }
}

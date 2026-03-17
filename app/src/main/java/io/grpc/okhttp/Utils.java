package io.grpc.okhttp;

import io.grpc.InternalMetadata;
import io.grpc.Metadata;
import io.grpc.internal.TransportFrameUtil;
import io.grpc.okhttp.internal.framed.Header;
import java.util.List;
import java.util.logging.Logger;
import javax.annotation.CheckReturnValue;

/* JADX INFO: loaded from: classes5.dex */
class Utils {
    private static final Logger ColorUtils = Logger.getLogger(Utils.class.getName());

    public static Metadata IsEnabledMessageCompanion(List<Header> list) {
        return InternalMetadata.IsEnabledMessageCompanion(ColorUtilsCompanion(list));
    }

    public static Metadata ColorUtils(List<Header> list) {
        return InternalMetadata.IsEnabledMessageCompanion(ColorUtilsCompanion(list));
    }

    @CheckReturnValue
    private static byte[][] ColorUtilsCompanion(List<Header> list) {
        byte[][] bArr = new byte[list.size() * 2][];
        int i = 0;
        for (Header header : list) {
            bArr[i] = header.WakelockPlusApi.WakelockPlusApiCompanion();
            bArr[i + 1] = header.ToggleMessage.WakelockPlusApiCompanion();
            i += 2;
        }
        return TransportFrameUtil.FlutterError(bArr);
    }

    private Utils() {
    }
}

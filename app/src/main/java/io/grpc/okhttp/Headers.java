package io.grpc.okhttp;

import com.google.common.base.Preconditions;
import io.grpc.InternalMetadata;
import io.grpc.Metadata;
import io.grpc.internal.GrpcUtil;
import io.grpc.internal.TransportFrameUtil;
import io.grpc.okhttp.internal.framed.Header;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
class Headers {
    public static final Header IsEnabledMessage = new Header(Header.WakelockPlusApiCompanion, "https");
    public static final Header FlutterError = new Header(Header.WakelockPlusApiCompanion, "http");
    public static final Header ColorUtils = new Header(Header.FlutterError, "POST");
    public static final Header IsEnabledMessageCompanion = new Header(Header.FlutterError, "GET");
    public static final Header ColorUtilsCompanion = new Header(GrpcUtil.ToggleMessage.ColorUtils, "application/grpc");
    public static final Header ToggleMessage = new Header("te", "trailers");

    Headers() {
    }

    public static List<Header> FlutterError(Metadata metadata, String str, String str2, String str3, boolean z, boolean z2) {
        Preconditions.checkNotNull(metadata, "headers");
        Preconditions.checkNotNull(str, "defaultPath");
        Preconditions.checkNotNull(str2, "authority");
        metadata.ColorUtils(GrpcUtil.ToggleMessage);
        metadata.ColorUtils(GrpcUtil.CoroutineDebuggingKt);
        metadata.ColorUtils(GrpcUtil._CREATION);
        ArrayList arrayList = new ArrayList(InternalMetadata.FlutterError(metadata) + 7);
        if (z2) {
            arrayList.add(FlutterError);
        } else {
            arrayList.add(IsEnabledMessage);
        }
        if (z) {
            arrayList.add(IsEnabledMessageCompanion);
        } else {
            arrayList.add(ColorUtils);
        }
        arrayList.add(new Header(Header.IsEnabledMessage, str2));
        arrayList.add(new Header(Header.ColorUtils, str));
        arrayList.add(new Header(GrpcUtil._CREATION.ColorUtils, str3));
        arrayList.add(ColorUtilsCompanion);
        arrayList.add(ToggleMessage);
        return ColorUtils(arrayList, metadata);
    }

    public static List<Header> ColorUtils(Metadata metadata, boolean z) {
        if (!z) {
            return IsEnabledMessageCompanion(metadata);
        }
        metadata.ColorUtils(GrpcUtil.ToggleMessage);
        metadata.ColorUtils(GrpcUtil.CoroutineDebuggingKt);
        metadata.ColorUtils(GrpcUtil._CREATION);
        return ColorUtils(new ArrayList(InternalMetadata.FlutterError(metadata)), metadata);
    }

    public static List<Header> IsEnabledMessage(int i, String str, Metadata metadata) {
        ArrayList arrayList = new ArrayList(InternalMetadata.FlutterError(metadata) + 2);
        ByteString byteString = Header.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("");
        sb.append(i);
        arrayList.add(new Header(byteString, sb.toString()));
        arrayList.add(new Header(GrpcUtil.ToggleMessage.ColorUtils, str));
        return ColorUtils(arrayList, metadata);
    }

    private static List<Header> ColorUtils(List<Header> list, Metadata metadata) {
        byte[][] bArrColorUtils = TransportFrameUtil.ColorUtils(metadata);
        for (int i = 0; i < bArrColorUtils.length; i += 2) {
            ByteString byteStringIsEnabledMessage = ByteString.IsEnabledMessage(bArrColorUtils[i]);
            if (byteStringIsEnabledMessage.ColorUtilsCompanion() != 0 && byteStringIsEnabledMessage.ColorUtils(0) != 58) {
                list.add(new Header(byteStringIsEnabledMessage, ByteString.IsEnabledMessage(bArrColorUtils[i + 1])));
            }
        }
        return list;
    }

    public static List<Header> IsEnabledMessageCompanion(Metadata metadata) {
        metadata.ColorUtils(GrpcUtil.ToggleMessage);
        metadata.ColorUtils(GrpcUtil.CoroutineDebuggingKt);
        metadata.ColorUtils(GrpcUtil._CREATION);
        ArrayList arrayList = new ArrayList(InternalMetadata.FlutterError(metadata) + 2);
        arrayList.add(new Header(Header.IsEnabledMessageCompanion, "200"));
        arrayList.add(ColorUtilsCompanion);
        return ColorUtils(arrayList, metadata);
    }
}

package io.grpc.okhttp.internal.framed;

import okio.ByteString;
import okio.Platform;

/* JADX INFO: loaded from: classes5.dex */
public final class Header {
    public final ByteString ToggleMessage;
    final int ToggleMessageCompanion;
    public final ByteString WakelockPlusApi;
    public static final ByteString IsEnabledMessageCompanion = ByteString.ColorUtilsCompanion(okhttp3.internal.http2.Header.RESPONSE_STATUS_UTF8);
    public static final ByteString FlutterError = ByteString.ColorUtilsCompanion(okhttp3.internal.http2.Header.TARGET_METHOD_UTF8);
    public static final ByteString ColorUtils = ByteString.ColorUtilsCompanion(okhttp3.internal.http2.Header.TARGET_PATH_UTF8);
    public static final ByteString WakelockPlusApiCompanion = ByteString.ColorUtilsCompanion(okhttp3.internal.http2.Header.TARGET_SCHEME_UTF8);
    public static final ByteString IsEnabledMessage = ByteString.ColorUtilsCompanion(okhttp3.internal.http2.Header.TARGET_AUTHORITY_UTF8);
    public static final ByteString ColorUtilsCompanion = ByteString.ColorUtilsCompanion(":host");
    public static final ByteString Messages_gKt = ByteString.ColorUtilsCompanion(":version");

    public Header(String str, String str2) {
        this(ByteString.ColorUtilsCompanion(str), ByteString.ColorUtilsCompanion(str2));
    }

    public Header(ByteString byteString, String str) {
        this(byteString, ByteString.ColorUtilsCompanion(str));
    }

    public Header(ByteString byteString, ByteString byteString2) {
        this.WakelockPlusApi = byteString;
        this.ToggleMessage = byteString2;
        this.ToggleMessageCompanion = byteString.ColorUtilsCompanion() + 32 + byteString2.ColorUtilsCompanion();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Header)) {
            return false;
        }
        Header header = (Header) obj;
        return this.WakelockPlusApi.equals(header.WakelockPlusApi) && this.ToggleMessage.equals(header.ToggleMessage);
    }

    public final int hashCode() {
        return ((this.WakelockPlusApi.hashCode() + 527) * 31) + this.ToggleMessage.hashCode();
    }

    public final String toString() {
        Object[] objArr = new Object[2];
        ByteString byteString = this.WakelockPlusApi;
        String strColorUtils = byteString.utf8;
        if (strColorUtils == null) {
            strColorUtils = Platform.ColorUtils(byteString.getData());
            byteString.utf8 = strColorUtils;
        }
        objArr[0] = strColorUtils;
        ByteString byteString2 = this.ToggleMessage;
        String strColorUtils2 = byteString2.utf8;
        if (strColorUtils2 == null) {
            strColorUtils2 = Platform.ColorUtils(byteString2.getData());
            byteString2.utf8 = strColorUtils2;
        }
        objArr[1] = strColorUtils2;
        return String.format("%s: %s", objArr);
    }
}

package okhttp3.internal.http2;

import com.dynatrace.android.agent.Global;
import okhttp3.internal.Util;
import okio.ByteString;
import okio.Platform;

/* JADX INFO: loaded from: classes5.dex */
public final class Header {
    final int hpackSize;
    public final ByteString name;
    public final ByteString value;
    public static final ByteString PSEUDO_PREFIX = ByteString.ColorUtilsCompanion(Global.COLON);
    public static final String RESPONSE_STATUS_UTF8 = ":status";
    public static final ByteString RESPONSE_STATUS = ByteString.ColorUtilsCompanion(RESPONSE_STATUS_UTF8);
    public static final String TARGET_METHOD_UTF8 = ":method";
    public static final ByteString TARGET_METHOD = ByteString.ColorUtilsCompanion(TARGET_METHOD_UTF8);
    public static final String TARGET_PATH_UTF8 = ":path";
    public static final ByteString TARGET_PATH = ByteString.ColorUtilsCompanion(TARGET_PATH_UTF8);
    public static final String TARGET_SCHEME_UTF8 = ":scheme";
    public static final ByteString TARGET_SCHEME = ByteString.ColorUtilsCompanion(TARGET_SCHEME_UTF8);
    public static final String TARGET_AUTHORITY_UTF8 = ":authority";
    public static final ByteString TARGET_AUTHORITY = ByteString.ColorUtilsCompanion(TARGET_AUTHORITY_UTF8);

    public Header(String str, String str2) {
        this(ByteString.ColorUtilsCompanion(str), ByteString.ColorUtilsCompanion(str2));
    }

    public Header(ByteString byteString, String str) {
        this(byteString, ByteString.ColorUtilsCompanion(str));
    }

    public Header(ByteString byteString, ByteString byteString2) {
        this.name = byteString;
        this.value = byteString2;
        this.hpackSize = byteString.ColorUtilsCompanion() + 32 + byteString2.ColorUtilsCompanion();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Header)) {
            return false;
        }
        Header header = (Header) obj;
        return this.name.equals(header.name) && this.value.equals(header.value);
    }

    public final int hashCode() {
        return ((this.name.hashCode() + 527) * 31) + this.value.hashCode();
    }

    public final String toString() {
        Object[] objArr = new Object[2];
        ByteString byteString = this.name;
        String strColorUtils = byteString.utf8;
        if (strColorUtils == null) {
            strColorUtils = Platform.ColorUtils(byteString.getData());
            byteString.utf8 = strColorUtils;
        }
        objArr[0] = strColorUtils;
        ByteString byteString2 = this.value;
        String strColorUtils2 = byteString2.utf8;
        if (strColorUtils2 == null) {
            strColorUtils2 = Platform.ColorUtils(byteString2.getData());
            byteString2.utf8 = strColorUtils2;
        }
        objArr[1] = strColorUtils2;
        return Util.format("%s: %s", objArr);
    }
}

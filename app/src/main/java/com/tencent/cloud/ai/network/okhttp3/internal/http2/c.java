package com.tencent.cloud.ai.network.okhttp3.internal.http2;

import com.dynatrace.android.agent.Global;
import com.tencent.cloud.ai.network.okio.ByteString;
import okhttp3.internal.http2.Header;

/* JADX INFO: loaded from: classes10.dex */
public final class c {
    public final ByteString Messages_gKt;
    public final ByteString WakelockPlusApi;
    public final int WakelockPlusApiCompanion;
    public static final ByteString ColorUtils = ByteString.IsEnabledMessageCompanion(Global.COLON);
    public static final ByteString IsEnabledMessageCompanion = ByteString.IsEnabledMessageCompanion(Header.RESPONSE_STATUS_UTF8);
    public static final ByteString IsEnabledMessage = ByteString.IsEnabledMessageCompanion(Header.TARGET_METHOD_UTF8);
    public static final ByteString FlutterError = ByteString.IsEnabledMessageCompanion(Header.TARGET_PATH_UTF8);
    public static final ByteString ColorUtilsCompanion = ByteString.IsEnabledMessageCompanion(Header.TARGET_SCHEME_UTF8);
    public static final ByteString ToggleMessage = ByteString.IsEnabledMessageCompanion(Header.TARGET_AUTHORITY_UTF8);

    public c(String str, String str2) {
        this(ByteString.IsEnabledMessageCompanion(str), ByteString.IsEnabledMessageCompanion(str2));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.WakelockPlusApi.equals(cVar.WakelockPlusApi) && this.Messages_gKt.equals(cVar.Messages_gKt);
    }

    public final int hashCode() {
        return ((this.WakelockPlusApi.hashCode() + 527) * 31) + this.Messages_gKt.hashCode();
    }

    public final String toString() {
        return com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessageCompanion("%s: %s", this.WakelockPlusApi.WakelockPlusApiCompanion(), this.Messages_gKt.WakelockPlusApiCompanion());
    }

    public c(ByteString byteString, ByteString byteString2) {
        this.WakelockPlusApi = byteString;
        this.Messages_gKt = byteString2;
        this.WakelockPlusApiCompanion = byteString.FlutterError() + 32 + byteString2.FlutterError();
    }
}

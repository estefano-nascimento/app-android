package io.grpc.okhttp.internal;

import com.dynatrace.android.agent.Global;
import java.io.UnsupportedEncodingException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class Credentials {
    private Credentials() {
    }

    public static String ColorUtilsCompanion(String str, String str2) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(Global.COLON);
            sb.append(str2);
            String strColorUtils = ByteString.IsEnabledMessage(sb.toString().getBytes("ISO-8859-1")).ColorUtils();
            StringBuilder sb2 = new StringBuilder("Basic ");
            sb2.append(strColorUtils);
            return sb2.toString();
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError();
        }
    }
}

package okhttp3;

import com.dynatrace.android.agent.Global;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Credentials {
    private Credentials() {
    }

    public static String basic(String str, String str2) {
        return basic(str, str2, StandardCharsets.ISO_8859_1);
    }

    public static String basic(String str, String str2, Charset charset) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(Global.COLON);
        sb.append(str2);
        String strColorUtils = ByteString.IsEnabledMessage(sb.toString(), charset).ColorUtils();
        StringBuilder sb2 = new StringBuilder("Basic ");
        sb2.append(strColorUtils);
        return sb2.toString();
    }
}

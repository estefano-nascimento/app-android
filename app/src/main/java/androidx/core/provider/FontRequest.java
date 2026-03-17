package androidx.core.provider;

import android.util.Base64;
import androidx.core.util.Preconditions;
import com.dynatrace.android.agent.Global;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class FontRequest {
    final List<List<byte[]>> ColorUtils;
    final String ColorUtilsCompanion;
    final int FlutterError;
    final String IsEnabledMessage;
    final String IsEnabledMessageCompanion;
    final String ToggleMessage;

    public FontRequest(String str, String str2, String str3, List<List<byte[]>> list) {
        this.IsEnabledMessageCompanion = (String) Preconditions.IsEnabledMessage(str);
        this.IsEnabledMessage = (String) Preconditions.IsEnabledMessage(str2);
        this.ToggleMessage = (String) Preconditions.IsEnabledMessage(str3);
        this.ColorUtils = (List) Preconditions.IsEnabledMessage(list);
        this.FlutterError = 0;
        this.ColorUtilsCompanion = IsEnabledMessageCompanion(str, str2, str3);
    }

    public FontRequest(String str, String str2, String str3, int i) {
        this.IsEnabledMessageCompanion = (String) Preconditions.IsEnabledMessage(str);
        this.IsEnabledMessage = (String) Preconditions.IsEnabledMessage(str2);
        this.ToggleMessage = (String) Preconditions.IsEnabledMessage(str3);
        this.ColorUtils = null;
        Preconditions.ColorUtils(i != 0);
        this.FlutterError = i;
        this.ColorUtilsCompanion = IsEnabledMessageCompanion(str, str2, str3);
    }

    private static String IsEnabledMessageCompanion(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(Global.HYPHEN);
        sb.append(str2);
        sb.append(Global.HYPHEN);
        sb.append(str3);
        return sb.toString();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder("FontRequest {mProviderAuthority: ");
        sb2.append(this.IsEnabledMessageCompanion);
        sb2.append(", mProviderPackage: ");
        sb2.append(this.IsEnabledMessage);
        sb2.append(", mQuery: ");
        sb2.append(this.ToggleMessage);
        sb2.append(", mCertificates:");
        sb.append(sb2.toString());
        for (int i = 0; i < this.ColorUtils.size(); i++) {
            sb.append(" [");
            List<byte[]> list = this.ColorUtils.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        StringBuilder sb3 = new StringBuilder("mCertificatesArray: ");
        sb3.append(this.FlutterError);
        sb.append(sb3.toString());
        return sb.toString();
    }
}

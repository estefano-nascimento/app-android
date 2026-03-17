package x;

import br.com.xpinc.xmd.external.exception.Codes;
import br.com.xpinc.xmd.external.exception.XmdException;
import com.dynatrace.android.agent.AdkSettings;
import com.google.gson.JsonIOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class w1 implements v1 {
    public final k1 ColorUtils;
    public final y1 ColorUtilsCompanion;
    public final c2 IsEnabledMessageCompanion;

    @Override // x.v1
    public final String ColorUtils(String str, String str2, String str3, String str4) throws XmdException {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str4, "");
        try {
            return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(new a2(str, str2, str3, str4)).FlutterError;
        } catch (JsonIOException unused) {
            throw new XmdException(Codes.CODE_001, null, 2, null);
        }
    }

    @Override // x.v1
    public final String ColorUtilsCompanion(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        return this.ColorUtils.IsEnabledMessageCompanion(new i1(str, str3, str2, str4, AdkSettings.PLATFORM_TYPE_MOBILE)).IsEnabledMessageCompanion;
    }

    @Override // x.v1
    public final String IsEnabledMessageCompanion(String str, String str2, byte[] bArr, String str3) throws XmdException {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        try {
            return this.ColorUtilsCompanion.IsEnabledMessageCompanion(new x1(str, str2, bArr, str3, AdkSettings.PLATFORM_TYPE_MOBILE)).a();
        } catch (JsonIOException unused) {
            throw new XmdException(Codes.CODE_001, null, 2, null);
        }
    }

    public w1(l1 l1Var, z1 z1Var, d2 d2Var) {
        Intrinsics.checkNotNullParameter(l1Var, "");
        Intrinsics.checkNotNullParameter(z1Var, "");
        Intrinsics.checkNotNullParameter(d2Var, "");
        this.ColorUtils = l1Var;
        this.ColorUtilsCompanion = z1Var;
        this.IsEnabledMessageCompanion = d2Var;
    }
}

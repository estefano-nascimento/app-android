package x;

import android.util.Base64;
import br.com.xpinc.xmd.external.exception.Codes;
import br.com.xpinc.xmd.external.exception.XmdException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.util.HashMap;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes6.dex */
public final class l2 implements a5 {
    @Override // x.a5
    public final k2 IsEnabledMessage(String str, String str2, String str3, String str4) throws XmdException {
        String strColorUtils;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        HashMap<String, String> map = j.IsEnabledMessage;
        Intrinsics.checkNotNullParameter(str, "");
        if (str4 != null && (strColorUtils = j.ColorUtils(str4, str)) != null) {
            str = strColorUtils;
        }
        try {
            Mac mac = Mac.getInstance(str3);
            mac.init(new SecretKeySpec(IsEnabledMessage(str), str3));
            byte[] bytes = str2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "");
            byte[] bArrDoFinal = mac.doFinal(bytes);
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "");
            try {
                String strEncodeToString = Base64.encodeToString(bArrDoFinal, 2);
                Intrinsics.checkNotNullExpressionValue(strEncodeToString, "");
                return new k2(strEncodeToString, str3);
            } catch (UnsupportedEncodingException unused) {
                throw new XmdException(Codes.CODE_118, null, 2, null);
            }
        } catch (IllegalArgumentException unused2) {
            throw new XmdException(Codes.CODE_114, null, 2, null);
        } catch (IllegalStateException unused3) {
            throw new XmdException(Codes.CODE_116, null, 2, null);
        } catch (UnsupportedOperationException unused4) {
            throw new XmdException(Codes.CODE_113, null, 2, null);
        } catch (InvalidKeyException unused5) {
            throw new XmdException(Codes.CODE_115, null, 2, null);
        } catch (Exception unused6) {
            throw new XmdException(Codes.CODE_117, null, 2, null);
        }
    }

    private static byte[] IsEnabledMessage(String str) throws XmdException {
        try {
            byte[] bArrDecode = Base64.decode(str, 2);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "");
            return bArrDecode;
        } catch (IllegalArgumentException unused) {
            throw new XmdException(Codes.CODE_110, null, 2, null);
        }
    }
}

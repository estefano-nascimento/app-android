package br.com.xpinc.preferencecenter.core.extensions;

import com.dynatrace.android.agent.Global;
import java.text.Normalizer;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\r\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "", "FlutterError", "(Ljava/lang/CharSequence;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StringExtKt {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public static final String FlutterError(CharSequence charSequence) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(charSequence, "");
        Regex regex = new Regex("\\p{InCombiningDiacriticalMarks}+");
        String strNormalize = Normalizer.normalize(charSequence, Normalizer.Form.NFD);
        Intrinsics.checkNotNull(strNormalize);
        String lowerCase = new Regex("[^\\w\\d\\s]").replace(regex.replace(strNormalize, ""), "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        String strReplace$default = StringsKt.replace$default(lowerCase, " ", Global.UNDERSCORE, false, 4, (Object) null);
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return strReplace$default;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

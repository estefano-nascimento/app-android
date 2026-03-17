package br.com.xpinc.mobile.commons.reporter;

import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0017\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "IsEnabledMessage", "(Ljava/lang/String;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class HeaderStringExtKt {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public static final String IsEnabledMessage(String str) {
        int i = 2 % 2;
        if (str == null) {
            int i2 = FlutterError + 75;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return null;
        }
        String str2 = str;
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str2, "Headers:", 0, false, 6, (Object) null);
        if (iIndexOf$default < 0) {
            return str;
        }
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str2, ".\n", iIndexOf$default, false, 4, (Object) null);
        if (iIndexOf$default2 < iIndexOf$default) {
            int i4 = FlutterError + 19;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            iIndexOf$default2 = StringsKt.getLastIndex(str2) + 1;
            int i6 = FlutterError + 25;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return StringsKt.replaceRange((CharSequence) str2, iIndexOf$default, iIndexOf$default2, (CharSequence) "***HEADER REMOVED***").toString();
    }
}

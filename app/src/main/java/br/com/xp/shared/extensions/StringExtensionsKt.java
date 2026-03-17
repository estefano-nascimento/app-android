package br.com.xp.shared.extensions;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "ColorUtilsCompanion", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/net/Uri;", "IsEnabledMessage", "(Ljava/lang/String;)Landroid/net/Uri;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StringExtensionsKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public static final String ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        String strReplace = new Regex("([_-]|[ \t])").replace(str, "");
        int i2 = IsEnabledMessage + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return strReplace;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final Uri IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullExpressionValue(Uri.parse(str), "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "");
        int i3 = ColorUtils + 67;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return uri;
    }

    private static final CharSequence FlutterError(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        String strCapitalize = StringsKt.capitalize(str);
        int i4 = IsEnabledMessage + 73;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return strCapitalize;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ CharSequence $r8$lambda$yi6MwhgjlBnXCuin9xvsAq2IiCA(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CharSequence charSequenceFlutterError = FlutterError(str);
        int i4 = ColorUtils + 113;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return charSequenceFlutterError;
        }
        throw null;
    }
}

package br.com.xpinc.termspolicy.ui.extensions;

import android.app.Activity;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/app/Activity;", "", "p0", "Landroid/text/Spanned;", "ColorUtilsCompanion", "(Landroid/app/Activity;Ljava/lang/String;)Landroid/text/Spanned;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ActivityExtensionsKt {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public static final Spanned ColorUtilsCompanion(Activity activity, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(activity, "");
        Intrinsics.checkNotNullParameter(str, "");
        if (Build.VERSION.SDK_INT >= 24) {
            int i2 = ColorUtils + 123;
            ColorUtilsCompanion = i2 % 128;
            Spanned spannedFromHtml = Html.fromHtml(str, i2 % 2 == 0 ? 1 : 0);
            Intrinsics.checkNotNull(spannedFromHtml);
            return spannedFromHtml;
        }
        Spanned spannedFromHtml2 = Html.fromHtml(str);
        Intrinsics.checkNotNull(spannedFromHtml2);
        int i3 = ColorUtils + 19;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return spannedFromHtml2;
    }
}

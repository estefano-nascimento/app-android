package br.com.xpinc.finance.extensions;

import android.content.Context;
import android.net.Uri;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\t\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\n"}, d2 = {"", "Landroid/net/Uri;", "ColorUtils", "(Ljava/lang/String;)Landroid/net/Uri;", "Landroid/content/Context;", "p0", "", "IsEnabledMessage", "(Landroid/content/Context;Landroid/net/Uri;)Lkotlin/Unit;", "FlutterError", "(Landroid/content/Context;Ljava/lang/String;)Lkotlin/Unit;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FinanceDeepLinkExtKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public static final Uri ColorUtils(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "");
        int i4 = IsEnabledMessageCompanion + 7;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return uri;
    }

    private static Unit IsEnabledMessage(Context context, Uri uri) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(uri, "");
        if (context != null) {
            DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(uri), context);
            unit = Unit.INSTANCE;
            int i4 = IsEnabledMessageCompanion + 113;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } else {
            unit = null;
        }
        int i6 = ColorUtils + 107;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 69 / 0;
        }
        return unit;
    }

    public static final Unit FlutterError(Context context, String str) {
        Unit unitIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        if (context != null) {
            unitIsEnabledMessage = IsEnabledMessage(context, ColorUtils(str));
        } else {
            int i4 = ColorUtils + 119;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            unitIsEnabledMessage = null;
        }
        int i6 = ColorUtils + 97;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 75 / 0;
        }
        return unitIsEnabledMessage;
    }
}

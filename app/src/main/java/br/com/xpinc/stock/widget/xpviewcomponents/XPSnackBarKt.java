package br.com.xpinc.stock.widget.xpviewcomponents;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPSnackBar;", "Landroid/view/View;", "p0", "", "p1", "", "ColorUtils", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/XPSnackBar;Landroid/view/View;Ljava/lang/String;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class XPSnackBarKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static final void ColorUtils(XPSnackBar xPSnackBar, View view, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPSnackBar, "");
        Intrinsics.checkNotNullParameter(str, "");
        if (view != null) {
            int i2 = IsEnabledMessage + 105;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                XPSnackBar.FlutterError(view, str).show();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            XPSnackBar.FlutterError(view, str).show();
        }
        int i3 = FlutterError + 45;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }
}

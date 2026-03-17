package br.com.xpinc.stock.widget.xpviewcomponents;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import br.com.xpinc.stock.commons.extensions.ContextExtensionKt;
import br.com.xpinc.stock.widget.R;
import com.google.android.material.snackbar.Snackbar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPSnackBar;", "", "<init>", "()V", "Landroid/view/View;", "p0", "", "p1", "", "p2", "p3", "Lcom/google/android/material/snackbar/Snackbar;", "FlutterError", "(Landroid/view/View;Ljava/lang/String;)Lcom/google/android/material/snackbar/Snackbar;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPSnackBar {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    public static final XPSnackBar INSTANCE = new XPSnackBar();
    private static int IsEnabledMessageCompanion;

    private XPSnackBar() {
    }

    public static Snackbar FlutterError(View view, String str) {
        TextView textView;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(str, "");
        Snackbar snackbarMake = Snackbar.make(view, str, -1);
        Intrinsics.checkNotNullExpressionValue(snackbarMake, "");
        View view2 = snackbarMake.getView();
        Intrinsics.checkNotNullExpressionValue(view2, "");
        View viewFindViewById = view2.findViewById(R.id.MediaBrowserCompatMediaBrowserImplApi26);
        if (!(viewFindViewById instanceof TextView)) {
            textView = null;
        } else {
            int i4 = ColorUtils + 111;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            textView = (TextView) viewFindViewById;
        }
        if (textView != null) {
            textView.setMaxLines(5);
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        view2.setBackgroundColor(ContextExtensionKt.ColorUtils(context, R.color.ToggleMessageCompanion));
        return snackbarMake;
    }

    static {
        int i = FlutterError + 47;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}

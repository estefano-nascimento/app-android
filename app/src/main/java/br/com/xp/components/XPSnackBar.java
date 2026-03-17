package br.com.xp.components;

import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import br.com.xp.xpviewcomponents.R;
import com.google.android.material.snackbar.Snackbar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xp/components/XPSnackBar;", "", "<init>", "()V", "Landroid/view/View;", "p0", "", "p1", "", "p2", "p3", "Lcom/google/android/material/snackbar/Snackbar;", "IsEnabledMessage", "(Landroid/view/View;Ljava/lang/String;II)Lcom/google/android/material/snackbar/Snackbar;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPSnackBar {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    public static final XPSnackBar INSTANCE = new XPSnackBar();
    private static int IsEnabledMessage;

    private XPSnackBar() {
    }

    public static Snackbar IsEnabledMessage(View p0, String p1, int p2, int p3) {
        TextView textView;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Snackbar snackbarMake = Snackbar.make(p0, p1, p2);
        Intrinsics.checkNotNullExpressionValue(snackbarMake, "");
        View view = snackbarMake.getView();
        Intrinsics.checkNotNullExpressionValue(view, "");
        View viewFindViewById = view.findViewById(R.id.ITrustedWebActivityCallback_Parcel);
        if (viewFindViewById instanceof TextView) {
            int i4 = ColorUtils + 105;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                textView = (TextView) viewFindViewById;
                int i5 = 4 / 0;
            } else {
                textView = (TextView) viewFindViewById;
            }
        } else {
            textView = null;
        }
        if (textView != null) {
            int i6 = ColorUtilsCompanion + 87;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            textView.setMaxLines(5);
        }
        if (p3 != 0) {
            int i8 = ColorUtils + 97;
            int i9 = i8 % 128;
            ColorUtilsCompanion = i9;
            if (i8 % 2 != 0 ? p3 == 1 : p3 == 0) {
                int i10 = i9 + 91;
                ColorUtils = i10 % 128;
                int i11 = i10 % 2;
                view.setBackgroundColor(ContextCompat.getColor(p0.getContext(), R.color.WakelockPlusApiCompanion));
                int i12 = ColorUtilsCompanion + 79;
                ColorUtils = i12 % 128;
                int i13 = i12 % 2;
            }
        } else {
            view.setBackgroundColor(ContextCompat.getColor(p0.getContext(), R.color.WakelockPlusApiCompanioncodec2));
        }
        return snackbarMake;
    }

    static {
        int i = IsEnabledMessage + 113;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}

package br.com.xpinc.preferencecenter.information.presentation.bindingadapters;

import android.widget.ViewFlipper;
import androidx.databinding.BindingAdapter;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/preferencecenter/information/presentation/bindingadapters/PreferenceCenterInformationBindingAdapter;", "", "<init>", "()V", "Landroid/widget/ViewFlipper;", "p0", "", "p1", "", "IsEnabledMessage", "(Landroid/widget/ViewFlipper;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreferenceCenterInformationBindingAdapter {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public static final PreferenceCenterInformationBindingAdapter INSTANCE = new PreferenceCenterInformationBindingAdapter();
    private static int IsEnabledMessage = 1;

    private PreferenceCenterInformationBindingAdapter() {
    }

    @BindingAdapter({"preferenceCenterViewFlipperPosition"})
    @JvmStatic
    public static final void IsEnabledMessage(ViewFlipper p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.setDisplayedChild(p1);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.setDisplayedChild(p1);
            int i3 = 54 / 0;
        }
    }

    static {
        int i = IsEnabledMessage + 19;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}

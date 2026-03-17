package br.com.xpinc.financecomponenents.comingsoon;

import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/financecomponenents/comingsoon/BindingAdapter;", "", "<init>", "()V", "Landroid/widget/ImageView;", "p0", "", "p1", "", "IsEnabledMessage", "(Landroid/widget/ImageView;Ljava/lang/Integer;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindingAdapter {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    public static final BindingAdapter INSTANCE = new BindingAdapter();
    private static int IsEnabledMessage = 1;

    private BindingAdapter() {
    }

    @androidx.databinding.BindingAdapter({"imageResId"})
    @JvmStatic
    public static final void IsEnabledMessage(ImageView p0, Integer p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if ((p1 == null || p1.intValue() != 0) && p1 != null) {
            p0.setImageResource(p1.intValue());
            return;
        }
        p0.setImageResource(0);
        int i4 = ColorUtilsCompanion + 103;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    static {
        int i = IsEnabledMessage + 55;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

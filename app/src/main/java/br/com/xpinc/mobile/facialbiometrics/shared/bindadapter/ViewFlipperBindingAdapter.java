package br.com.xpinc.mobile.facialbiometrics.shared.bindadapter;

import android.widget.ViewFlipper;
import androidx.databinding.BindingAdapter;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/shared/bindadapter/ViewFlipperBindingAdapter;", "", "<init>", "()V", "Landroid/widget/ViewFlipper;", "p0", "", "p1", "", "IsEnabledMessageCompanion", "(Landroid/widget/ViewFlipper;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ViewFlipperBindingAdapter {
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    public static final ViewFlipperBindingAdapter INSTANCE = new ViewFlipperBindingAdapter();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    private ViewFlipperBindingAdapter() {
    }

    @BindingAdapter({"viewFlipperPosition"})
    @JvmStatic
    public static final void IsEnabledMessageCompanion(ViewFlipper p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.setDisplayedChild(p1);
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        p0.setDisplayedChild(p1);
        int i3 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    static {
        int i = ColorUtils + 103;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 45 / 0;
        }
    }
}

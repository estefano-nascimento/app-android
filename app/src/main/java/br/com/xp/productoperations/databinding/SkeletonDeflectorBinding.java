package br.com.xp.productoperations.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class SkeletonDeflectorBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final LinearLayout FlutterError;
    public final LinearLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SkeletonDeflectorBinding(LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.FlutterError = linearLayout;
        this.IsEnabledMessage = linearLayout2;
    }

    public static SkeletonDeflectorBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        LinearLayout linearLayout = (LinearLayout) view;
        SkeletonDeflectorBinding skeletonDeflectorBinding = new SkeletonDeflectorBinding(linearLayout, linearLayout);
        int i4 = ColorUtils + 13;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return skeletonDeflectorBinding;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private LinearLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayout = this.FlutterError;
        if (i3 == 0) {
            int i4 = 85 / 0;
        }
        return linearLayout;
    }
}

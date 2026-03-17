package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.xpComponents.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewSomaXpInfoBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    private final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 25;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return linearLayoutColorUtilsCompanion;
    }

    private ViewSomaXpInfoBinding(LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.IsEnabledMessageCompanion = linearLayout;
        this.FlutterError = linearLayout2;
    }

    public static ViewSomaXpInfoBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        ColorUtils = i2 % 128;
        View viewInflate = i2 % 2 == 0 ? layoutInflater.inflate(R.layout.IEngagementSignalsCallback, viewGroup, false) : layoutInflater.inflate(R.layout.IEngagementSignalsCallback, viewGroup, false);
        viewGroup.addView(viewInflate);
        return FlutterError(viewInflate);
    }

    private static ViewSomaXpInfoBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        LinearLayout linearLayout = (LinearLayout) view;
        ViewSomaXpInfoBinding viewSomaXpInfoBinding = new ViewSomaXpInfoBinding(linearLayout, linearLayout);
        int i3 = ColorUtils + 11;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return viewSomaXpInfoBinding;
        }
        obj.hashCode();
        throw null;
    }

    public final LinearLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        LinearLayout linearLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 69;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }
}

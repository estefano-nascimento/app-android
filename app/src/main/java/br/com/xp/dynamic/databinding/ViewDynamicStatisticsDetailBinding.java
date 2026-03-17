package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewDynamicStatisticsDetailBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    public final LinearLayout FlutterError;
    private final LinearLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 109;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return linearLayoutIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ViewDynamicStatisticsDetailBinding(LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.IsEnabledMessage = linearLayout;
        this.FlutterError = linearLayout2;
    }

    public static ViewDynamicStatisticsDetailBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(layoutInflater);
        }
        IsEnabledMessageCompanion(layoutInflater);
        throw null;
    }

    private static ViewDynamicStatisticsDetailBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicStatisticsDetailBinding viewDynamicStatisticsDetailBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.MediaBrowserCompat, (ViewGroup) null, false));
        int i4 = IsEnabledMessageCompanion + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return viewDynamicStatisticsDetailBindingColorUtils;
        }
        throw null;
    }

    private static ViewDynamicStatisticsDetailBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        LinearLayout linearLayout = (LinearLayout) view;
        ViewDynamicStatisticsDetailBinding viewDynamicStatisticsDetailBinding = new ViewDynamicStatisticsDetailBinding(linearLayout, linearLayout);
        int i4 = ColorUtils + 43;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewDynamicStatisticsDetailBinding;
    }

    public final LinearLayout IsEnabledMessageCompanion() {
        LinearLayout linearLayout;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            linearLayout = this.IsEnabledMessage;
            int i4 = 52 / 0;
        } else {
            linearLayout = this.IsEnabledMessage;
        }
        int i5 = i3 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 21 / 0;
        }
        return linearLayout;
    }
}

package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewDynamicStatisticsHeaderBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final LinearLayout ColorUtils;
    public final TextView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        LinearLayout linearLayoutIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            linearLayoutIsEnabledMessage = IsEnabledMessage();
            int i3 = 12 / 0;
        } else {
            linearLayoutIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return linearLayoutIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ViewDynamicStatisticsHeaderBinding(LinearLayout linearLayout, TextView textView) {
        this.ColorUtils = linearLayout;
        this.IsEnabledMessage = textView;
    }

    public static ViewDynamicStatisticsHeaderBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicStatisticsHeaderBinding viewDynamicStatisticsHeaderBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater);
        int i4 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewDynamicStatisticsHeaderBindingColorUtilsCompanion;
    }

    private static ViewDynamicStatisticsHeaderBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        return FlutterError(layoutInflater.inflate(i2 % 2 == 0 ? R.layout.MediaBrowserCompatConnectionCallback : R.layout.MediaBrowserCompatConnectionCallback, (ViewGroup) null, false));
    }

    private static ViewDynamicStatisticsHeaderBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi21;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i4);
        if (textView != null) {
            ViewDynamicStatisticsHeaderBinding viewDynamicStatisticsHeaderBinding = new ViewDynamicStatisticsHeaderBinding((LinearLayout) view, textView);
            int i5 = IsEnabledMessageCompanion + 97;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return viewDynamicStatisticsHeaderBinding;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final LinearLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 95;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LinearLayout linearLayout = this.ColorUtils;
        int i4 = i2 + 53;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return linearLayout;
    }
}

package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewDynamicAccountItemBinding implements ViewBinding {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    public final ConstraintLayout ColorUtils;
    public final TextView ColorUtilsCompanion;
    public final TextView FlutterError;
    private final ConstraintLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i3 = WakelockPlusApi + 31;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 99 / 0;
        }
        return constraintLayoutColorUtils;
    }

    private ViewDynamicAccountItemBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2) {
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtils = constraintLayout2;
        this.ColorUtilsCompanion = textView;
        this.FlutterError = textView2;
    }

    public static ViewDynamicAccountItemBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicAccountItemBinding viewDynamicAccountItemBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater);
        int i4 = IsEnabledMessageCompanion + 77;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return viewDynamicAccountItemBindingIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ViewDynamicAccountItemBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicAccountItemBinding viewDynamicAccountItemBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0, (ViewGroup) null, false));
        int i4 = WakelockPlusApi + 89;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewDynamicAccountItemBindingIsEnabledMessage;
    }

    private static ViewDynamicAccountItemBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            int i3 = R.id.MediaBrowserCompatMediaBrowserImplApi211;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i3);
            if (textView != null) {
                i3 = R.id.MediaBrowserCompatItemReceiver;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i3);
                if (textView2 != null) {
                    ViewDynamicAccountItemBinding viewDynamicAccountItemBinding = new ViewDynamicAccountItemBinding(constraintLayout, constraintLayout, textView, textView2);
                    int i4 = WakelockPlusApi + 25;
                    IsEnabledMessageCompanion = i4 % 128;
                    if (i4 % 2 == 0) {
                        return viewDynamicAccountItemBinding;
                    }
                    obj.hashCode();
                    throw null;
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        obj.hashCode();
        throw null;
    }

    private ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 101;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        ConstraintLayout constraintLayout = this.IsEnabledMessage;
        int i4 = i2 + 103;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayout;
        }
        throw null;
    }
}

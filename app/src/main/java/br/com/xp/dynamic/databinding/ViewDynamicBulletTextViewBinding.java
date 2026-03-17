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
public final class ViewDynamicBulletTextViewBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final TextView ColorUtilsCompanion;
    public final TextView FlutterError;
    private final LinearLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LinearLayout linearLayoutIsEnabledMessage = IsEnabledMessage();
        int i3 = IsEnabledMessageCompanion + 105;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return linearLayoutIsEnabledMessage;
    }

    private ViewDynamicBulletTextViewBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.IsEnabledMessage = linearLayout;
        this.ColorUtilsCompanion = textView;
        this.FlutterError = textView2;
    }

    public static ViewDynamicBulletTextViewBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicBulletTextViewBinding viewDynamicBulletTextViewBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater);
        int i4 = ColorUtils + 71;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return viewDynamicBulletTextViewBindingIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static ViewDynamicBulletTextViewBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ViewDynamicBulletTextViewBinding viewDynamicBulletTextViewBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout.ArtificialStackFrames, (ViewGroup) null, false));
        int i4 = IsEnabledMessageCompanion + 53;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return viewDynamicBulletTextViewBindingIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    private static ViewDynamicBulletTextViewBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = R.id.MediaBrowserCompatMediaBrowserImplApi211;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i3);
            if (textView != null) {
                i3 = R.id.MediaBrowserCompatItemReceiver;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i3);
                if (textView2 != null) {
                    ViewDynamicBulletTextViewBinding viewDynamicBulletTextViewBinding = new ViewDynamicBulletTextViewBinding((LinearLayout) view, textView, textView2);
                    int i4 = ColorUtils + 121;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return viewDynamicBulletTextViewBinding;
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final LinearLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        LinearLayout linearLayout = this.IsEnabledMessage;
        int i5 = i3 + 121;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 22 / 0;
        }
        return linearLayout;
    }
}

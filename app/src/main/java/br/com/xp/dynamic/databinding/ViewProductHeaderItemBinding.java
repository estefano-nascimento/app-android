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
public final class ViewProductHeaderItemBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public final TextView ColorUtils;
    private final ConstraintLayout IsEnabledMessage;
    public final TextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 101;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ViewProductHeaderItemBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.IsEnabledMessage = constraintLayout;
        this.IsEnabledMessageCompanion = textView;
        this.ColorUtils = textView2;
    }

    public static ViewProductHeaderItemBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(layoutInflater);
        }
        FlutterError(layoutInflater);
        throw null;
    }

    private static ViewProductHeaderItemBinding FlutterError(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 5;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.MediaBrowserCompatMediaBrowserImplApi213;
            z = true;
        } else {
            i = R.layout.MediaBrowserCompatMediaBrowserImplApi213;
            z = false;
        }
        ViewProductHeaderItemBinding viewProductHeaderItemBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(i, (ViewGroup) null, z));
        int i4 = ColorUtilsCompanion + 53;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return viewProductHeaderItemBindingIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static ViewProductHeaderItemBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.MediaBrowserCompatMediaBrowserImplApi212;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            int i3 = ColorUtilsCompanion + 53;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.MediaBrowserCompatMediaBrowserImplApi215;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView2 != null) {
                ViewProductHeaderItemBinding viewProductHeaderItemBinding = new ViewProductHeaderItemBinding((ConstraintLayout) view, textView, textView2);
                int i5 = FlutterError + 69;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return viewProductHeaderItemBinding;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessage;
        int i5 = i3 + 33;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

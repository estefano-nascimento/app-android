package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewDynamicItemBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;
    public final ImageView ColorUtils;
    public final TextView ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;
    public final View IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            throw null;
        }
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        int i3 = ToggleMessage + 81;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return constraintLayoutIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    private ViewDynamicItemBinding(ConstraintLayout constraintLayout, ImageView imageView, View view, TextView textView) {
        this.FlutterError = constraintLayout;
        this.ColorUtils = imageView;
        this.IsEnabledMessageCompanion = view;
        this.ColorUtilsCompanion = textView;
    }

    public static ViewDynamicItemBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicItemBinding viewDynamicItemBindingFlutterError = FlutterError(layoutInflater);
        int i4 = ToggleMessage + 69;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return viewDynamicItemBindingFlutterError;
        }
        throw null;
    }

    private static ViewDynamicItemBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicItemBinding viewDynamicItemBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.ICustomTabsServiceStubProxy, (ViewGroup) null, false));
        int i4 = ToggleMessage + 77;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return viewDynamicItemBindingColorUtilsCompanion;
    }

    private static ViewDynamicItemBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.IPostMessageServiceDefault;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            int i3 = IsEnabledMessage + 75;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.MediaBrowserCompat;
            View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
            if (viewFindChildViewById != null) {
                int i5 = ToggleMessage + 89;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
                i2 = R.id.MediaBrowserCompatMediaBrowserImplApi211;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView != null) {
                    return new ViewDynamicItemBinding((ConstraintLayout) view, imageView, viewFindChildViewById, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 65;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        ConstraintLayout constraintLayout = this.FlutterError;
        int i4 = i2 + 61;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 65 / 0;
        }
        return constraintLayout;
    }
}

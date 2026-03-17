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
public final class ViewDynamicDownloadItemBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final ImageView ColorUtils;
    private final ConstraintLayout FlutterError;
    public final TextView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return constraintLayoutIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    private ViewDynamicDownloadItemBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView) {
        this.FlutterError = constraintLayout;
        this.ColorUtils = imageView;
        this.IsEnabledMessage = textView;
    }

    public static ViewDynamicDownloadItemBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicDownloadItemBinding viewDynamicDownloadItemBindingColorUtils = ColorUtils(layoutInflater);
        int i4 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewDynamicDownloadItemBindingColorUtils;
    }

    private static ViewDynamicDownloadItemBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ViewDynamicDownloadItemBinding viewDynamicDownloadItemBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout.ICustomTabsCallbackDefault, (ViewGroup) null, false));
        int i4 = IsEnabledMessageCompanion + 31;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return viewDynamicDownloadItemBindingIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    private static ViewDynamicDownloadItemBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            int i3 = R.id.IPostMessageServiceDefault;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i3);
            if (imageView != null) {
                int i4 = ColorUtilsCompanion + 119;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    i3 = R.id.MediaBrowserCompatMediaBrowserImplApi211;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i3);
                    if (textView != null) {
                        return new ViewDynamicDownloadItemBinding((ConstraintLayout) view, imageView, textView);
                    }
                } else {
                    obj.hashCode();
                    throw null;
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        throw null;
    }

    public final ConstraintLayout IsEnabledMessage() {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            constraintLayout = this.FlutterError;
            int i4 = 84 / 0;
        } else {
            constraintLayout = this.FlutterError;
        }
        int i5 = i3 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 71 / 0;
        }
        return constraintLayout;
    }
}

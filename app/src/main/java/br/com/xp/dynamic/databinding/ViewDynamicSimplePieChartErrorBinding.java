package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewDynamicSimplePieChartErrorBinding implements ViewBinding {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    public final ImageView ColorUtils;
    public final ViewFlipper ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;
    public final ProgressBar IsEnabledMessage;
    public final TextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i4 = ToggleMessage + 67;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtils;
    }

    private ViewDynamicSimplePieChartErrorBinding(ConstraintLayout constraintLayout, ImageView imageView, ProgressBar progressBar, TextView textView, ViewFlipper viewFlipper) {
        this.FlutterError = constraintLayout;
        this.ColorUtils = imageView;
        this.IsEnabledMessage = progressBar;
        this.IsEnabledMessageCompanion = textView;
        this.ColorUtilsCompanion = viewFlipper;
    }

    public static ViewDynamicSimplePieChartErrorBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 25;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils(layoutInflater);
            throw null;
        }
        ViewDynamicSimplePieChartErrorBinding viewDynamicSimplePieChartErrorBindingColorUtils = ColorUtils(layoutInflater);
        int i3 = ToggleMessage + 95;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return viewDynamicSimplePieChartErrorBindingColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private static ViewDynamicSimplePieChartErrorBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ViewDynamicSimplePieChartErrorBinding viewDynamicSimplePieChartErrorBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(R.layout.INotificationSideChannel_Parcel, (ViewGroup) null, false));
        int i4 = ToggleMessageCompanion + 115;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return viewDynamicSimplePieChartErrorBindingIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private static ViewDynamicSimplePieChartErrorBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.ITrustedWebActivityCallback;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.AudioAttributesImplApi21Parcelizer;
            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i2);
            if (progressBar != null) {
                i2 = R.id.MediaBrowserCompatMediaBrowserImplApi211;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView != null) {
                    int i3 = ToggleMessage + 41;
                    ToggleMessageCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    i2 = R.id.MediaMetadataCompat1;
                    ViewFlipper viewFlipper = (ViewFlipper) ViewBindings.findChildViewById(view, i2);
                    if (viewFlipper != null) {
                        ViewDynamicSimplePieChartErrorBinding viewDynamicSimplePieChartErrorBinding = new ViewDynamicSimplePieChartErrorBinding((ConstraintLayout) view, imageView, progressBar, textView, viewFlipper);
                        int i4 = ToggleMessage + 121;
                        ToggleMessageCompanion = i4 % 128;
                        if (i4 % 2 != 0) {
                            int i5 = 18 / 0;
                        }
                        return viewDynamicSimplePieChartErrorBinding;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 95;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.FlutterError;
        int i5 = i2 + 1;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

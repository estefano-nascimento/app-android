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
public final class ViewPortfolioPreviewItemBinding implements ViewBinding {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final ImageView ColorUtils;
    public final TextView ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;
    public final TextView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 13;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtils;
    }

    private ViewPortfolioPreviewItemBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2) {
        this.FlutterError = constraintLayout;
        this.ColorUtils = imageView;
        this.IsEnabledMessage = textView;
        this.ColorUtilsCompanion = textView2;
    }

    public static ViewPortfolioPreviewItemBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(layoutInflater);
            throw null;
        }
        ViewPortfolioPreviewItemBinding viewPortfolioPreviewItemBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater);
        int i3 = WakelockPlusApiCompanion + 115;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return viewPortfolioPreviewItemBindingColorUtilsCompanion;
    }

    private static ViewPortfolioPreviewItemBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return IsEnabledMessage(layoutInflater.inflate(R.layout.MediaBrowserCompatItemCallbackItemCallbackApi23, (ViewGroup) null, false));
    }

    private static ViewPortfolioPreviewItemBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = R.id.ITrustedWebActivityService;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.INotificationSideChannelStubProxy;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView != null) {
                int i3 = WakelockPlusApiCompanion + 49;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                i2 = R.id.MediaBrowserCompatItemCallback;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView2 != null) {
                    ViewPortfolioPreviewItemBinding viewPortfolioPreviewItemBinding = new ViewPortfolioPreviewItemBinding((ConstraintLayout) view, imageView, textView, textView2);
                    int i5 = IsEnabledMessageCompanion + 121;
                    WakelockPlusApiCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return viewPortfolioPreviewItemBinding;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

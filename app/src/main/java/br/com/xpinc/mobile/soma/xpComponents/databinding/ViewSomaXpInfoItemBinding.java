package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.xpinc.soma.typography.LinkText;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewSomaXpInfoItemBinding implements ViewBinding {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;
    public final ImageView ColorUtils;
    public final LinkText ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    public final ImageView IsEnabledMessage;
    public final TextView IsEnabledMessageCompanion;
    private final ConstraintLayout Messages_gKt;
    public final TextView ToggleMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 93;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i3 = ToggleMessage + 13;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return constraintLayoutColorUtils;
    }

    private ViewSomaXpInfoItemBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, AppCompatImageView appCompatImageView, LinkText linkText, TextView textView, TextView textView2) {
        this.Messages_gKt = constraintLayout;
        this.IsEnabledMessage = imageView;
        this.ColorUtils = imageView2;
        this.FlutterError = appCompatImageView;
        this.ColorUtilsCompanion = linkText;
        this.IsEnabledMessageCompanion = textView;
        this.ToggleMessageCompanion = textView2;
    }

    public static ViewSomaXpInfoItemBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 93;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ICustomTabsServiceStub, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewSomaXpInfoItemBinding viewSomaXpInfoItemBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i4 = WakelockPlusApiCompanion + 85;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return viewSomaXpInfoItemBindingIsEnabledMessage;
    }

    private static ViewSomaXpInfoItemBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 33;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.WakelockPlusApiCodec;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i4);
        if (imageView != null) {
            i4 = R.id.ICustomTabsCallbackDefault;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i4);
            if (imageView2 != null) {
                i4 = R.id._BOUNDARY;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i4);
                if (appCompatImageView != null) {
                    int i5 = ToggleMessage + 45;
                    WakelockPlusApiCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    i4 = R.id.ICustomTabsCallbackStubProxy;
                    LinkText linkText = (LinkText) ViewBindings.findChildViewById(view, i4);
                    if (linkText != null) {
                        i4 = R.id.ITrustedWebActivityCallbackStubProxy;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i4);
                        if (textView != null) {
                            int i6 = WakelockPlusApiCompanion + 55;
                            ToggleMessage = i6 % 128;
                            int i7 = i6 % 2;
                            i4 = R.id.ITrustedWebActivityService_Parcel;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i4);
                            if (textView2 != null) {
                                return new ViewSomaXpInfoItemBinding((ConstraintLayout) view, imageView, imageView2, appCompatImageView, linkText, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 31;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.Messages_gKt;
        int i5 = i2 + 117;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewDynamicStackHeaderItemBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;
    public final TextView ColorUtils;
    public final ImageView ColorUtilsCompanion;
    private final LinearLayout FlutterError;
    public final ImageView IsEnabledMessage;
    public final TextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 117;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutColorUtils = ColorUtils();
        int i4 = ToggleMessageCompanion + 115;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return linearLayoutColorUtils;
    }

    private ViewDynamicStackHeaderItemBinding(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2) {
        this.FlutterError = linearLayout;
        this.ColorUtilsCompanion = imageView;
        this.IsEnabledMessage = imageView2;
        this.ColorUtils = textView;
        this.IsEnabledMessageCompanion = textView2;
    }

    public static ViewDynamicStackHeaderItemBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 71;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicStackHeaderItemBinding viewDynamicStackHeaderItemBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater);
        int i4 = WakelockPlusApiCompanion + 21;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return viewDynamicStackHeaderItemBindingColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ViewDynamicStackHeaderItemBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 61;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicStackHeaderItemBinding viewDynamicStackHeaderItemBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout.IconCompatParcelizer, (ViewGroup) null, false));
        int i4 = ToggleMessageCompanion + 87;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewDynamicStackHeaderItemBindingFlutterError;
    }

    private static ViewDynamicStackHeaderItemBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 57;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i3 = R.id.WakelockPlusApiCodec;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i3);
        if (imageView != null) {
            i3 = R.id.ITrustedWebActivityCallbackStub;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i3);
            if (imageView2 != null) {
                int i4 = ToggleMessageCompanion + 27;
                WakelockPlusApiCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
                i3 = R.id.MediaDescriptionCompat;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i3);
                if (textView != null) {
                    i3 = R.id.MediaDescriptionCompat1;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i3);
                    if (textView2 != null) {
                        ViewDynamicStackHeaderItemBinding viewDynamicStackHeaderItemBinding = new ViewDynamicStackHeaderItemBinding((LinearLayout) view, imageView, imageView2, textView, textView2);
                        int i5 = ToggleMessageCompanion + 3;
                        WakelockPlusApiCompanion = i5 % 128;
                        int i6 = i5 % 2;
                        return viewDynamicStackHeaderItemBinding;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public final LinearLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 5;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        LinearLayout linearLayout = this.FlutterError;
        int i5 = i2 + 37;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }
}

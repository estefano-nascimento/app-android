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

/* JADX INFO: loaded from: classes2.dex */
public final class ViewAdditionallyInformationBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int ToggleMessageCompanion = 1;
    public final ImageView ColorUtils;
    public final TextView ColorUtilsCompanion;
    public final LinearLayout IsEnabledMessage;
    private final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ToggleMessageCompanion + 51;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return linearLayoutIsEnabledMessageCompanion;
    }

    private ViewAdditionallyInformationBinding(LinearLayout linearLayout, ImageView imageView, LinearLayout linearLayout2, TextView textView) {
        this.IsEnabledMessageCompanion = linearLayout;
        this.ColorUtils = imageView;
        this.IsEnabledMessage = linearLayout2;
        this.ColorUtilsCompanion = textView;
    }

    public static ViewAdditionallyInformationBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ViewAdditionallyInformationBinding viewAdditionallyInformationBindingFlutterError = FlutterError(layoutInflater);
        int i4 = FlutterError + 83;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return viewAdditionallyInformationBindingFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ViewAdditionallyInformationBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ViewAdditionallyInformationBinding viewAdditionallyInformationBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout.Messages_gKt, (ViewGroup) null, false));
        int i4 = ToggleMessageCompanion + 119;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 96 / 0;
        }
        return viewAdditionallyInformationBindingIsEnabledMessage;
    }

    private static ViewAdditionallyInformationBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IEngagementSignalsCallbackStub;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i4);
        if (imageView != null) {
            int i5 = FlutterError + 97;
            ToggleMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                LinearLayout linearLayout = (LinearLayout) view;
                i4 = R.id.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i4);
                if (textView != null) {
                    return new ViewAdditionallyInformationBinding(linearLayout, imageView, linearLayout, textView);
                }
            } else {
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final LinearLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        LinearLayout linearLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 65;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return linearLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

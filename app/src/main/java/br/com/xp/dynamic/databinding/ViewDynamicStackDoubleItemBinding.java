package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewDynamicStackDoubleItemBinding implements ViewBinding {
    private static int Messages_gKt = 1;
    private static int ToggleMessage;
    public final TextView ColorUtils;
    public final TextView ColorUtilsCompanion;
    public final TextView FlutterError;
    public final RelativeLayout IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final TextView ToggleMessageCompanion;
    public final View WakelockPlusApi;
    private final RelativeLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        RelativeLayout relativeLayoutIsEnabledMessage;
        int i = 2 % 2;
        int i2 = Messages_gKt + 75;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            relativeLayoutIsEnabledMessage = IsEnabledMessage();
            int i3 = 62 / 0;
        } else {
            relativeLayoutIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = Messages_gKt + 73;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return relativeLayoutIsEnabledMessage;
    }

    private ViewDynamicStackDoubleItemBinding(RelativeLayout relativeLayout, ImageView imageView, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view) {
        this.WakelockPlusApiCompanion = relativeLayout;
        this.IsEnabledMessageCompanion = imageView;
        this.IsEnabledMessage = relativeLayout2;
        this.ColorUtils = textView;
        this.ColorUtilsCompanion = textView2;
        this.FlutterError = textView3;
        this.ToggleMessageCompanion = textView4;
        this.WakelockPlusApi = view;
    }

    public static ViewDynamicStackDoubleItemBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 89;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicStackDoubleItemBinding viewDynamicStackDoubleItemBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater);
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
        int i5 = ToggleMessage + 99;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return viewDynamicStackDoubleItemBindingColorUtilsCompanion;
    }

    private static ViewDynamicStackDoubleItemBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 87;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.AudioAttributesImplApi26Parcelizer;
            z = true;
        } else {
            i = R.layout.AudioAttributesImplApi26Parcelizer;
            z = false;
        }
        return ColorUtilsCompanion(layoutInflater.inflate(i, (ViewGroup) null, z));
    }

    private static ViewDynamicStackDoubleItemBinding ColorUtilsCompanion(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = R.id.WakelockPlusApiCodec;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.ICustomTabsCallback_Parcel;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i2);
            if (relativeLayout != null) {
                int i3 = ToggleMessage + 21;
                Messages_gKt = i3 % 128;
                if (i3 % 2 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                i2 = R.id.ITrustedWebActivityCallback_Parcel;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView != null) {
                    int i4 = Messages_gKt + 117;
                    ToggleMessage = i4 % 128;
                    int i5 = i4 % 2;
                    i2 = R.id.ITrustedWebActivityServiceDefault;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView2 != null) {
                        i2 = R.id.MediaBrowserCompatConnectionCallback;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i2);
                        if (textView3 != null) {
                            i2 = R.id.MediaBrowserCompatApi21Impl;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i2);
                            if (textView4 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.MediaDescriptionCompatApi21Impl))) != null) {
                                return new ViewDynamicStackDoubleItemBinding((RelativeLayout) view, imageView, relativeLayout, textView, textView2, textView3, textView4, viewFindChildViewById);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final RelativeLayout IsEnabledMessage() {
        RelativeLayout relativeLayout;
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        if (i2 % 2 != 0) {
            relativeLayout = this.WakelockPlusApiCompanion;
            int i4 = 70 / 0;
        } else {
            relativeLayout = this.WakelockPlusApiCompanion;
        }
        int i5 = i3 + 93;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return relativeLayout;
    }
}

package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewDynamicDoubleRightItemBinding implements ViewBinding {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final LinearLayout ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final TextView FlutterError;
    public final TextView IsEnabledMessage;
    public final TextView IsEnabledMessageCompanion;
    private final RelativeLayout ToggleMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private ViewDynamicDoubleRightItemBinding(RelativeLayout relativeLayout, LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        this.ToggleMessageCompanion = relativeLayout;
        this.ColorUtils = linearLayout;
        this.ColorUtilsCompanion = imageView;
        this.IsEnabledMessage = textView;
        this.IsEnabledMessageCompanion = textView2;
        this.FlutterError = textView3;
    }

    public static ViewDynamicDoubleRightItemBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicDoubleRightItemBinding viewDynamicDoubleRightItemBindingFlutterError = FlutterError(layoutInflater);
        int i4 = WakelockPlusApiCompanion + 121;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return viewDynamicDoubleRightItemBindingFlutterError;
    }

    private static ViewDynamicDoubleRightItemBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 77;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicDoubleRightItemBinding viewDynamicDoubleRightItemBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.ICustomTabsCallback, (ViewGroup) null, false));
        int i4 = WakelockPlusApiCompanion + 75;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return viewDynamicDoubleRightItemBindingColorUtils;
        }
        throw null;
    }

    private static ViewDynamicDoubleRightItemBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = R.id.ICustomTabsCallbackStub;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
        if (linearLayout != null) {
            int i3 = WakelockPlusApi + 71;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.IEngagementSignalsCallback_Parcel;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                i2 = R.id.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView != null) {
                    int i5 = WakelockPlusApiCompanion + 111;
                    WakelockPlusApi = i5 % 128;
                    Object obj = null;
                    if (i5 % 2 != 0) {
                        obj.hashCode();
                        throw null;
                    }
                    i2 = R.id.MediaBrowserCompatMediaBrowserImplApi213;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView2 != null) {
                        i2 = R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i2);
                        if (textView3 != null) {
                            ViewDynamicDoubleRightItemBinding viewDynamicDoubleRightItemBinding = new ViewDynamicDoubleRightItemBinding((RelativeLayout) view, linearLayout, imageView, textView, textView2, textView3);
                            int i6 = WakelockPlusApi + 87;
                            WakelockPlusApiCompanion = i6 % 128;
                            if (i6 % 2 != 0) {
                                return viewDynamicDoubleRightItemBinding;
                            }
                            throw null;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final RelativeLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 79;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ToggleMessageCompanion;
        }
        throw null;
    }
}

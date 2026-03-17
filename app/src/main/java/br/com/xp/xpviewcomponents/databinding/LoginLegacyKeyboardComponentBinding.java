package br.com.xp.xpviewcomponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.components.XPUnderButton;
import br.com.xp.xpviewcomponents.R;

/* JADX INFO: loaded from: classes3.dex */
public final class LoginLegacyKeyboardComponentBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final RelativeLayout ColorUtils;
    public final GridView ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final ProgressBar IsEnabledMessage;
    public final XPUnderButton IsEnabledMessageCompanion;
    private final RelativeLayout WakelockPlusApi;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        RelativeLayout relativeLayoutColorUtils = ColorUtils();
        int i3 = ToggleMessage + 45;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return relativeLayoutColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private LoginLegacyKeyboardComponentBinding(RelativeLayout relativeLayout, XPUnderButton xPUnderButton, GridView gridView, RelativeLayout relativeLayout2, LinearLayout linearLayout, ProgressBar progressBar) {
        this.WakelockPlusApi = relativeLayout;
        this.IsEnabledMessageCompanion = xPUnderButton;
        this.ColorUtilsCompanion = gridView;
        this.ColorUtils = relativeLayout2;
        this.FlutterError = linearLayout;
        this.IsEnabledMessage = progressBar;
    }

    public static LoginLegacyKeyboardComponentBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ICustomTabsServiceDefault, viewGroup, false);
        viewGroup.addView(viewInflate);
        LoginLegacyKeyboardComponentBinding loginLegacyKeyboardComponentBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i4 = ToggleMessage + 123;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return loginLegacyKeyboardComponentBindingIsEnabledMessage;
    }

    private static LoginLegacyKeyboardComponentBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = R.id.Messages_gKt;
        XPUnderButton xPUnderButton = (XPUnderButton) ViewBindings.findChildViewById(view, i2);
        if (xPUnderButton != null) {
            int i3 = ToggleMessage + 49;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.ICustomTabsCallbackDefault;
            GridView gridView = (GridView) ViewBindings.findChildViewById(view, i2);
            if (gridView != null) {
                int i5 = ToggleMessage + 119;
                WakelockPlusApiCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i2 = R.id.IEngagementSignalsCallback;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                if (linearLayout != null) {
                    int i6 = ToggleMessage + 13;
                    WakelockPlusApiCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    i2 = R.id.IPostMessageService_Parcel;
                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i2);
                    if (progressBar != null) {
                        return new LoginLegacyKeyboardComponentBinding(relativeLayout, xPUnderButton, gridView, relativeLayout, linearLayout, progressBar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private RelativeLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        RelativeLayout relativeLayout = this.WakelockPlusApi;
        if (i3 == 0) {
            int i4 = 41 / 0;
        }
        return relativeLayout;
    }
}

package br.com.xp.xpviewcomponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.xpviewcomponents.R;

/* JADX INFO: loaded from: classes3.dex */
public final class LoginLegacyLoadingViewBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ConstraintLayout ColorUtilsCompanion;
    public final View IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        if (i3 != 0) {
            int i4 = 70 / 0;
        }
        return constraintLayoutIsEnabledMessage;
    }

    private LoginLegacyLoadingViewBinding(ConstraintLayout constraintLayout, View view) {
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessage = view;
    }

    public static LoginLegacyLoadingViewBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LoginLegacyLoadingViewBinding loginLegacyLoadingViewBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater);
        if (i3 == 0) {
            int i4 = 44 / 0;
        }
        return loginLegacyLoadingViewBindingColorUtilsCompanion;
    }

    private static LoginLegacyLoadingViewBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        LoginLegacyLoadingViewBinding loginLegacyLoadingViewBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.ICustomTabsCallback_Parcel, (ViewGroup) null, false));
        int i4 = FlutterError + 45;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return loginLegacyLoadingViewBindingColorUtils;
    }

    private static LoginLegacyLoadingViewBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = R.id.MediaBrowserCompatMediaBrowserImplApi214;
            View viewFindChildViewById = ViewBindings.findChildViewById(view, i3);
            if (viewFindChildViewById != null) {
                LoginLegacyLoadingViewBinding loginLegacyLoadingViewBinding = new LoginLegacyLoadingViewBinding((ConstraintLayout) view, viewFindChildViewById);
                int i4 = FlutterError + 53;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return loginLegacyLoadingViewBinding;
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        ViewBindings.findChildViewById(view, R.id.MediaBrowserCompatMediaBrowserImplApi214);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        if (i3 != 0) {
            int i4 = 81 / 0;
        }
        return constraintLayout;
    }
}

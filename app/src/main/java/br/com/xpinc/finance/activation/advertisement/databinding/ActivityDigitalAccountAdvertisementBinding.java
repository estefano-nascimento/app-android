package br.com.xpinc.finance.activation.advertisement.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.finance.activation.advertisement.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityDigitalAccountAdvertisementBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    public final FragmentContainerView ColorUtils;
    private final FragmentContainerView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentContainerView fragmentContainerViewFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return fragmentContainerViewFlutterError;
        }
        throw null;
    }

    private ActivityDigitalAccountAdvertisementBinding(FragmentContainerView fragmentContainerView, FragmentContainerView fragmentContainerView2) {
        this.IsEnabledMessage = fragmentContainerView;
        this.ColorUtils = fragmentContainerView2;
    }

    public static ActivityDigitalAccountAdvertisementBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(layoutInflater);
        }
        IsEnabledMessageCompanion(layoutInflater);
        throw null;
    }

    private static ActivityDigitalAccountAdvertisementBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.IsEnabledMessage;
            z = true;
        } else {
            i = R.layout.IsEnabledMessage;
            z = false;
        }
        return IsEnabledMessage(layoutInflater.inflate(i, (ViewGroup) null, z));
    }

    private static ActivityDigitalAccountAdvertisementBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FragmentContainerView fragmentContainerView = (FragmentContainerView) view;
        ActivityDigitalAccountAdvertisementBinding activityDigitalAccountAdvertisementBinding = new ActivityDigitalAccountAdvertisementBinding(fragmentContainerView, fragmentContainerView);
        int i4 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 59 / 0;
        }
        return activityDigitalAccountAdvertisementBinding;
    }

    public final FragmentContainerView FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentContainerView fragmentContainerView = this.IsEnabledMessage;
        if (i3 != 0) {
            int i4 = 92 / 0;
        }
        return fragmentContainerView;
    }
}

package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.xpinc.soma.typography.SomaBadgeNotification;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpBadgeNotificationBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final SomaBadgeNotification ColorUtils;
    private final SomaBadgeNotification ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        SomaBadgeNotification somaBadgeNotificationFlutterError = FlutterError();
        int i3 = IsEnabledMessageCompanion + 111;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return somaBadgeNotificationFlutterError;
    }

    private ViewSomaXpBadgeNotificationBinding(SomaBadgeNotification somaBadgeNotification, SomaBadgeNotification somaBadgeNotification2) {
        this.ColorUtilsCompanion = somaBadgeNotification;
        this.ColorUtils = somaBadgeNotification2;
    }

    public static ViewSomaXpBadgeNotificationBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = FlutterError + 53;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0;
            z = true;
        } else {
            i = R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0;
            z = false;
        }
        View viewInflate = layoutInflater.inflate(i, viewGroup, z);
        viewGroup.addView(viewInflate);
        ViewSomaXpBadgeNotificationBinding viewSomaXpBadgeNotificationBindingColorUtils = ColorUtils(viewInflate);
        int i4 = IsEnabledMessageCompanion + 101;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return viewSomaXpBadgeNotificationBindingColorUtils;
    }

    private static ViewSomaXpBadgeNotificationBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        SomaBadgeNotification somaBadgeNotification = (SomaBadgeNotification) view;
        ViewSomaXpBadgeNotificationBinding viewSomaXpBadgeNotificationBinding = new ViewSomaXpBadgeNotificationBinding(somaBadgeNotification, somaBadgeNotification);
        int i3 = IsEnabledMessageCompanion + 67;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 46 / 0;
        }
        return viewSomaXpBadgeNotificationBinding;
    }

    private SomaBadgeNotification FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        SomaBadgeNotification somaBadgeNotification = this.ColorUtilsCompanion;
        int i5 = i2 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 71 / 0;
        }
        return somaBadgeNotification;
    }
}

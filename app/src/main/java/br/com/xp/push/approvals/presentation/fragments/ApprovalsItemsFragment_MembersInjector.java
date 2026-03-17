package br.com.xp.push.approvals.presentation.fragments;

import br.com.xp.push.approvals.data.ApprovalsAnalytics;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ApprovalsItemsFragment_MembersInjector implements MembersInjector<ApprovalsItemsFragment> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IReporter> ColorUtils;
    private final Provider<ApprovalsAnalytics> FlutterError;
    private final Provider<DispatchingAndroidInjector<Object>> IsEnabledMessage;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils((ApprovalsItemsFragment) obj);
        int i4 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ColorUtils(ApprovalsItemsFragment approvalsItemsFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DaggerFragment_MembersInjector.FlutterError(approvalsItemsFragment, this.IsEnabledMessage.get());
        ColorUtilsCompanion(approvalsItemsFragment, this.FlutterError.get());
        FlutterError(approvalsItemsFragment, this.ColorUtils.get());
        int i4 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 77 / 0;
        }
    }

    public static void ColorUtilsCompanion(ApprovalsItemsFragment approvalsItemsFragment, ApprovalsAnalytics approvalsAnalytics) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        approvalsItemsFragment.analytics = approvalsAnalytics;
        if (i3 != 0) {
            int i4 = 48 / 0;
        }
        int i5 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public static void FlutterError(ApprovalsItemsFragment approvalsItemsFragment, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        approvalsItemsFragment.reporter = iReporter;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}

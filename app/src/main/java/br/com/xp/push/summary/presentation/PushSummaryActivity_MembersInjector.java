package br.com.xp.push.summary.presentation;

import br.com.xp.base.BaseActivity_MembersInjector;
import br.com.xp.push.summary.domain.PushSummaryContract;
import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PushSummaryActivity_MembersInjector implements MembersInjector<PushSummaryActivity> {
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;
    private final Provider<PushSummaryContract.IPresenter> ColorUtils;
    private final Provider<IAdobe> ColorUtilsCompanion;
    private final Provider<DispatchingAndroidInjector<Object>> FlutterError;
    private final Provider<IReporter> IsEnabledMessageCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        ColorUtilsCompanion((PushSummaryActivity) obj);
        if (i3 != 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = Messages_gKt + 99;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    private void ColorUtilsCompanion(PushSummaryActivity pushSummaryActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        DaggerAppCompatActivity_MembersInjector.FlutterError(pushSummaryActivity, this.FlutterError.get());
        BaseActivity_MembersInjector.injectAdobe(pushSummaryActivity, this.ColorUtilsCompanion.get());
        IsEnabledMessageCompanion(pushSummaryActivity, this.ColorUtils.get());
        ColorUtilsCompanion(pushSummaryActivity, this.IsEnabledMessageCompanion.get());
        int i4 = IsEnabledMessage + 103;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void IsEnabledMessageCompanion(PushSummaryActivity pushSummaryActivity, PushSummaryContract.IPresenter iPresenter) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        pushSummaryActivity.presenter = iPresenter;
        int i4 = Messages_gKt + 5;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void ColorUtilsCompanion(PushSummaryActivity pushSummaryActivity, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        pushSummaryActivity.reporter = iReporter;
        int i4 = IsEnabledMessage + 27;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 85 / 0;
        }
    }
}

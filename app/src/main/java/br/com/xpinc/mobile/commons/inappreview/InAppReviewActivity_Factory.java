package br.com.xpinc.mobile.commons.inappreview;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class InAppReviewActivity_Factory implements Factory<InAppReviewActivity> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<IReporter> FlutterError;
    private final Provider<DispatchingAndroidInjector<Object>> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        InAppReviewActivity inAppReviewActivityIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtils + 19;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return inAppReviewActivityIsEnabledMessage;
        }
        throw null;
    }

    private InAppReviewActivity IsEnabledMessage() {
        int i = 2 % 2;
        InAppReviewActivity inAppReviewActivity = new InAppReviewActivity();
        DaggerAppCompatActivity_MembersInjector.FlutterError(inAppReviewActivity, this.IsEnabledMessage.get());
        InAppReviewActivity_MembersInjector.IsEnabledMessageCompanion(inAppReviewActivity, this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return inAppReviewActivity;
    }
}

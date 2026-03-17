package br.com.xpinc.mobile.commons.inappreview;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class InAppReviewActivity_MembersInjector implements MembersInjector<InAppReviewActivity> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public static void IsEnabledMessageCompanion(InAppReviewActivity inAppReviewActivity, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        inAppReviewActivity.reporter = iReporter;
        int i4 = FlutterError + 47;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}

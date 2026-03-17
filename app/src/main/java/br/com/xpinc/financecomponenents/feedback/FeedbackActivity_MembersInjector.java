package br.com.xpinc.financecomponenents.feedback;

import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class FeedbackActivity_MembersInjector implements MembersInjector<FeedbackActivity> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    public static void IsEnabledMessageCompanion(FeedbackActivity feedbackActivity, Navigator navigator) {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        feedbackActivity.navigator = navigator;
        if (i3 != 0) {
            throw null;
        }
        int i4 = FlutterError + 77;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }
}

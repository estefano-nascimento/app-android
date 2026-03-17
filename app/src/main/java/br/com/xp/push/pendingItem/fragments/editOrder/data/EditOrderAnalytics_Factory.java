package br.com.xp.push.pendingItem.fragments.editOrder.data;

import br.com.xpinc.mobile.commons.analytics.IAnalyticsCache;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class EditOrderAnalytics_Factory implements Factory<EditOrderAnalytics> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<IAnalyticsCache> IsEnabledMessage;
    private final Provider<Analytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        EditOrderAnalytics editOrderAnalyticsFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 103;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return editOrderAnalyticsFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private EditOrderAnalytics FlutterError() {
        int i = 2 % 2;
        EditOrderAnalytics editOrderAnalytics = new EditOrderAnalytics(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 59;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return editOrderAnalytics;
        }
        throw null;
    }
}

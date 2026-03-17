package br.com.xpinc.commons.xpuzzle.dynamic.adapter;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class DynamicAdapter_Factory implements Factory<DynamicAdapter> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<IAnalytics> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private DynamicAdapter IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DynamicAdapter dynamicAdapter = new DynamicAdapter(this.IsEnabledMessage.get());
        int i2 = ColorUtils + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return dynamicAdapter;
    }
}

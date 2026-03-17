package br.com.xpinc.finance.loading.data.datasource;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class OpenFinanceDataSource_Factory implements Factory<OpenFinanceDataSource> {
    private static int ColorUtils = 0;
    private static final OpenFinanceDataSource_Factory ColorUtilsCompanion = new OpenFinanceDataSource_Factory();
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        OpenFinanceDataSource openFinanceDataSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 37;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return openFinanceDataSourceIsEnabledMessageCompanion;
    }

    static {
        int i = ColorUtils + 3;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    private static OpenFinanceDataSource IsEnabledMessageCompanion() {
        int i = 2 % 2;
        OpenFinanceDataSource openFinanceDataSource = new OpenFinanceDataSource();
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return openFinanceDataSource;
    }
}

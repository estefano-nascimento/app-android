package br.com.xpinc.finance.loading.data.datasource;

import br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class OverdraftDataSource_Factory implements Factory<OverdraftDataSource> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<IDigitalAccountRequestHandler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        OverdraftDataSource overdraftDataSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtilsCompanion + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return overdraftDataSourceIsEnabledMessageCompanion;
    }

    private OverdraftDataSource IsEnabledMessageCompanion() {
        int i = 2 % 2;
        OverdraftDataSource overdraftDataSource = new OverdraftDataSource(this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return overdraftDataSource;
    }
}

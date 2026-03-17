package br.com.xpinc.finance.appconfig.firestore.settings.di;

import br.com.xpinc.finance.appconfig.firestore.settings.datasource.DigitalAccountSettingsDataSource;
import br.com.xpinc.finance.appconfig.firestore.settings.datasource.IDigitalAccountSettingsDataSource;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firestore/settings/di/DigitalAccountSettingAppConfigModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/appconfig/firestore/settings/datasource/DigitalAccountSettingsDataSource;", "p0", "Lbr/com/xpinc/finance/appconfig/firestore/settings/datasource/IDigitalAccountSettingsDataSource;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/appconfig/firestore/settings/datasource/DigitalAccountSettingsDataSource;)Lbr/com/xpinc/finance/appconfig/firestore/settings/datasource/IDigitalAccountSettingsDataSource;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class DigitalAccountSettingAppConfigModule {
    @Binds
    public abstract IDigitalAccountSettingsDataSource IsEnabledMessage(DigitalAccountSettingsDataSource p0);
}

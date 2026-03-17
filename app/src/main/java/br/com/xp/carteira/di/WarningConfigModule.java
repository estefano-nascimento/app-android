package br.com.xp.carteira.di;

import br.com.xp.carteira.splash.data.repository.warnings.WarningConfig;
import br.com.xp.carteira.splash.data.repository.warnings.WarningConfigImpl;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/carteira/di/WarningConfigModule;", "", "<init>", "()V", "Lbr/com/xp/carteira/splash/data/repository/warnings/WarningConfigImpl;", "p0", "Lbr/com/xp/carteira/splash/data/repository/warnings/WarningConfig;", "ColorUtilsCompanion", "(Lbr/com/xp/carteira/splash/data/repository/warnings/WarningConfigImpl;)Lbr/com/xp/carteira/splash/data/repository/warnings/WarningConfig;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class WarningConfigModule {
    @Binds
    public abstract WarningConfig ColorUtilsCompanion(WarningConfigImpl p0);
}

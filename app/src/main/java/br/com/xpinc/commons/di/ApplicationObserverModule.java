package br.com.xpinc.commons.di;

import androidx.view.LifecycleObserver;
import br.com.xpinc.mobile.commons.lifecycle.di.LifecycleObserverKey;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/commons/di/ApplicationObserverModule;", "", "<init>", "()V", "Lbr/com/xpinc/commons/di/StockApplicationObserver;", "p0", "Landroidx/lifecycle/LifecycleObserver;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/commons/di/StockApplicationObserver;)Landroidx/lifecycle/LifecycleObserver;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class ApplicationObserverModule {
    @LifecycleObserverKey
    @Binds
    @Singleton
    @IntoMap
    public abstract LifecycleObserver IsEnabledMessageCompanion(StockApplicationObserver p0);
}

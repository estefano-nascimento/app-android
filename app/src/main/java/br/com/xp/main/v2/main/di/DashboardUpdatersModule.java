package br.com.xp.main.v2.main.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.widgets.cache.updater.WidgetCacheUpdater;
import br.com.xpinc.widgets.cache.updater.WidgetCacheUpdaterImpl;
import br.com.xpinc.widgets.core.domain.updater.DashboardWidgetUpdater;
import br.com.xpinc.widgets.core.domain.updater.DashboardWidgetUpdaterImp;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xp/main/v2/main/di/DashboardUpdatersModule;", "", "<init>", "()V", "Lbr/com/xpinc/widgets/cache/updater/WidgetCacheUpdaterImpl;", "p0", "Lbr/com/xpinc/widgets/cache/updater/WidgetCacheUpdater;", "FlutterError", "(Lbr/com/xpinc/widgets/cache/updater/WidgetCacheUpdaterImpl;)Lbr/com/xpinc/widgets/cache/updater/WidgetCacheUpdater;", "Lbr/com/xpinc/widgets/core/domain/updater/DashboardWidgetUpdaterImp;", "Lbr/com/xpinc/widgets/core/domain/updater/DashboardWidgetUpdater;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/widgets/core/domain/updater/DashboardWidgetUpdaterImp;)Lbr/com/xpinc/widgets/core/domain/updater/DashboardWidgetUpdater;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class DashboardUpdatersModule {
    @Binds
    @ActivityScope
    public abstract WidgetCacheUpdater FlutterError(WidgetCacheUpdaterImpl p0);

    @Binds
    @ActivityScope
    public abstract DashboardWidgetUpdater IsEnabledMessageCompanion(DashboardWidgetUpdaterImp p0);
}

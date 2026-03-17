package br.com.xp.main.v2.main.di;

import br.com.xp.main.v2.main.dashboard.presentation.HomeFlutterFragment;
import br.com.xp.main.v2.main.presentation.MainFragment;
import br.com.xp.main.v2.main.presentation.ProductsFlutterFragment;
import br.com.xp.main.v2.main.presentation.TabFlutterFragment;
import dagger.Module;
import dagger.android.ContributesAndroidInjector;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xp/main/v2/main/di/MainFragmentModule;", "", "<init>", "()V", "Lbr/com/xp/main/v2/main/presentation/MainFragment;", "ColorUtilsCompanion", "()Lbr/com/xp/main/v2/main/presentation/MainFragment;", "Lbr/com/xp/main/v2/main/presentation/TabFlutterFragment;", "IsEnabledMessage", "()Lbr/com/xp/main/v2/main/presentation/TabFlutterFragment;", "Lbr/com/xp/main/v2/main/dashboard/presentation/HomeFlutterFragment;", "FlutterError", "()Lbr/com/xp/main/v2/main/dashboard/presentation/HomeFlutterFragment;", "Lbr/com/xp/main/v2/main/presentation/ProductsFlutterFragment;", "ColorUtils", "()Lbr/com/xp/main/v2/main/presentation/ProductsFlutterFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class MainFragmentModule {
    @ContributesAndroidInjector
    public abstract ProductsFlutterFragment ColorUtils();

    @ContributesAndroidInjector
    public abstract MainFragment ColorUtilsCompanion();

    @ContributesAndroidInjector
    public abstract HomeFlutterFragment FlutterError();

    @ContributesAndroidInjector
    public abstract TabFlutterFragment IsEnabledMessage();
}

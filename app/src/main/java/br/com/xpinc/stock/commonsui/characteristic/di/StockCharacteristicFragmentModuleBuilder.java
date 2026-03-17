package br.com.xpinc.stock.commonsui.characteristic.di;

import br.com.xpinc.mobile.commons.di.FragmentScope;
import br.com.xpinc.stock.commonsui.characteristic.presentation.view.StockCharacteristicFragment;
import dagger.Module;
import dagger.android.ContributesAndroidInjector;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/commonsui/characteristic/di/StockCharacteristicFragmentModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/stock/commonsui/characteristic/presentation/view/StockCharacteristicFragment;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/commonsui/characteristic/presentation/view/StockCharacteristicFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockCharacteristicFragmentModuleBuilder {
    @FragmentScope
    @ContributesAndroidInjector
    public abstract StockCharacteristicFragment IsEnabledMessage();
}

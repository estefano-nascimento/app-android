package br.com.xpinc.finance.di;

import br.com.xpinc.finance.digitalaccount.flutter.FinanceFlutterHomeFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class FinanceHomeModuleBuilder_BindFlutterHomeFragment {

    @Subcomponent
    public interface FinanceFlutterHomeFragmentSubcomponent extends AndroidInjector<FinanceFlutterHomeFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<FinanceFlutterHomeFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(FinanceFlutterHomeFragmentSubcomponent.Factory factory);

    private FinanceHomeModuleBuilder_BindFlutterHomeFragment() {
    }
}

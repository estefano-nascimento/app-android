package br.com.xpinc.finance.di;

import br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class FinanceHomeModuleBuilder_BindBiometricRegistrationIncentiveFragment {

    @Subcomponent
    public interface BiometryRegistrationIncentiveFragmentSubcomponent extends AndroidInjector<BiometryRegistrationIncentiveFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<BiometryRegistrationIncentiveFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(BiometryRegistrationIncentiveFragmentSubcomponent.Factory factory);

    private FinanceHomeModuleBuilder_BindBiometricRegistrationIncentiveFragment() {
    }
}

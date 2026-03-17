package br.com.xp.carteira.di;

import br.com.xp.signature.screen.presentation.ElectronicSignatureActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class ActivityBuilderModule_BindElectronicSignatureActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface ElectronicSignatureActivitySubcomponent extends AndroidInjector<ElectronicSignatureActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<ElectronicSignatureActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(ElectronicSignatureActivitySubcomponent.Factory factory);

    private ActivityBuilderModule_BindElectronicSignatureActivity() {
    }
}

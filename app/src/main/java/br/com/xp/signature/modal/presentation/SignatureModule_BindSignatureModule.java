package br.com.xp.signature.modal.presentation;

import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class SignatureModule_BindSignatureModule {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface SignatureViewSubcomponent extends AndroidInjector<SignatureView> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<SignatureView> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(SignatureViewSubcomponent.Factory factory);

    private SignatureModule_BindSignatureModule() {
    }
}

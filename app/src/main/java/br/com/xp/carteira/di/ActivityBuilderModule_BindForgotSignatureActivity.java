package br.com.xp.carteira.di;

import br.com.xp.signature.forget.presentation.ForgotSignatureActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class ActivityBuilderModule_BindForgotSignatureActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface ForgotSignatureActivitySubcomponent extends AndroidInjector<ForgotSignatureActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<ForgotSignatureActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtils(ForgotSignatureActivitySubcomponent.Factory factory);

    private ActivityBuilderModule_BindForgotSignatureActivity() {
    }
}

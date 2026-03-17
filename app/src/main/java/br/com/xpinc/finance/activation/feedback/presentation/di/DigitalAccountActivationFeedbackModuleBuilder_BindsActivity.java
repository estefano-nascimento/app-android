package br.com.xpinc.finance.activation.feedback.presentation.di;

import br.com.xpinc.finance.activation.feedback.presentation.DigitalAccountActivationFeedbackActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class DigitalAccountActivationFeedbackModuleBuilder_BindsActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface DigitalAccountActivationFeedbackActivitySubcomponent extends AndroidInjector<DigitalAccountActivationFeedbackActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<DigitalAccountActivationFeedbackActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(DigitalAccountActivationFeedbackActivitySubcomponent.Factory factory);

    private DigitalAccountActivationFeedbackModuleBuilder_BindsActivity() {
    }
}

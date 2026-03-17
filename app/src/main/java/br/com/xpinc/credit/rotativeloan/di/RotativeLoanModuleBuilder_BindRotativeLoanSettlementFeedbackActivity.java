package br.com.xpinc.credit.rotativeloan.di;

import br.com.xpinc.credit.rotativeloan.presentation.feedback.RotativeLoanFeedbackActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class RotativeLoanModuleBuilder_BindRotativeLoanSettlementFeedbackActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface RotativeLoanFeedbackActivitySubcomponent extends AndroidInjector<RotativeLoanFeedbackActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<RotativeLoanFeedbackActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(RotativeLoanFeedbackActivitySubcomponent.Factory factory);

    private RotativeLoanModuleBuilder_BindRotativeLoanSettlementFeedbackActivity() {
    }
}

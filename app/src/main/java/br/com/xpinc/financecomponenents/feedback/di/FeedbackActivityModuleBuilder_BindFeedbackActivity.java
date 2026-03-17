package br.com.xpinc.financecomponenents.feedback.di;

import br.com.xpinc.financecomponenents.feedback.FeedbackActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class FeedbackActivityModuleBuilder_BindFeedbackActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface FeedbackActivitySubcomponent extends AndroidInjector<FeedbackActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<FeedbackActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(FeedbackActivitySubcomponent.Factory factory);

    private FeedbackActivityModuleBuilder_BindFeedbackActivity() {
    }
}

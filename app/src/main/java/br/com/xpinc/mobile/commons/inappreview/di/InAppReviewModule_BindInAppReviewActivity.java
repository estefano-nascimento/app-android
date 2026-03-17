package br.com.xpinc.mobile.commons.inappreview.di;

import br.com.xpinc.mobile.commons.inappreview.InAppReviewActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class InAppReviewModule_BindInAppReviewActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface InAppReviewActivitySubcomponent extends AndroidInjector<InAppReviewActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<InAppReviewActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(InAppReviewActivitySubcomponent.Factory factory);

    private InAppReviewModule_BindInAppReviewActivity() {
    }
}

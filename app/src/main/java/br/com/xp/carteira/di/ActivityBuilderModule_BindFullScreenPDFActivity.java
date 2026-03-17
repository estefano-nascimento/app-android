package br.com.xp.carteira.di;

import br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen.FullScreenPdfActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class ActivityBuilderModule_BindFullScreenPDFActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface FullScreenPdfActivitySubcomponent extends AndroidInjector<FullScreenPdfActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<FullScreenPdfActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(FullScreenPdfActivitySubcomponent.Factory factory);

    private ActivityBuilderModule_BindFullScreenPDFActivity() {
    }
}

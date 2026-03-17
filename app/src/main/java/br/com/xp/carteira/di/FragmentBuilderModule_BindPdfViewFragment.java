package br.com.xp.carteira.di;

import br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class FragmentBuilderModule_BindPdfViewFragment {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface PdfViewFragmentSubcomponent extends AndroidInjector<PdfViewFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PdfViewFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(PdfViewFragmentSubcomponent.Factory factory);

    private FragmentBuilderModule_BindPdfViewFragment() {
    }
}

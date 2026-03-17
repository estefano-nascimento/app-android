package br.com.xp.carteira.di;

import br.com.xp.productoperations.pdfTerms.presentation.PdfTermsFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class FragmentBuilderModule_BindPdfTermsFragment {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface PdfTermsFragmentSubcomponent extends AndroidInjector<PdfTermsFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PdfTermsFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(PdfTermsFragmentSubcomponent.Factory factory);

    private FragmentBuilderModule_BindPdfTermsFragment() {
    }
}

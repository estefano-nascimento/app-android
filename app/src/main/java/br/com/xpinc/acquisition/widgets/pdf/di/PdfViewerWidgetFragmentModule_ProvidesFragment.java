package br.com.xpinc.acquisition.widgets.pdf.di;

import br.com.xpinc.acquisition.widgets.pdf.presentation.PdfViewerWidgetFragment;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class PdfViewerWidgetFragmentModule_ProvidesFragment {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface PdfViewerWidgetFragmentSubcomponent extends AndroidInjector<PdfViewerWidgetFragment> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PdfViewerWidgetFragment> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(PdfViewerWidgetFragmentSubcomponent.Factory factory);

    private PdfViewerWidgetFragmentModule_ProvidesFragment() {
    }
}

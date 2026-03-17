package br.com.xpinc.pdfviewer.di;

import br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes8.dex */
@Module
public abstract class CommonsPdfViewerModuleBuilder_BuildPDFViewerV2Activity {

    @Subcomponent
    public interface PdfViewerV2ActivitySubcomponent extends AndroidInjector<PdfViewerV2Activity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PdfViewerV2Activity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(PdfViewerV2ActivitySubcomponent.Factory factory);

    private CommonsPdfViewerModuleBuilder_BuildPDFViewerV2Activity() {
    }
}

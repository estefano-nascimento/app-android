package br.com.xpinc.pdfviewer.di;

import br.com.xpinc.pdfviewer.presentation.PDFViewerActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class CommonsPDFViewerModule_BuildPDFViewerActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface PDFViewerActivitySubcomponent extends AndroidInjector<PDFViewerActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PDFViewerActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(PDFViewerActivitySubcomponent.Factory factory);

    private CommonsPDFViewerModule_BuildPDFViewerActivity() {
    }
}

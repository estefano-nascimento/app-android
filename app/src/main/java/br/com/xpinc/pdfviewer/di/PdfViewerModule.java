package br.com.xpinc.pdfviewer.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl;
import br.com.xpinc.pdfviewer.data.PdfViewerV2Repository;
import br.com.xpinc.pdfviewer.data.service.PDFViewerService;
import br.com.xpinc.pdfviewer.domain.PdfViewerInteractorImpl;
import br.com.xpinc.pdfviewer.domain.PdfViewerV2Interactor;
import br.com.xpinc.pdfviewer.presentation.PdfViewerViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000b\u0010\u000f"}, d2 = {"Lbr/com/xpinc/pdfviewer/di/PdfViewerModule;", "", "<init>", "()V", "Lbr/com/xpinc/pdfviewer/presentation/PdfViewerViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessage", "(Lbr/com/xpinc/pdfviewer/presentation/PdfViewerViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/pdfviewer/data/PdfViewerRepositoryImpl;", "Lbr/com/xpinc/pdfviewer/data/PdfViewerV2Repository;", "ColorUtilsCompanion", "(Lbr/com/xpinc/pdfviewer/data/PdfViewerRepositoryImpl;)Lbr/com/xpinc/pdfviewer/data/PdfViewerV2Repository;", "Lbr/com/xpinc/pdfviewer/domain/PdfViewerInteractorImpl;", "Lbr/com/xpinc/pdfviewer/domain/PdfViewerV2Interactor;", "(Lbr/com/xpinc/pdfviewer/domain/PdfViewerInteractorImpl;)Lbr/com/xpinc/pdfviewer/domain/PdfViewerV2Interactor;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PdfViewerModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract PdfViewerV2Repository ColorUtilsCompanion(PdfViewerRepositoryImpl p0);

    @Binds
    public abstract PdfViewerV2Interactor ColorUtilsCompanion(PdfViewerInteractorImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessage(PdfViewerViewModel p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/pdfviewer/di/PdfViewerModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/pdfviewer/data/service/PDFViewerService;", "ColorUtilsCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/pdfviewer/data/service/PDFViewerService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final PDFViewerService ColorUtilsCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 119;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(PDFViewerService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            PDFViewerService pDFViewerService = (PDFViewerService) objIsEnabledMessage;
            int i4 = FlutterError + 81;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return pDFViewerService;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final PDFViewerService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            INSTANCE.ColorUtilsCompanion(retrofit);
            throw null;
        }
        PDFViewerService pDFViewerServiceColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(retrofit);
        int i3 = ColorUtilsCompanion + 69;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return pDFViewerServiceColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}

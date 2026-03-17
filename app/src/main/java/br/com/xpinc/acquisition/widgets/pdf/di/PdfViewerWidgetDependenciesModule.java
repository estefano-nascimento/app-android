package br.com.xpinc.acquisition.widgets.pdf.di;

import androidx.view.ViewModel;
import br.com.xpinc.acquisition.widgets.pdf.data.IPdfViewerRepository;
import br.com.xpinc.acquisition.widgets.pdf.data.PdfViewerRepository;
import br.com.xpinc.acquisition.widgets.pdf.data.mapper.PdfViewerDataMapper;
import br.com.xpinc.acquisition.widgets.pdf.data.service.PdfViewerService;
import br.com.xpinc.acquisition.widgets.pdf.domain.IPdfViewerInteractor;
import br.com.xpinc.acquisition.widgets.pdf.domain.PdfViewerInteractor;
import br.com.xpinc.acquisition.widgets.pdf.domain.mapper.PdfViewerDomainMapper;
import br.com.xpinc.acquisition.widgets.pdf.presentation.viewmodel.PdfViewerWidgetViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/acquisition/widgets/pdf/di/PdfViewerWidgetDependenciesModule;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/widgets/pdf/presentation/viewmodel/PdfViewerWidgetViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/widgets/pdf/presentation/viewmodel/PdfViewerWidgetViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/acquisition/widgets/pdf/data/PdfViewerRepository;", "Lbr/com/xpinc/acquisition/widgets/pdf/data/IPdfViewerRepository;", "(Lbr/com/xpinc/acquisition/widgets/pdf/data/PdfViewerRepository;)Lbr/com/xpinc/acquisition/widgets/pdf/data/IPdfViewerRepository;", "Lbr/com/xpinc/acquisition/widgets/pdf/domain/PdfViewerInteractor;", "Lbr/com/xpinc/acquisition/widgets/pdf/domain/IPdfViewerInteractor;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/widgets/pdf/domain/PdfViewerInteractor;)Lbr/com/xpinc/acquisition/widgets/pdf/domain/IPdfViewerInteractor;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PdfViewerWidgetDependenciesModule {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessage(PdfViewerWidgetViewModel p0);

    @Binds
    public abstract IPdfViewerRepository IsEnabledMessage(PdfViewerRepository p0);

    @Binds
    public abstract IPdfViewerInteractor IsEnabledMessageCompanion(PdfViewerInteractor p0);

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/acquisition/widgets/pdf/di/PdfViewerWidgetDependenciesModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/acquisition/widgets/pdf/data/service/PdfViewerService;", "FlutterError", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/acquisition/widgets/pdf/data/service/PdfViewerService;", "Lbr/com/xpinc/acquisition/widgets/pdf/data/mapper/PdfViewerDataMapper;", "ColorUtils", "()Lbr/com/xpinc/acquisition/widgets/pdf/data/mapper/PdfViewerDataMapper;", "Lbr/com/xpinc/acquisition/widgets/pdf/domain/mapper/PdfViewerDomainMapper;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/acquisition/widgets/pdf/domain/mapper/PdfViewerDomainMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final PdfViewerService FlutterError(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 95;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(PdfViewerService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            PdfViewerService pdfViewerService = (PdfViewerService) objIsEnabledMessage;
            int i4 = ColorUtils + 95;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return pdfViewerService;
        }

        @Provides
        @JvmStatic
        public final PdfViewerDataMapper ColorUtils() {
            int i = 2 % 2;
            PdfViewerDataMapper pdfViewerDataMapper = new PdfViewerDataMapper();
            int i2 = IsEnabledMessageCompanion + 29;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return pdfViewerDataMapper;
        }

        @Provides
        @JvmStatic
        public final PdfViewerDomainMapper IsEnabledMessageCompanion() {
            int i = 2 % 2;
            PdfViewerDomainMapper pdfViewerDomainMapper = new PdfViewerDomainMapper();
            int i2 = IsEnabledMessageCompanion + 109;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return pdfViewerDomainMapper;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final PdfViewerService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PdfViewerService pdfViewerServiceFlutterError = INSTANCE.FlutterError(retrofit);
        int i4 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 81 / 0;
        }
        return pdfViewerServiceFlutterError;
    }

    @Provides
    @JvmStatic
    public static final PdfViewerDomainMapper IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            INSTANCE.IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PdfViewerDomainMapper pdfViewerDomainMapperIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion();
        int i3 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return pdfViewerDomainMapperIsEnabledMessageCompanion;
    }

    @Provides
    @JvmStatic
    public static final PdfViewerDataMapper ColorUtilsCompanion() {
        PdfViewerDataMapper pdfViewerDataMapperColorUtils;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            pdfViewerDataMapperColorUtils = INSTANCE.ColorUtils();
            int i3 = 77 / 0;
        } else {
            pdfViewerDataMapperColorUtils = INSTANCE.ColorUtils();
        }
        int i4 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return pdfViewerDataMapperColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = FlutterError + 11;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}

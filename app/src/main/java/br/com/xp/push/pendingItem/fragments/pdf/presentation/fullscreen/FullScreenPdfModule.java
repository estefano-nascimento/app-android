package br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen;

import android.content.Context;
import br.com.xp.push.pendingItem.fragments.pdf.data.PdfViewRepository;
import br.com.xp.push.pendingItem.fragments.pdf.data.service.PdfViewService;
import br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract;
import br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewInteractor;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u0007\u0010\u000f"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/fullscreen/FullScreenPdfModule;", "", "<init>", "()V", "Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/fullscreen/FullScreenPdfPresenter;", "p0", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IPresenter;", "FlutterError", "(Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/fullscreen/FullScreenPdfPresenter;)Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IPresenter;", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewInteractor;", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IInteractor;", "IsEnabledMessageCompanion", "(Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewInteractor;)Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IInteractor;", "Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/fullscreen/FullScreenPdfActivity;", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IView;", "(Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/fullscreen/FullScreenPdfActivity;)Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IView;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class FullScreenPdfModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract PdfViewContract.IPresenter FlutterError(FullScreenPdfPresenter p0);

    @Binds
    public abstract PdfViewContract.IView FlutterError(FullScreenPdfActivity p0);

    @Binds
    public abstract PdfViewContract.IInteractor IsEnabledMessageCompanion(PdfViewInteractor p0);

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0007\u0010\f"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/fullscreen/FullScreenPdfModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xp/push/pendingItem/fragments/pdf/data/service/PdfViewService;", "IsEnabledMessage", "(Lretrofit2/Retrofit;)Lbr/com/xp/push/pendingItem/fragments/pdf/data/service/PdfViewService;", "Landroid/content/Context;", "p1", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IRepository;", "(Lbr/com/xp/push/pendingItem/fragments/pdf/data/service/PdfViewService;Landroid/content/Context;)Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final PdfViewService IsEnabledMessage(Retrofit p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 15;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(PdfViewService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            PdfViewService pdfViewService = (PdfViewService) objIsEnabledMessage;
            int i4 = FlutterError + 95;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return pdfViewService;
        }

        @Provides
        @JvmStatic
        public final PdfViewContract.IRepository IsEnabledMessage(PdfViewService p0, Context p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            PdfViewRepository pdfViewRepository = new PdfViewRepository(p0);
            int i2 = FlutterError + 37;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return pdfViewRepository;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final PdfViewService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.IsEnabledMessage(retrofit);
            throw null;
        }
        PdfViewService pdfViewServiceIsEnabledMessage = INSTANCE.IsEnabledMessage(retrofit);
        int i3 = ColorUtilsCompanion + 97;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 87 / 0;
        }
        return pdfViewServiceIsEnabledMessage;
    }

    @Provides
    @JvmStatic
    public static final PdfViewContract.IRepository ColorUtils(PdfViewService pdfViewService, Context context) {
        PdfViewContract.IRepository iRepositoryIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            iRepositoryIsEnabledMessage = INSTANCE.IsEnabledMessage(pdfViewService, context);
            int i3 = 65 / 0;
        } else {
            iRepositoryIsEnabledMessage = INSTANCE.IsEnabledMessage(pdfViewService, context);
        }
        int i4 = ColorUtils + 119;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iRepositoryIsEnabledMessage;
    }

    static {
        int i = FlutterError + 33;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}

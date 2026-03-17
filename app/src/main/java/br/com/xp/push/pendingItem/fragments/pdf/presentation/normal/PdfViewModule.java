package br.com.xp.push.pendingItem.fragments.pdf.presentation.normal;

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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/normal/PdfViewModule;", "", "<init>", "()V", "Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/normal/PdfViewPresenter;", "p0", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IPresenter;", "IsEnabledMessage", "(Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/normal/PdfViewPresenter;)Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IPresenter;", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewInteractor;", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IInteractor;", "(Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewInteractor;)Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IInteractor;", "Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/normal/PdfViewFragment;", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IView;", "FlutterError", "(Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/normal/PdfViewFragment;)Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IView;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PdfViewModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract PdfViewContract.IView FlutterError(PdfViewFragment p0);

    @Binds
    public abstract PdfViewContract.IInteractor IsEnabledMessage(PdfViewInteractor p0);

    @Binds
    public abstract PdfViewContract.IPresenter IsEnabledMessage(PdfViewPresenter p0);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/normal/PdfViewModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xp/push/pendingItem/fragments/pdf/data/service/PdfViewService;", "ColorUtilsCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xp/push/pendingItem/fragments/pdf/data/service/PdfViewService;", "Landroid/content/Context;", "p1", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IRepository;", "FlutterError", "(Lbr/com/xp/push/pendingItem/fragments/pdf/data/service/PdfViewService;Landroid/content/Context;)Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final PdfViewService ColorUtilsCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 123;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(PdfViewService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            PdfViewService pdfViewService = (PdfViewService) objIsEnabledMessage;
            int i4 = IsEnabledMessageCompanion + 95;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return pdfViewService;
            }
            throw null;
        }

        @Provides
        @JvmStatic
        public final PdfViewContract.IRepository FlutterError(PdfViewService p0, Context p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            PdfViewRepository pdfViewRepository = new PdfViewRepository(p0);
            int i2 = FlutterError + 45;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return pdfViewRepository;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final PdfViewService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PdfViewService pdfViewServiceColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(retrofit);
        int i4 = ColorUtils + 125;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 97 / 0;
        }
        return pdfViewServiceColorUtilsCompanion;
    }

    @Provides
    @JvmStatic
    public static final PdfViewContract.IRepository ColorUtilsCompanion(PdfViewService pdfViewService, Context context) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PdfViewContract.IRepository iRepositoryFlutterError = INSTANCE.FlutterError(pdfViewService, context);
        int i4 = ColorUtilsCompanion + 35;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iRepositoryFlutterError;
    }

    static {
        int i = IsEnabledMessageCompanion + 113;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}

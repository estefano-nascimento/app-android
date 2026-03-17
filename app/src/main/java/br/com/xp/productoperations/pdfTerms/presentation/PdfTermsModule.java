package br.com.xp.productoperations.pdfTerms.presentation;

import android.content.Context;
import br.com.xp.productoperations.pdfTerms.data.PdfTermsRepository;
import br.com.xp.productoperations.pdfTerms.data.service.PdfTermsService;
import br.com.xp.productoperations.pdfTerms.domain.PdfTermsContract;
import br.com.xp.productoperations.pdfTerms.domain.PdfTermsInteractor;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xp/productoperations/pdfTerms/presentation/PdfTermsModule;", "", "<init>", "()V", "Lbr/com/xp/productoperations/pdfTerms/presentation/PdfTermsPresenter;", "p0", "Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IPresenter;", "IsEnabledMessage", "(Lbr/com/xp/productoperations/pdfTerms/presentation/PdfTermsPresenter;)Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IPresenter;", "Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsInteractor;", "Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IInteractor;", "ColorUtils", "(Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsInteractor;)Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IInteractor;", "Lbr/com/xp/productoperations/pdfTerms/presentation/PdfTermsFragment;", "Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IView;", "IsEnabledMessageCompanion", "(Lbr/com/xp/productoperations/pdfTerms/presentation/PdfTermsFragment;)Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IView;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PdfTermsModule {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract PdfTermsContract.IInteractor ColorUtils(PdfTermsInteractor p0);

    @Binds
    public abstract PdfTermsContract.IPresenter IsEnabledMessage(PdfTermsPresenter p0);

    @Binds
    public abstract PdfTermsContract.IView IsEnabledMessageCompanion(PdfTermsFragment p0);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xp/productoperations/pdfTerms/presentation/PdfTermsModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xp/productoperations/pdfTerms/data/service/PdfTermsService;", "ColorUtilsCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xp/productoperations/pdfTerms/data/service/PdfTermsService;", "Landroid/content/Context;", "p1", "Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IRepository;", "IsEnabledMessage", "(Lbr/com/xp/productoperations/pdfTerms/data/service/PdfTermsService;Landroid/content/Context;)Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final PdfTermsService ColorUtilsCompanion(Retrofit p0) {
            PdfTermsService pdfTermsService;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 101;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(PdfTermsService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                pdfTermsService = (PdfTermsService) objIsEnabledMessage;
                int i3 = 75 / 0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage2 = p0.IsEnabledMessage(PdfTermsService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
                pdfTermsService = (PdfTermsService) objIsEnabledMessage2;
            }
            int i4 = ColorUtilsCompanion + 63;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return pdfTermsService;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        public final PdfTermsContract.IRepository IsEnabledMessage(PdfTermsService p0, Context p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            PdfTermsRepository pdfTermsRepository = new PdfTermsRepository(p0);
            int i2 = ColorUtilsCompanion + 35;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return pdfTermsRepository;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final PdfTermsService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PdfTermsService pdfTermsServiceColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(retrofit);
        int i4 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pdfTermsServiceColorUtilsCompanion;
    }

    @Provides
    @JvmStatic
    public static final PdfTermsContract.IRepository ColorUtils(PdfTermsService pdfTermsService, Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PdfTermsContract.IRepository iRepositoryIsEnabledMessage = INSTANCE.IsEnabledMessage(pdfTermsService, context);
        int i4 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iRepositoryIsEnabledMessage;
    }

    static {
        int i = FlutterError + 117;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 58 / 0;
        }
    }
}

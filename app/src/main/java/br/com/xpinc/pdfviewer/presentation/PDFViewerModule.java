package br.com.xpinc.pdfviewer.presentation;

import android.content.Context;
import br.com.xpinc.pdfviewer.data.PDFViewerRepository;
import br.com.xpinc.pdfviewer.data.service.PDFViewerService;
import br.com.xpinc.pdfviewer.domain.PDFViewerContract;
import br.com.xpinc.pdfviewer.domain.PDFViewerInteractor;
import br.com.xpinc.pdfviewer.domain.PDFViewerNavigation;
import br.com.xpinc.pdfviewer.domain.PDFViewerNavigator;
import com.tbruyelle.rxpermissions2.RxPermissions;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u0007\u0010\u000f"}, d2 = {"Lbr/com/xpinc/pdfviewer/presentation/PDFViewerModule;", "", "<init>", "()V", "Lbr/com/xpinc/pdfviewer/presentation/PDFViewerPresenter;", "p0", "Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IPresenter;", "FlutterError", "(Lbr/com/xpinc/pdfviewer/presentation/PDFViewerPresenter;)Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IPresenter;", "Lbr/com/xpinc/pdfviewer/domain/PDFViewerInteractor;", "Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IInteractor;", "ColorUtils", "(Lbr/com/xpinc/pdfviewer/domain/PDFViewerInteractor;)Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IInteractor;", "Lbr/com/xpinc/pdfviewer/presentation/PDFViewerActivity;", "Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IView;", "(Lbr/com/xpinc/pdfviewer/presentation/PDFViewerActivity;)Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IView;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PDFViewerModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract PDFViewerContract.IInteractor ColorUtils(PDFViewerInteractor p0);

    @Binds
    public abstract PDFViewerContract.IPresenter FlutterError(PDFViewerPresenter p0);

    @Binds
    public abstract PDFViewerContract.IView FlutterError(PDFViewerActivity p0);

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0007\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0007\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0007\u0010\u0012"}, d2 = {"Lbr/com/xpinc/pdfviewer/presentation/PDFViewerModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/pdfviewer/data/service/PDFViewerService;", "ColorUtils", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/pdfviewer/data/service/PDFViewerService;", "Landroid/content/Context;", "p1", "Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IRepository;", "(Lbr/com/xpinc/pdfviewer/data/service/PDFViewerService;Landroid/content/Context;)Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IRepository;", "Lbr/com/xpinc/pdfviewer/presentation/PDFViewerActivity;", "Lcom/tbruyelle/rxpermissions2/RxPermissions;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/pdfviewer/presentation/PDFViewerActivity;)Lcom/tbruyelle/rxpermissions2/RxPermissions;", "Lbr/com/xpinc/pdfviewer/domain/PDFViewerNavigation;", "()Lbr/com/xpinc/pdfviewer/domain/PDFViewerNavigation;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final PDFViewerService ColorUtils(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 107;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(PDFViewerService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            PDFViewerService pDFViewerService = (PDFViewerService) objIsEnabledMessage;
            int i4 = ColorUtils + 29;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return pDFViewerService;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        public final PDFViewerContract.IRepository ColorUtils(PDFViewerService p0, Context p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            PDFViewerRepository pDFViewerRepository = new PDFViewerRepository(p0);
            int i2 = IsEnabledMessageCompanion + 93;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return pDFViewerRepository;
        }

        @Provides
        @JvmStatic
        public final RxPermissions IsEnabledMessageCompanion(PDFViewerActivity p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            RxPermissions rxPermissions = new RxPermissions(p0);
            int i2 = IsEnabledMessageCompanion + 115;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return rxPermissions;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        public final PDFViewerNavigation ColorUtils() {
            int i = 2 % 2;
            PDFViewerNavigator pDFViewerNavigator = new PDFViewerNavigator();
            int i2 = ColorUtils + 89;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return pDFViewerNavigator;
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
    public static final PDFViewerNavigation IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.ColorUtils();
        }
        companion.ColorUtils();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final PDFViewerService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PDFViewerService pDFViewerServiceColorUtils = INSTANCE.ColorUtils(retrofit);
        int i4 = ColorUtilsCompanion + 21;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return pDFViewerServiceColorUtils;
    }

    @Provides
    @JvmStatic
    public static final PDFViewerContract.IRepository IsEnabledMessageCompanion(PDFViewerService pDFViewerService, Context context) {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.ColorUtils(pDFViewerService, context);
        }
        companion.ColorUtils(pDFViewerService, context);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final RxPermissions IsEnabledMessageCompanion(PDFViewerActivity pDFViewerActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RxPermissions rxPermissionsIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(pDFViewerActivity);
        int i4 = ColorUtils + 119;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return rxPermissionsIsEnabledMessageCompanion;
    }

    static {
        int i = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}

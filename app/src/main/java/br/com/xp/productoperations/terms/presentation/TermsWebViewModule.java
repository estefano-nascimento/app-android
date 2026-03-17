package br.com.xp.productoperations.terms.presentation;

import br.com.xp.productoperations.terms.data.TermsWebViewRepository;
import br.com.xp.productoperations.terms.data.service.TermsWebViewService;
import br.com.xp.productoperations.terms.domain.TermsWebViewContract;
import br.com.xp.productoperations.terms.domain.TermsWebViewInteractor;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000b\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xp/productoperations/terms/presentation/TermsWebViewModule;", "", "<init>", "()V", "Lbr/com/xp/productoperations/terms/presentation/TermsWebViewPresenter;", "p0", "Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IPresenter;", "FlutterError", "(Lbr/com/xp/productoperations/terms/presentation/TermsWebViewPresenter;)Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IPresenter;", "Lbr/com/xp/productoperations/terms/domain/TermsWebViewInteractor;", "Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IInteractor;", "IsEnabledMessage", "(Lbr/com/xp/productoperations/terms/domain/TermsWebViewInteractor;)Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IInteractor;", "Lbr/com/xp/productoperations/terms/data/TermsWebViewRepository;", "Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IRepository;", "(Lbr/com/xp/productoperations/terms/data/TermsWebViewRepository;)Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IRepository;", "Lbr/com/xp/productoperations/terms/presentation/TermsWebViewFragment;", "Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IView;", "ColorUtils", "(Lbr/com/xp/productoperations/terms/presentation/TermsWebViewFragment;)Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IView;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class TermsWebViewModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract TermsWebViewContract.IView ColorUtils(TermsWebViewFragment p0);

    @Binds
    public abstract TermsWebViewContract.IPresenter FlutterError(TermsWebViewPresenter p0);

    @Binds
    public abstract TermsWebViewContract.IInteractor IsEnabledMessage(TermsWebViewInteractor p0);

    @Binds
    public abstract TermsWebViewContract.IRepository IsEnabledMessage(TermsWebViewRepository p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/productoperations/terms/presentation/TermsWebViewModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xp/productoperations/terms/data/service/TermsWebViewService;", "IsEnabledMessage", "(Lretrofit2/Retrofit;)Lbr/com/xp/productoperations/terms/data/service/TermsWebViewService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final TermsWebViewService IsEnabledMessage(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 67;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(TermsWebViewService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                return (TermsWebViewService) objIsEnabledMessage;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(TermsWebViewService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            int i3 = 54 / 0;
            return (TermsWebViewService) objIsEnabledMessage2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final TermsWebViewService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        TermsWebViewService termsWebViewServiceIsEnabledMessage = INSTANCE.IsEnabledMessage(retrofit);
        int i4 = FlutterError + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return termsWebViewServiceIsEnabledMessage;
    }

    static {
        int i = IsEnabledMessageCompanion + 47;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}

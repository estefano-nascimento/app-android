package br.com.xp.carteira.splash.presentation;

import android.content.Intent;
import android.net.Uri;
import br.com.xp.carteira.splash.data.SplashRepository;
import br.com.xp.carteira.splash.data.service.SplashService;
import br.com.xp.carteira.splash.domain.SplashContract;
import br.com.xp.carteira.splash.domain.SplashIteractor;
import br.com.xp.carteira.splash.qualifiers.ShouldFinishForResultQualifier;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH'¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H'¢\u0006\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xp/carteira/splash/presentation/SplashModule;", "", "<init>", "()V", "Lbr/com/xp/carteira/splash/presentation/SplashPresenter;", "presenter", "Lbr/com/xp/carteira/splash/domain/SplashContract$IPresenter;", "providePresenter", "(Lbr/com/xp/carteira/splash/presentation/SplashPresenter;)Lbr/com/xp/carteira/splash/domain/SplashContract$IPresenter;", "Lbr/com/xp/carteira/splash/data/SplashRepository;", "repository", "Lbr/com/xp/carteira/splash/domain/SplashContract$IRepository;", "provideRepository", "(Lbr/com/xp/carteira/splash/data/SplashRepository;)Lbr/com/xp/carteira/splash/domain/SplashContract$IRepository;", "Lbr/com/xp/carteira/splash/domain/SplashIteractor;", "interactor", "Lbr/com/xp/carteira/splash/domain/SplashContract$IInteractor;", "provideInteractor", "(Lbr/com/xp/carteira/splash/domain/SplashIteractor;)Lbr/com/xp/carteira/splash/domain/SplashContract$IInteractor;", "Lbr/com/xp/carteira/splash/presentation/SplashActivity;", "activity", "Lbr/com/xp/carteira/splash/domain/SplashContract$IView;", "provideView", "(Lbr/com/xp/carteira/splash/presentation/SplashActivity;)Lbr/com/xp/carteira/splash/domain/SplashContract$IView;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class SplashModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;
    private static final String QUERY_FINISH_FOR_RESULT = "finishForResult";

    @Binds
    public abstract SplashContract.IInteractor provideInteractor(SplashIteractor interactor);

    @Binds
    public abstract SplashContract.IPresenter providePresenter(SplashPresenter presenter);

    @Binds
    public abstract SplashContract.IRepository provideRepository(SplashRepository repository);

    @Binds
    public abstract SplashContract.IView provideView(SplashActivity activity);

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0083T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xp/carteira/splash/presentation/SplashModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xp/carteira/splash/data/service/SplashService;", "FlutterError", "(Lretrofit2/Retrofit;)Lbr/com/xp/carteira/splash/data/service/SplashService;", "Lbr/com/xp/carteira/splash/presentation/SplashActivity;", "", "ColorUtilsCompanion", "(Lbr/com/xp/carteira/splash/presentation/SplashActivity;)Z", "", "QUERY_FINISH_FOR_RESULT", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final SplashService FlutterError(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 53;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(SplashService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            SplashService splashService = (SplashService) objIsEnabledMessage;
            int i4 = IsEnabledMessageCompanion + 35;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return splashService;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @ShouldFinishForResultQualifier
        @Provides
        @JvmStatic
        public final boolean ColorUtilsCompanion(SplashActivity p0) {
            Uri data;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = p0.getIntent();
            boolean booleanQueryParameter = false;
            if (intent != null && (data = intent.getData()) != null) {
                int i2 = IsEnabledMessageCompanion + 7;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                booleanQueryParameter = data.getBooleanQueryParameter(SplashModule.QUERY_FINISH_FOR_RESULT, false);
            }
            int i4 = ColorUtilsCompanion + 117;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return booleanQueryParameter;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @ShouldFinishForResultQualifier
    @Provides
    @JvmStatic
    public static final boolean provideShouldFinishForResult(SplashActivity splashActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(splashActivity);
        int i4 = FlutterError + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return zColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final SplashService provideService(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.FlutterError(retrofit);
            throw null;
        }
        SplashService splashServiceFlutterError = INSTANCE.FlutterError(retrofit);
        int i3 = FlutterError + 69;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return splashServiceFlutterError;
    }

    static {
        int i = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}

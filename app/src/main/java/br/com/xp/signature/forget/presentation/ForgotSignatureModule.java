package br.com.xp.signature.forget.presentation;

import br.com.xp.signature.forget.data.ForgotSignatureRepository;
import br.com.xp.signature.forget.data.service.ForgotSignatureService;
import br.com.xp.signature.forget.domain.ForgotSignatureContract;
import br.com.xp.signature.forget.domain.ForgotSignatureInteractor;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u0007\u0010\u0013"}, d2 = {"Lbr/com/xp/signature/forget/presentation/ForgotSignatureModule;", "", "<init>", "()V", "Lbr/com/xp/signature/forget/presentation/ForgotSignaturePresenter;", "p0", "Lbr/com/xp/signature/forget/domain/ForgotSignatureContract$IPresenter;", "ColorUtilsCompanion", "(Lbr/com/xp/signature/forget/presentation/ForgotSignaturePresenter;)Lbr/com/xp/signature/forget/domain/ForgotSignatureContract$IPresenter;", "Lbr/com/xp/signature/forget/domain/ForgotSignatureInteractor;", "Lbr/com/xp/signature/forget/domain/ForgotSignatureContract$IInteractor;", "FlutterError", "(Lbr/com/xp/signature/forget/domain/ForgotSignatureInteractor;)Lbr/com/xp/signature/forget/domain/ForgotSignatureContract$IInteractor;", "Lbr/com/xp/signature/forget/data/ForgotSignatureRepository;", "Lbr/com/xp/signature/forget/domain/ForgotSignatureContract$IRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xp/signature/forget/data/ForgotSignatureRepository;)Lbr/com/xp/signature/forget/domain/ForgotSignatureContract$IRepository;", "Lbr/com/xp/signature/forget/presentation/ForgotSignatureActivity;", "Lbr/com/xp/signature/forget/domain/ForgotSignatureContract$IView;", "(Lbr/com/xp/signature/forget/presentation/ForgotSignatureActivity;)Lbr/com/xp/signature/forget/domain/ForgotSignatureContract$IView;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class ForgotSignatureModule {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract ForgotSignatureContract.IPresenter ColorUtilsCompanion(ForgotSignaturePresenter p0);

    @Binds
    public abstract ForgotSignatureContract.IView ColorUtilsCompanion(ForgotSignatureActivity p0);

    @Binds
    public abstract ForgotSignatureContract.IInteractor FlutterError(ForgotSignatureInteractor p0);

    @Binds
    public abstract ForgotSignatureContract.IRepository IsEnabledMessageCompanion(ForgotSignatureRepository p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/signature/forget/presentation/ForgotSignatureModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xp/signature/forget/data/service/ForgotSignatureService;", "FlutterError", "(Lretrofit2/Retrofit;)Lbr/com/xp/signature/forget/data/service/ForgotSignatureService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final ForgotSignatureService FlutterError(Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 101;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(ForgotSignatureService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                return (ForgotSignatureService) objIsEnabledMessage;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(ForgotSignatureService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final ForgotSignatureService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ForgotSignatureService forgotSignatureServiceFlutterError = INSTANCE.FlutterError(retrofit);
        if (i3 == 0) {
            int i4 = 25 / 0;
        }
        return forgotSignatureServiceFlutterError;
    }

    static {
        int i = ColorUtils + 7;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 42 / 0;
        }
    }
}

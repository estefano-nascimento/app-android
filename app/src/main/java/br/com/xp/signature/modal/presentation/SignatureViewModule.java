package br.com.xp.signature.modal.presentation;

import br.com.xp.signature.modal.data.SignatureRepository;
import br.com.xp.signature.modal.data.service.SignatureService;
import br.com.xp.signature.modal.domain.SignatureContract;
import br.com.xp.signature.modal.domain.SignatureInteractor;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import javax.inject.Qualifier;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00142\u00020\u0001:\u0002\u0015\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u000f\u0010\u0013"}, d2 = {"Lbr/com/xp/signature/modal/presentation/SignatureViewModule;", "", "<init>", "()V", "Lbr/com/xp/signature/modal/presentation/SignaturePresenter;", "p0", "Lbr/com/xp/signature/modal/domain/SignatureContract$IPresenter;", "ColorUtilsCompanion", "(Lbr/com/xp/signature/modal/presentation/SignaturePresenter;)Lbr/com/xp/signature/modal/domain/SignatureContract$IPresenter;", "Lbr/com/xp/signature/modal/domain/SignatureInteractor;", "Lbr/com/xp/signature/modal/domain/SignatureContract$IInteractor;", "IsEnabledMessageCompanion", "(Lbr/com/xp/signature/modal/domain/SignatureInteractor;)Lbr/com/xp/signature/modal/domain/SignatureContract$IInteractor;", "Lbr/com/xp/signature/modal/data/SignatureRepository;", "Lbr/com/xp/signature/modal/domain/SignatureContract$IRepository;", "FlutterError", "(Lbr/com/xp/signature/modal/data/SignatureRepository;)Lbr/com/xp/signature/modal/domain/SignatureContract$IRepository;", "Lbr/com/xp/signature/modal/presentation/SignatureView;", "Lbr/com/xp/signature/modal/domain/SignatureContract$IView;", "(Lbr/com/xp/signature/modal/presentation/SignatureView;)Lbr/com/xp/signature/modal/domain/SignatureContract$IView;", "Companion", "SignatureViewInstance"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class SignatureViewModule {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Qualifier
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u001b\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000"}, d2 = {"Lbr/com/xp/signature/modal/presentation/SignatureViewModule$SignatureViewInstance;", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Retention(RetentionPolicy.CLASS)
    @kotlin.annotation.Retention(AnnotationRetention.BINARY)
    public @interface SignatureViewInstance {
    }

    @Binds
    public abstract SignatureContract.IPresenter ColorUtilsCompanion(SignaturePresenter p0);

    @Binds
    public abstract SignatureContract.IRepository FlutterError(SignatureRepository p0);

    @Binds
    public abstract SignatureContract.IView FlutterError(SignatureView p0);

    @Binds
    public abstract SignatureContract.IInteractor IsEnabledMessageCompanion(SignatureInteractor p0);

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/signature/modal/presentation/SignatureViewModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xp/signature/modal/data/service/SignatureService;", "FlutterError", "(Lretrofit2/Retrofit;)Lbr/com/xp/signature/modal/data/service/SignatureService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final SignatureService FlutterError(Retrofit p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 3;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(SignatureService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                return (SignatureService) objIsEnabledMessage;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(SignatureService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final SignatureService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SignatureService signatureServiceFlutterError = INSTANCE.FlutterError(retrofit);
        int i4 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return signatureServiceFlutterError;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = FlutterError + 45;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}

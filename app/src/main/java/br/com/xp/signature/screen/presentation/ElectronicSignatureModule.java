package br.com.xp.signature.screen.presentation;

import br.com.xp.signature.screen.data.ElectronicSignatureRepository;
import br.com.xp.signature.screen.data.service.ElectronicSignatureService;
import br.com.xp.signature.screen.domain.ElectronicSignatureContract;
import br.com.xp.signature.screen.domain.ElectronicSignatureInteractor;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xp/signature/screen/presentation/ElectronicSignatureModule;", "", "<init>", "()V", "Lbr/com/xp/signature/screen/presentation/ElectronicSignaturePresenter;", "p0", "Lbr/com/xp/signature/screen/domain/ElectronicSignatureContract$IPresenter;", "IsEnabledMessage", "(Lbr/com/xp/signature/screen/presentation/ElectronicSignaturePresenter;)Lbr/com/xp/signature/screen/domain/ElectronicSignatureContract$IPresenter;", "Lbr/com/xp/signature/screen/domain/ElectronicSignatureInteractor;", "Lbr/com/xp/signature/screen/domain/ElectronicSignatureContract$IInteractor;", "ColorUtilsCompanion", "(Lbr/com/xp/signature/screen/domain/ElectronicSignatureInteractor;)Lbr/com/xp/signature/screen/domain/ElectronicSignatureContract$IInteractor;", "Lbr/com/xp/signature/screen/data/ElectronicSignatureRepository;", "Lbr/com/xp/signature/screen/domain/ElectronicSignatureContract$IRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xp/signature/screen/data/ElectronicSignatureRepository;)Lbr/com/xp/signature/screen/domain/ElectronicSignatureContract$IRepository;", "Lbr/com/xp/signature/screen/presentation/ElectronicSignatureActivity;", "Lbr/com/xp/signature/screen/domain/ElectronicSignatureContract$IView;", "FlutterError", "(Lbr/com/xp/signature/screen/presentation/ElectronicSignatureActivity;)Lbr/com/xp/signature/screen/domain/ElectronicSignatureContract$IView;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class ElectronicSignatureModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract ElectronicSignatureContract.IInteractor ColorUtilsCompanion(ElectronicSignatureInteractor p0);

    @Binds
    public abstract ElectronicSignatureContract.IView FlutterError(ElectronicSignatureActivity p0);

    @Binds
    public abstract ElectronicSignatureContract.IPresenter IsEnabledMessage(ElectronicSignaturePresenter p0);

    @Binds
    public abstract ElectronicSignatureContract.IRepository IsEnabledMessageCompanion(ElectronicSignatureRepository p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/signature/screen/presentation/ElectronicSignatureModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xp/signature/screen/data/service/ElectronicSignatureService;", "FlutterError", "(Lretrofit2/Retrofit;)Lbr/com/xp/signature/screen/data/service/ElectronicSignatureService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final ElectronicSignatureService FlutterError(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 123;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(ElectronicSignatureService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                return (ElectronicSignatureService) objIsEnabledMessage;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(ElectronicSignatureService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            int i3 = 22 / 0;
            return (ElectronicSignatureService) objIsEnabledMessage2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final ElectronicSignatureService FlutterError(Retrofit retrofit) {
        ElectronicSignatureService electronicSignatureServiceFlutterError;
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            electronicSignatureServiceFlutterError = INSTANCE.FlutterError(retrofit);
            int i3 = 82 / 0;
        } else {
            electronicSignatureServiceFlutterError = INSTANCE.FlutterError(retrofit);
        }
        int i4 = ColorUtils + 19;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return electronicSignatureServiceFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 113;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}

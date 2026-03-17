package br.com.xpinc.mobile.commons.session.id.data.repository;

import br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilder;
import br.com.xpinc.mobile.commons.session.id.data.repository.service.FirebaseInstallationService;
import io.reactivex.Single;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/id/data/repository/AppSessionIdRepositoryImpl;", "Lbr/com/xpinc/mobile/commons/session/id/data/repository/AppSessionIdRepository;", "Lbr/com/xpinc/mobile/commons/session/id/data/repository/service/FirebaseInstallationService;", "p0", "Lbr/com/xpinc/mobile/commons/session/id/data/repository/model/AppSessionIdBuilder;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/session/id/data/repository/service/FirebaseInstallationService;Lbr/com/xpinc/mobile/commons/session/id/data/repository/model/AppSessionIdBuilder;)V", "Lio/reactivex/Single;", "", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "FlutterError", "Lbr/com/xpinc/mobile/commons/session/id/data/repository/service/FirebaseInstallationService;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/session/id/data/repository/model/AppSessionIdBuilder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AppSessionIdRepositoryImpl implements AppSessionIdRepository {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final FirebaseInstallationService FlutterError;
    private final AppSessionIdBuilder IsEnabledMessage;

    @Inject
    public AppSessionIdRepositoryImpl(FirebaseInstallationService firebaseInstallationService, AppSessionIdBuilder appSessionIdBuilder) {
        Intrinsics.checkNotNullParameter(firebaseInstallationService, "");
        Intrinsics.checkNotNullParameter(appSessionIdBuilder, "");
        this.FlutterError = firebaseInstallationService;
        this.IsEnabledMessage = appSessionIdBuilder;
    }

    @Override // br.com.xpinc.mobile.commons.session.id.data.repository.AppSessionIdRepository
    public final Single<String> ColorUtilsCompanion() {
        int i = 2 % 2;
        Single<String> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.mobile.commons.session.id.data.repository.AppSessionIdRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 125;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                String strIsEnabledMessage = AppSessionIdRepositoryImpl.IsEnabledMessage(this.IsEnabledMessage);
                if (i4 != 0) {
                    int i5 = 50 / 0;
                }
                return strIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i2 = ColorUtils + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return singleFromCallable;
        }
        throw null;
    }

    private static final String FlutterError(AppSessionIdRepositoryImpl appSessionIdRepositoryImpl) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(appSessionIdRepositoryImpl, "");
            appSessionIdRepositoryImpl.FlutterError.ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(appSessionIdRepositoryImpl, "");
        if (!appSessionIdRepositoryImpl.FlutterError.ColorUtils()) {
            try {
                return appSessionIdRepositoryImpl.IsEnabledMessage.buildInstallationId(appSessionIdRepositoryImpl.FlutterError.IsEnabledMessage());
            } catch (Throwable th) {
                return appSessionIdRepositoryImpl.IsEnabledMessage.buildInstallationId(th);
            }
        }
        String strBuildInstallationId = appSessionIdRepositoryImpl.IsEnabledMessage.buildInstallationId(appSessionIdRepositoryImpl.FlutterError.FlutterError());
        int i3 = ColorUtilsCompanion + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return strBuildInstallationId;
    }

    public static /* synthetic */ String IsEnabledMessage(AppSessionIdRepositoryImpl appSessionIdRepositoryImpl) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError(appSessionIdRepositoryImpl);
        int i4 = ColorUtilsCompanion + 71;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
        return strFlutterError;
    }
}

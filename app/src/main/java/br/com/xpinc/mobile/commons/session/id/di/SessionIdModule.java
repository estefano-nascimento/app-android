package br.com.xpinc.mobile.commons.session.id.di;

import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import br.com.xpinc.mobile.commons.session.id.data.repository.AppSessionIdRepository;
import br.com.xpinc.mobile.commons.session.id.data.repository.AppSessionIdRepositoryImpl;
import br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilder;
import br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilderImpl;
import br.com.xpinc.mobile.commons.session.id.data.repository.service.FirebaseInstallationService;
import br.com.xpinc.mobile.commons.session.id.data.repository.service.FirebaseInstallationServiceImpl;
import com.google.firebase.installations.FirebaseInstallations;
import dagger.Module;
import dagger.Provides;
import io.reactivex.Scheduler;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0005\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0005\u0010\u0012J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/id/di/SessionIdModule;", "", "<init>", "()V", "Lcom/google/firebase/installations/FirebaseInstallations;", "ColorUtils", "()Lcom/google/firebase/installations/FirebaseInstallations;", "Lbr/com/xpinc/mobile/commons/session/id/data/repository/AppSessionIdRepositoryImpl;", "p0", "Lbr/com/xpinc/mobile/commons/session/id/data/repository/AppSessionIdRepository;", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/commons/session/id/data/repository/AppSessionIdRepositoryImpl;)Lbr/com/xpinc/mobile/commons/session/id/data/repository/AppSessionIdRepository;", "Lbr/com/xpinc/mobile/commons/session/id/data/repository/service/FirebaseInstallationServiceImpl;", "Lbr/com/xpinc/mobile/commons/session/id/data/repository/service/FirebaseInstallationService;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/commons/session/id/data/repository/service/FirebaseInstallationServiceImpl;)Lbr/com/xpinc/mobile/commons/session/id/data/repository/service/FirebaseInstallationService;", "Lbr/com/xpinc/mobile/commons/session/id/data/repository/model/AppSessionIdBuilderImpl;", "Lbr/com/xpinc/mobile/commons/session/id/data/repository/model/AppSessionIdBuilder;", "(Lbr/com/xpinc/mobile/commons/session/id/data/repository/model/AppSessionIdBuilderImpl;)Lbr/com/xpinc/mobile/commons/session/id/data/repository/model/AppSessionIdBuilder;", "p1", "Lio/reactivex/Scheduler;", "p2", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "FlutterError", "(Lbr/com/xpinc/mobile/commons/session/id/data/repository/AppSessionIdRepository;Lbr/com/xpinc/mobile/commons/session/id/data/repository/model/AppSessionIdBuilder;Lio/reactivex/Scheduler;)Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class SessionIdModule {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Provides
    @Singleton
    public final FirebaseInstallations ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FirebaseInstallations firebaseInstallations = FirebaseInstallations.getInstance();
        Intrinsics.checkNotNullExpressionValue(firebaseInstallations, "");
        int i4 = IsEnabledMessageCompanion + 47;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return firebaseInstallations;
    }

    @Provides
    public final AppSessionIdRepository IsEnabledMessage(AppSessionIdRepositoryImpl p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return p0;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    public final FirebaseInstallationService IsEnabledMessageCompanion(FirebaseInstallationServiceImpl p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        FirebaseInstallationServiceImpl firebaseInstallationServiceImpl = p0;
        int i3 = IsEnabledMessageCompanion + 23;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return firebaseInstallationServiceImpl;
    }

    @Provides
    public final AppSessionIdBuilder ColorUtils(AppSessionIdBuilderImpl p0) {
        AppSessionIdBuilderImpl appSessionIdBuilderImpl;
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            appSessionIdBuilderImpl = p0;
            int i3 = 17 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            appSessionIdBuilderImpl = p0;
        }
        int i4 = FlutterError + 39;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return appSessionIdBuilderImpl;
    }

    @Provides
    @Singleton
    public final UserSessionManager FlutterError(AppSessionIdRepository p0, AppSessionIdBuilder p1, Scheduler p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        UserSessionManager userSessionManager = new UserSessionManager(p0, p1, p2);
        int i2 = IsEnabledMessageCompanion + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return userSessionManager;
        }
        throw null;
    }
}

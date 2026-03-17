package br.com.xpinc.mobile.commons.session.id.data;

import br.com.xpinc.mobile.commons.session.id.data.repository.AppSessionIdRepository;
import br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilder;
import dagger.Module;
import io.reactivex.Scheduler;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\u00020\r8G@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0010\u0010\u000fR\u001c\u0010\u000e\u001a\u00020\r8G@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0016\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "", "Lbr/com/xpinc/mobile/commons/session/id/data/repository/AppSessionIdRepository;", "p0", "Lbr/com/xpinc/mobile/commons/session/id/data/repository/model/AppSessionIdBuilder;", "p1", "Lio/reactivex/Scheduler;", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/session/id/data/repository/AppSessionIdRepository;Lbr/com/xpinc/mobile/commons/session/id/data/repository/model/AppSessionIdBuilder;Lio/reactivex/Scheduler;)V", "", "IsEnabledMessageCompanion", "()V", "", "IsEnabledMessage", "()Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/session/id/data/repository/AppSessionIdRepository;", "Lbr/com/xpinc/mobile/commons/session/id/data/repository/model/AppSessionIdBuilder;", "FlutterError", "Lio/reactivex/Scheduler;", "Ljava/lang/String;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class UserSessionManager {
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private String IsEnabledMessage;
    private final AppSessionIdRepository ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AppSessionIdBuilder FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private String ColorUtils;

    @Inject
    public UserSessionManager(AppSessionIdRepository appSessionIdRepository, AppSessionIdBuilder appSessionIdBuilder, Scheduler scheduler) {
        Intrinsics.checkNotNullParameter(appSessionIdRepository, "");
        Intrinsics.checkNotNullParameter(appSessionIdBuilder, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        this.ColorUtilsCompanion = appSessionIdRepository;
        this.FlutterError = appSessionIdBuilder;
        this.IsEnabledMessageCompanion = scheduler;
        this.ColorUtils = "";
        this.IsEnabledMessage = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String ColorUtilsCompanion() {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.session.id.data.UserSessionManager.WakelockPlusApi
            int r1 = r1 + 33
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.session.id.data.UserSessionManager.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1d
            br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilder r1 = r3.FlutterError
            java.lang.String r2 = r3.ColorUtils
            boolean r1 = r1.isSessionIdValid(r2)
            r2 = 17
            int r2 = r2 / 0
            if (r1 != 0) goto L34
            goto L28
        L1d:
            br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilder r1 = r3.FlutterError
            java.lang.String r2 = r3.ColorUtils
            boolean r1 = r1.isSessionIdValid(r2)
            r2 = 1
            if (r1 == r2) goto L34
        L28:
            int r1 = br.com.xpinc.mobile.commons.session.id.data.UserSessionManager.WakelockPlusApi
            int r1 = r1 + 115
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.session.id.data.UserSessionManager.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            r3.IsEnabledMessageCompanion()
        L34:
            java.lang.String r0 = r3.ColorUtils
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.session.id.data.UserSessionManager.ColorUtilsCompanion():java.lang.String");
    }

    public final String ColorUtils() {
        int i = 2 % 2;
        if (!this.FlutterError.isInstallationIdValid(this.IsEnabledMessage)) {
            IsEnabledMessageCompanion();
            int i2 = WakelockPlusApiCompanion + 25;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
        }
        String strEncode = this.FlutterError.encode(this.IsEnabledMessage);
        int i4 = WakelockPlusApi + 81;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strEncode;
    }

    private void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 41;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage();
        this.IsEnabledMessage = strIsEnabledMessage;
        this.ColorUtils = this.FlutterError.buildSessionId(strIsEnabledMessage);
        int i4 = WakelockPlusApiCompanion + 19;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        WakelockPlusApiCompanion = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                this.ColorUtilsCompanion.ColorUtilsCompanion().subscribeOn(this.IsEnabledMessageCompanion).blockingGet();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String strBlockingGet = this.ColorUtilsCompanion.ColorUtilsCompanion().subscribeOn(this.IsEnabledMessageCompanion).blockingGet();
            int i3 = WakelockPlusApiCompanion + 103;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            return strBlockingGet;
        } catch (Exception e) {
            return this.FlutterError.buildInstallationId(e);
        }
    }
}

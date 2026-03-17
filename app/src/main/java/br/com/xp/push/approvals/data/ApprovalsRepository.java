package br.com.xp.push.approvals.data;

import br.com.xp.notificationcenter.NotificationCenter;
import br.com.xp.notificationcenter.domain.model.BadgeCount;
import br.com.xp.notificationcenter.domain.model.CentralVersion;
import br.com.xp.push.approvals.data.service.ApprovalsService;
import br.com.xp.push.approvals.domain.ApprovalsContract;
import com.xpinc.soma.progress.R;
import io.reactivex.SingleEmitter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xp/push/approvals/data/ApprovalsRepository;", "Lbr/com/xp/push/approvals/domain/ApprovalsContract$IRepository;", "Lbr/com/xp/push/approvals/data/service/ApprovalsService;", "p0", "<init>", "(Lbr/com/xp/push/approvals/data/service/ApprovalsService;)V", "Lbr/com/xp/notificationcenter/domain/model/CentralVersion;", "Lio/reactivex/Single;", "Lretrofit2/Response;", "", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "IsEnabledMessage", "(Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Single;", "FlutterError", "Lbr/com/xp/push/approvals/data/service/ApprovalsService;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ApprovalsRepository implements ApprovalsContract.IRepository {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ApprovalsService ColorUtilsCompanion;

    @Inject
    public ApprovalsRepository(ApprovalsService approvalsService) {
        Intrinsics.checkNotNullParameter(approvalsService, "");
        this.ColorUtilsCompanion = approvalsService;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002c A[PHI: r5
      0x002c: PHI (r5v3 int) = (r5v2 int), (r5v11 int) binds: [B:8:0x002a, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xp.push.approvals.domain.ApprovalsContract.IRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Single<retrofit2.Response<java.util.List<br.com.xp.push.summary.domain.model.PendingItem>>> IsEnabledMessage(br.com.xp.notificationcenter.domain.model.CentralVersion r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.push.approvals.data.ApprovalsRepository.IsEnabledMessage
            int r1 = r1 + 33
            int r2 = r1 % 128
            br.com.xp.push.approvals.data.ApprovalsRepository.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 1
            java.lang.String r3 = ""
            if (r1 != 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            int[] r1 = br.com.xp.push.approvals.data.ApprovalsRepository.WhenMappings.$EnumSwitchMapping$0
            int r5 = r5.ordinal()
            r5 = r1[r5]
            if (r5 == r2) goto L4e
            goto L2c
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            int[] r1 = br.com.xp.push.approvals.data.ApprovalsRepository.WhenMappings.$EnumSwitchMapping$0
            int r5 = r5.ordinal()
            r5 = r1[r5]
            if (r5 == r2) goto L4e
        L2c:
            if (r5 == r0) goto L4e
            int r1 = br.com.xp.push.approvals.data.ApprovalsRepository.IsEnabledMessage
            int r1 = r1 + 89
            int r2 = r1 % 128
            br.com.xp.push.approvals.data.ApprovalsRepository.ColorUtils = r2
            int r1 = r1 % r0
            r1 = 3
            if (r5 != r1) goto L48
            int r2 = r2 + 67
            int r5 = r2 % 128
            br.com.xp.push.approvals.data.ApprovalsRepository.IsEnabledMessage = r5
            int r2 = r2 % r0
            br.com.xp.push.approvals.data.service.ApprovalsService r5 = r4.ColorUtilsCompanion
            io.reactivex.Single r5 = r5.IsEnabledMessageCompanion()
            goto L54
        L48:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L4e:
            br.com.xp.push.approvals.data.service.ApprovalsService r5 = r4.ColorUtilsCompanion
            io.reactivex.Single r5 = r5.ColorUtils()
        L54:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.approvals.data.ApprovalsRepository.IsEnabledMessage(br.com.xp.notificationcenter.domain.model.CentralVersion):io.reactivex.Single");
    }

    private static final void IsEnabledMessageCompanion(CentralVersion centralVersion, final SingleEmitter singleEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(centralVersion, "");
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        NotificationCenter notificationCenter = NotificationCenter.ColorUtils;
        NotificationCenter.FlutterError(R.ColorUtilsCompanion(), 1637459041, R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), -1637459041, new Object[]{centralVersion, new Function1() { // from class: br.com.xp.push.approvals.data.ApprovalsRepository$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 65;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    ApprovalsRepository.m347$r8$lambda$uhd0_4MN2owuf0sTQrTOdvdXB4(singleEmitter, (BadgeCount) obj);
                    throw null;
                }
                Unit unitM347$r8$lambda$uhd0_4MN2owuf0sTQrTOdvdXB4 = ApprovalsRepository.m347$r8$lambda$uhd0_4MN2owuf0sTQrTOdvdXB4(singleEmitter, (BadgeCount) obj);
                int i4 = FlutterError + 123;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitM347$r8$lambda$uhd0_4MN2owuf0sTQrTOdvdXB4;
                }
                obj2.hashCode();
                throw null;
            }
        }, new Function1() { // from class: br.com.xp.push.approvals.data.ApprovalsRepository$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 15;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$OixWB5EODLUPhInFPBxIwMdHn5k = ApprovalsRepository.$r8$lambda$OixWB5EODLUPhInFPBxIwMdHn5k(singleEmitter, (Exception) obj);
                int i5 = IsEnabledMessageCompanion + 11;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit$r8$lambda$OixWB5EODLUPhInFPBxIwMdHn5k;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }});
        int i2 = IsEnabledMessage + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 5 / 0;
        }
    }

    private static final Unit IsEnabledMessage(SingleEmitter singleEmitter, BadgeCount badgeCount) {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(singleEmitter, "");
            Intrinsics.checkNotNullParameter(badgeCount, "");
            singleEmitter.onSuccess(badgeCount);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        Intrinsics.checkNotNullParameter(badgeCount, "");
        singleEmitter.onSuccess(badgeCount);
        int i3 = 18 / 0;
        return Unit.INSTANCE;
    }

    private static final Unit FlutterError(SingleEmitter singleEmitter, Exception exc) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(singleEmitter, "");
            Intrinsics.checkNotNullParameter(exc, "");
            singleEmitter.onError(exc);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        Intrinsics.checkNotNullParameter(exc, "");
        singleEmitter.onError(exc);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$uhd-0_4MN2owuf0sTQrTOdvdXB4, reason: not valid java name */
    public static /* synthetic */ Unit m347$r8$lambda$uhd0_4MN2owuf0sTQrTOdvdXB4(SingleEmitter singleEmitter, BadgeCount badgeCount) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(singleEmitter, badgeCount);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(singleEmitter, badgeCount);
        int i3 = IsEnabledMessage + 45;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        static {
            int[] iArr = new int[CentralVersion.values().length];
            try {
                iArr[CentralVersion.V1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CentralVersion.UNKNOWN.ordinal()] = 2;
                int i = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CentralVersion.V2.ordinal()] = 3;
                int i2 = FlutterError + 19;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = ColorUtilsCompanion + 5;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$OixWB5EODLUPhInFPBxIwMdHn5k(SingleEmitter singleEmitter, Exception exc) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(singleEmitter, exc);
        if (i3 == 0) {
            int i4 = 17 / 0;
        }
        int i5 = ColorUtils + 115;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ void $r8$lambda$6ikZVuJg6jEm_N6cPKvPGxuOVjg(CentralVersion centralVersion, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        IsEnabledMessageCompanion(centralVersion, singleEmitter);
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 19;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }
}

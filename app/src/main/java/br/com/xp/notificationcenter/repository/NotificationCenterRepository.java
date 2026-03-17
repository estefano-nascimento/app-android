package br.com.xp.notificationcenter.repository;

import br.com.xp.notificationcenter.domain.model.BadgeCount;
import br.com.xp.notificationcenter.domain.model.CentralVersion;
import br.com.xp.notificationcenter.domain.model.HashInfo;
import br.com.xp.notificationcenter.domain.model.ToggleNotification;
import br.com.xp.notificationcenter.domain.model.XPAnswers;
import br.com.xp.notificationcenter.service.NotificationCenterService;
import io.reactivex.Flowable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J5\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000b0\n2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0016J+\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019"}, d2 = {"Lbr/com/xp/notificationcenter/repository/NotificationCenterRepository;", "Lbr/com/xp/notificationcenter/repository/INotificationCenterRepository;", "Lbr/com/xp/notificationcenter/service/NotificationCenterService;", "p0", "<init>", "(Lbr/com/xp/notificationcenter/service/NotificationCenterService;)V", "", "p1", "Lbr/com/xp/notificationcenter/domain/model/CentralVersion;", "p2", "Lio/reactivex/Flowable;", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Flowable;", "Lbr/com/xp/notificationcenter/domain/model/ToggleNotification;", "IsEnabledMessage", "(Lbr/com/xp/notificationcenter/domain/model/ToggleNotification;Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Flowable;", "Lbr/com/xp/notificationcenter/domain/model/BadgeCount;", "FlutterError", "(Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Flowable;", "Lbr/com/xp/notificationcenter/domain/model/XPAnswers;", "(Lbr/com/xp/notificationcenter/domain/model/XPAnswers;Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Flowable;", "", "(Ljava/lang/String;Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Flowable;", "Lbr/com/xp/notificationcenter/service/NotificationCenterService;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NotificationCenterRepository implements INotificationCenterRepository {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final NotificationCenterService IsEnabledMessageCompanion;

    public NotificationCenterRepository(NotificationCenterService notificationCenterService) {
        Intrinsics.checkNotNullParameter(notificationCenterService, "");
        this.IsEnabledMessageCompanion = notificationCenterService;
    }

    @Override // br.com.xp.notificationcenter.repository.INotificationCenterRepository
    public final Flowable<Response<ResponseBody>> ColorUtilsCompanion(String p0, String p1, CentralVersion p2) {
        Flowable<Response<ResponseBody>> flowableFlutterError;
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        int i4 = WhenMappings.$EnumSwitchMapping$0[p2.ordinal()];
        if (i4 == 1 || i4 == 2) {
            flowableFlutterError = this.IsEnabledMessageCompanion.FlutterError(new HashInfo(p0, p1));
        } else {
            if (i4 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            flowableFlutterError = this.IsEnabledMessageCompanion.IsEnabledMessage(new HashInfo(p0, p1));
        }
        int i5 = ColorUtils + 97;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 80 / 0;
        }
        return flowableFlutterError;
    }

    @Override // br.com.xp.notificationcenter.repository.INotificationCenterRepository
    public final Flowable<Response<ResponseBody>> IsEnabledMessage(ToggleNotification p0, CentralVersion p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        int i4 = WhenMappings.$EnumSwitchMapping$0[p1.ordinal()];
        if (i4 != 1) {
            int i5 = ColorUtilsCompanion + 31;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            if (i4 != 2) {
                if (i4 == 3) {
                    return this.IsEnabledMessageCompanion.ColorUtilsCompanion(p0);
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        return this.IsEnabledMessageCompanion.IsEnabledMessage(p0);
    }

    @Override // br.com.xp.notificationcenter.repository.INotificationCenterRepository
    public final Flowable<Response<BadgeCount>> FlutterError(CentralVersion p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
        if (i4 != 1) {
            int i5 = ColorUtils + 107;
            int i6 = i5 % 128;
            ColorUtilsCompanion = i6;
            int i7 = i5 % 2;
            if (i4 != 2) {
                if (i4 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                int i8 = i6 + 69;
                ColorUtils = i8 % 128;
                if (i8 % 2 != 0) {
                    return this.IsEnabledMessageCompanion.ColorUtils();
                }
                int i9 = 34 / 0;
                return this.IsEnabledMessageCompanion.ColorUtils();
            }
        }
        return this.IsEnabledMessageCompanion.ColorUtilsCompanion();
    }

    @Override // br.com.xp.notificationcenter.repository.INotificationCenterRepository
    public final Flowable<Response<ResponseBody>> FlutterError(XPAnswers p0, CentralVersion p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        int i2 = WhenMappings.$EnumSwitchMapping$0[p1.ordinal()];
        if (i2 != 1) {
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 79;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0 ? i2 != 2 : i2 != 5) {
                int i5 = i3 + 13;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                int i7 = i3 + 63;
                ColorUtils = i7 % 128;
                if (i7 % 2 != 0) {
                    return this.IsEnabledMessageCompanion.IsEnabledMessage(p0);
                }
                int i8 = 76 / 0;
                return this.IsEnabledMessageCompanion.IsEnabledMessage(p0);
            }
        }
        return this.IsEnabledMessageCompanion.ColorUtils(p0);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0032 A[PHI: r5
      0x0032: PHI (r5v3 int) = (r5v2 int), (r5v7 int) binds: [B:8:0x0030, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xp.notificationcenter.repository.INotificationCenterRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Flowable<retrofit2.Response<java.lang.Boolean>> ColorUtilsCompanion(java.lang.String r4, br.com.xp.notificationcenter.domain.model.CentralVersion r5) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.notificationcenter.repository.NotificationCenterRepository.ColorUtilsCompanion
            int r1 = r1 + 7
            int r2 = r1 % 128
            br.com.xp.notificationcenter.repository.NotificationCenterRepository.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            int[] r1 = br.com.xp.notificationcenter.repository.NotificationCenterRepository.WhenMappings.$EnumSwitchMapping$0
            int r5 = r5.ordinal()
            r5 = r1[r5]
            if (r5 == 0) goto L4d
            goto L32
        L21:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            int[] r1 = br.com.xp.notificationcenter.repository.NotificationCenterRepository.WhenMappings.$EnumSwitchMapping$0
            int r5 = r5.ordinal()
            r5 = r1[r5]
            r1 = 1
            if (r5 == r1) goto L4d
        L32:
            int r1 = br.com.xp.notificationcenter.repository.NotificationCenterRepository.ColorUtilsCompanion
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xp.notificationcenter.repository.NotificationCenterRepository.ColorUtils = r2
            int r1 = r1 % r0
            if (r5 == r0) goto L4d
            r0 = 3
            if (r5 != r0) goto L47
            br.com.xp.notificationcenter.service.NotificationCenterService r5 = r3.IsEnabledMessageCompanion
            io.reactivex.Flowable r4 = r5.IsEnabledMessageCompanion(r4)
            goto L53
        L47:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L4d:
            br.com.xp.notificationcenter.service.NotificationCenterService r5 = r3.IsEnabledMessageCompanion
            io.reactivex.Flowable r4 = r5.IsEnabledMessage(r4)
        L53:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.notificationcenter.repository.NotificationCenterRepository.ColorUtilsCompanion(java.lang.String, br.com.xp.notificationcenter.domain.model.CentralVersion):io.reactivex.Flowable");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[CentralVersion.values().length];
            try {
                iArr[CentralVersion.V1.ordinal()] = 1;
                int i = IsEnabledMessageCompanion + 79;
                ColorUtilsCompanion = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CentralVersion.UNKNOWN.ordinal()] = 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CentralVersion.V2.ordinal()] = 3;
                int i4 = IsEnabledMessageCompanion + 81;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}

package br.com.xpinc.antifraud.data;

import android.content.SharedPreferences;
import br.com.xpinc.antifraud.data.models.AntifraudAnalysisData;
import br.com.xpinc.antifraud.data.models.AntifraudObservabilityData;
import br.com.xpinc.antifraud.data.models.AntifraudPreAnalysisData;
import br.com.xpinc.antifraud.data.models.DeviceInfoData;
import br.com.xpinc.antifraud.data.models.SSEData;
import br.com.xpinc.antifraud.data.service.AntifraudService;
import br.com.xpinc.antifraud.data.service.SSEService;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Single;
import io.reactivex.internal.operators.single.SingleDoOnDispose;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u0000 )2\u00020\u0001:\u0001)B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u000e\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u0012J%\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u00132\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u000e\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u000e\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u0014\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u0014\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020!H\u0016¢\u0006\u0004\b\u0019\u0010\"J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020!H\u0016¢\u0006\u0004\b\u0014\u0010\"J\u000f\u0010 \u001a\u00020\u001bH\u0016¢\u0006\u0004\b \u0010\u001cJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b\u001e\u0010$J\u0017\u0010 \u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020#H\u0016¢\u0006\u0004\b \u0010%R\u0014\u0010\u001e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010&R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010'R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010("}, d2 = {"Lbr/com/xpinc/antifraud/data/AntifraudRepositoryImpl;", "Lbr/com/xpinc/antifraud/data/AntifraudRepository;", "Lbr/com/xpinc/antifraud/data/service/AntifraudService;", "p0", "Lbr/com/xpinc/antifraud/data/service/SSEService;", "p1", "Landroid/content/SharedPreferences;", "p2", "<init>", "(Lbr/com/xpinc/antifraud/data/service/AntifraudService;Lbr/com/xpinc/antifraud/data/service/SSEService;Landroid/content/SharedPreferences;)V", "", "", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/antifraud/data/models/SSEData;", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;Z)Lio/reactivex/Flowable;", "Lbr/com/xpinc/antifraud/data/models/AntifraudAnalysisData;", "Lio/reactivex/Completable;", "(Lbr/com/xpinc/antifraud/data/models/AntifraudAnalysisData;Z)Lio/reactivex/Completable;", "Lio/reactivex/Single;", "FlutterError", "(Lbr/com/xpinc/antifraud/data/models/AntifraudAnalysisData;Z)Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/data/models/AntifraudPreAnalysisData;", "(Lbr/com/xpinc/antifraud/data/models/AntifraudPreAnalysisData;)Lio/reactivex/Completable;", "", "IsEnabledMessage", "()I", "", "()V", "Lbr/com/xpinc/antifraud/data/models/AntifraudObservabilityData;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/antifraud/data/models/AntifraudObservabilityData;)Lio/reactivex/Completable;", "ColorUtilsCompanion", "Lbr/com/xpinc/antifraud/data/models/DeviceInfoData;", "(Lbr/com/xpinc/antifraud/data/models/DeviceInfoData;)Lio/reactivex/Completable;", "", "()Ljava/lang/Long;", "(J)V", "Lbr/com/xpinc/antifraud/data/service/AntifraudService;", "Lbr/com/xpinc/antifraud/data/service/SSEService;", "Landroid/content/SharedPreferences;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudRepositoryImpl implements AntifraudRepository {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SSEService ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SharedPreferences FlutterError;
    private final AntifraudService IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i4;
        int i9 = (~((~i) | i8)) | i7;
        int i10 = i3 | i8;
        int i11 = (~(i | i7 | i8)) | (~(i4 | i3));
        int i12 = i4 + i3 + i5 + (2049387148 * i2) + ((-609071723) * i6);
        int i13 = i12 * i12;
        int i14 = ((1483459036 * i4) - 1284505600) + (2005429323 * i3) + (i9 * 1605645861) + (1083675574 * i10) + (1605645861 * i11) + ((-1205862400) * i5) + ((-243269632) * i2) + ((-895483904) * i6) + ((-1334837248) * i13);
        int i15 = ((i4 * 335895516) - 1139737737) + (i3 * 335898315) + (i9 * 933) + (i10 * (-1866)) + (i11 * 933) + (i5 * 335896449) + (i2 * (-616405876)) + (i6 * 126640917) + (i13 * 2020605952);
        return i14 + ((i15 * i15) * (-544210944)) != 1 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr);
    }

    public AntifraudRepositoryImpl(AntifraudService antifraudService, SSEService sSEService, SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(antifraudService, "");
        Intrinsics.checkNotNullParameter(sSEService, "");
        this.IsEnabledMessageCompanion = antifraudService;
        this.ColorUtils = sSEService;
        this.FlutterError = sharedPreferences;
    }

    @Override // br.com.xpinc.antifraud.data.AntifraudRepository
    public final Flowable<SSEData> ColorUtils(String p0, String p1, boolean p2) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 77;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Flowable<SSEData> flowableFlutterError = this.ColorUtils.FlutterError(p0, p1, p2);
        int i4 = Messages_gKt + 63;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return flowableFlutterError;
    }

    @Override // br.com.xpinc.antifraud.data.AntifraudRepository
    public final Completable ColorUtils(AntifraudAnalysisData p0, boolean p1) {
        AntifraudService antifraudService;
        String fingerprintSessionId;
        int i;
        int i2;
        String str;
        int i3;
        String str2;
        String str3;
        String str4;
        int i4;
        int i5 = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!p1) {
            return this.IsEnabledMessageCompanion.ColorUtils(p0);
        }
        int i6 = Messages_gKt + 31;
        WakelockPlusApi = i6 % 128;
        if (i6 % 2 == 0) {
            antifraudService = this.IsEnabledMessageCompanion;
            fingerprintSessionId = p0.getFingerprintSessionId();
            i = 0;
            i2 = 1;
            str = null;
            i3 = 0;
            str2 = "";
            str3 = null;
            str4 = null;
            i4 = 86;
        } else {
            antifraudService = this.IsEnabledMessageCompanion;
            fingerprintSessionId = p0.getFingerprintSessionId();
            i = 0;
            i2 = 0;
            str = null;
            i3 = 0;
            str2 = "";
            str3 = null;
            str4 = null;
            i4 = 111;
        }
        Completable completableFlutterError = antifraudService.FlutterError(fingerprintSessionId, AntifraudAnalysisData.copy$default(p0, i, i2, str, i3, str2, str3, str4, i4, null));
        int i7 = Messages_gKt + 67;
        WakelockPlusApi = i7 % 128;
        int i8 = i7 % 2;
        return completableFlutterError;
    }

    @Override // br.com.xpinc.antifraud.data.AntifraudRepository
    public final Single<SSEData> FlutterError(AntifraudAnalysisData p0, boolean p1) {
        AntifraudService antifraudService;
        String fingerprintSessionId;
        int i;
        int i2;
        String str;
        int i3;
        String str2;
        String str3;
        String str4;
        int i4;
        int i5 = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!p1) {
            return this.IsEnabledMessageCompanion.IsEnabledMessage(p0);
        }
        int i6 = WakelockPlusApi + 57;
        Messages_gKt = i6 % 128;
        if (i6 % 2 != 0) {
            antifraudService = this.IsEnabledMessageCompanion;
            fingerprintSessionId = p0.getFingerprintSessionId();
            i = 0;
            i2 = 1;
            str = null;
            i3 = 1;
            str2 = "";
            str3 = null;
            str4 = null;
            i4 = 118;
        } else {
            antifraudService = this.IsEnabledMessageCompanion;
            fingerprintSessionId = p0.getFingerprintSessionId();
            i = 0;
            i2 = 0;
            str = null;
            i3 = 0;
            str2 = "";
            str3 = null;
            str4 = null;
            i4 = 111;
        }
        Single<SSEData> singleColorUtils = antifraudService.ColorUtils(fingerprintSessionId, AntifraudAnalysisData.copy$default(p0, i, i2, str, i3, str2, str3, str4, i4, null));
        int i7 = Messages_gKt + 13;
        WakelockPlusApi = i7 % 128;
        int i8 = i7 % 2;
        return singleColorUtils;
    }

    @Override // br.com.xpinc.antifraud.data.AntifraudRepository
    public final Completable ColorUtils(AntifraudPreAnalysisData p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Completable completableIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p0);
        int i4 = WakelockPlusApi + 61;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return completableIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.antifraud.data.AntifraudRepository
    public final int IsEnabledMessage() {
        int i = 2 % 2;
        SharedPreferences sharedPreferences = this.FlutterError;
        int i2 = 0;
        if (sharedPreferences != null) {
            int i3 = WakelockPlusApi + 33;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            i2 = sharedPreferences.getInt("ANTIFRAUD_SDK_TIMES_SHOWN_MFA_SIGNUP_KEY", 0);
        }
        int i5 = Messages_gKt + 69;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return i2;
    }

    @Override // br.com.xpinc.antifraud.data.AntifraudRepository
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        SharedPreferences sharedPreferences = this.FlutterError;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putInt("ANTIFRAUD_SDK_TIMES_SHOWN_MFA_SIGNUP_KEY", IsEnabledMessage() + 1).apply();
            int i3 = WakelockPlusApi + 55;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    @Override // br.com.xpinc.antifraud.data.AntifraudRepository
    public final Completable IsEnabledMessageCompanion(AntifraudObservabilityData p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Completable completableColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(p0);
        int i4 = WakelockPlusApi + 111;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return completableColorUtilsCompanion;
    }

    @Override // br.com.xpinc.antifraud.data.AntifraudRepository
    public final Completable ColorUtilsCompanion(AntifraudObservabilityData p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p0);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p0);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        AntifraudRepositoryImpl antifraudRepositoryImpl = (AntifraudRepositoryImpl) objArr[0];
        DeviceInfoData deviceInfoData = (DeviceInfoData) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(deviceInfoData, "");
        Completable completableIsEnabledMessage = antifraudRepositoryImpl.IsEnabledMessageCompanion.IsEnabledMessage(deviceInfoData);
        int i4 = WakelockPlusApi + 97;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return completableIsEnabledMessage;
    }

    @Override // br.com.xpinc.antifraud.data.AntifraudRepository
    public final Completable FlutterError(DeviceInfoData p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 17;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Completable completableFlutterError = this.IsEnabledMessageCompanion.FlutterError(p0);
        int i4 = WakelockPlusApi + 73;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return completableFlutterError;
    }

    @Override // br.com.xpinc.antifraud.data.AntifraudRepository
    public final void ColorUtilsCompanion() {
        SharedPreferences.Editor editorEdit;
        int i;
        int i2 = 2 % 2;
        int i3 = Messages_gKt;
        int i4 = i3 + 81;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        SharedPreferences sharedPreferences = this.FlutterError;
        if (sharedPreferences != null) {
            int i5 = i3 + 105;
            WakelockPlusApi = i5 % 128;
            if (i5 % 2 == 0) {
                editorEdit = sharedPreferences.edit();
                i = 1;
            } else {
                editorEdit = sharedPreferences.edit();
                i = 0;
            }
            editorEdit.putInt("ANTIFRAUD_SDK_TIMES_SHOWN_MFA_SIGNUP_KEY", i).apply();
            int i6 = WakelockPlusApi + 7;
            Messages_gKt = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    @Override // br.com.xpinc.antifraud.data.AntifraudRepository
    public final Long IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        SharedPreferences sharedPreferences = this.FlutterError;
        if (sharedPreferences == null) {
            return null;
        }
        int i5 = i3 + 119;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        Long lValueOf = Long.valueOf(sharedPreferences.getLong("ANTIFRAUD_SDK_LAST_TIME_MILLIS_SHOWN_MFA", -1L));
        if (lValueOf.longValue() == -1) {
            return null;
        }
        int i7 = Messages_gKt + 39;
        WakelockPlusApi = i7 % 128;
        int i8 = i7 % 2;
        return lValueOf;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        AntifraudRepositoryImpl antifraudRepositoryImpl = (AntifraudRepositoryImpl) objArr[0];
        long jLongValue = ((Number) objArr[1]).longValue();
        int i = 2 % 2;
        int i2 = Messages_gKt + 3;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        SharedPreferences sharedPreferences = antifraudRepositoryImpl.FlutterError;
        if (sharedPreferences != null) {
            int i5 = i3 + 75;
            Messages_gKt = i5 % 128;
            if (i5 % 2 != 0) {
                sharedPreferences.edit().putLong("ANTIFRAUD_SDK_LAST_TIME_MILLIS_SHOWN_MFA", jLongValue).apply();
                int i6 = 94 / 0;
            } else {
                sharedPreferences.edit().putLong("ANTIFRAUD_SDK_LAST_TIME_MILLIS_SHOWN_MFA", jLongValue).apply();
            }
        }
        int i7 = WakelockPlusApi + 95;
        Messages_gKt = i7 % 128;
        int i8 = i7 % 2;
        return null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/antifraud/data/AntifraudRepositoryImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.antifraud.data.AntifraudRepository
    public final void ColorUtilsCompanion(long p0) {
        IsEnabledMessage(SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), new Object[]{this, Long.valueOf(p0)}, -1037644112, 1037644112, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils());
    }

    @Override // br.com.xpinc.antifraud.data.AntifraudRepository
    public final Completable IsEnabledMessage(DeviceInfoData p0) {
        return (Completable) IsEnabledMessage(SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), new Object[]{this, p0}, -1483259151, 1483259152, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils());
    }

    static {
        int i = FlutterError + 63;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}

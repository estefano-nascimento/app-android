package br.com.xpinc.commons.biometric.domain;

import android.content.Context;
import android.content.SharedPreferences;
import br.com.xpinc.commons.biometric.service.KeySecretManager;
import br.com.xpinc.mobile.commons.monitor.log.logger.Logger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.bouncycastle.crypto.digests.Kangaroo;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0000¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001b"}, d2 = {"Lbr/com/xpinc/commons/biometric/domain/LocalAuthManager;", "", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/mobile/commons/monitor/log/logger/Logger;", "p1", "Lbr/com/xpinc/commons/biometric/service/KeySecretManager;", "p2", "<init>", "(Landroid/content/Context;Lbr/com/xpinc/mobile/commons/monitor/log/logger/Logger;Lbr/com/xpinc/commons/biometric/service/KeySecretManager;)V", "", "", "ToggleMessageCompanion", "()Ljava/util/List;", "", "IsEnabledMessageCompanion", "()Ljava/lang/String;", "ColorUtils", "(Ljava/lang/String;)Ljava/lang/String;", "ColorUtilsCompanion", "Landroid/content/Context;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/monitor/log/logger/Logger;", "Lbr/com/xpinc/commons/biometric/service/KeySecretManager;", "Landroid/content/SharedPreferences;", "FlutterError", "Landroid/content/SharedPreferences;", "Ljava/lang/String;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LocalAuthManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final KeySecretManager ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Context IsEnabledMessage;
    private SharedPreferences FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Logger ColorUtils;

    public LocalAuthManager(Context context, Logger logger, KeySecretManager keySecretManager) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(logger, "");
        Intrinsics.checkNotNullParameter(keySecretManager, "");
        this.IsEnabledMessage = context;
        this.ColorUtils = logger;
        this.ColorUtilsCompanion = keySecretManager;
        SharedPreferences sharedPreferences = context.getSharedPreferences("xp_local_auth", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "");
        this.FlutterError = sharedPreferences;
    }

    public static final /* synthetic */ String FlutterError(LocalAuthManager localAuthManager) {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 7;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = localAuthManager.IsEnabledMessageCompanion;
        int i5 = i2 + 77;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 82 / 0;
        }
        return str;
    }

    public static final /* synthetic */ void IsEnabledMessage(LocalAuthManager localAuthManager, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 69;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        localAuthManager.IsEnabledMessageCompanion = str;
        int i5 = i2 + 75;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }

    public static final /* synthetic */ SharedPreferences IsEnabledMessageCompanion(LocalAuthManager localAuthManager) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        SharedPreferences sharedPreferences = localAuthManager.FlutterError;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 47;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return sharedPreferences;
        }
        throw null;
    }

    private static final Unit WakelockPlusApiCompanion() {
        Unit unit;
        int i = 2 % 2;
        int i2 = Messages_gKt + 89;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            unit = Unit.INSTANCE;
            int i3 = 90 / 0;
        } else {
            unit = Unit.INSTANCE;
        }
        int i4 = Messages_gKt + 71;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit ToggleMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 87;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i3 = Messages_gKt + 73;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0067 A[PHI: r7
      0x0067: PHI (r7v6 java.lang.Object) = (r7v5 java.lang.Object), (r7v16 java.lang.Object) binds: [B:15:0x0065, B:12:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessageCompanion(java.lang.Object[] r13) {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.biometric.domain.LocalAuthManager.IsEnabledMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    private static final Unit Messages_gKt() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 93;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit WakelockPlusApi() {
        Unit unit;
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            unit = Unit.INSTANCE;
            int i3 = 90 / 0;
        } else {
            unit = Unit.INSTANCE;
        }
        int i4 = ToggleMessageCompanion + 47;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 2 / 0;
        }
        return unit;
    }

    public final String IsEnabledMessageCompanion() throws NoSuchAlgorithmException {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 95;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        List list = (List) ColorUtils(new Object[]{this}, Kangaroo.FlutterError(), Kangaroo.FlutterError(), -289660773, Kangaroo.FlutterError(), Kangaroo.FlutterError(), 289660774);
        if (list == null) {
            int i4 = ToggleMessageCompanion + 115;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            return null;
        }
        String strColorUtils = ColorUtils(CollectionsKt.joinToString$default(list, ",", null, null, 0, null, null, 62, null));
        int i6 = Messages_gKt + 95;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return strColorUtils;
    }

    private static String ColorUtils(String p0) throws NoSuchAlgorithmException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = p0.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNull(bArrDigest);
        String strJoinToString$default = ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: br.com.xpinc.commons.biometric.domain.LocalAuthManager$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 63;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                byte bByteValue = ((Byte) obj).byteValue();
                if (i4 == 0) {
                    return LocalAuthManager.ColorUtils(bByteValue);
                }
                LocalAuthManager.ColorUtils(bByteValue);
                throw null;
            }
        }, 30, (Object) null);
        int i2 = Messages_gKt + 29;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return strJoinToString$default;
    }

    private static final CharSequence ColorUtilsCompanion(byte b) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 53;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        String str2 = str;
        int i4 = ToggleMessageCompanion + 17;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return str2;
        }
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/commons/biometric/domain/LocalAuthManager$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ Object ColorUtils(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = (~(i7 | i5)) | i3;
        int i9 = i5 | i3 | i7;
        int i10 = i3 + i6 + i2 + (1159740906 * i) + ((-617157175) * i4);
        int i11 = i10 * i10;
        int i12 = ((i3 * 934236018) - 2089811968) + (934236018 * i6) + (i8 * (-953110385)) + ((-953110385) * i9) + (953110385 * i7) + ((-18874368) * i2) + (1488977920 * i) + (2111832064 * i4) + (2070937600 * i11);
        int i13 = (i3 * (-824977050)) + 1921657099 + (i6 * (-824977050)) + (i8 * (-923)) + (i9 * (-923)) + (i7 * 923) + (i2 * (-824977973)) + (i * (-135083378)) + (i4 * 1125239651) + (i11 * 298844160);
        int i14 = i12 + (i13 * i13 * 2098200576);
        if (i14 == 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i14 == 2) {
            return ColorUtils(objArr);
        }
        int i15 = 2 % 2;
        int i16 = ToggleMessageCompanion + 9;
        Messages_gKt = i16 % 128;
        int i17 = i16 % 2;
        Unit unitToggleMessage = ToggleMessage();
        int i18 = ToggleMessageCompanion + 47;
        Messages_gKt = i18 % 128;
        int i19 = i18 % 2;
        return unitToggleMessage;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 57;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Messages_gKt();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitMessages_gKt = Messages_gKt();
        int i3 = ToggleMessageCompanion + 11;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return unitMessages_gKt;
    }

    private List<Integer> ToggleMessageCompanion() {
        return (List) ColorUtils(new Object[]{this}, Kangaroo.FlutterError(), Kangaroo.FlutterError(), -289660773, Kangaroo.FlutterError(), Kangaroo.FlutterError(), 289660774);
    }

    static {
        int i = ToggleMessage + 55;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApi();
            throw null;
        }
        Unit unitWakelockPlusApi = WakelockPlusApi();
        int i3 = ToggleMessageCompanion + 43;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return unitWakelockPlusApi;
    }

    public static /* synthetic */ Unit ColorUtils() {
        int iFlutterError = Kangaroo.FlutterError();
        return (Unit) ColorUtils(new Object[0], Kangaroo.FlutterError(), Kangaroo.FlutterError(), 210405597, Kangaroo.FlutterError(), iFlutterError, -210405595);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCompanion();
            throw null;
        }
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        int i3 = ToggleMessageCompanion + 123;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 62 / 0;
        }
        return unitWakelockPlusApiCompanion;
    }

    public static /* synthetic */ CharSequence ColorUtils(byte b) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 1;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        CharSequence charSequenceColorUtilsCompanion = ColorUtilsCompanion(b);
        int i4 = ToggleMessageCompanion + 17;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 5 / 0;
        }
        return charSequenceColorUtilsCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessage() {
        int iFlutterError = Kangaroo.FlutterError();
        return (Unit) ColorUtils(new Object[0], Kangaroo.FlutterError(), Kangaroo.FlutterError(), 1417372806, Kangaroo.FlutterError(), iFlutterError, -1417372806);
    }
}

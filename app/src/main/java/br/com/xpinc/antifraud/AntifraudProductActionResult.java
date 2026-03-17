package br.com.xpinc.antifraud;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\bj\u0002\b\rj\u0002\b\nj\u0002\b\u000e"}, d2 = {"Lbr/com/xpinc/antifraud/AntifraudProductActionResult;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "WakelockPlusApi", "I", "FlutterError", "()I", "ColorUtils", "Companion", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudProductActionResult {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final /* synthetic */ EnumEntries Messages_gKt;
    private static final /* synthetic */ AntifraudProductActionResult[] ToggleMessage;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanion = 1;
    private static int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final int ColorUtils;
    public static final AntifraudProductActionResult IsEnabledMessageCompanion = new AntifraudProductActionResult("NOTHING", 0, -1);
    public static final AntifraudProductActionResult FlutterError = new AntifraudProductActionResult("CREATE_FRAUD_REPORT", 1, 2);
    public static final AntifraudProductActionResult ColorUtilsCompanion = new AntifraudProductActionResult("NOTIFY_MANUAL_ANALYSIS", 2, 4);
    public static final AntifraudProductActionResult ColorUtils = new AntifraudProductActionResult("ENCOURAGE_FACIAL_REGISTER", 3, 5);
    public static final AntifraudProductActionResult IsEnabledMessage = new AntifraudProductActionResult("REQUEST_IDENTIFICATION_DOCUMENTS", 4, 8);

    private AntifraudProductActionResult(String str, int i, int i2) {
        this.ColorUtils = i2;
    }

    static {
        AntifraudProductActionResult[] antifraudProductActionResultArrIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        ToggleMessage = antifraudProductActionResultArrIsEnabledMessageCompanion;
        Messages_gKt = EnumEntriesKt.enumEntries(antifraudProductActionResultArrIsEnabledMessageCompanion);
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCodec + 69;
        WakelockPlusApiCompanioncodec2 = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/antifraud/AntifraudProductActionResult$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/antifraud/AntifraudProductActionResult;", "FlutterError", "(Ljava/lang/Integer;)Lbr/com/xpinc/antifraud/AntifraudProductActionResult;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static br.com.xpinc.antifraud.AntifraudProductActionResult FlutterError(java.lang.Integer r8) {
            /*
                r0 = 2
                int r1 = r0 % r0
                r1 = 0
                if (r8 == 0) goto L3b
                int r2 = br.com.xpinc.antifraud.AntifraudProductActionResult.Companion.ColorUtils
                int r2 = r2 + 83
                int r3 = r2 % 128
                br.com.xpinc.antifraud.AntifraudProductActionResult.Companion.IsEnabledMessageCompanion = r3
                int r2 = r2 % r0
                if (r2 == 0) goto L1b
                r2 = r8
                java.lang.Number r2 = (java.lang.Number) r2
                br.com.xpinc.antifraud.AntifraudProductActionResult[] r2 = br.com.xpinc.antifraud.AntifraudProductActionResult.values()
                int r3 = r2.length
                r4 = 1
                goto L24
            L1b:
                r2 = r8
                java.lang.Number r2 = (java.lang.Number) r2
                br.com.xpinc.antifraud.AntifraudProductActionResult[] r2 = br.com.xpinc.antifraud.AntifraudProductActionResult.values()
                int r3 = r2.length
                r4 = 0
            L24:
                if (r4 >= r3) goto L38
                r5 = r2[r4]
                int r6 = r5.FlutterError()
                if (r8 == 0) goto L35
                int r7 = r8.intValue()
                if (r6 != r7) goto L35
                goto L39
            L35:
                int r4 = r4 + 1
                goto L24
            L38:
                r5 = r1
            L39:
                if (r5 != 0) goto L46
            L3b:
                br.com.xpinc.antifraud.AntifraudProductActionResult r5 = br.com.xpinc.antifraud.AntifraudProductActionResult.IsEnabledMessageCompanion
                int r8 = br.com.xpinc.antifraud.AntifraudProductActionResult.Companion.IsEnabledMessageCompanion
                int r8 = r8 + 63
                int r2 = r8 % 128
                br.com.xpinc.antifraud.AntifraudProductActionResult.Companion.ColorUtils = r2
                int r8 = r8 % r0
            L46:
                int r8 = br.com.xpinc.antifraud.AntifraudProductActionResult.Companion.ColorUtils
                int r8 = r8 + 61
                int r2 = r8 % 128
                br.com.xpinc.antifraud.AntifraudProductActionResult.Companion.IsEnabledMessageCompanion = r2
                int r8 = r8 % r0
                if (r8 != 0) goto L52
                return r5
            L52:
                r1.hashCode()
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.antifraud.AntifraudProductActionResult.Companion.FlutterError(java.lang.Integer):br.com.xpinc.antifraud.AntifraudProductActionResult");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static AntifraudProductActionResult valueOf(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (AntifraudProductActionResult) Enum.valueOf(AntifraudProductActionResult.class, str);
        }
        throw null;
    }

    public static AntifraudProductActionResult[] values() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 89;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        AntifraudProductActionResult[] antifraudProductActionResultArr = (AntifraudProductActionResult[]) ToggleMessage.clone();
        int i4 = WakelockPlusApiCompanion + 99;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return antifraudProductActionResultArr;
    }

    public final int FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.ColorUtils;
        if (i3 == 0) {
            int i5 = 8 / 0;
        }
        return i4;
    }

    private static final /* synthetic */ AntifraudProductActionResult[] IsEnabledMessageCompanion() {
        AntifraudProductActionResult[] antifraudProductActionResultArr;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 91;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            antifraudProductActionResultArr = new AntifraudProductActionResult[2];
            antifraudProductActionResultArr[0] = IsEnabledMessageCompanion;
            antifraudProductActionResultArr[0] = FlutterError;
            antifraudProductActionResultArr[5] = ColorUtilsCompanion;
            antifraudProductActionResultArr[4] = ColorUtils;
            antifraudProductActionResultArr[5] = IsEnabledMessage;
        } else {
            antifraudProductActionResultArr = new AntifraudProductActionResult[]{IsEnabledMessageCompanion, FlutterError, ColorUtilsCompanion, ColorUtils, IsEnabledMessage};
        }
        int i4 = i2 + 37;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return antifraudProductActionResultArr;
    }
}

package br.com.xpinc.antifraud;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\nj\u0002\b\b"}, d2 = {"Lbr/com/xpinc/antifraud/AntifraudStatusResult;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "ToggleMessage", "I", "ColorUtilsCompanion", "()I", "IsEnabledMessageCompanion", "Companion", "FlutterError", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudStatusResult {
    private static final /* synthetic */ EnumEntries ColorUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 0;
    private static final /* synthetic */ AntifraudStatusResult[] WakelockPlusApi;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;
    public static final AntifraudStatusResult FlutterError = new AntifraudStatusResult("PENDING", 0, 1);
    public static final AntifraudStatusResult IsEnabledMessage = new AntifraudStatusResult("APPROVED", 1, 2);
    public static final AntifraudStatusResult IsEnabledMessageCompanion = new AntifraudStatusResult("DENIED", 2, 3);
    public static final AntifraudStatusResult ColorUtilsCompanion = new AntifraudStatusResult("ERROR", 3, 4);

    private AntifraudStatusResult(String str, int i, int i2) {
        this.IsEnabledMessageCompanion = i2;
    }

    static {
        AntifraudStatusResult[] antifraudStatusResultArrIsEnabledMessage = IsEnabledMessage();
        WakelockPlusApi = antifraudStatusResultArrIsEnabledMessage;
        ColorUtils = EnumEntriesKt.enumEntries(antifraudStatusResultArrIsEnabledMessage);
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanioncodec2 + 37;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/antifraud/AntifraudStatusResult$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/antifraud/AntifraudStatusResult;", "IsEnabledMessageCompanion", "(I)Lbr/com/xpinc/antifraud/AntifraudStatusResult;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        public static AntifraudStatusResult IsEnabledMessageCompanion(int p0) {
            AntifraudStatusResult[] antifraudStatusResultArrValues;
            int length;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 91;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                antifraudStatusResultArrValues = AntifraudStatusResult.values();
                length = antifraudStatusResultArrValues.length;
            } else {
                antifraudStatusResultArrValues = AntifraudStatusResult.values();
                length = antifraudStatusResultArrValues.length;
            }
            int i3 = 0;
            while (i3 < length) {
                AntifraudStatusResult antifraudStatusResult = antifraudStatusResultArrValues[i3];
                if (antifraudStatusResult.ColorUtilsCompanion() == p0) {
                    return antifraudStatusResult;
                }
                i3++;
                int i4 = ColorUtils + 1;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
            return null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static AntifraudStatusResult valueOf(String str) {
        AntifraudStatusResult antifraudStatusResult;
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            antifraudStatusResult = (AntifraudStatusResult) Enum.valueOf(AntifraudStatusResult.class, str);
            int i3 = 69 / 0;
        } else {
            antifraudStatusResult = (AntifraudStatusResult) Enum.valueOf(AntifraudStatusResult.class, str);
        }
        int i4 = Messages_gKt + 63;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return antifraudStatusResult;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static AntifraudStatusResult[] values() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 11;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        AntifraudStatusResult[] antifraudStatusResultArr = (AntifraudStatusResult[]) WakelockPlusApi.clone();
        int i4 = Messages_gKt + 97;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return antifraudStatusResultArr;
    }

    public final int ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 5;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.IsEnabledMessageCompanion;
        int i6 = i2 + 59;
        Messages_gKt = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    private static final /* synthetic */ AntifraudStatusResult[] IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return new AntifraudStatusResult[]{FlutterError, IsEnabledMessage, IsEnabledMessageCompanion, ColorUtilsCompanion};
        }
        AntifraudStatusResult[] antifraudStatusResultArr = new AntifraudStatusResult[5];
        antifraudStatusResultArr[1] = FlutterError;
        antifraudStatusResultArr[1] = IsEnabledMessage;
        antifraudStatusResultArr[5] = IsEnabledMessageCompanion;
        antifraudStatusResultArr[3] = ColorUtilsCompanion;
        return antifraudStatusResultArr;
    }
}

package br.com.xpinc.antifraud;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\b"}, d2 = {"Lbr/com/xpinc/antifraud/AntifraudFlow;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "WakelockPlusApiCompanion", "I", "ColorUtils", "()I", "ColorUtilsCompanion", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudFlow {
    private static final /* synthetic */ AntifraudFlow[] FlutterError;
    private static final /* synthetic */ EnumEntries IsEnabledMessage;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;
    public static final AntifraudFlow ColorUtilsCompanion = new AntifraudFlow("PRE_ANALYSIS", 0, 1);
    public static final AntifraudFlow IsEnabledMessageCompanion = new AntifraudFlow("ANALYSE", 1, 2);
    public static final AntifraudFlow ColorUtils = new AntifraudFlow("POST_MFA", 2, 3);

    private AntifraudFlow(String str, int i, int i2) {
        this.ColorUtilsCompanion = i2;
    }

    static {
        AntifraudFlow[] antifraudFlowArrFlutterError = FlutterError();
        FlutterError = antifraudFlowArrFlutterError;
        IsEnabledMessage = EnumEntriesKt.enumEntries(antifraudFlowArrFlutterError);
        int i = ToggleMessageCompanion + 39;
        ToggleMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 57 / 0;
        }
    }

    public static AntifraudFlow valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        AntifraudFlow antifraudFlow = (AntifraudFlow) Enum.valueOf(AntifraudFlow.class, str);
        int i3 = WakelockPlusApi + 79;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return antifraudFlow;
    }

    public static AntifraudFlow[] values() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 75;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return (AntifraudFlow[]) FlutterError.clone();
        }
        int i3 = 65 / 0;
        return (AntifraudFlow[]) FlutterError.clone();
    }

    public final int ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 87;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.ColorUtilsCompanion;
        int i6 = i2 + 109;
        Messages_gKt = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    private static final /* synthetic */ AntifraudFlow[] FlutterError() {
        AntifraudFlow[] antifraudFlowArr;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        if (i2 % 2 != 0) {
            antifraudFlowArr = new AntifraudFlow[3];
            antifraudFlowArr[0] = ColorUtilsCompanion;
            antifraudFlowArr[0] = IsEnabledMessageCompanion;
            antifraudFlowArr[2] = ColorUtils;
        } else {
            antifraudFlowArr = new AntifraudFlow[]{ColorUtilsCompanion, IsEnabledMessageCompanion, ColorUtils};
        }
        int i4 = i3 + 1;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return antifraudFlowArr;
    }
}

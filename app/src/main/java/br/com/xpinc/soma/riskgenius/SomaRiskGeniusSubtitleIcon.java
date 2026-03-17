package br.com.xpinc.soma.riskgenius;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Use model/SomaRiskGeniusSubtitleIcon.")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\bj\u0002\b\r"}, d2 = {"Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusSubtitleIcon;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "Messages_gKt", "I", "IsEnabledMessage", "()I", "IsEnabledMessageCompanion", "Companion", "ColorUtils", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaRiskGeniusSubtitleIcon {
    private static final /* synthetic */ SomaRiskGeniusSubtitleIcon[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final /* synthetic */ EnumEntries IsEnabledMessageCompanion;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;
    public static final SomaRiskGeniusSubtitleIcon ColorUtils = new SomaRiskGeniusSubtitleIcon("POINT", 0, R.drawable.FlutterError);
    public static final SomaRiskGeniusSubtitleIcon IsEnabledMessage = new SomaRiskGeniusSubtitleIcon("DASH", 1, R.drawable.ColorUtilsCompanion);
    public static final SomaRiskGeniusSubtitleIcon FlutterError = new SomaRiskGeniusSubtitleIcon("LINE", 2, R.drawable.IsEnabledMessage);

    private SomaRiskGeniusSubtitleIcon(String str, int i, int i2) {
        this.IsEnabledMessageCompanion = i2;
    }

    static {
        SomaRiskGeniusSubtitleIcon[] somaRiskGeniusSubtitleIconArrColorUtilsCompanion = ColorUtilsCompanion();
        ColorUtilsCompanion = somaRiskGeniusSubtitleIconArrColorUtilsCompanion;
        IsEnabledMessageCompanion = EnumEntriesKt.enumEntries(somaRiskGeniusSubtitleIconArrColorUtilsCompanion);
        INSTANCE = new Companion(null);
        int i = WakelockPlusApi + 117;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/soma/riskgenius/SomaRiskGeniusSubtitleIcon$Companion;", "", "<init>", "()V", "", "p0", "", "IsEnabledMessage", "(Ljava/lang/String;)Ljava/lang/Integer;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static Integer IsEnabledMessage(String p0) {
            SomaRiskGeniusSubtitleIcon somaRiskGeniusSubtitleIcon;
            int i = 2 % 2;
            int i2 = FlutterError + 53;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            SomaRiskGeniusSubtitleIcon[] somaRiskGeniusSubtitleIconArrValues = SomaRiskGeniusSubtitleIcon.values();
            int length = somaRiskGeniusSubtitleIconArrValues.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    somaRiskGeniusSubtitleIcon = null;
                    break;
                }
                somaRiskGeniusSubtitleIcon = somaRiskGeniusSubtitleIconArrValues[i4];
                if (StringsKt.equals(somaRiskGeniusSubtitleIcon.name(), p0, true)) {
                    break;
                }
                i4++;
                int i5 = IsEnabledMessage + 35;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
            if (somaRiskGeniusSubtitleIcon != null) {
                return Integer.valueOf(somaRiskGeniusSubtitleIcon.IsEnabledMessage());
            }
            return null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static SomaRiskGeniusSubtitleIcon valueOf(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaRiskGeniusSubtitleIcon somaRiskGeniusSubtitleIcon = (SomaRiskGeniusSubtitleIcon) Enum.valueOf(SomaRiskGeniusSubtitleIcon.class, str);
        int i4 = ToggleMessage + 53;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaRiskGeniusSubtitleIcon;
    }

    public static SomaRiskGeniusSubtitleIcon[] values() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaRiskGeniusSubtitleIcon[] somaRiskGeniusSubtitleIconArr = (SomaRiskGeniusSubtitleIcon[]) ColorUtilsCompanion.clone();
        int i4 = ToggleMessage + 45;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaRiskGeniusSubtitleIconArr;
    }

    public final int IsEnabledMessage() {
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion;
        int i4 = i3 + 113;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            i = this.IsEnabledMessageCompanion;
            int i5 = 12 / 0;
        } else {
            i = this.IsEnabledMessageCompanion;
        }
        int i6 = i3 + 15;
        ToggleMessage = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    private static final /* synthetic */ SomaRiskGeniusSubtitleIcon[] ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 107;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return new SomaRiskGeniusSubtitleIcon[]{ColorUtils, IsEnabledMessage, FlutterError};
        }
        SomaRiskGeniusSubtitleIcon[] somaRiskGeniusSubtitleIconArr = new SomaRiskGeniusSubtitleIcon[4];
        somaRiskGeniusSubtitleIconArr[0] = ColorUtils;
        somaRiskGeniusSubtitleIconArr[1] = IsEnabledMessage;
        somaRiskGeniusSubtitleIconArr[3] = FlutterError;
        return somaRiskGeniusSubtitleIconArr;
    }
}

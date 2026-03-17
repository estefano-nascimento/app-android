package br.com.xpinc.mobile.soma.base;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\r\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\r\u0010\u0010R\u001a\u0010\u0013\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\fj\u0002\b\rj\u0002\b\u000bj\u0002\b\u0014j\u0002\b\u0012"}, d2 = {"Lbr/com/xpinc/mobile/soma/base/Style;", "", "", "p0", "", "p1", "p2", "<init>", "(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)V", "WakelockPlusApi", "Ljava/lang/String;", "ColorUtilsCompanion", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "WakelockPlusApiCompanion", "I", "()I", "ToggleMessage", "IsEnabledMessage", "FlutterError", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Style {
    private static int ArtificialStackFrames = 1;
    private static final /* synthetic */ EnumEntries FlutterError;
    private static int Messages_gKt = 0;
    private static final /* synthetic */ Style[] ToggleMessageCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;
    public static final Style IsEnabledMessageCompanion = new Style("BOLD", 0, "\\*{2}(.*?)\\*{2}", 1, "**");
    public static final Style ColorUtilsCompanion = new Style("ITALIC", 1, "\\*{1}(.*?)\\*{1}", 2, "*");
    public static final Style ColorUtils = new Style("BOLD_ITALIC", 2, "\\*{3}(.*?)\\*{3}", 3, "***");
    public static final Style IsEnabledMessage = new Style("COLOR", 3, "\\{#\\w{6}\\}(.*?)\\{#\\w{6}\\}", 0, "[%s]");

    private Style(String str, int i, String str2, int i2, String str3) {
        this.IsEnabledMessageCompanion = str2;
        this.ColorUtilsCompanion = i2;
        this.FlutterError = str3;
    }

    static {
        Style[] styleArrFlutterError = FlutterError();
        ToggleMessageCompanion = styleArrFlutterError;
        FlutterError = EnumEntriesKt.enumEntries(styleArrFlutterError);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
        WakelockPlusApiCompanioncodec2 = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static Style valueOf(String str) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 43;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Style style = (Style) Enum.valueOf(Style.class, str);
        int i4 = ArtificialStackFrames + 95;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return style;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static Style[] values() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return (Style[]) ToggleMessageCompanion.clone();
        }
        throw null;
    }

    public final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 87;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.ColorUtilsCompanion;
        int i6 = i2 + 97;
        ArtificialStackFrames = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        String str = this.IsEnabledMessageCompanion;
        if (i3 == 0) {
            int i4 = 86 / 0;
        }
        return str;
    }

    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 51;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        String str = this.FlutterError;
        int i5 = i2 + 93;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    private static final /* synthetic */ Style[] FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        int i3 = i2 % 128;
        ArtificialStackFrames = i3;
        int i4 = i2 % 2;
        Style[] styleArr = {IsEnabledMessageCompanion, ColorUtilsCompanion, ColorUtils, IsEnabledMessage};
        int i5 = i3 + 75;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return styleArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

package br.com.xpinc.mobile.commons.network.sse.internal;

import com.dynatrace.android.agent.Global;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0082\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\fj\u0002\b\bj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/sse/internal/LineType;", "", "", "p0", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "WakelockPlusApi", "Ljava/lang/String;", "ColorUtilsCompanion", "()Ljava/lang/String;", "ColorUtils", "Companion", "FlutterError", "Messages_gKt", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class LineType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int ToggleMessage = 0;
    private static final /* synthetic */ LineType[] ToggleMessageCompanion;
    private static int WakelockPlusApiCodec = 0;
    private static final /* synthetic */ EnumEntries WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final String ColorUtils;
    public static final LineType ColorUtils = new LineType("DATA", 0, "data:");
    public static final LineType FlutterError = new LineType("EVENT", 1, "event:");
    public static final LineType ColorUtilsCompanion = new LineType("ID", 2, "id:");
    public static final LineType Messages_gKt = new LineType("RETRY", 3, "retry:");
    public static final LineType IsEnabledMessage = new LineType("EMPTY", 4, "");
    public static final LineType IsEnabledMessageCompanion = new LineType("COMMENT", 5, Global.COLON);

    private LineType(String str, int i, String str2) {
        this.ColorUtils = str2;
    }

    static {
        LineType[] lineTypeArrIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        ToggleMessageCompanion = lineTypeArrIsEnabledMessageCompanion;
        WakelockPlusApiCompanion = EnumEntriesKt.enumEntries(lineTypeArrIsEnabledMessageCompanion);
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 39;
        WakelockPlusApiCodec = i % 128;
        if (i % 2 != 0) {
            int i2 = 89 / 0;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/sse/internal/LineType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/mobile/commons/network/sse/internal/LineType;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/network/sse/internal/LineType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        public static LineType IsEnabledMessageCompanion(String p0) {
            LineType[] lineTypeArrValues;
            int length;
            LineType lineType;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 89;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                lineTypeArrValues = LineType.values();
                length = lineTypeArrValues.length;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                lineTypeArrValues = LineType.values();
                length = lineTypeArrValues.length;
            }
            int i3 = 0;
            while (true) {
                lineType = null;
                if (i3 >= length) {
                    break;
                }
                LineType lineType2 = lineTypeArrValues[i3];
                if (StringsKt.startsWith$default(p0, lineType2.ColorUtilsCompanion(), false, 2, (Object) null)) {
                    lineType = lineType2;
                    break;
                }
                int i4 = ColorUtilsCompanion + 35;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                i3++;
            }
            if (lineType != null) {
                return lineType;
            }
            int i6 = ColorUtilsCompanion + 69;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            LineType lineType3 = LineType.IsEnabledMessage;
            int i8 = ColorUtils + 109;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return lineType3;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static LineType valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (LineType) Enum.valueOf(LineType.class, str);
        }
        int i3 = 41 / 0;
        return (LineType) Enum.valueOf(LineType.class, str);
    }

    public static LineType[] values() {
        LineType[] lineTypeArr;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            lineTypeArr = (LineType[]) ToggleMessageCompanion.clone();
            int i3 = 68 / 0;
        } else {
            lineTypeArr = (LineType[]) ToggleMessageCompanion.clone();
        }
        int i4 = ToggleMessage + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 74 / 0;
        }
        return lineTypeArr;
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 81;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.ColorUtils;
        int i4 = i2 + 1;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    private static final /* synthetic */ LineType[] IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        LineType[] lineTypeArr = {ColorUtils, FlutterError, ColorUtilsCompanion, Messages_gKt, IsEnabledMessage, IsEnabledMessageCompanion};
        int i5 = i3 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            return lineTypeArr;
        }
        throw null;
    }
}

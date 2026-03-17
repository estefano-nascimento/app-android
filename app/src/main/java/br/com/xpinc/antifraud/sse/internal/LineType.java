package br.com.xpinc.antifraud.sse.internal;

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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0082\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\bj\u0002\b\u000f"}, d2 = {"Lbr/com/xpinc/antifraud/sse/internal/LineType;", "", "", "p0", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "WakelockPlusApi", "Ljava/lang/String;", "FlutterError", "()Ljava/lang/String;", "Companion", "ColorUtilsCompanion", "ColorUtils", "IsEnabledMessageCompanion", "ToggleMessage", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class LineType {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int Messages_gKt = 0;
    private static final /* synthetic */ LineType[] ToggleMessageCompanion;
    private static int WakelockPlusApiCodec = 0;
    private static final /* synthetic */ EnumEntries WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final String FlutterError;
    public static final LineType ColorUtilsCompanion = new LineType("DATA", 0, "data:");
    public static final LineType ColorUtils = new LineType("EVENT", 1, "event:");
    public static final LineType IsEnabledMessageCompanion = new LineType("ID", 2, "id:");
    public static final LineType ToggleMessage = new LineType("RETRY", 3, "retry:");
    public static final LineType FlutterError = new LineType("EMPTY", 4, "");
    public static final LineType IsEnabledMessage = new LineType("COMMENT", 5, Global.COLON);

    private LineType(String str, int i, String str2) {
        this.FlutterError = str2;
    }

    static {
        LineType[] lineTypeArrColorUtilsCompanion = ColorUtilsCompanion();
        ToggleMessageCompanion = lineTypeArrColorUtilsCompanion;
        WakelockPlusApiCompanion = EnumEntriesKt.enumEntries(lineTypeArrColorUtilsCompanion);
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCodec + 5;
        ArtificialStackFrames = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/antifraud/sse/internal/LineType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/antifraud/sse/internal/LineType;", "IsEnabledMessage", "(Ljava/lang/String;)Lbr/com/xpinc/antifraud/sse/internal/LineType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static LineType IsEnabledMessage(String p0) {
            LineType lineType;
            LineType lineType2;
            LineType lineType3;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            LineType[] lineTypeArrValues = LineType.values();
            int length = lineTypeArrValues.length;
            int i2 = 0;
            while (true) {
                lineType = null;
                if (i2 >= length) {
                    break;
                }
                int i3 = IsEnabledMessage + 91;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    lineType3 = lineTypeArrValues[i2];
                    if (StringsKt.startsWith$default(p0, lineType3.FlutterError(), false, 2, (Object) null)) {
                        break;
                    }
                    i2++;
                } else {
                    lineType3 = lineTypeArrValues[i2];
                    if (StringsKt.startsWith$default(p0, lineType3.FlutterError(), false, 5, (Object) null)) {
                        break;
                    }
                    i2++;
                }
            }
            lineType = lineType3;
            if (lineType != null) {
                return lineType;
            }
            int i4 = ColorUtils + 57;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                lineType2 = LineType.FlutterError;
                int i5 = 42 / 0;
            } else {
                lineType2 = LineType.FlutterError;
            }
            return lineType2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static LineType valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 75;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        LineType lineType = (LineType) Enum.valueOf(LineType.class, str);
        int i4 = WakelockPlusApiCompanioncodec2 + 103;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return lineType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static LineType[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 15;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        LineType[] lineTypeArr = (LineType[]) ToggleMessageCompanion.clone();
        int i4 = WakelockPlusApiCompanioncodec2 + 93;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return lineTypeArr;
        }
        throw null;
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 89;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        String str = this.FlutterError;
        int i5 = i3 + 81;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    private static final /* synthetic */ LineType[] ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        LineType[] lineTypeArr = {ColorUtilsCompanion, ColorUtils, IsEnabledMessageCompanion, ToggleMessage, FlutterError, IsEnabledMessage};
        int i5 = i3 + 103;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return lineTypeArr;
    }
}

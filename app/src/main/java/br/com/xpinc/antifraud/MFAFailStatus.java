package br.com.xpinc.antifraud;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000f"}, d2 = {"Lbr/com/xpinc/antifraud/MFAFailStatus;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "WakelockPlusApi", "I", "IsEnabledMessageCompanion", "Companion", "FlutterError", "WakelockPlusApiCompanion", "ColorUtilsCompanion", "ColorUtils", "ToggleMessage", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MFAFailStatus {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final /* synthetic */ EnumEntries Messages_gKt;
    private static final /* synthetic */ MFAFailStatus[] ToggleMessageCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;
    public static final MFAFailStatus FlutterError = new MFAFailStatus("FEATURE_DISABLED", 0, -1);
    public static final MFAFailStatus WakelockPlusApiCompanion = new MFAFailStatus("USER_CLOSED", 1, 1);
    public static final MFAFailStatus ColorUtilsCompanion = new MFAFailStatus("GENERIC", 2, 2);
    public static final MFAFailStatus ColorUtils = new MFAFailStatus("ALREADY_ENCOURAGED", 3, 3);
    public static final MFAFailStatus IsEnabledMessageCompanion = new MFAFailStatus("NOT_ELIGIBLE", 4, 4);
    public static final MFAFailStatus ToggleMessage = new MFAFailStatus("PENDING", 5, 5);
    public static final MFAFailStatus IsEnabledMessage = new MFAFailStatus("DENIED", 6, 6);

    private MFAFailStatus(String str, int i, int i2) {
        this.IsEnabledMessageCompanion = i2;
    }

    static {
        MFAFailStatus[] mFAFailStatusArrColorUtils = ColorUtils();
        ToggleMessageCompanion = mFAFailStatusArrColorUtils;
        Messages_gKt = EnumEntriesKt.enumEntries(mFAFailStatusArrColorUtils);
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/antifraud/MFAFailStatus$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static MFAFailStatus valueOf(String str) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 101;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        MFAFailStatus mFAFailStatus = (MFAFailStatus) Enum.valueOf(MFAFailStatus.class, str);
        int i4 = WakelockPlusApiCompanioncodec2 + 19;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return mFAFailStatus;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static MFAFailStatus[] values() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 23;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        MFAFailStatus[] mFAFailStatusArr = (MFAFailStatus[]) ToggleMessageCompanion.clone();
        int i4 = ArtificialStackFrames + 53;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return mFAFailStatusArr;
    }

    private static final /* synthetic */ MFAFailStatus[] ColorUtils() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 83;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        MFAFailStatus[] mFAFailStatusArr = {FlutterError, WakelockPlusApiCompanion, ColorUtilsCompanion, ColorUtils, IsEnabledMessageCompanion, ToggleMessage, IsEnabledMessage};
        int i5 = i3 + 13;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        return mFAFailStatusArr;
    }
}

package br.com.xpinc.preferencecenter.categories.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/presentation/FlipperState;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "ToggleMessageCompanion", "I", "FlutterError", "()I", "ColorUtils", "ColorUtilsCompanion", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FlipperState {
    private static final /* synthetic */ EnumEntries FlutterError;
    private static final /* synthetic */ FlipperState[] IsEnabledMessageCompanion;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final int FlutterError;
    public static final FlipperState ColorUtils = new FlipperState("LOADING", 0, 0);
    public static final FlipperState ColorUtilsCompanion = new FlipperState("SUCCESS", 1, 1);
    public static final FlipperState IsEnabledMessage = new FlipperState("ERROR", 2, 2);

    private FlipperState(String str, int i, int i2) {
        this.FlutterError = i2;
    }

    static {
        FlipperState[] flipperStateArrIsEnabledMessage = IsEnabledMessage();
        IsEnabledMessageCompanion = flipperStateArrIsEnabledMessage;
        FlutterError = EnumEntriesKt.enumEntries(flipperStateArrIsEnabledMessage);
        int i = WakelockPlusApiCompanion + 1;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    public static FlipperState valueOf(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 75;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return (FlipperState) Enum.valueOf(FlipperState.class, str);
        }
        throw null;
    }

    public static FlipperState[] values() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return (FlipperState[]) IsEnabledMessageCompanion.clone();
        }
        throw null;
    }

    public final int FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        int i5 = this.FlutterError;
        int i6 = i3 + 37;
        WakelockPlusApi = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    private static final /* synthetic */ FlipperState[] IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 49;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        FlipperState[] flipperStateArr = {ColorUtils, ColorUtilsCompanion, IsEnabledMessage};
        int i5 = i3 + 115;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return flipperStateArr;
    }
}

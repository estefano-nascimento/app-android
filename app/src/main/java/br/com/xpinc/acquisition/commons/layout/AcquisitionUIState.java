package br.com.xpinc.acquisition.commons.layout;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\b"}, d2 = {"Lbr/com/xpinc/acquisition/commons/layout/AcquisitionUIState;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "WakelockPlusApiCompanion", "I", "FlutterError", "()I", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionUIState {
    private static final /* synthetic */ AcquisitionUIState[] ColorUtils;
    private static final /* synthetic */ EnumEntries IsEnabledMessageCompanion;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;
    public static final AcquisitionUIState ColorUtilsCompanion = new AcquisitionUIState("LOADING", 0, 0);
    public static final AcquisitionUIState IsEnabledMessage = new AcquisitionUIState("SUCCESS", 1, 1);
    public static final AcquisitionUIState FlutterError = new AcquisitionUIState("ERROR", 2, 2);

    private AcquisitionUIState(String str, int i, int i2) {
        this.IsEnabledMessageCompanion = i2;
    }

    static {
        AcquisitionUIState[] acquisitionUIStateArrIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        ColorUtils = acquisitionUIStateArrIsEnabledMessageCompanion;
        IsEnabledMessageCompanion = EnumEntriesKt.enumEntries(acquisitionUIStateArrIsEnabledMessageCompanion);
        int i = ToggleMessage + 81;
        ToggleMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static AcquisitionUIState valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 25;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return (AcquisitionUIState) Enum.valueOf(AcquisitionUIState.class, str);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static AcquisitionUIState[] values() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return (AcquisitionUIState[]) ColorUtils.clone();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 93;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ AcquisitionUIState[] IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return new AcquisitionUIState[]{ColorUtilsCompanion, IsEnabledMessage, FlutterError};
        }
        AcquisitionUIState[] acquisitionUIStateArr = new AcquisitionUIState[2];
        acquisitionUIStateArr[0] = ColorUtilsCompanion;
        acquisitionUIStateArr[0] = IsEnabledMessage;
        acquisitionUIStateArr[4] = FlutterError;
        return acquisitionUIStateArr;
    }
}

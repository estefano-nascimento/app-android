package br.com.xpinc.preferencecenter.information.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\nj\u0002\b\u000b"}, d2 = {"Lbr/com/xpinc/preferencecenter/information/presentation/PreferenceCenterInformationState;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "ToggleMessage", "I", "IsEnabledMessageCompanion", "()I", "IsEnabledMessage", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreferenceCenterInformationState {
    private static final /* synthetic */ PreferenceCenterInformationState[] ColorUtils;
    private static final /* synthetic */ EnumEntries FlutterError;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final int IsEnabledMessage;
    public static final PreferenceCenterInformationState IsEnabledMessageCompanion = new PreferenceCenterInformationState("FLIPPER_STATE_SUCCESS", 0, 0);
    public static final PreferenceCenterInformationState IsEnabledMessage = new PreferenceCenterInformationState("FLIPPER_STATE_LOADING", 1, 1);
    public static final PreferenceCenterInformationState ColorUtilsCompanion = new PreferenceCenterInformationState("FLIPPER_STATE_ERROR", 2, 2);

    private PreferenceCenterInformationState(String str, int i, int i2) {
        this.IsEnabledMessage = i2;
    }

    static {
        PreferenceCenterInformationState[] preferenceCenterInformationStateArrFlutterError = FlutterError();
        ColorUtils = preferenceCenterInformationStateArrFlutterError;
        FlutterError = EnumEntriesKt.enumEntries(preferenceCenterInformationStateArrFlutterError);
        int i = WakelockPlusApiCompanion + 43;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public static PreferenceCenterInformationState valueOf(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        PreferenceCenterInformationState preferenceCenterInformationState = (PreferenceCenterInformationState) Enum.valueOf(PreferenceCenterInformationState.class, str);
        int i3 = WakelockPlusApi + 87;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return preferenceCenterInformationState;
        }
        obj.hashCode();
        throw null;
    }

    public static PreferenceCenterInformationState[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 119;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (PreferenceCenterInformationState[]) ColorUtils.clone();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 81;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        int i5 = this.IsEnabledMessage;
        int i6 = i3 + 111;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    private static final /* synthetic */ PreferenceCenterInformationState[] FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 33;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        PreferenceCenterInformationState[] preferenceCenterInformationStateArr = {IsEnabledMessageCompanion, IsEnabledMessage, ColorUtilsCompanion};
        int i5 = i2 + 109;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return preferenceCenterInformationStateArr;
    }
}

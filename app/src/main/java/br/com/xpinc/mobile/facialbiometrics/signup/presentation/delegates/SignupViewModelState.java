package br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/delegates/SignupViewModelState;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessageCompanion", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SignupViewModelState {
    private static int ColorUtils = 0;
    private static final /* synthetic */ EnumEntries ColorUtilsCompanion;
    private static final /* synthetic */ SignupViewModelState[] IsEnabledMessage;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    public static final SignupViewModelState IsEnabledMessageCompanion = new SignupViewModelState("OPEN_V2", 0);
    public static final SignupViewModelState FlutterError = new SignupViewModelState("OPEN_V3", 1);

    private SignupViewModelState(String str, int i) {
    }

    static {
        SignupViewModelState[] signupViewModelStateArrFlutterError = FlutterError();
        IsEnabledMessage = signupViewModelStateArrFlutterError;
        ColorUtilsCompanion = EnumEntriesKt.enumEntries(signupViewModelStateArrFlutterError);
        int i = WakelockPlusApi + 47;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public static SignupViewModelState valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (SignupViewModelState) Enum.valueOf(SignupViewModelState.class, str);
        }
        throw null;
    }

    public static SignupViewModelState[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (SignupViewModelState[]) IsEnabledMessage.clone();
        }
        throw null;
    }

    private static final /* synthetic */ SignupViewModelState[] FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        SignupViewModelState[] signupViewModelStateArr = {IsEnabledMessageCompanion, FlutterError};
        int i5 = i3 + 57;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return signupViewModelStateArr;
    }
}

package br.com.xpinc.termspolicy.ui.base;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u000bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/base/LoadingStateButton;", "", "Lbr/com/xpinc/termspolicy/ui/base/LoadingStateButton$State;", "state", "", "setButtonState", "(Lbr/com/xpinc/termspolicy/ui/base/LoadingStateButton$State;)V", "", "label", "setButtonLabel", "(Ljava/lang/String;)V", "State"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface LoadingStateButton {
    void setButtonLabel(String label);

    void setButtonState(State state);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/base/LoadingStateButton$State;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessage", "FlutterError", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class State {
        private static final /* synthetic */ EnumEntries ColorUtils;
        private static final /* synthetic */ State[] IsEnabledMessageCompanion;
        private static int Messages_gKt = 1;
        private static int ToggleMessage = 0;
        private static int WakelockPlusApi = 1;
        private static int WakelockPlusApiCompanion;
        public static final State IsEnabledMessage = new State("LOADING", 0);
        public static final State FlutterError = new State("ENABLED", 1);
        public static final State ColorUtilsCompanion = new State("DISABLED", 2);

        private State(String str, int i) {
        }

        static {
            State[] stateArrFlutterError = FlutterError();
            IsEnabledMessageCompanion = stateArrFlutterError;
            ColorUtils = EnumEntriesKt.enumEntries(stateArrFlutterError);
            int i = WakelockPlusApiCompanion + 29;
            Messages_gKt = i % 128;
            int i2 = i % 2;
        }

        public static State valueOf(String str) {
            int i = 2 % 2;
            int i2 = ToggleMessage + 93;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            State state = (State) Enum.valueOf(State.class, str);
            int i4 = ToggleMessage + 97;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            return state;
        }

        public static State[] values() {
            int i = 2 % 2;
            int i2 = ToggleMessage + 95;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            State[] stateArr = (State[]) IsEnabledMessageCompanion.clone();
            int i4 = ToggleMessage + 111;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 != 0) {
                return stateArr;
            }
            throw null;
        }

        private static final /* synthetic */ State[] FlutterError() {
            State[] stateArr;
            int i = 2 % 2;
            int i2 = WakelockPlusApi + 89;
            int i3 = i2 % 128;
            ToggleMessage = i3;
            if (i2 % 2 != 0) {
                stateArr = new State[4];
                stateArr[0] = IsEnabledMessage;
                stateArr[0] = FlutterError;
                stateArr[4] = ColorUtilsCompanion;
            } else {
                stateArr = new State[]{IsEnabledMessage, FlutterError, ColorUtilsCompanion};
            }
            int i4 = i3 + 43;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            return stateArr;
        }
    }
}

package com.xpinc.soma.view;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001:\u0001\u0002"}, d2 = {"Lcom/xpinc/soma/view/StateComponent;", "", "State"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StateComponent {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\b\u001a\u00020\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e"}, d2 = {"Lcom/xpinc/soma/view/StateComponent$State;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "ToggleMessageCompanion", "I", "ColorUtilsCompanion", "Companion", "WakelockPlusApi", "ColorUtils", "FlutterError", "IsEnabledMessageCompanion", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class State {
        public static final State ColorUtils;
        public static final State ColorUtilsCompanion;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        public static final State FlutterError;
        public static final State IsEnabledMessage;
        public static final State IsEnabledMessageCompanion;
        private static final /* synthetic */ EnumEntries ToggleMessage;
        public static final State WakelockPlusApi;
        private static final /* synthetic */ State[] WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        public int ColorUtilsCompanion;

        private State(String str, int i, int i2) {
            this.ColorUtilsCompanion = i2;
        }

        static {
            State state = new State("NORMAL", 0, 0);
            ColorUtilsCompanion = state;
            State state2 = new State("SKELETON", 1, 1);
            WakelockPlusApi = state2;
            State state3 = new State("ERROR", 2, 2);
            ColorUtils = state3;
            State state4 = new State("EMPTY", 3, 3);
            FlutterError = state4;
            State state5 = new State("HIDE", 4, 4);
            IsEnabledMessageCompanion = state5;
            State state6 = new State("COLLAPSED", 5, 5);
            IsEnabledMessage = state6;
            State[] stateArr = {state, state2, state3, state4, state5, state6};
            WakelockPlusApiCompanion = stateArr;
            ToggleMessage = EnumEntriesKt.enumEntries(stateArr);
            INSTANCE = new Companion(null);
        }

        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/xpinc/soma/view/StateComponent$State$Companion;", "", "<init>", "()V", "", "p0", "Lcom/xpinc/soma/view/StateComponent$State;", "ColorUtils", "(I)Lcom/xpinc/soma/view/StateComponent$State;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public static State ColorUtils(int p0) {
                for (State state : State.values()) {
                    if (state.ColorUtilsCompanion == p0) {
                        return state;
                    }
                }
                throw new IllegalArgumentException();
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) WakelockPlusApiCompanion.clone();
        }
    }
}

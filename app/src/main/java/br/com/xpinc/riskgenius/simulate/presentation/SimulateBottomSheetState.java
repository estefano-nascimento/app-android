package br.com.xpinc.riskgenius.simulate.presentation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/presentation/SimulateBottomSheetState;", "", "<init>", "()V", "Loading", "Collapsed", "Expanded", "Default", "TermRequired", "TermNotRequired", "SessionExpired", "Lbr/com/xpinc/riskgenius/simulate/presentation/SimulateBottomSheetState$Collapsed;", "Lbr/com/xpinc/riskgenius/simulate/presentation/SimulateBottomSheetState$Default;", "Lbr/com/xpinc/riskgenius/simulate/presentation/SimulateBottomSheetState$Expanded;", "Lbr/com/xpinc/riskgenius/simulate/presentation/SimulateBottomSheetState$Loading;", "Lbr/com/xpinc/riskgenius/simulate/presentation/SimulateBottomSheetState$SessionExpired;", "Lbr/com/xpinc/riskgenius/simulate/presentation/SimulateBottomSheetState$TermNotRequired;", "Lbr/com/xpinc/riskgenius/simulate/presentation/SimulateBottomSheetState$TermRequired;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SimulateBottomSheetState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/presentation/SimulateBottomSheetState$Loading;", "Lbr/com/xpinc/riskgenius/simulate/presentation/SimulateBottomSheetState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends SimulateBottomSheetState {
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Loading() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 55;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    private SimulateBottomSheetState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/presentation/SimulateBottomSheetState$Collapsed;", "Lbr/com/xpinc/riskgenius/simulate/presentation/SimulateBottomSheetState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Collapsed extends SimulateBottomSheetState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final Collapsed INSTANCE = new Collapsed();

        private Collapsed() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 43;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                int i2 = 63 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/presentation/SimulateBottomSheetState$Expanded;", "Lbr/com/xpinc/riskgenius/simulate/presentation/SimulateBottomSheetState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Expanded extends SimulateBottomSheetState {
        private static int ColorUtils = 1;
        public static final Expanded INSTANCE = new Expanded();
        private static int IsEnabledMessageCompanion;

        private Expanded() {
            super(null);
        }

        static {
            int i = ColorUtils + 69;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 79 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/presentation/SimulateBottomSheetState$Default;", "Lbr/com/xpinc/riskgenius/simulate/presentation/SimulateBottomSheetState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Default extends SimulateBottomSheetState {
        private static int ColorUtils = 1;
        public static final Default INSTANCE = new Default();
        private static int IsEnabledMessageCompanion;

        private Default() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 13;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                int i2 = 48 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/presentation/SimulateBottomSheetState$TermRequired;", "Lbr/com/xpinc/riskgenius/simulate/presentation/SimulateBottomSheetState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class TermRequired extends SimulateBottomSheetState {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        public static final TermRequired INSTANCE = new TermRequired();

        private TermRequired() {
            super(null);
        }

        static {
            int i = ColorUtils + 31;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/presentation/SimulateBottomSheetState$TermNotRequired;", "Lbr/com/xpinc/riskgenius/simulate/presentation/SimulateBottomSheetState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class TermNotRequired extends SimulateBottomSheetState {
        private static int FlutterError = 1;
        public static final TermNotRequired INSTANCE = new TermNotRequired();
        private static int IsEnabledMessageCompanion;

        private TermNotRequired() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 35;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/presentation/SimulateBottomSheetState$SessionExpired;", "Lbr/com/xpinc/riskgenius/simulate/presentation/SimulateBottomSheetState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SessionExpired extends SimulateBottomSheetState {
        private static int FlutterError = 1;
        public static final SessionExpired INSTANCE = new SessionExpired();
        private static int IsEnabledMessageCompanion;

        private SessionExpired() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 67;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ SimulateBottomSheetState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

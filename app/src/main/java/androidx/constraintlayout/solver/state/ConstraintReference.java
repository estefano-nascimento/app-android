package androidx.constraintlayout.solver.state;

import androidx.constraintlayout.solver.state.State;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class ConstraintReference implements Reference {
    final State ICustomTabsService_Parcel;
    int WakelockPlusApiCompanion = 0;
    int IEngagementSignalsCallbackStub = 0;
    float ToggleMessage = 0.5f;
    float IEngagementSignalsCallbackStubProxy = 0.5f;
    int ICustomTabsCallback = 0;
    int _BOUNDARY = 0;
    int _CREATION = 0;
    int WakelockPlusApiCodec = 0;
    int ICustomTabsCallbackStub = 0;
    int WakelockPlusApiCompanioncodec2 = 0;
    int CoroutineDebuggingKt = 0;
    int ICustomTabsCallbackDefault = 0;
    int ICustomTabsCallbackStubProxy = 0;
    int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    int ICustomTabsServiceDefault = 0;
    int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    Object Messages_gKt = null;
    Object ArtificialStackFrames = null;
    Object ICustomTabsService = null;
    Object ICustomTabsCallback_Parcel = null;
    Object IEngagementSignalsCallback = null;
    Object IEngagementSignalsCallbackDefault = null;
    Object FlutterError = null;
    Object IsEnabledMessageCompanion = null;
    Object ICustomTabsServiceStub = null;
    Object ICustomTabsServiceStubProxy = null;
    Object IsEnabledMessage = null;
    Object ColorUtils = null;
    Object ColorUtilsCompanion = null;
    State.Constraint WakelockPlusApi = null;
    Dimension ToggleMessageCompanion = Dimension.IsEnabledMessageCompanion(Dimension.ColorUtils);
    Dimension IPostMessageService = Dimension.IsEnabledMessageCompanion(Dimension.ColorUtils);

    public interface ConstraintReferenceFactory {
    }

    class IncorrectConstraintException extends Exception {
        private final ArrayList<String> ColorUtils;

        @Override // java.lang.Throwable
        public String toString() {
            StringBuilder sb = new StringBuilder("IncorrectConstraintException: ");
            sb.append(this.ColorUtils.toString());
            return sb.toString();
        }
    }

    public ConstraintReference(State state) {
        this.ICustomTabsService_Parcel = state;
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.solver.state.ConstraintReference$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ColorUtilsCompanion;

        static {
            int[] iArr = new int[State.Constraint.values().length];
            ColorUtilsCompanion = iArr;
            try {
                iArr[State.Constraint.LEFT_TO_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtilsCompanion[State.Constraint.LEFT_TO_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ColorUtilsCompanion[State.Constraint.RIGHT_TO_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ColorUtilsCompanion[State.Constraint.RIGHT_TO_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                ColorUtilsCompanion[State.Constraint.START_TO_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                ColorUtilsCompanion[State.Constraint.START_TO_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                ColorUtilsCompanion[State.Constraint.END_TO_START.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                ColorUtilsCompanion[State.Constraint.END_TO_END.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                ColorUtilsCompanion[State.Constraint.TOP_TO_TOP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                ColorUtilsCompanion[State.Constraint.TOP_TO_BOTTOM.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                ColorUtilsCompanion[State.Constraint.BOTTOM_TO_TOP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                ColorUtilsCompanion[State.Constraint.BOTTOM_TO_BOTTOM.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                ColorUtilsCompanion[State.Constraint.BASELINE_TO_BASELINE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                ColorUtilsCompanion[State.Constraint.CENTER_HORIZONTALLY.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                ColorUtilsCompanion[State.Constraint.CENTER_VERTICALLY.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }
}

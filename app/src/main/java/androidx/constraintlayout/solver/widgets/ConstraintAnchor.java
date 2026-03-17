package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.analyzer.Grouping;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetGroup;
import com.dynatrace.android.agent.Global;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintAnchor {
    public int ColorUtils;
    public boolean FlutterError;
    public SolverVariable Messages_gKt;
    public final Type ToggleMessage;
    public ConstraintAnchor WakelockPlusApi;
    public final ConstraintWidget WakelockPlusApiCompanion;
    public HashSet<ConstraintAnchor> ColorUtilsCompanion = null;
    public int IsEnabledMessageCompanion = 0;
    int IsEnabledMessage = -1;

    public enum Type {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public final void IsEnabledMessage(int i, ArrayList<WidgetGroup> arrayList, WidgetGroup widgetGroup) {
        HashSet<ConstraintAnchor> hashSet = this.ColorUtilsCompanion;
        if (hashSet != null) {
            Iterator<ConstraintAnchor> it = hashSet.iterator();
            while (it.hasNext()) {
                Grouping.IsEnabledMessageCompanion(it.next().WakelockPlusApiCompanion, i, arrayList, widgetGroup);
            }
        }
    }

    public final boolean FlutterError() {
        HashSet<ConstraintAnchor> hashSet = this.ColorUtilsCompanion;
        if (hashSet == null) {
            return false;
        }
        Iterator<ConstraintAnchor> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().IsEnabledMessageCompanion().WakelockPlusApi != null) {
                return true;
            }
        }
        return false;
    }

    public ConstraintAnchor(ConstraintWidget constraintWidget, Type type) {
        this.WakelockPlusApiCompanion = constraintWidget;
        this.ToggleMessage = type;
    }

    public final void ColorUtilsCompanion() {
        HashSet<ConstraintAnchor> hashSet;
        ConstraintAnchor constraintAnchor = this.WakelockPlusApi;
        if (constraintAnchor != null && (hashSet = constraintAnchor.ColorUtilsCompanion) != null) {
            hashSet.remove(this);
            if (this.WakelockPlusApi.ColorUtilsCompanion.size() == 0) {
                this.WakelockPlusApi.ColorUtilsCompanion = null;
            }
        }
        this.ColorUtilsCompanion = null;
        this.WakelockPlusApi = null;
        this.IsEnabledMessageCompanion = 0;
        this.IsEnabledMessage = -1;
        this.FlutterError = false;
        this.ColorUtils = 0;
    }

    public final boolean FlutterError(ConstraintAnchor constraintAnchor, int i, int i2, boolean z) {
        if (constraintAnchor == null) {
            ColorUtilsCompanion();
            return true;
        }
        if (!z && !FlutterError(constraintAnchor)) {
            return false;
        }
        this.WakelockPlusApi = constraintAnchor;
        if (constraintAnchor.ColorUtilsCompanion == null) {
            constraintAnchor.ColorUtilsCompanion = new HashSet<>();
        }
        HashSet<ConstraintAnchor> hashSet = this.WakelockPlusApi.ColorUtilsCompanion;
        if (hashSet != null) {
            hashSet.add(this);
        }
        if (i > 0) {
            this.IsEnabledMessageCompanion = i;
        } else {
            this.IsEnabledMessageCompanion = 0;
        }
        this.IsEnabledMessage = i2;
        return true;
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.solver.widgets.ConstraintAnchor$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] IsEnabledMessage;

        static {
            int[] iArr = new int[Type.values().length];
            IsEnabledMessage = iArr;
            try {
                iArr[Type.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessage[Type.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IsEnabledMessage[Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                IsEnabledMessage[Type.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                IsEnabledMessage[Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                IsEnabledMessage[Type.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                IsEnabledMessage[Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                IsEnabledMessage[Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                IsEnabledMessage[Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.WakelockPlusApiCompanion.ICustomTabsCallback_Parcel);
        sb.append(Global.COLON);
        sb.append(this.ToggleMessage.toString());
        return sb.toString();
    }

    public final ConstraintAnchor IsEnabledMessageCompanion() {
        switch (AnonymousClass1.IsEnabledMessage[this.ToggleMessage.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.WakelockPlusApiCompanion.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
            case 3:
                return this.WakelockPlusApiCompanion.ITrustedWebActivityCallbackStubProxy;
            case 4:
                return this.WakelockPlusApiCompanion.ArtificialStackFrames;
            case 5:
                return this.WakelockPlusApiCompanion.MediaBrowserCompatMediaBrowserImpl;
            default:
                throw new AssertionError(this.ToggleMessage.name());
        }
    }

    public final int ColorUtils() {
        ConstraintAnchor constraintAnchor;
        if (this.WakelockPlusApiCompanion.MediaBrowserCompatMediaBrowserImplApi214 == 8) {
            return 0;
        }
        return (this.IsEnabledMessage < 0 || (constraintAnchor = this.WakelockPlusApi) == null || constraintAnchor.WakelockPlusApiCompanion.MediaBrowserCompatMediaBrowserImplApi214 != 8) ? this.IsEnabledMessageCompanion : this.IsEnabledMessage;
    }

    public final boolean FlutterError(ConstraintAnchor constraintAnchor) {
        if (constraintAnchor == null) {
            return false;
        }
        Type type = constraintAnchor.ToggleMessage;
        Type type2 = this.ToggleMessage;
        if (type == type2) {
            return type2 != Type.BASELINE || (constraintAnchor.WakelockPlusApiCompanion.WakelockPlusApi && this.WakelockPlusApiCompanion.WakelockPlusApi);
        }
        switch (AnonymousClass1.IsEnabledMessage[this.ToggleMessage.ordinal()]) {
            case 1:
                return (type == Type.BASELINE || type == Type.CENTER_X || type == Type.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z = type == Type.LEFT || type == Type.RIGHT;
                if (constraintAnchor.WakelockPlusApiCompanion instanceof Guideline) {
                    return z || type == Type.CENTER_X;
                }
                return z;
            case 4:
            case 5:
                boolean z2 = type == Type.TOP || type == Type.BOTTOM;
                if (constraintAnchor.WakelockPlusApiCompanion instanceof Guideline) {
                    return z2 || type == Type.CENTER_Y;
                }
                return z2;
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.ToggleMessage.name());
        }
    }
}

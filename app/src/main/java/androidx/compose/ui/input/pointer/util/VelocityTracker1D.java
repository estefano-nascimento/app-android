package androidx.compose.ui.input.pointer.util;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001 B\u001d\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u000e\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0012R\u0011\u0010\f\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0010\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0015\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e"}, d2 = {"Landroidx/compose/ui/input/pointer/util/VelocityTracker1D;", "", "", "p0", "Landroidx/compose/ui/input/pointer/util/VelocityTracker1D$Strategy;", "p1", "<init>", "(ZLandroidx/compose/ui/input/pointer/util/VelocityTracker1D$Strategy;)V", "", "", "p2", "", "ColorUtilsCompanion", "([F[FI)F", "IsEnabledMessageCompanion", "()F", "ColorUtils", "(F)F", "I", "Z", "FlutterError", "IsEnabledMessage", "[F", "ToggleMessage", "Messages_gKt", "", "Landroidx/compose/ui/input/pointer/util/DataPointAtTime;", "[Landroidx/compose/ui/input/pointer/util/DataPointAtTime;", "WakelockPlusApi", "WakelockPlusApiCompanion", "Landroidx/compose/ui/input/pointer/util/VelocityTracker1D$Strategy;", "ToggleMessageCompanion", "Strategy"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VelocityTracker1D {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final DataPointAtTime[] WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public int IsEnabledMessageCompanion;
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float[] ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final float[] ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final float[] IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Strategy ToggleMessageCompanion;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Landroidx/compose/ui/input/pointer/util/VelocityTracker1D$Strategy;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessageCompanion", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum Strategy {
        Lsq2,
        Impulse
    }

    private VelocityTracker1D(boolean z, Strategy strategy) {
        this.ColorUtilsCompanion = z;
        this.ToggleMessageCompanion = strategy;
        if (z && strategy.equals(Strategy.Lsq2)) {
            throw new IllegalStateException("Lsq2 not (yet) supported for differential axes");
        }
        int i = WhenMappings.$EnumSwitchMapping$0[strategy.ordinal()];
        int i2 = 2;
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = 3;
        }
        this.FlutterError = i2;
        this.WakelockPlusApi = new DataPointAtTime[20];
        this.ColorUtils = new float[20];
        this.IsEnabledMessage = new float[20];
        this.ToggleMessage = new float[3];
    }

    public /* synthetic */ VelocityTracker1D(boolean z, Strategy strategy, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? Strategy.Lsq2 : strategy);
    }

    private float IsEnabledMessageCompanion() {
        float fColorUtilsCompanion;
        float[] fArr = this.ColorUtils;
        float[] fArr2 = this.IsEnabledMessage;
        int i = this.IsEnabledMessageCompanion;
        DataPointAtTime dataPointAtTime = this.WakelockPlusApi[i];
        if (dataPointAtTime == null) {
            return 0.0f;
        }
        int i2 = 0;
        DataPointAtTime dataPointAtTime2 = dataPointAtTime;
        while (true) {
            DataPointAtTime dataPointAtTime3 = this.WakelockPlusApi[i];
            if (dataPointAtTime3 == null) {
                break;
            }
            float f = dataPointAtTime.ColorUtilsCompanion - dataPointAtTime3.ColorUtilsCompanion;
            float fAbs = Math.abs(dataPointAtTime3.ColorUtilsCompanion - dataPointAtTime2.ColorUtilsCompanion);
            if (f > 100.0f || fAbs > 40.0f) {
                break;
            }
            fArr[i2] = dataPointAtTime3.IsEnabledMessageCompanion;
            fArr2[i2] = -f;
            if (i == 0) {
                i = 20;
            }
            i--;
            i2++;
            if (i2 >= 20) {
                break;
            }
            dataPointAtTime2 = dataPointAtTime3;
        }
        if (i2 < this.FlutterError) {
            return 0.0f;
        }
        int i3 = WhenMappings.$EnumSwitchMapping$0[this.ToggleMessageCompanion.ordinal()];
        if (i3 == 1) {
            fColorUtilsCompanion = VelocityTrackerKt.ColorUtilsCompanion(fArr, fArr2, i2, this.ColorUtilsCompanion);
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            fColorUtilsCompanion = ColorUtilsCompanion(fArr, fArr2, i2);
        }
        return fColorUtilsCompanion * 1000.0f;
    }

    public final float ColorUtils(float p0) {
        if (p0 <= 0.0f) {
            StringBuilder sb = new StringBuilder("maximumVelocity should be a positive value. You specified=");
            sb.append(p0);
            throw new IllegalStateException(sb.toString().toString());
        }
        float fIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (fIsEnabledMessageCompanion == 0.0f) {
            return 0.0f;
        }
        if (fIsEnabledMessageCompanion > 0.0f) {
            return RangesKt.coerceAtMost(fIsEnabledMessageCompanion, p0);
        }
        return RangesKt.coerceAtLeast(fIsEnabledMessageCompanion, -p0);
    }

    private final float ColorUtilsCompanion(float[] p0, float[] p1, int p2) {
        try {
            return VelocityTrackerKt.ColorUtilsCompanion(p1, p0, p2, this.ToggleMessage)[1];
        } catch (IllegalArgumentException unused) {
            return 0.0f;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Strategy.values().length];
            try {
                iArr[Strategy.Impulse.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Strategy.Lsq2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public VelocityTracker1D() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }
}

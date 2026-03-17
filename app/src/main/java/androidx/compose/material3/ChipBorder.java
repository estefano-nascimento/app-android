package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(level = DeprecationLevel.WARNING, message = "Maintained for binary compatibility. Use the chipBorder functions instead")
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\u0003\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0016\u001a\u00020\u00058\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/ChipBorder;", "", "Landroidx/compose/ui/graphics/Color;", "p0", "p1", "Landroidx/compose/ui/unit/Dp;", "p2", "<init>", "(JJFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "Landroidx/compose/runtime/State;", "Landroidx/compose/foundation/BorderStroke;", "IsEnabledMessageCompanion", "(ZLandroidx/compose/runtime/Composer;)Landroidx/compose/runtime/State;", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "FlutterError", "J", "IsEnabledMessage", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ChipBorder {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final long FlutterError;
    private final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final long IsEnabledMessage;

    private ChipBorder(long j, long j2, float f) {
        this.IsEnabledMessage = j;
        this.FlutterError = j2;
        this.ColorUtilsCompanion = f;
    }

    public final State<BorderStroke> IsEnabledMessageCompanion(boolean z, Composer composer) {
        composer.IsEnabledMessage(1899621712);
        State<BorderStroke> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(BorderStrokeKt.IsEnabledMessageCompanion(this.ColorUtilsCompanion, z ? this.IsEnabledMessage : this.FlutterError), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || !(p0 instanceof ChipBorder)) {
            return false;
        }
        ChipBorder chipBorder = (ChipBorder) p0;
        return Color.ColorUtils(this.IsEnabledMessage, chipBorder.IsEnabledMessage) && Color.ColorUtils(this.FlutterError, chipBorder.FlutterError) && Dp.ColorUtils(this.ColorUtilsCompanion, chipBorder.ColorUtilsCompanion);
    }

    public final int hashCode() {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessage);
        return (((iWakelockPlusApiCompanionExternalSyntheticLambda0 * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.FlutterError)) * 31) + Dp.IsEnabledMessage(this.ColorUtilsCompanion);
    }

    public /* synthetic */ ChipBorder(long j, long j2, float f, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, f);
    }
}

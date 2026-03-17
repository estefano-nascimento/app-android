package androidx.compose.foundation;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0019\u001a\u00020\u00028\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/OverscrollConfiguration;", "", "Landroidx/compose/ui/graphics/Color;", "p0", "Landroidx/compose/foundation/layout/PaddingValues;", "p1", "<init>", "(JLandroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Landroidx/compose/foundation/layout/PaddingValues;", "ColorUtils", "()Landroidx/compose/foundation/layout/PaddingValues;", "IsEnabledMessage", "J", "ColorUtilsCompanion", "()J", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OverscrollConfiguration {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final PaddingValues IsEnabledMessage;

    private OverscrollConfiguration(long j, PaddingValues paddingValues) {
        this.IsEnabledMessageCompanion = j;
        this.IsEnabledMessage = paddingValues;
    }

    public /* synthetic */ OverscrollConfiguration(long j, PaddingValues paddingValues, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? ColorKt.IsEnabledMessageCompanion(4284900966L) : j, (i & 2) != 0 ? PaddingKt.IsEnabledMessage(0.0f, 0.0f, 3) : paddingValues, null);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), p0 != null ? p0.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(p0, "");
        OverscrollConfiguration overscrollConfiguration = (OverscrollConfiguration) p0;
        return Color.ColorUtils(this.IsEnabledMessageCompanion, overscrollConfiguration.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.IsEnabledMessage, overscrollConfiguration.IsEnabledMessage);
    }

    public final int hashCode() {
        return (Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessageCompanion) * 31) + this.IsEnabledMessage.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverscrollConfiguration(glowColor=");
        sb.append((Object) Color.WakelockPlusApiCompanioncodec2(this.IsEnabledMessageCompanion));
        sb.append(", drawPadding=");
        sb.append(this.IsEnabledMessage);
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final long getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final PaddingValues getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    public /* synthetic */ OverscrollConfiguration(long j, PaddingValues paddingValues, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, paddingValues);
    }
}

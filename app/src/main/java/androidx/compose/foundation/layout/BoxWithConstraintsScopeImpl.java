package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001c\u0010\u0015\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0014H\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0014\u0010\u0017\u001a\u00020\u0013*\u00020\u0013H\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0019\u001a\u00020\u00058\u0017X\u0096\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0015\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001d\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/layout/BoxWithConstraintsScopeImpl;", "Landroidx/compose/foundation/layout/BoxWithConstraintsScope;", "Landroidx/compose/foundation/layout/BoxScope;", "Landroidx/compose/ui/unit/Density;", "p0", "Landroidx/compose/ui/unit/Constraints;", "p1", "<init>", "(Landroidx/compose/ui/unit/Density;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/Alignment;", "ColorUtils", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;)Landroidx/compose/ui/Modifier;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "FlutterError", "J", "ColorUtilsCompanion", "()J", "Landroidx/compose/ui/unit/Density;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class BoxWithConstraintsScopeImpl implements BoxWithConstraintsScope, BoxScope {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Density ColorUtils;
    private final long FlutterError;
    private final /* synthetic */ BoxScopeInstance IsEnabledMessageCompanion;

    private BoxWithConstraintsScopeImpl(Density density, long j) {
        this.ColorUtils = density;
        this.FlutterError = j;
        this.IsEnabledMessageCompanion = BoxScopeInstance.INSTANCE;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BoxWithConstraintsScopeImpl(ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(", FlutterError=");
        sb.append((Object) Constraints.ArtificialStackFrames(this.FlutterError));
        sb.append(')');
        return sb.toString();
    }

    @Override // androidx.compose.foundation.layout.BoxScope
    public final Modifier IsEnabledMessageCompanion(Modifier modifier) {
        return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(modifier);
    }

    public final int hashCode() {
        return (this.ColorUtils.hashCode() * 31) + Constraints.WakelockPlusApiCodec(this.FlutterError);
    }

    @Override // androidx.compose.foundation.layout.BoxWithConstraintsScope
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final long getFlutterError() {
        return this.FlutterError;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof BoxWithConstraintsScopeImpl)) {
            return false;
        }
        BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl = (BoxWithConstraintsScopeImpl) p0;
        return Intrinsics.areEqual(this.ColorUtils, boxWithConstraintsScopeImpl.ColorUtils) && Constraints.IsEnabledMessage(this.FlutterError, boxWithConstraintsScopeImpl.FlutterError);
    }

    @Override // androidx.compose.foundation.layout.BoxScope
    public final Modifier ColorUtils(Modifier modifier, Alignment alignment) {
        return this.IsEnabledMessageCompanion.ColorUtils(modifier, alignment);
    }

    public /* synthetic */ BoxWithConstraintsScopeImpl(Density density, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(density, j);
    }
}

package androidx.compose.ui.platform;

import android.view.ViewParent;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.unit.Velocity;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.ViewParentCompat;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\u0003\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\bJ*\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0003\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u000eJ\"\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u000fR\u0014\u0010\f\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/platform/NestedScrollInteropConnection;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "", "ColorUtils", "()V", "Landroidx/compose/ui/unit/Velocity;", "p0", "p1", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "p2", "ColorUtilsCompanion", "(JJI)J", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(JI)J", "", "IsEnabledMessageCompanion", "[I", "Landroidx/core/view/NestedScrollingChildHelper;", "FlutterError", "Landroidx/core/view/NestedScrollingChildHelper;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class NestedScrollInteropConnection implements NestedScrollConnection {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final NestedScrollingChildHelper ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int[] ColorUtilsCompanion;

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long ColorUtils(long p0, int p1) {
        if (this.ColorUtils.IsEnabledMessage(NestedScrollInteropConnectionKt.FlutterError(p0), NestedScrollInteropConnectionKt.ColorUtils(p1))) {
            ArraysKt.fill$default(this.ColorUtilsCompanion, 0, 0, 0, 6, (Object) null);
            this.ColorUtils.IsEnabledMessage(NestedScrollInteropConnectionKt.FlutterError(Offset.ToggleMessage(p0)), NestedScrollInteropConnectionKt.FlutterError(Offset.Messages_gKt(p0)), this.ColorUtilsCompanion, null, NestedScrollInteropConnectionKt.ColorUtils(p1));
            return NestedScrollInteropConnectionKt.IsEnabledMessageCompanion(this.ColorUtilsCompanion, p0);
        }
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        return Offset.Companion.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long ColorUtilsCompanion(long p0, long p1, int p2) {
        if (this.ColorUtils.IsEnabledMessage(NestedScrollInteropConnectionKt.FlutterError(p1), NestedScrollInteropConnectionKt.ColorUtils(p2))) {
            ArraysKt.fill$default(this.ColorUtilsCompanion, 0, 0, 0, 6, (Object) null);
            this.ColorUtils.IsEnabledMessageCompanion(NestedScrollInteropConnectionKt.FlutterError(Offset.ToggleMessage(p0)), NestedScrollInteropConnectionKt.FlutterError(Offset.Messages_gKt(p0)), NestedScrollInteropConnectionKt.FlutterError(Offset.ToggleMessage(p1)), NestedScrollInteropConnectionKt.FlutterError(Offset.Messages_gKt(p1)), null, NestedScrollInteropConnectionKt.ColorUtils(p2), this.ColorUtilsCompanion);
            return NestedScrollInteropConnectionKt.IsEnabledMessageCompanion(this.ColorUtilsCompanion, p1);
        }
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        return Offset.Companion.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final Object ColorUtils(long j, Continuation<? super Velocity> continuation) {
        if (!this.ColorUtils.IsEnabledMessage(NestedScrollInteropConnectionKt.IsEnabledMessage(Velocity.IsEnabledMessageCompanion(j)), NestedScrollInteropConnectionKt.IsEnabledMessage(Velocity.IsEnabledMessage(j)))) {
            Velocity.Companion companion = Velocity.INSTANCE;
            j = Velocity.Companion.FlutterError();
        }
        ColorUtils();
        return Velocity.FlutterError(j);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final Object ColorUtils(long j, long j2, Continuation<? super Velocity> continuation) {
        if (!this.ColorUtils.ColorUtils(NestedScrollInteropConnectionKt.IsEnabledMessage(Velocity.IsEnabledMessageCompanion(j2)), NestedScrollInteropConnectionKt.IsEnabledMessage(Velocity.IsEnabledMessage(j2)), true)) {
            Velocity.Companion companion = Velocity.INSTANCE;
            j2 = Velocity.Companion.FlutterError();
        }
        ColorUtils();
        return Velocity.FlutterError(j2);
    }

    private final void ColorUtils() {
        NestedScrollingChildHelper nestedScrollingChildHelper;
        ViewParent viewParent;
        NestedScrollingChildHelper nestedScrollingChildHelper2;
        ViewParent viewParent2;
        if (this.ColorUtils.ColorUtils != null && (viewParent2 = (nestedScrollingChildHelper2 = this.ColorUtils).ColorUtils) != null) {
            ViewParentCompat.ColorUtilsCompanion(viewParent2, nestedScrollingChildHelper2.IsEnabledMessageCompanion, 0);
            nestedScrollingChildHelper2.ColorUtils = null;
        }
        if (this.ColorUtils.IsEnabledMessage == null || (viewParent = (nestedScrollingChildHelper = this.ColorUtils).IsEnabledMessage) == null) {
            return;
        }
        ViewParentCompat.ColorUtilsCompanion(viewParent, nestedScrollingChildHelper.IsEnabledMessageCompanion, 1);
        nestedScrollingChildHelper.IsEnabledMessage = null;
    }
}

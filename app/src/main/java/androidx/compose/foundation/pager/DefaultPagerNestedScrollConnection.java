package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.unit.Velocity;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ*\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\"\u0010\t\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0010R\u0011\u0010\t\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u0011\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/pager/DefaultPagerNestedScrollConnection;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Landroidx/compose/foundation/pager/PagerState;", "p0", "Landroidx/compose/foundation/gestures/Orientation;", "p1", "<init>", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/gestures/Orientation;)V", "Landroidx/compose/ui/unit/Velocity;", "ColorUtils", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "p2", "ColorUtilsCompanion", "(JJI)J", "(JI)J", "Landroidx/compose/foundation/gestures/Orientation;", "Landroidx/compose/foundation/pager/PagerState;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DefaultPagerNestedScrollConnection implements NestedScrollConnection {
    private final Orientation ColorUtils;
    private final PagerState ColorUtilsCompanion;

    public DefaultPagerNestedScrollConnection(PagerState pagerState, Orientation orientation) {
        this.ColorUtilsCompanion = pagerState;
        this.ColorUtils = orientation;
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long ColorUtils(long p0, int p1) {
        NestedScrollSource.Companion companion = NestedScrollSource.INSTANCE;
        if (!NestedScrollSource.FlutterError(p1, NestedScrollSource.Companion.ColorUtilsCompanion()) || Math.abs(this.ColorUtilsCompanion.Messages_gKt.ColorUtils()) <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            Offset.Companion companion2 = Offset.ColorUtilsCompanion;
            return Offset.Companion.IsEnabledMessageCompanion();
        }
        float fColorUtils = this.ColorUtilsCompanion.Messages_gKt.ColorUtils() * this.ColorUtilsCompanion.WakelockPlusApi.getIsEnabledMessage().getWakelockPlusApiCompanioncodec2();
        float wakelockPlusApiCompanioncodec2 = ((this.ColorUtilsCompanion.WakelockPlusApi.getIsEnabledMessage().getWakelockPlusApiCompanioncodec2() + this.ColorUtilsCompanion.WakelockPlusApi.getIsEnabledMessage().getWakelockPlusApiCompanionExternalSyntheticLambda1()) * (-Math.signum(this.ColorUtilsCompanion.Messages_gKt.ColorUtils()))) + fColorUtils;
        if (this.ColorUtilsCompanion.Messages_gKt.ColorUtils() > 0.0f) {
            wakelockPlusApiCompanioncodec2 = fColorUtils;
            fColorUtils = wakelockPlusApiCompanioncodec2;
        }
        float fMessages_gKt = -this.ColorUtilsCompanion.WakelockPlusApiCompanion.IsEnabledMessage(-RangesKt.coerceIn(this.ColorUtils == Orientation.Horizontal ? Offset.ToggleMessage(p0) : Offset.Messages_gKt(p0), fColorUtils, wakelockPlusApiCompanioncodec2));
        float fToggleMessage = this.ColorUtils == Orientation.Horizontal ? fMessages_gKt : Offset.ToggleMessage(p0);
        if (this.ColorUtils != Orientation.Vertical) {
            fMessages_gKt = Offset.Messages_gKt(p0);
        }
        return Offset.IsEnabledMessageCompanion(fToggleMessage, fMessages_gKt);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long ColorUtilsCompanion(long p0, long p1, int p2) {
        NestedScrollSource.Companion companion = NestedScrollSource.INSTANCE;
        if (NestedScrollSource.FlutterError(p2, NestedScrollSource.Companion.FlutterError())) {
            Offset.Companion companion2 = Offset.ColorUtilsCompanion;
            if (!Offset.FlutterError(p1, Offset.Companion.IsEnabledMessageCompanion())) {
                throw new CancellationException();
            }
        }
        Offset.Companion companion3 = Offset.ColorUtilsCompanion;
        return Offset.Companion.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final Object ColorUtils(long j, long j2, Continuation<? super Velocity> continuation) {
        long jColorUtils;
        if (this.ColorUtils == Orientation.Vertical) {
            jColorUtils = Velocity.ColorUtils(j2, 0.0f, 0.0f, 2);
        } else {
            jColorUtils = Velocity.ColorUtils(j2, 0.0f, 0.0f, 1);
        }
        return Velocity.FlutterError(jColorUtils);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final /* synthetic */ Object ColorUtils(long j, Continuation continuation) {
        return NestedScrollConnection.CC.ColorUtilsCompanion();
    }
}

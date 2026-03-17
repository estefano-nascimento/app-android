package androidx.compose.material3.pulltorefresh;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\r\u0010\u000eR+\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028C@CX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R+\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u000b\u0010\u0019R+\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048A@AX\u0081\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u000b\u0010\u0018\"\u0004\b\r\u0010\u0019R\u0014\u0010\u000f\u001a\u00020\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0012R\u0016\u0010\r\u001a\u00020\u001a8\u0016@\u0016X\u0097\f¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u001a\u0010\u0017\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u0013\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0018R\u0014\u0010\u0011\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material3/pulltorefresh/PullToRefreshStateImpl;", "Landroidx/compose/material3/pulltorefresh/PullToRefreshState;", "", "p0", "", "p1", "Lkotlin/Function0;", "p2", "<init>", "(ZFLkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/geometry/Offset;", "IsEnabledMessageCompanion", "(J)J", "ColorUtilsCompanion", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlutterError", "Landroidx/compose/runtime/MutableState;", "WakelockPlusApi", "()Z", "ColorUtils", "(Z)V", "IsEnabledMessage", "Landroidx/compose/runtime/MutableFloatState;", "WakelockPlusApiCompanion", "()F", "(F)V", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", CoreConstants.Wrapper.Type.FLUTTER, "Messages_gKt", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PullToRefreshStateImpl implements PullToRefreshState {
    public NestedScrollConnection ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableState IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final float WakelockPlusApiCompanion;
    private final MutableFloatState ColorUtils = PrimitiveSnapshotStateKt.ColorUtils(0.0f);
    private final MutableFloatState IsEnabledMessage = PrimitiveSnapshotStateKt.ColorUtils(0.0f);

    public PullToRefreshStateImpl(boolean z, float f, Function0<Boolean> function0) {
        this.WakelockPlusApiCompanion = f;
        this.ColorUtilsCompanion = new PullToRefreshStateImpl$nestedScrollConnection$1(function0, this);
        this.IsEnabledMessageCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.valueOf(z), null, 2, null);
    }

    @Override // androidx.compose.material3.pulltorefresh.PullToRefreshState
    public final float ColorUtilsCompanion() {
        return WakelockPlusApiCompanion();
    }

    @Override // androidx.compose.material3.pulltorefresh.PullToRefreshState
    public final boolean IsEnabledMessage() {
        return WakelockPlusApi();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtilsCompanion(float r9, kotlin.coroutines.Continuation<? super java.lang.Float> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$onRelease$1
            if (r0 == 0) goto L14
            r0 = r10
            androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$onRelease$1 r0 = (androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$onRelease$1) r0
            int r1 = r0.ColorUtilsCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.ColorUtilsCompanion
            int r10 = r10 + r2
            r0.ColorUtilsCompanion = r10
            goto L19
        L14:
            androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$onRelease$1 r0 = new androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$onRelease$1
            r0.<init>(r8, r10)
        L19:
            r5 = r0
            java.lang.Object r10 = r5.IsEnabledMessageCompanion
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.ColorUtilsCompanion
            r2 = 1
            r7 = 0
            if (r1 == 0) goto L3a
            if (r1 != r2) goto L32
            float r9 = r5.IsEnabledMessage
            java.lang.Object r0 = r5.ColorUtils
            androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl r0 = (androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl) r0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L89
        L32:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3a:
            kotlin.ResultKt.throwOnFailure(r10)
            boolean r10 = r8.WakelockPlusApi()
            if (r10 == 0) goto L48
            java.lang.Float r9 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r7)
            return r9
        L48:
            float r10 = r8.IsEnabledMessageCompanion()
            r1 = 1056964608(0x3f000000, float:0.5)
            float r10 = r10 * r1
            float r1 = r8.getWakelockPlusApiCompanion()
            int r10 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r10 <= 0) goto L62
            r8.ColorUtils(r2)
            float r10 = r8.getWakelockPlusApiCompanion()
            r8.IsEnabledMessageCompanion(r10)
            goto L88
        L62:
            r5.ColorUtils = r8
            r5.IsEnabledMessage = r9
            r5.ColorUtilsCompanion = r2
            float r1 = r8.WakelockPlusApiCompanion()
            r2 = 0
            r3 = 0
            androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$animateTo$2 r10 = new androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$animateTo$2
            r10.<init>()
            r4 = r10
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r6 = 12
            java.lang.Object r10 = androidx.compose.animation.core.SuspendAnimationKt.IsEnabledMessage(r1, r2, r3, r4, r5, r6)
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r10 != r1) goto L83
            goto L85
        L83:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
        L85:
            if (r10 != r0) goto L88
            return r0
        L88:
            r0 = r8
        L89:
            float r10 = r0.IsEnabledMessageCompanion()
            int r10 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r10 != 0) goto L92
            goto L97
        L92:
            int r10 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r10 < 0) goto L97
            goto L98
        L97:
            r9 = r7
        L98:
            r0.ColorUtilsCompanion(r7)
            java.lang.Float r9 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl.ColorUtilsCompanion(float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final float IsEnabledMessageCompanion() {
        return this.ColorUtils.IsEnabledMessageCompanion();
    }

    private final float WakelockPlusApiCompanion() {
        return this.IsEnabledMessage.IsEnabledMessageCompanion();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean WakelockPlusApi() {
        return ((Boolean) this.IsEnabledMessageCompanion.getIsEnabledMessage()).booleanValue();
    }

    public final void ColorUtilsCompanion(float f) {
        this.ColorUtils.IsEnabledMessage(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void IsEnabledMessageCompanion(float f) {
        this.IsEnabledMessage.IsEnabledMessage(f);
    }

    private final void ColorUtils(boolean z) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(Boolean.valueOf(z));
    }

    public final long IsEnabledMessageCompanion(long p0) {
        float fIsEnabledMessageCompanion;
        float wakelockPlusApiCompanion;
        if (WakelockPlusApi()) {
            fIsEnabledMessageCompanion = 0.0f;
        } else {
            float fCoerceAtLeast = RangesKt.coerceAtLeast(IsEnabledMessageCompanion() + Offset.Messages_gKt(p0), 0.0f);
            fIsEnabledMessageCompanion = fCoerceAtLeast - IsEnabledMessageCompanion();
            ColorUtilsCompanion(fCoerceAtLeast);
            if (IsEnabledMessageCompanion() * 0.5f > getWakelockPlusApiCompanion()) {
                float fCoerceIn = RangesKt.coerceIn(Math.abs((IsEnabledMessageCompanion() * 0.5f) / getWakelockPlusApiCompanion()) - 1.0f, 0.0f, 2.0f);
                wakelockPlusApiCompanion = getWakelockPlusApiCompanion() + (getWakelockPlusApiCompanion() * (fCoerceIn - (((float) Math.pow(fCoerceIn, 2.0d)) / 4.0f)));
            } else {
                wakelockPlusApiCompanion = IsEnabledMessageCompanion() * 0.5f;
            }
            IsEnabledMessageCompanion(wakelockPlusApiCompanion);
        }
        return OffsetKt.ColorUtils(0.0f, fIsEnabledMessageCompanion);
    }

    @Override // androidx.compose.material3.pulltorefresh.PullToRefreshState
    public final float FlutterError() {
        return (IsEnabledMessageCompanion() * 0.5f) / getWakelockPlusApiCompanion();
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final float getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }
}

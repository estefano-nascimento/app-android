package androidx.compose.foundation.gestures;

import androidx.compose.ui.unit.Density;
import kotlin.Metadata;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\u000e\u001a\u00020\r*\u00020\fH\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r*\u00020\u0010H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f*\u00020\u0010H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\t\u001a\u00020\f*\u00020\u0015H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0016J\u0017\u0010\u0011\u001a\u00020\f*\u00020\rH\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u0007\u001a\u00020\u0015*\u00020\fH\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0016J\u0017\u0010\u000e\u001a\u00020\u0015*\u00020\u0010H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u0014J\u0017\u0010\u001c\u001a\u00020\u0018*\u00020\u0019H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u0010*\u00020\fH\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u000b\u001a\u00020\u0010*\u00020\u0015H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\u001eR\u0014\u0010\u000e\u001a\u00020\u00158\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u001fR\u0014\u0010\u001d\u001a\u00020\u00158\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\t\u0010\u001fR\u0016\u0010\u0007\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010 R\u0016\u0010\t\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\t\u0010 R\u0014\u0010\u000b\u001a\u00020!8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/gestures/PressGestureScopeImpl;", "Landroidx/compose/foundation/gestures/PressGestureScope;", "Landroidx/compose/ui/unit/Density;", "p0", "<init>", "(Landroidx/compose/ui/unit/Density;)V", "", "IsEnabledMessageCompanion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ColorUtilsCompanion", "", "IsEnabledMessage", "Landroidx/compose/ui/unit/Dp;", "", "ColorUtils", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "a_", "(J)I", "b_", "(J)F", "", "(F)F", "(I)F", "Landroidx/compose/ui/geometry/Size;", "Landroidx/compose/ui/unit/DpSize;", "c_", "(J)J", "d_", "FlutterError", "(F)J", "()F", "Z", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/sync/Mutex;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class PressGestureScopeImpl implements PressGestureScope, Density {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    boolean IsEnabledMessageCompanion;
    boolean ColorUtilsCompanion;
    private final /* synthetic */ Density IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final Mutex IsEnabledMessage = MutexKt.ColorUtilsCompanion(false);

    public PressGestureScopeImpl(Density density) {
        this.IsEnabledMessage = density;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtilsCompanion(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.foundation.gestures.PressGestureScopeImpl$reset$1
            if (r0 == 0) goto L14
            r0 = r5
            androidx.compose.foundation.gestures.PressGestureScopeImpl$reset$1 r0 = (androidx.compose.foundation.gestures.PressGestureScopeImpl$reset$1) r0
            int r1 = r0.ColorUtils
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.ColorUtils
            int r5 = r5 + r2
            r0.ColorUtils = r5
            goto L19
        L14:
            androidx.compose.foundation.gestures.PressGestureScopeImpl$reset$1 r0 = new androidx.compose.foundation.gestures.PressGestureScopeImpl$reset$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.ColorUtilsCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtils
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.IsEnabledMessageCompanion
            androidx.compose.foundation.gestures.PressGestureScopeImpl r0 = (androidx.compose.foundation.gestures.PressGestureScopeImpl) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L47
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.sync.Mutex r5 = r4.IsEnabledMessage
            r0.IsEnabledMessageCompanion = r4
            r0.ColorUtils = r3
            java.lang.Object r5 = kotlinx.coroutines.sync.Mutex.DefaultImpls.IsEnabledMessage(r5, r0)
            if (r5 != r1) goto L46
            return r1
        L46:
            r0 = r4
        L47:
            r5 = 0
            r0.ColorUtilsCompanion = r5
            r0.IsEnabledMessageCompanion = r5
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.PressGestureScopeImpl.ColorUtilsCompanion(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.compose.foundation.gestures.PressGestureScope
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessageCompanion(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.foundation.gestures.PressGestureScopeImpl$awaitRelease$1
            if (r0 == 0) goto L14
            r0 = r5
            androidx.compose.foundation.gestures.PressGestureScopeImpl$awaitRelease$1 r0 = (androidx.compose.foundation.gestures.PressGestureScopeImpl$awaitRelease$1) r0
            int r1 = r0.ColorUtils
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.ColorUtils
            int r5 = r5 + r2
            r0.ColorUtils = r5
            goto L19
        L14:
            androidx.compose.foundation.gestures.PressGestureScopeImpl$awaitRelease$1 r0 = new androidx.compose.foundation.gestures.PressGestureScopeImpl$awaitRelease$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.FlutterError
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtils
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3e
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.ColorUtils = r3
            java.lang.Object r5 = r4.IsEnabledMessage(r0)
            if (r5 != r1) goto L3e
            return r1
        L3e:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L49
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L49:
            androidx.compose.foundation.gestures.GestureCancellationException r5 = new androidx.compose.foundation.gestures.GestureCancellationException
            java.lang.String r0 = "The press gesture was canceled."
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.PressGestureScopeImpl.IsEnabledMessageCompanion(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.compose.foundation.gestures.PressGestureScope
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessage(kotlin.coroutines.Continuation<? super java.lang.Boolean> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.foundation.gestures.PressGestureScopeImpl$tryAwaitRelease$1
            if (r0 == 0) goto L14
            r0 = r5
            androidx.compose.foundation.gestures.PressGestureScopeImpl$tryAwaitRelease$1 r0 = (androidx.compose.foundation.gestures.PressGestureScopeImpl$tryAwaitRelease$1) r0
            int r1 = r0.FlutterError
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.FlutterError
            int r5 = r5 + r2
            r0.FlutterError = r5
            goto L19
        L14:
            androidx.compose.foundation.gestures.PressGestureScopeImpl$tryAwaitRelease$1 r0 = new androidx.compose.foundation.gestures.PressGestureScopeImpl$tryAwaitRelease$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.ColorUtils
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.FlutterError
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.IsEnabledMessage
            androidx.compose.foundation.gestures.PressGestureScopeImpl r0 = (androidx.compose.foundation.gestures.PressGestureScopeImpl) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L4f
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r5 = r4.ColorUtilsCompanion
            if (r5 != 0) goto L55
            boolean r5 = r4.IsEnabledMessageCompanion
            if (r5 != 0) goto L55
            kotlinx.coroutines.sync.Mutex r5 = r4.IsEnabledMessage
            r0.IsEnabledMessage = r4
            r0.FlutterError = r3
            java.lang.Object r5 = kotlinx.coroutines.sync.Mutex.DefaultImpls.IsEnabledMessage(r5, r0)
            if (r5 != r1) goto L4e
            return r1
        L4e:
            r0 = r4
        L4f:
            kotlinx.coroutines.sync.Mutex r5 = r0.IsEnabledMessage
            kotlinx.coroutines.sync.Mutex.DefaultImpls.IsEnabledMessageCompanion(r5)
            goto L56
        L55:
            r0 = r4
        L56:
            boolean r5 = r0.ColorUtilsCompanion
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.PressGestureScopeImpl.IsEnabledMessage(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.ui.unit.Density
    public final long IsEnabledMessage(float f) {
        return this.IsEnabledMessage.IsEnabledMessage(f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final long FlutterError(float f) {
        return this.IsEnabledMessage.FlutterError(f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final long d_(long j) {
        return this.IsEnabledMessage.d_(j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float IsEnabledMessageCompanion(float f) {
        return this.IsEnabledMessage.IsEnabledMessageCompanion(f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float ColorUtils(long j) {
        return this.IsEnabledMessage.ColorUtils(j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final long c_(long j) {
        return this.IsEnabledMessage.c_(j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float a_(int i) {
        return this.IsEnabledMessage.a_(i);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float ColorUtilsCompanion(float f) {
        return this.IsEnabledMessage.ColorUtilsCompanion(f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final float b_(long j) {
        return this.IsEnabledMessage.b_(j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final int ColorUtils(float f) {
        return this.IsEnabledMessage.ColorUtils(f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final int a_(long j) {
        return this.IsEnabledMessage.a_(j);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    public final float getFlutterError() {
        return this.IsEnabledMessage.getFlutterError();
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: ColorUtils */
    public final float getIsEnabledMessageCompanion() {
        return this.IsEnabledMessage.getIsEnabledMessageCompanion();
    }
}

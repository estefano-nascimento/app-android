package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bR/\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\t8G@CX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0007\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00108\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011"}, d2 = {"Landroidx/compose/material3/SnackbarHostState;", "", "<init>", "()V", "Landroidx/compose/material3/SnackbarVisuals;", "p0", "Landroidx/compose/material3/SnackbarResult;", "ColorUtilsCompanion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/material3/SnackbarData;", "FlutterError", "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/material3/SnackbarData;", "IsEnabledMessage", "(Landroidx/compose/material3/SnackbarData;)V", "IsEnabledMessageCompanion", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/sync/Mutex;", "SnackbarDataImpl", "SnackbarVisualsImpl"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SnackbarHostState {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Mutex ColorUtilsCompanion = MutexKt.IsEnabledMessageCompanion();

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableState IsEnabledMessageCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);

    public final SnackbarData ColorUtilsCompanion() {
        return (SnackbarData) this.IsEnabledMessageCompanion.getIsEnabledMessage();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtilsCompanion(kotlin.coroutines.Continuation<? super androidx.compose.material3.SnackbarResult> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof androidx.compose.material3.SnackbarHostState$showSnackbar$2
            if (r0 == 0) goto L14
            r0 = r9
            androidx.compose.material3.SnackbarHostState$showSnackbar$2 r0 = (androidx.compose.material3.SnackbarHostState$showSnackbar$2) r0
            int r1 = r0.ColorUtilsCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.ColorUtilsCompanion
            int r9 = r9 + r2
            r0.ColorUtilsCompanion = r9
            goto L19
        L14:
            androidx.compose.material3.SnackbarHostState$showSnackbar$2 r0 = new androidx.compose.material3.SnackbarHostState$showSnackbar$2
            r0.<init>(r8, r9)
        L19:
            java.lang.Object r9 = r0.ToggleMessage
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtilsCompanion
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L5b
            if (r2 == r4) goto L4a
            if (r2 != r3) goto L42
            java.lang.Object r1 = r0.IsEnabledMessage
            androidx.compose.material3.SnackbarHostState$showSnackbar$2 r1 = (androidx.compose.material3.SnackbarHostState$showSnackbar$2) r1
            java.lang.Object r1 = r0.ColorUtils
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            java.lang.Object r2 = r0.FlutterError
            androidx.compose.material3.SnackbarVisuals r2 = (androidx.compose.material3.SnackbarVisuals) r2
            java.lang.Object r0 = r0.IsEnabledMessageCompanion
            androidx.compose.material3.SnackbarHostState r0 = (androidx.compose.material3.SnackbarHostState) r0
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L3f
            goto Lac
        L3f:
            r9 = move-exception
            goto Lb7
        L42:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L4a:
            java.lang.Object r2 = r0.ColorUtils
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            java.lang.Object r6 = r0.FlutterError
            androidx.compose.material3.SnackbarVisuals r6 = (androidx.compose.material3.SnackbarVisuals) r6
            java.lang.Object r7 = r0.IsEnabledMessageCompanion
            androidx.compose.material3.SnackbarHostState r7 = (androidx.compose.material3.SnackbarHostState) r7
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r2
            goto L71
        L5b:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.sync.Mutex r9 = r8.ColorUtilsCompanion
            r0.IsEnabledMessageCompanion = r8
            r0.FlutterError = r5
            r0.ColorUtils = r9
            r0.ColorUtilsCompanion = r4
            java.lang.Object r2 = r9.ColorUtils(r5, r0)
            if (r2 != r1) goto L6f
            return r1
        L6f:
            r7 = r8
            r6 = r5
        L71:
            r0.IsEnabledMessageCompanion = r7     // Catch: java.lang.Throwable -> Lb3
            r0.FlutterError = r6     // Catch: java.lang.Throwable -> Lb3
            r0.ColorUtils = r9     // Catch: java.lang.Throwable -> Lb3
            r0.IsEnabledMessage = r0     // Catch: java.lang.Throwable -> Lb3
            r0.ColorUtilsCompanion = r3     // Catch: java.lang.Throwable -> Lb3
            r2 = r0
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2     // Catch: java.lang.Throwable -> Lb3
            kotlinx.coroutines.CancellableContinuationImpl r3 = new kotlinx.coroutines.CancellableContinuationImpl     // Catch: java.lang.Throwable -> Lb3
            kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r2)     // Catch: java.lang.Throwable -> Lb3
            r3.<init>(r2, r4)     // Catch: java.lang.Throwable -> Lb3
            r3.WakelockPlusApi()     // Catch: java.lang.Throwable -> Lb3
            r2 = r3
            kotlinx.coroutines.CancellableContinuation r2 = (kotlinx.coroutines.CancellableContinuation) r2     // Catch: java.lang.Throwable -> Lb3
            androidx.compose.material3.SnackbarHostState$SnackbarDataImpl r4 = new androidx.compose.material3.SnackbarHostState$SnackbarDataImpl     // Catch: java.lang.Throwable -> Lb3
            r4.<init>(r6, r2)     // Catch: java.lang.Throwable -> Lb3
            androidx.compose.material3.SnackbarData r4 = (androidx.compose.material3.SnackbarData) r4     // Catch: java.lang.Throwable -> Lb3
            r7.IsEnabledMessage(r4)     // Catch: java.lang.Throwable -> Lb3
            java.lang.Object r2 = r3.ToggleMessageCompanion()     // Catch: java.lang.Throwable -> Lb3
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()     // Catch: java.lang.Throwable -> Lb3
            if (r2 != r3) goto La6
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0     // Catch: java.lang.Throwable -> Lb3
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)     // Catch: java.lang.Throwable -> Lb3
        La6:
            if (r2 != r1) goto La9
            return r1
        La9:
            r1 = r9
            r9 = r2
            r0 = r7
        Lac:
            r0.IsEnabledMessage(r5)     // Catch: java.lang.Throwable -> Lbb
            r1.ColorUtils(r5)
            return r9
        Lb3:
            r0 = move-exception
            r1 = r9
            r9 = r0
            r0 = r7
        Lb7:
            r0.IsEnabledMessage(r5)     // Catch: java.lang.Throwable -> Lbb
            throw r9     // Catch: java.lang.Throwable -> Lbb
        Lbb:
            r9 = move-exception
            r1.ColorUtils(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SnackbarHostState.ColorUtilsCompanion(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u00108\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\n8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016"}, d2 = {"Landroidx/compose/material3/SnackbarHostState$SnackbarVisualsImpl;", "Landroidx/compose/material3/SnackbarVisuals;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "ColorUtilsCompanion", "Ljava/lang/String;", "ColorUtils", "()Ljava/lang/String;", "FlutterError", "Landroidx/compose/material3/SnackbarDuration;", "Landroidx/compose/material3/SnackbarDuration;", "()Landroidx/compose/material3/SnackbarDuration;", "IsEnabledMessageCompanion", "IsEnabledMessage", "Z", "()Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class SnackbarVisualsImpl implements SnackbarVisuals {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final SnackbarDuration IsEnabledMessageCompanion;
        private final boolean IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (p0 == null || getClass() != p0.getClass()) {
                return false;
            }
            SnackbarVisualsImpl snackbarVisualsImpl = (SnackbarVisualsImpl) p0;
            return Intrinsics.areEqual(getColorUtilsCompanion(), snackbarVisualsImpl.getColorUtilsCompanion()) && Intrinsics.areEqual(getFlutterError(), snackbarVisualsImpl.getFlutterError()) && getIsEnabledMessage() == snackbarVisualsImpl.getIsEnabledMessage() && getIsEnabledMessageCompanion() == snackbarVisualsImpl.getIsEnabledMessageCompanion();
        }

        public final int hashCode() {
            int iHashCode = getColorUtilsCompanion().hashCode();
            String flutterError = getFlutterError();
            return (((((iHashCode * 31) + (flutterError != null ? flutterError.hashCode() : 0)) * 31) + UByte$$ExternalSyntheticBackport0.m(getIsEnabledMessage())) * 31) + getIsEnabledMessageCompanion().hashCode();
        }

        @Override // androidx.compose.material3.SnackbarVisuals
        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final boolean getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        @Override // androidx.compose.material3.SnackbarVisuals
        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final String getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        @Override // androidx.compose.material3.SnackbarVisuals
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final SnackbarDuration getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        @Override // androidx.compose.material3.SnackbarVisuals
        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final String getFlutterError() {
            return this.FlutterError;
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u000bR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0014\u0010\u0018"}, d2 = {"Landroidx/compose/material3/SnackbarHostState$SnackbarDataImpl;", "Landroidx/compose/material3/SnackbarData;", "Landroidx/compose/material3/SnackbarVisuals;", "p0", "Lkotlinx/coroutines/CancellableContinuation;", "Landroidx/compose/material3/SnackbarResult;", "p1", "<init>", "(Landroidx/compose/material3/SnackbarVisuals;Lkotlinx/coroutines/CancellableContinuation;)V", "", "ColorUtilsCompanion", "()V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ColorUtils", "FlutterError", "Lkotlinx/coroutines/CancellableContinuation;", "IsEnabledMessageCompanion", "Landroidx/compose/material3/SnackbarVisuals;", "()Landroidx/compose/material3/SnackbarVisuals;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class SnackbarDataImpl implements SnackbarData {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final SnackbarVisuals IsEnabledMessage;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final CancellableContinuation<SnackbarResult> IsEnabledMessageCompanion;

        /* JADX WARN: Multi-variable type inference failed */
        public SnackbarDataImpl(SnackbarVisuals snackbarVisuals, CancellableContinuation<? super SnackbarResult> cancellableContinuation) {
            this.IsEnabledMessage = snackbarVisuals;
            this.IsEnabledMessageCompanion = cancellableContinuation;
        }

        @Override // androidx.compose.material3.SnackbarData
        public final void ColorUtils() {
            if (this.IsEnabledMessageCompanion.ColorUtilsCompanion()) {
                CancellableContinuation<SnackbarResult> cancellableContinuation = this.IsEnabledMessageCompanion;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m1872constructorimpl(SnackbarResult.ActionPerformed));
            }
        }

        @Override // androidx.compose.material3.SnackbarData
        public final void ColorUtilsCompanion() {
            if (this.IsEnabledMessageCompanion.ColorUtilsCompanion()) {
                CancellableContinuation<SnackbarResult> cancellableContinuation = this.IsEnabledMessageCompanion;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m1872constructorimpl(SnackbarResult.Dismissed));
            }
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (p0 == null || getClass() != p0.getClass()) {
                return false;
            }
            SnackbarDataImpl snackbarDataImpl = (SnackbarDataImpl) p0;
            return Intrinsics.areEqual(getIsEnabledMessage(), snackbarDataImpl.getIsEnabledMessage()) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, snackbarDataImpl.IsEnabledMessageCompanion);
        }

        public final int hashCode() {
            return (getIsEnabledMessage().hashCode() * 31) + this.IsEnabledMessageCompanion.hashCode();
        }

        @Override // androidx.compose.material3.SnackbarData
        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final SnackbarVisuals getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }
    }

    private final void IsEnabledMessage(SnackbarData snackbarData) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(snackbarData);
    }
}

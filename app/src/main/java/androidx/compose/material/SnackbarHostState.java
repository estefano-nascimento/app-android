package androidx.compose.material;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\n\u0010\u000bR/\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\f8G@CX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0010\u001a\u00020\u00128\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0013"}, d2 = {"Landroidx/compose/material/SnackbarHostState;", "", "<init>", "()V", "", "p0", "p1", "Landroidx/compose/material/SnackbarDuration;", "p2", "Landroidx/compose/material/SnackbarResult;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/material/SnackbarData;", "FlutterError", "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/material/SnackbarData;", "IsEnabledMessage", "(Landroidx/compose/material/SnackbarData;)V", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/sync/Mutex;", "SnackbarDataImpl"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SnackbarHostState {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Mutex IsEnabledMessage = MutexKt.IsEnabledMessageCompanion();
    private final MutableState FlutterError = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);

    public final SnackbarData FlutterError() {
        return (SnackbarData) this.FlutterError.getIsEnabledMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessageCompanion(java.lang.String r11, kotlin.coroutines.Continuation<? super androidx.compose.material.SnackbarResult> r12) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.SnackbarHostState.IsEnabledMessageCompanion(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u001a\u0010\u000f\u001a\u00020\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0012\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013"}, d2 = {"Landroidx/compose/material/SnackbarHostState$SnackbarDataImpl;", "Landroidx/compose/material/SnackbarData;", "", "p0", "p1", "Landroidx/compose/material/SnackbarDuration;", "p2", "Lkotlinx/coroutines/CancellableContinuation;", "Landroidx/compose/material/SnackbarResult;", "p3", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/material/SnackbarDuration;Lkotlinx/coroutines/CancellableContinuation;)V", "", "IsEnabledMessage", "()V", "ColorUtils", "IsEnabledMessageCompanion", "Ljava/lang/String;", "FlutterError", "()Ljava/lang/String;", "Lkotlinx/coroutines/CancellableContinuation;", "Landroidx/compose/material/SnackbarDuration;", "ColorUtilsCompanion", "()Landroidx/compose/material/SnackbarDuration;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class SnackbarDataImpl implements SnackbarData {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final String FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final SnackbarDuration ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final CancellableContinuation<SnackbarResult> IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        /* JADX WARN: Multi-variable type inference failed */
        public SnackbarDataImpl(String str, String str2, SnackbarDuration snackbarDuration, CancellableContinuation<? super SnackbarResult> cancellableContinuation) {
            this.FlutterError = str;
            this.IsEnabledMessage = str2;
            this.ColorUtils = snackbarDuration;
            this.IsEnabledMessageCompanion = cancellableContinuation;
        }

        @Override // androidx.compose.material.SnackbarData
        public final void ColorUtils() {
            if (this.IsEnabledMessageCompanion.ColorUtilsCompanion()) {
                CancellableContinuation<SnackbarResult> cancellableContinuation = this.IsEnabledMessageCompanion;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m1872constructorimpl(SnackbarResult.ActionPerformed));
            }
        }

        @Override // androidx.compose.material.SnackbarData
        public final void IsEnabledMessage() {
            if (this.IsEnabledMessageCompanion.ColorUtilsCompanion()) {
                CancellableContinuation<SnackbarResult> cancellableContinuation = this.IsEnabledMessageCompanion;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m1872constructorimpl(SnackbarResult.Dismissed));
            }
        }

        @Override // androidx.compose.material.SnackbarData
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final String getFlutterError() {
            return this.FlutterError;
        }

        @Override // androidx.compose.material.SnackbarData
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final SnackbarDuration getColorUtils() {
            return this.ColorUtils;
        }

        @Override // androidx.compose.material.SnackbarData
        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final String getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }
    }

    private final void IsEnabledMessage(SnackbarData snackbarData) {
        this.FlutterError.IsEnabledMessage(snackbarData);
    }
}

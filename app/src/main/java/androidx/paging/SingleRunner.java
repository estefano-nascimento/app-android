package androidx.paging;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0003\u000f\u0010\u0011B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J9\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Landroidx/paging/SingleRunner;", "", "cancelPreviousInEqualPriority", "", "(Z)V", "holder", "Landroidx/paging/SingleRunner$Holder;", "runInIsolation", "", "priority", "", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "CancelIsolatedRunnerException", "Companion", "Holder", "paging-common"}, k = 1, mv = {1, 4, 2})
public final class SingleRunner {
    public static final Companion ColorUtilsCompanion = new Companion(null);
    private final Holder ColorUtils;

    public SingleRunner(boolean z) {
        this.ColorUtils = new Holder(this, z);
    }

    public /* synthetic */ SingleRunner(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessage(int r5, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof androidx.paging.SingleRunner$runInIsolation$1
            if (r0 == 0) goto L14
            r0 = r7
            androidx.paging.SingleRunner$runInIsolation$1 r0 = (androidx.paging.SingleRunner$runInIsolation$1) r0
            int r1 = r0.ColorUtils
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.ColorUtils
            int r7 = r7 + r2
            r0.ColorUtils = r7
            goto L19
        L14:
            androidx.paging.SingleRunner$runInIsolation$1 r0 = new androidx.paging.SingleRunner$runInIsolation$1
            r0.<init>(r4, r7)
        L19:
            java.lang.Object r7 = r0.IsEnabledMessage
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtils
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.IsEnabledMessageCompanion
            androidx.paging.SingleRunner r5 = (androidx.paging.SingleRunner) r5
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: androidx.paging.SingleRunner.CancelIsolatedRunnerException -> L2e
            goto L5a
        L2e:
            r6 = move-exception
            goto L51
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.paging.SingleRunner$runInIsolation$2 r7 = new androidx.paging.SingleRunner$runInIsolation$2     // Catch: androidx.paging.SingleRunner.CancelIsolatedRunnerException -> L4e
            r2 = 0
            r7.<init>(r4, r5, r6, r2)     // Catch: androidx.paging.SingleRunner.CancelIsolatedRunnerException -> L4e
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7     // Catch: androidx.paging.SingleRunner.CancelIsolatedRunnerException -> L4e
            r0.IsEnabledMessageCompanion = r4     // Catch: androidx.paging.SingleRunner.CancelIsolatedRunnerException -> L4e
            r0.ColorUtils = r3     // Catch: androidx.paging.SingleRunner.CancelIsolatedRunnerException -> L4e
            java.lang.Object r5 = kotlinx.coroutines.CoroutineScopeKt.IsEnabledMessageCompanion(r7, r0)     // Catch: androidx.paging.SingleRunner.CancelIsolatedRunnerException -> L4e
            if (r5 != r1) goto L5a
            return r1
        L4e:
            r5 = move-exception
            r6 = r5
            r5 = r4
        L51:
            androidx.paging.SingleRunner r7 = r6.getFlutterError()
            r0 = r5
            androidx.paging.SingleRunner r0 = (androidx.paging.SingleRunner) r0
            if (r7 != r5) goto L5d
        L5a:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L5d:
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.SingleRunner.IsEnabledMessage(int, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t"}, d2 = {"Landroidx/paging/SingleRunner$CancelIsolatedRunnerException;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/FlutterError;", "Landroidx/paging/SingleRunner;", "p0", "<init>", "(Landroidx/paging/SingleRunner;)V", "FlutterError", "Landroidx/paging/SingleRunner;", "()Landroidx/paging/SingleRunner;"}, k = 1, mv = {1, 4, 2})
    static final class CancelIsolatedRunnerException extends CancellationException {
        private final SingleRunner FlutterError;

        public CancelIsolatedRunnerException(SingleRunner singleRunner) {
            Intrinsics.checkNotNullParameter(singleRunner, "");
            this.FlutterError = singleRunner;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final SingleRunner getFlutterError() {
            return this.FlutterError;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0014\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/paging/SingleRunner$Holder;", "", "Landroidx/paging/SingleRunner;", "p0", "", "p1", "<init>", "(Landroidx/paging/SingleRunner;Z)V", "Lkotlinx/coroutines/Job;", "", "IsEnabledMessage", "(Lkotlinx/coroutines/Job;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "(ILkotlinx/coroutines/Job;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IsEnabledMessageCompanion", "Z", "ColorUtilsCompanion", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/sync/Mutex;", "FlutterError", "ColorUtils", "Lkotlinx/coroutines/Job;", "I", "Landroidx/paging/SingleRunner;"}, k = 1, mv = {1, 4, 2})
    static final class Holder {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private Job IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final Mutex FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private int ColorUtils;
        private final SingleRunner IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final boolean ColorUtilsCompanion;

        public Holder(SingleRunner singleRunner, boolean z) {
            Intrinsics.checkNotNullParameter(singleRunner, "");
            this.IsEnabledMessage = singleRunner;
            this.ColorUtilsCompanion = z;
            this.FlutterError = MutexKt.IsEnabledMessageCompanion();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
        /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r11v1, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r11v14 */
        /* JADX WARN: Type inference failed for: r11v15 */
        /* JADX WARN: Type inference failed for: r11v4, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v4, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r2v5 */
        /* JADX WARN: Type inference failed for: r2v8 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object IsEnabledMessage(int r10, kotlinx.coroutines.Job r11, kotlin.coroutines.Continuation<? super java.lang.Boolean> r12) {
            /*
                r9 = this;
                boolean r0 = r12 instanceof androidx.paging.SingleRunner$Holder$tryEnqueue$1
                if (r0 == 0) goto L14
                r0 = r12
                androidx.paging.SingleRunner$Holder$tryEnqueue$1 r0 = (androidx.paging.SingleRunner$Holder$tryEnqueue$1) r0
                int r1 = r0.IsEnabledMessage
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L14
                int r12 = r0.IsEnabledMessage
                int r12 = r12 + r2
                r0.IsEnabledMessage = r12
                goto L19
            L14:
                androidx.paging.SingleRunner$Holder$tryEnqueue$1 r0 = new androidx.paging.SingleRunner$Holder$tryEnqueue$1
                r0.<init>(r9, r12)
            L19:
                java.lang.Object r12 = r0.ToggleMessage
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.IsEnabledMessage
                r3 = 2
                r4 = 0
                r5 = 1
                if (r2 == 0) goto L57
                if (r2 == r5) goto L45
                if (r2 != r3) goto L3d
                int r10 = r0.IsEnabledMessageCompanion
                java.lang.Object r11 = r0.ColorUtils
                kotlinx.coroutines.sync.Mutex r11 = (kotlinx.coroutines.sync.Mutex) r11
                java.lang.Object r1 = r0.FlutterError
                kotlinx.coroutines.Job r1 = (kotlinx.coroutines.Job) r1
                java.lang.Object r0 = r0.ColorUtilsCompanion
                androidx.paging.SingleRunner$Holder r0 = (androidx.paging.SingleRunner.Holder) r0
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> Lb8
                goto Laa
            L3d:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L45:
                int r10 = r0.IsEnabledMessageCompanion
                java.lang.Object r11 = r0.ColorUtils
                kotlinx.coroutines.sync.Mutex r11 = (kotlinx.coroutines.sync.Mutex) r11
                java.lang.Object r2 = r0.FlutterError
                kotlinx.coroutines.Job r2 = (kotlinx.coroutines.Job) r2
                java.lang.Object r6 = r0.ColorUtilsCompanion
                androidx.paging.SingleRunner$Holder r6 = (androidx.paging.SingleRunner.Holder) r6
                kotlin.ResultKt.throwOnFailure(r12)
                goto L70
            L57:
                kotlin.ResultKt.throwOnFailure(r12)
                kotlinx.coroutines.sync.Mutex r12 = r9.FlutterError
                r0.ColorUtilsCompanion = r9
                r0.FlutterError = r11
                r0.ColorUtils = r12
                r0.IsEnabledMessageCompanion = r10
                r0.IsEnabledMessage = r5
                java.lang.Object r2 = r12.ColorUtils(r4, r0)
                if (r2 != r1) goto L6d
                return r1
            L6d:
                r6 = r9
                r2 = r11
                r11 = r12
            L70:
                kotlinx.coroutines.Job r12 = r6.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> Lb8
                if (r12 == 0) goto L87
                boolean r7 = r12.isActive()     // Catch: java.lang.Throwable -> Lb8
                if (r7 == 0) goto L87
                int r7 = r6.ColorUtils     // Catch: java.lang.Throwable -> Lb8
                if (r7 < r10) goto L87
                if (r7 != r10) goto L85
                boolean r7 = r6.ColorUtilsCompanion     // Catch: java.lang.Throwable -> Lb8
                if (r7 == 0) goto L85
                goto L87
            L85:
                r5 = 0
                goto Lb0
            L87:
                if (r12 == 0) goto L95
                androidx.paging.SingleRunner$CancelIsolatedRunnerException r7 = new androidx.paging.SingleRunner$CancelIsolatedRunnerException     // Catch: java.lang.Throwable -> Lb8
                androidx.paging.SingleRunner r8 = r6.IsEnabledMessage     // Catch: java.lang.Throwable -> Lb8
                r7.<init>(r8)     // Catch: java.lang.Throwable -> Lb8
                java.util.concurrent.CancellationException r7 = (java.util.concurrent.CancellationException) r7     // Catch: java.lang.Throwable -> Lb8
                r12.cancel(r7)     // Catch: java.lang.Throwable -> Lb8
            L95:
                if (r12 == 0) goto Lac
                r0.ColorUtilsCompanion = r6     // Catch: java.lang.Throwable -> Lb8
                r0.FlutterError = r2     // Catch: java.lang.Throwable -> Lb8
                r0.ColorUtils = r11     // Catch: java.lang.Throwable -> Lb8
                r0.IsEnabledMessageCompanion = r10     // Catch: java.lang.Throwable -> Lb8
                r0.IsEnabledMessage = r3     // Catch: java.lang.Throwable -> Lb8
                java.lang.Object r12 = r12.join(r0)     // Catch: java.lang.Throwable -> Lb8
                if (r12 != r1) goto La8
                return r1
            La8:
                r1 = r2
                r0 = r6
            Laa:
                r6 = r0
                r2 = r1
            Lac:
                r6.IsEnabledMessageCompanion = r2     // Catch: java.lang.Throwable -> Lb8
                r6.ColorUtils = r10     // Catch: java.lang.Throwable -> Lb8
            Lb0:
                java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)     // Catch: java.lang.Throwable -> Lb8
                r11.ColorUtils(r4)
                return r10
            Lb8:
                r10 = move-exception
                r11.ColorUtils(r4)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.SingleRunner.Holder.IsEnabledMessage(int, kotlinx.coroutines.Job, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object IsEnabledMessage(kotlinx.coroutines.Job r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof androidx.paging.SingleRunner$Holder$onFinish$1
                if (r0 == 0) goto L14
                r0 = r7
                androidx.paging.SingleRunner$Holder$onFinish$1 r0 = (androidx.paging.SingleRunner$Holder$onFinish$1) r0
                int r1 = r0.FlutterError
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L14
                int r7 = r0.FlutterError
                int r7 = r7 + r2
                r0.FlutterError = r7
                goto L19
            L14:
                androidx.paging.SingleRunner$Holder$onFinish$1 r0 = new androidx.paging.SingleRunner$Holder$onFinish$1
                r0.<init>(r5, r7)
            L19:
                java.lang.Object r7 = r0.IsEnabledMessageCompanion
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.FlutterError
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L41
                if (r2 != r3) goto L39
                java.lang.Object r6 = r0.IsEnabledMessage
                kotlinx.coroutines.sync.Mutex r6 = (kotlinx.coroutines.sync.Mutex) r6
                java.lang.Object r1 = r0.ColorUtilsCompanion
                kotlinx.coroutines.Job r1 = (kotlinx.coroutines.Job) r1
                java.lang.Object r0 = r0.ColorUtils
                androidx.paging.SingleRunner$Holder r0 = (androidx.paging.SingleRunner.Holder) r0
                kotlin.ResultKt.throwOnFailure(r7)
                r7 = r6
                r6 = r1
                goto L56
            L39:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L41:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.sync.Mutex r7 = r5.FlutterError
                r0.ColorUtils = r5
                r0.ColorUtilsCompanion = r6
                r0.IsEnabledMessage = r7
                r0.FlutterError = r3
                java.lang.Object r0 = r7.ColorUtils(r4, r0)
                if (r0 != r1) goto L55
                return r1
            L55:
                r0 = r5
            L56:
                kotlinx.coroutines.Job r1 = r0.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L64
                if (r6 != r1) goto L5c
                r0.IsEnabledMessageCompanion = r4     // Catch: java.lang.Throwable -> L64
            L5c:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L64
                r7.ColorUtils(r4)
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            L64:
                r6 = move-exception
                r7.ColorUtils(r4)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.SingleRunner.Holder.IsEnabledMessage(kotlinx.coroutines.Job, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/paging/SingleRunner$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public SingleRunner() {
        this(false, 1, null);
    }
}

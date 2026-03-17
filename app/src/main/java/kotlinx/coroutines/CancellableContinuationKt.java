package kotlinx.coroutines;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a)\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\t\u001a\u00020\b*\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0002\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"T", "Lkotlin/coroutines/Continuation;", "p0", "Lkotlinx/coroutines/CancellableContinuationImpl;", "ColorUtils", "(Lkotlin/coroutines/Continuation;)Lkotlinx/coroutines/CancellableContinuationImpl;", "Lkotlinx/coroutines/CancellableContinuation;", "Lkotlinx/coroutines/DisposableHandle;", "", "FlutterError", "(Lkotlinx/coroutines/CancellableContinuation;Lkotlinx/coroutines/DisposableHandle;)V"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CancellableContinuationKt {
    public static int FlutterError;
    public static int IsEnabledMessageCompanion;

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0074, code lost:
    
        throw new java.lang.AssertionError();
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0077, code lost:
    
        if ((r5 instanceof kotlinx.coroutines.CompletedContinuation) == false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x007d, code lost:
    
        if (((kotlinx.coroutines.CompletedContinuation) r5).IsEnabledMessageCompanion == null) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x007f, code lost:
    
        r3.IsEnabledMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0083, code lost:
    
        kotlinx.coroutines.CancellableContinuationImpl.IsEnabledMessageCompanion.set(r3, 536870911);
        r2.set(r3, kotlinx.coroutines.Active.INSTANCE);
        r4 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0091, code lost:
    
        if (r4 == null) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0093, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0099, code lost:
    
        return new kotlinx.coroutines.CancellableContinuationImpl<>(r7, 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0031, code lost:
    
        if (r3 == null) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0037, code lost:
    
        if (kotlinx.coroutines.DebugKt.IsEnabledMessage() == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x003b, code lost:
    
        if (r3.IsEnabledMessageCompanion != 2) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0043, code lost:
    
        throw new java.lang.AssertionError();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0048, code lost:
    
        if (kotlinx.coroutines.DebugKt.IsEnabledMessage() == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0054, code lost:
    
        if (((kotlinx.coroutines.DisposableHandle) kotlinx.coroutines.CancellableContinuationImpl.ColorUtils.get(r3)) == kotlinx.coroutines.NonDisposableHandle.INSTANCE) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x005c, code lost:
    
        throw new java.lang.AssertionError();
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x005d, code lost:
    
        r2 = kotlinx.coroutines.CancellableContinuationImpl.IsEnabledMessage;
        r5 = r2.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0067, code lost:
    
        if (kotlinx.coroutines.DebugKt.IsEnabledMessage() == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x006c, code lost:
    
        if ((true ^ (r5 instanceof kotlinx.coroutines.NotCompleted)) == false) goto L101;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T> kotlinx.coroutines.CancellableContinuationImpl<T> ColorUtils(kotlin.coroutines.Continuation<? super T> r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.internal.DispatchedContinuation
            r1 = 1
            if (r0 != 0) goto Lb
            kotlinx.coroutines.CancellableContinuationImpl r0 = new kotlinx.coroutines.CancellableContinuationImpl
            r0.<init>(r7, r1)
            return r0
        Lb:
            r0 = r7
            kotlinx.coroutines.internal.DispatchedContinuation r0 = (kotlinx.coroutines.internal.DispatchedContinuation) r0
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = kotlinx.coroutines.internal.DispatchedContinuation.FlutterError
        L10:
            java.lang.Object r3 = r2.get(r0)
            r4 = 0
            if (r3 != 0) goto L20
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = kotlinx.coroutines.internal.DispatchedContinuation.FlutterError
            kotlinx.coroutines.internal.Symbol r3 = kotlinx.coroutines.internal.DispatchedContinuationKt.FlutterError
            r2.set(r0, r3)
            r3 = r4
            goto L30
        L20:
            boolean r5 = r3 instanceof kotlinx.coroutines.CancellableContinuationImpl
            if (r5 == 0) goto L9a
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = kotlinx.coroutines.internal.DispatchedContinuation.FlutterError
            kotlinx.coroutines.internal.Symbol r6 = kotlinx.coroutines.internal.DispatchedContinuationKt.FlutterError
            boolean r5 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(r5, r0, r3, r6)
            if (r5 == 0) goto L10
            kotlinx.coroutines.CancellableContinuationImpl r3 = (kotlinx.coroutines.CancellableContinuationImpl) r3
        L30:
            r0 = 2
            if (r3 == 0) goto L94
            boolean r2 = kotlinx.coroutines.DebugKt.IsEnabledMessage()
            if (r2 == 0) goto L44
            int r2 = r3.IsEnabledMessageCompanion
            if (r2 != r0) goto L3e
            goto L44
        L3e:
            java.lang.AssertionError r7 = new java.lang.AssertionError
            r7.<init>()
            throw r7
        L44:
            boolean r2 = kotlinx.coroutines.DebugKt.IsEnabledMessage()
            if (r2 == 0) goto L5d
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = kotlinx.coroutines.CancellableContinuationImpl.ColorUtils
            java.lang.Object r2 = r2.get(r3)
            kotlinx.coroutines.DisposableHandle r2 = (kotlinx.coroutines.DisposableHandle) r2
            kotlinx.coroutines.NonDisposableHandle r5 = kotlinx.coroutines.NonDisposableHandle.INSTANCE
            if (r2 == r5) goto L57
            goto L5d
        L57:
            java.lang.AssertionError r7 = new java.lang.AssertionError
            r7.<init>()
            throw r7
        L5d:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = kotlinx.coroutines.CancellableContinuationImpl.IsEnabledMessage
            java.lang.Object r5 = r2.get(r3)
            boolean r6 = kotlinx.coroutines.DebugKt.IsEnabledMessage()
            if (r6 == 0) goto L75
            boolean r6 = r5 instanceof kotlinx.coroutines.NotCompleted
            r1 = r1 ^ r6
            if (r1 == 0) goto L6f
            goto L75
        L6f:
            java.lang.AssertionError r7 = new java.lang.AssertionError
            r7.<init>()
            throw r7
        L75:
            boolean r1 = r5 instanceof kotlinx.coroutines.CompletedContinuation
            if (r1 == 0) goto L83
            kotlinx.coroutines.CompletedContinuation r5 = (kotlinx.coroutines.CompletedContinuation) r5
            java.lang.Object r1 = r5.IsEnabledMessageCompanion
            if (r1 == 0) goto L83
            r3.IsEnabledMessage()
            goto L91
        L83:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = kotlinx.coroutines.CancellableContinuationImpl.IsEnabledMessageCompanion
            r4 = 536870911(0x1fffffff, float:1.0842021E-19)
            r1.set(r3, r4)
            kotlinx.coroutines.Active r1 = kotlinx.coroutines.Active.INSTANCE
            r2.set(r3, r1)
            r4 = r3
        L91:
            if (r4 == 0) goto L94
            return r4
        L94:
            kotlinx.coroutines.CancellableContinuationImpl r1 = new kotlinx.coroutines.CancellableContinuationImpl
            r1.<init>(r7, r0)
            return r1
        L9a:
            kotlinx.coroutines.internal.Symbol r4 = kotlinx.coroutines.internal.DispatchedContinuationKt.FlutterError
            if (r3 == r4) goto L10
            boolean r4 = r3 instanceof java.lang.Throwable
            if (r4 == 0) goto La4
            goto L10
        La4:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Inconsistent state "
            r7.<init>(r0)
            r7.append(r3)
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r7 = r7.toString()
            java.lang.String r7 = r7.toString()
            r0.<init>(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.CancellableContinuationKt.ColorUtils(kotlin.coroutines.Continuation):kotlinx.coroutines.CancellableContinuationImpl");
    }

    public static final void FlutterError(CancellableContinuation<?> cancellableContinuation, DisposableHandle disposableHandle) {
        cancellableContinuation.FlutterError(new DisposeOnCancel(disposableHandle));
    }

    public static int ColorUtilsCompanion() {
        int i = IsEnabledMessageCompanion;
        int i2 = i % 9527005;
        IsEnabledMessageCompanion = i + 1;
        if (i2 != 0) {
            return FlutterError;
        }
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        FlutterError = iMaxMemory;
        return iMaxMemory;
    }
}

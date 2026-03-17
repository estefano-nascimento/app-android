package br.com.xpinc.mobile.commons.rx;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a%\u0010\u0003\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "T", "Lcom/google/android/gms/tasks/Task;", "ColorUtilsCompanion", "(Lcom/google/android/gms/tasks/Task;)Ljava/lang/Object;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TaskKt {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002d, code lost:
    
        if (r4.isCanceled() != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002f, code lost:
    
        r1 = r4.getException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0033, code lost:
    
        if (r1 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        r4 = r4.getResult();
        r1 = br.com.xpinc.mobile.commons.rx.TaskKt.ColorUtils + 7;
        br.com.xpinc.mobile.commons.rx.TaskKt.ColorUtilsCompanion = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
    
        if ((r1 % 2) != 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0044, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
    
        r4 = null;
        r4.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        r0 = new java.lang.StringBuilder("Task ");
        r0.append(r4);
        r0.append(" was cancelled normally");
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0061, code lost:
    
        throw new java.util.concurrent.CancellationException(r0.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
    
        r0 = new java.lang.StringBuilder("Task ");
        r0.append(r4);
        r0.append(" not complete");
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0078, code lost:
    
        throw new java.lang.IllegalStateException(r0.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001d, code lost:
    
        if (r4.isComplete() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r4.isComplete() != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T> T ColorUtilsCompanion(com.google.android.gms.tasks.Task<T> r4) throws java.lang.Exception {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.rx.TaskKt.ColorUtils
            int r1 = r1 + 111
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.rx.TaskKt.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = "Task "
            java.lang.String r3 = ""
            if (r1 == 0) goto L20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            boolean r1 = r4.isComplete()
            r3 = 33
            int r3 = r3 / 0
            if (r1 == 0) goto L62
            goto L29
        L20:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            boolean r1 = r4.isComplete()
            if (r1 == 0) goto L62
        L29:
            boolean r1 = r4.isCanceled()
            if (r1 != 0) goto L4b
            java.lang.Exception r1 = r4.getException()
            if (r1 != 0) goto L4a
            java.lang.Object r4 = r4.getResult()
            int r1 = br.com.xpinc.mobile.commons.rx.TaskKt.ColorUtils
            int r1 = r1 + 7
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.rx.TaskKt.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L45
            return r4
        L45:
            r4 = 0
            r4.hashCode()
            throw r4
        L4a:
            throw r1
        L4b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            r0.append(r4)
            java.lang.String r4 = " was cancelled normally"
            r0.append(r4)
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
        L62:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            r0.append(r4)
            java.lang.String r4 = " not complete"
            r0.append(r4)
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.rx.TaskKt.ColorUtilsCompanion(com.google.android.gms.tasks.Task):java.lang.Object");
    }
}

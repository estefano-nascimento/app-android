package br.com.xpinc.mobile.commons.rx;

import com.google.android.gms.tasks.Task;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a7\u0010\n\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"", "T", "Lcom/google/android/gms/tasks/Task;", "Lio/reactivex/Completable;", "ColorUtilsCompanion", "(Lcom/google/android/gms/tasks/Task;)Lio/reactivex/Completable;", "Lkotlin/Function1;", "Lio/reactivex/CompletableEmitter;", "", "p0", "ColorUtils", "(Lcom/google/android/gms/tasks/Task;Lkotlin/jvm/functions/Function1;)Lio/reactivex/Completable;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CompletableTaskKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static final <T> Completable ColorUtilsCompanion(final Task<T> task) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(task, "");
        Completable completableColorUtils = ColorUtils(task, new Function1() { // from class: br.com.xpinc.mobile.commons.rx.CompletableTaskKt$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 35;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Task task2 = task;
                CompletableEmitter completableEmitter = (CompletableEmitter) obj;
                if (i4 != 0) {
                    return CompletableTaskKt.IsEnabledMessageCompanion(task2, completableEmitter);
                }
                CompletableTaskKt.IsEnabledMessageCompanion(task2, completableEmitter);
                throw null;
            }
        });
        int i2 = FlutterError + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return completableColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(Task task, CompletableEmitter completableEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(task, "");
        Intrinsics.checkNotNullParameter(completableEmitter, "");
        task.addOnCompleteListener(new CompletableEmitterListener(completableEmitter));
        Unit unit = Unit.INSTANCE;
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final <T> io.reactivex.Completable ColorUtils(final com.google.android.gms.tasks.Task<T> r3, final kotlin.jvm.functions.Function1<? super io.reactivex.CompletableEmitter, kotlin.Unit> r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.rx.CompletableTaskKt.FlutterError
            int r1 = r1 + 39
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.rx.CompletableTaskKt.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L19
            boolean r1 = r3.isComplete()
            r2 = 15
            int r2 = r2 / 0
            if (r1 == 0) goto L29
            goto L1f
        L19:
            boolean r1 = r3.isComplete()
            if (r1 == 0) goto L29
        L1f:
            br.com.xpinc.mobile.commons.rx.CompletableTaskKt$$ExternalSyntheticLambda0 r4 = new br.com.xpinc.mobile.commons.rx.CompletableTaskKt$$ExternalSyntheticLambda0
            r4.<init>()
            io.reactivex.Completable r3 = io.reactivex.Completable.fromCallable(r4)
            goto L32
        L29:
            br.com.xpinc.mobile.commons.rx.CompletableTaskKt$$ExternalSyntheticLambda1 r3 = new br.com.xpinc.mobile.commons.rx.CompletableTaskKt$$ExternalSyntheticLambda1
            r3.<init>()
            io.reactivex.Completable r3 = io.reactivex.Completable.create(r3)
        L32:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            int r4 = br.com.xpinc.mobile.commons.rx.CompletableTaskKt.FlutterError
            int r4 = r4 + 53
            int r1 = r4 % 128
            br.com.xpinc.mobile.commons.rx.CompletableTaskKt.IsEnabledMessage = r1
            int r4 = r4 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.rx.CompletableTaskKt.ColorUtils(com.google.android.gms.tasks.Task, kotlin.jvm.functions.Function1):io.reactivex.Completable");
    }

    private static final void IsEnabledMessage(Function1 function1, CompletableEmitter completableEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(completableEmitter, "");
            function1.invoke(completableEmitter);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(completableEmitter, "");
        function1.invoke(completableEmitter);
        int i3 = IsEnabledMessage + 1;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(Task task, CompletableEmitter completableEmitter) {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(task, completableEmitter);
        int i4 = FlutterError + 63;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unitFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, CompletableEmitter completableEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, completableEmitter);
        int i4 = IsEnabledMessage + 67;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

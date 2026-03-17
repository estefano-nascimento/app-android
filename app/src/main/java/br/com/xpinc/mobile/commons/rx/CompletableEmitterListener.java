package br.com.xpinc.mobile.commons.rx;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import io.reactivex.CompletableEmitter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/mobile/commons/rx/CompletableEmitterListener;", "", "T", "Lcom/google/android/gms/tasks/OnCompleteListener;", "Lio/reactivex/CompletableEmitter;", "p0", "<init>", "(Lio/reactivex/CompletableEmitter;)V", "Lcom/google/android/gms/tasks/Task;", "", "onComplete", "(Lcom/google/android/gms/tasks/Task;)V", "IsEnabledMessage", "Lio/reactivex/CompletableEmitter;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CompletableEmitterListener<T> implements OnCompleteListener<T> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CompletableEmitter ColorUtilsCompanion;

    public CompletableEmitterListener(CompletableEmitter completableEmitter) {
        Intrinsics.checkNotNullParameter(completableEmitter, "");
        this.ColorUtilsCompanion = completableEmitter;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task<T> p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        try {
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                TaskKt.ColorUtilsCompanion(p0);
                this.ColorUtilsCompanion.onComplete();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            TaskKt.ColorUtilsCompanion(p0);
            this.ColorUtilsCompanion.onComplete();
            int i3 = ColorUtils + 103;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        } catch (Exception e) {
            this.ColorUtilsCompanion.onError(e);
        }
    }
}

package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.scheduling.Task;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00060\u0002j\u0002`\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\tH\u0010¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\f\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b\f\u0010\u0010J!\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\bH ¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00178!X \u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001a"}, d2 = {"Lkotlinx/coroutines/DispatchedTask;", "T", "Lkotlinx/coroutines/scheduling/Task;", "Lkotlinx/coroutines/SchedulerTask;", "", "p0", "<init>", "(I)V", "", "", "p1", "", "ColorUtils", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "ColorUtilsCompanion", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "(Ljava/lang/Object;)Ljava/lang/Object;", "IsEnabledMessage", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)V", "run", "()V", "Messages_gKt", "()Ljava/lang/Object;", "Lkotlin/coroutines/Continuation;", "IsEnabledMessageCompanion", "()Lkotlin/coroutines/Continuation;", "I"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class DispatchedTask<T> extends Task {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public int IsEnabledMessageCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T ColorUtils(Object p0) {
        return p0;
    }

    public void ColorUtils(Object p0, Throwable p1) {
    }

    public abstract Continuation<T> IsEnabledMessageCompanion();

    public abstract Object Messages_gKt();

    public DispatchedTask(int i) {
        this.IsEnabledMessageCompanion = i;
    }

    public Throwable ColorUtilsCompanion(Object p0) {
        CompletedExceptionally completedExceptionally = p0 instanceof CompletedExceptionally ? (CompletedExceptionally) p0 : null;
        if (completedExceptionally != null) {
            return completedExceptionally.FlutterError;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x00b6 A[Catch: all -> 0x00e8, DONT_GENERATE, TRY_LEAVE, TryCatch #2 {all -> 0x00e8, blocks: (B:142:0x0014, B:144:0x0030, B:169:0x00b0, B:171:0x00b6, B:180:0x00de, B:183:0x00e7, B:182:0x00e4, B:147:0x0036, B:149:0x0044, B:151:0x004c, B:154:0x005a, B:156:0x0060, B:158:0x0072, B:161:0x0077, B:163:0x0083, B:167:0x00ac, B:162:0x0081, B:165:0x0091, B:166:0x009f), top: B:195:0x0014, inners: #3 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.DispatchedTask.run():void");
    }

    public final void IsEnabledMessage(Throwable p0, Throwable p1) {
        if (p0 == null && p1 == null) {
            return;
        }
        if (p0 != null && p1 != null) {
            kotlin.ExceptionsKt.addSuppressed(p0, p1);
        }
        if (p0 == null) {
            p0 = p1;
        }
        StringBuilder sb = new StringBuilder("Fatal exception in coroutines machinery for ");
        sb.append(this);
        sb.append(". Please read KDoc to 'handleFatalException' method and report this incident to maintainers");
        String string = sb.toString();
        Intrinsics.checkNotNull(p0);
        CoroutineExceptionHandlerKt.ColorUtils(IsEnabledMessageCompanion().get$context(), new CoroutinesInternalError(string, p0));
    }
}

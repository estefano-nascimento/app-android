package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n"}, d2 = {"Lkotlinx/coroutines/ResumeOnCompletion;", "Lkotlinx/coroutines/JobNode;", "Lkotlin/coroutines/Continuation;", "", "p0", "<init>", "(Lkotlin/coroutines/Continuation;)V", "", "FlutterError", "(Ljava/lang/Throwable;)V", "Lkotlin/coroutines/Continuation;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ResumeOnCompletion extends JobNode {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Continuation<Unit> IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        Continuation<Unit> continuation = this.IsEnabledMessageCompanion;
        Result.Companion companion = Result.INSTANCE;
        continuation.resumeWith(Result.m1872constructorimpl(Unit.INSTANCE));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ResumeOnCompletion(Continuation<? super Unit> continuation) {
        this.IsEnabledMessageCompanion = continuation;
    }

    @Override // kotlinx.coroutines.CompletionHandlerBase
    public final void FlutterError(Throwable p0) {
        Continuation<Unit> continuation = this.IsEnabledMessageCompanion;
        Result.Companion companion = Result.INSTANCE;
        continuation.resumeWith(Result.m1872constructorimpl(Unit.INSTANCE));
    }
}

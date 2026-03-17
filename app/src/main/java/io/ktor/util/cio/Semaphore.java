package io.ktor.util.cio;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.sync.SemaphoreKt;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(level = DeprecationLevel.WARNING, message = "Ktor Semaphore is deprecated and will be removed in ktor 2.0.0. Consider using kotlinx.coroutines Semaphore instead.", replaceWith = @ReplaceWith(expression = "Semaphore", imports = {"kotlinx.coroutines.sync.Semaphore"}))
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0006H\u0087@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/util/cio/Semaphore;", "", "", "limit", "<init>", "(I)V", "", "acquire", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enter", "leave", "()V", "release", "Lkotlinx/coroutines/sync/Semaphore;", "delegate", "Lkotlinx/coroutines/sync/Semaphore;", "I", "getLimit", "()I"}, k = 1, mv = {1, 4, 1})
public final class Semaphore {
    private final kotlinx.coroutines.sync.Semaphore delegate;
    private final int limit;

    public Semaphore(int i) {
        this.limit = i;
        this.delegate = SemaphoreKt.FlutterError(i);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Ktor Semaphore is deprecated and will be removed in ktor 2.0.0. Consider using kotlinx.coroutines Semaphore instead.", replaceWith = @ReplaceWith(expression = "acquire()", imports = {"kotlinx.coroutines.sync.Semaphore"}))
    public final Object enter(Continuation<? super Unit> continuation) {
        Object objFlutterError = this.delegate.FlutterError(continuation);
        return objFlutterError == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFlutterError : Unit.INSTANCE;
    }

    public final Object acquire(Continuation<? super Unit> continuation) {
        Object objFlutterError = this.delegate.FlutterError(continuation);
        return objFlutterError == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFlutterError : Unit.INSTANCE;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Ktor Semaphore is deprecated and will be removed in ktor 2.0.0. Consider using kotlinx.coroutines Semaphore instead.", replaceWith = @ReplaceWith(expression = "release()", imports = {"kotlinx.coroutines.sync.Semaphore"}))
    public final void leave() {
        this.delegate.ColorUtils();
    }

    public final void release() {
        this.delegate.ColorUtils();
    }

    public final int getLimit() {
        return this.limit;
    }
}

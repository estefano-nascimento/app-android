package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a*\u0010\t\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u000b2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000eH\u0000¢\u0006\u0004\b\t\u0010\u0010*\u001e\b\u0000\u0010\u0004\u001a\u0004\b\u0000\u0010\u0011\"\b\u0012\u0004\u0012\u00028\u00000\u00122\b\u0012\u0004\u0012\u00028\u00000\u0012*\f\b\u0000\u0010\u0014\"\u00020\u00132\u00020\u0013"}, d2 = {"", "IsEnabledMessageCompanion", "()J", "", "IsEnabledMessage", "()Ljava/lang/String;", "", "p0", "", "FlutterError", "(Ljava/lang/Object;)I", "Landroidx/compose/runtime/Composer;", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "p1", "(Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function2;)V", "V", "Ljava/util/concurrent/atomic/AtomicReference;", "Lorg/jetbrains/annotations/TestOnly;", "TestOnly"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ActualJvm_jvmKt {
    public static final int FlutterError(Object obj) {
        return System.identityHashCode(obj);
    }

    public static final void FlutterError(Composer composer, Function2<? super Composer, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNull(function2, "");
        ((Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2)).invoke(composer, 1);
    }

    public static final long IsEnabledMessageCompanion() {
        return Thread.currentThread().getId();
    }

    public static final String IsEnabledMessage() {
        return Thread.currentThread().getName();
    }
}

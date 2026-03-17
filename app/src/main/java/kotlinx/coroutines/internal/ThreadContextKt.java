package kotlinx.coroutines.internal;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ThreadContextElement;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0007\u001a#\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\b\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\"*\u0010\u0005\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000f\"2\u0010\u0012\u001a \u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00100\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f\"&\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00130\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u000f"}, d2 = {"Lkotlin/coroutines/CoroutineContext;", "p0", "", "p1", "", "IsEnabledMessageCompanion", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V", "(Lkotlin/coroutines/CoroutineContext;)Ljava/lang/Object;", "ColorUtilsCompanion", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/internal/Symbol;", "FlutterError", "Lkotlinx/coroutines/internal/Symbol;", "Lkotlin/Function2;", "Lkotlin/coroutines/CoroutineContext$Element;", "Lkotlin/jvm/functions/Function2;", "Lkotlinx/coroutines/ThreadContextElement;", "IsEnabledMessage", "ColorUtils", "Lkotlinx/coroutines/internal/ThreadState;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ThreadContextKt {
    public static final Symbol FlutterError = new Symbol("NO_THREAD_ELEMENTS");
    private static final Function2<Object, CoroutineContext.Element, Object> ColorUtilsCompanion = new Function2<Object, CoroutineContext.Element, Object>() { // from class: kotlinx.coroutines.internal.ThreadContextKt$countAll$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, CoroutineContext.Element element) {
            if (!(element instanceof ThreadContextElement)) {
                return obj;
            }
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num != null ? num.intValue() : 1;
            return iIntValue != 0 ? Integer.valueOf(iIntValue + 1) : element;
        }
    };
    private static final Function2<ThreadContextElement<?>, CoroutineContext.Element, ThreadContextElement<?>> IsEnabledMessage = new Function2<ThreadContextElement<?>, CoroutineContext.Element, ThreadContextElement<?>>() { // from class: kotlinx.coroutines.internal.ThreadContextKt$findOne$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final ThreadContextElement<?> invoke(ThreadContextElement<?> threadContextElement, CoroutineContext.Element element) {
            if (threadContextElement != null) {
                return threadContextElement;
            }
            if (element instanceof ThreadContextElement) {
                return (ThreadContextElement) element;
            }
            return null;
        }
    };
    private static final Function2<ThreadState, CoroutineContext.Element, ThreadState> ColorUtils = new Function2<ThreadState, CoroutineContext.Element, ThreadState>() { // from class: kotlinx.coroutines.internal.ThreadContextKt$updateState$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final ThreadState invoke(ThreadState threadState, CoroutineContext.Element element) {
            if (element instanceof ThreadContextElement) {
                ThreadContextElement<Object> threadContextElement = (ThreadContextElement) element;
                Object objColorUtilsCompanion = threadContextElement.ColorUtilsCompanion(threadState.IsEnabledMessageCompanion);
                Object[] objArr = threadState.FlutterError;
                int i = threadState.ColorUtils;
                objArr[i] = objColorUtilsCompanion;
                ThreadContextElement<Object>[] threadContextElementArr = threadState.IsEnabledMessage;
                threadState.ColorUtils = i + 1;
                Intrinsics.checkNotNull(threadContextElement, "");
                threadContextElementArr[i] = threadContextElement;
            }
            return threadState;
        }
    };

    public static final Object IsEnabledMessageCompanion(CoroutineContext coroutineContext) {
        Object objFold = coroutineContext.fold(0, ColorUtilsCompanion);
        Intrinsics.checkNotNull(objFold);
        return objFold;
    }

    public static final Object ColorUtilsCompanion(CoroutineContext coroutineContext, Object obj) {
        if (obj == null) {
            obj = coroutineContext.fold(0, ColorUtilsCompanion);
            Intrinsics.checkNotNull(obj);
        }
        if (obj == 0) {
            return FlutterError;
        }
        if (obj instanceof Integer) {
            return coroutineContext.fold(new ThreadState(coroutineContext, ((Number) obj).intValue()), ColorUtils);
        }
        Intrinsics.checkNotNull(obj, "");
        return ((ThreadContextElement) obj).ColorUtilsCompanion(coroutineContext);
    }

    public static final void IsEnabledMessageCompanion(CoroutineContext coroutineContext, Object obj) {
        if (obj == FlutterError) {
            return;
        }
        if (obj instanceof ThreadState) {
            ThreadState threadState = (ThreadState) obj;
            int length = threadState.IsEnabledMessage.length - 1;
            if (length < 0) {
                return;
            }
            while (true) {
                int i = length - 1;
                ThreadContextElement<Object> threadContextElement = threadState.IsEnabledMessage[length];
                Intrinsics.checkNotNull(threadContextElement);
                threadContextElement.ColorUtils(threadState.FlutterError[length]);
                if (i < 0) {
                    return;
                } else {
                    length = i;
                }
            }
        } else {
            Object objFold = coroutineContext.fold(null, IsEnabledMessage);
            Intrinsics.checkNotNull(objFold, "");
            ((ThreadContextElement) objFold).ColorUtils(obj);
        }
    }
}

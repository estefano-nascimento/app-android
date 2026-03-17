package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\b\u0004\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u0004\u001a\u00028\u00002\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007H ¢\u0006\u0004\b\t\u0010\nR \u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b8\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\u0082\u0001\u0001\u0010"}, d2 = {"Landroidx/compose/runtime/CompositionLocal;", "T", "", "Lkotlin/Function0;", "p0", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/runtime/State;", "p1", "IsEnabledMessageCompanion", "(Ljava/lang/Object;Landroidx/compose/runtime/State;)Landroidx/compose/runtime/State;", "Landroidx/compose/runtime/LazyValueHolder;", "IsEnabledMessage", "Landroidx/compose/runtime/LazyValueHolder;", "ColorUtils", "()Landroidx/compose/runtime/LazyValueHolder;", "Landroidx/compose/runtime/ProvidableCompositionLocal;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class CompositionLocal<T> {
    private final LazyValueHolder<T> IsEnabledMessage;

    public abstract State<T> IsEnabledMessageCompanion(T p0, State<? extends T> p1);

    private CompositionLocal(Function0<? extends T> function0) {
        this.IsEnabledMessage = new LazyValueHolder<>(function0);
    }

    public final LazyValueHolder<T> ColorUtils() {
        return this.IsEnabledMessage;
    }

    public /* synthetic */ CompositionLocal(Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0);
    }
}

package androidx.compose.runtime;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u000f\u0010\u0003\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0005\u001a\u0004\u0018\u00018\u0000H\u0014¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/compose/runtime/ThreadLocal;", "T", "Ljava/lang/ThreadLocal;", "get", "()Ljava/lang/Object;", "initialValue", "", ProductAction.ACTION_REMOVE, "()V", "p0", "set", "(Ljava/lang/Object;)V", "Lkotlin/Function0;", "IsEnabledMessage", "Lkotlin/jvm/functions/Function0;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ThreadLocal<T> extends java.lang.ThreadLocal<T> {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function0<T> FlutterError;

    @Override // java.lang.ThreadLocal
    public final T get() {
        return (T) super.get();
    }

    @Override // java.lang.ThreadLocal
    public final void set(T p0) {
        super.set(p0);
    }

    @Override // java.lang.ThreadLocal
    protected final T initialValue() {
        return this.FlutterError.invoke();
    }

    @Override // java.lang.ThreadLocal
    public final void remove() {
        super.remove();
    }
}

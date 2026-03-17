package kotlin.reflect.jvm.internal;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.lang.ref.SoftReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001f\u0012\u0016\u0010\u0005\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\t\u001a\u00028\u00002\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lkotlin/reflect/jvm/internal/ClassValueCache;", "V", "Lkotlin/reflect/jvm/internal/CacheByClass;", "Lkotlin/Function1;", "Ljava/lang/Class;", "compute", "<init>", "(Lkotlin/jvm/functions/Function1;)V", Constants.KEY, "get", "(Ljava/lang/Class;)Ljava/lang/Object;", "", "clear", "()V", "Lkotlin/reflect/jvm/internal/ComputableClassValue;", "classValue", "Lkotlin/reflect/jvm/internal/ComputableClassValue;"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class ClassValueCache<V> extends CacheByClass<V> {
    private volatile ComputableClassValue<V> classValue;

    public ClassValueCache(Function1<? super Class<?>, ? extends V> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.classValue = new ComputableClassValue<>(function1);
    }

    @Override // kotlin.reflect.jvm.internal.CacheByClass
    public final V get(Class<?> key) {
        Intrinsics.checkNotNullParameter(key, "");
        ComputableClassValue<V> computableClassValue = this.classValue;
        V v = (V) ((SoftReference) computableClassValue.get(key)).get();
        if (v != null) {
            return v;
        }
        computableClassValue.remove(key);
        V v2 = (V) ((SoftReference) computableClassValue.get(key)).get();
        return v2 != null ? v2 : computableClassValue.compute.invoke(key);
    }

    @Override // kotlin.reflect.jvm.internal.CacheByClass
    public final void clear() {
        this.classValue = this.classValue.createNewCopy();
    }
}

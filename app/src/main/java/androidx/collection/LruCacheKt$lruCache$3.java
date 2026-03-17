package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00012\b\u0010\u0007\u001a\u0004\u0018\u00018\u0001H\n¢\u0006\u0004\b\t\u0010\n"}, d2 = {"", "K", "V", "", "p0", "p1", "p2", "p3", "", "ColorUtils", "(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V"}, k = 3, mv = {1, 8, 0}, xi = 176)
public final class LruCacheKt$lruCache$3<K, V> extends Lambda implements Function4<Boolean, K, V, V, Unit> {
    public static final LruCacheKt$lruCache$3 IsEnabledMessageCompanion = new LruCacheKt$lruCache$3();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function4
    public final /* synthetic */ Unit invoke(Boolean bool, Object obj, Object obj2, Object obj3) {
        ColorUtils(bool.booleanValue(), obj, obj2, obj3);
        return Unit.INSTANCE;
    }

    public final void ColorUtils(boolean z, K k, V v, V v2) {
        Intrinsics.checkNotNullParameter(k, "");
        Intrinsics.checkNotNullParameter(v, "");
    }

    public LruCacheKt$lruCache$3() {
        super(4);
    }
}

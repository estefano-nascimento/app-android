package androidx.collection;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"K", "Landroidx/collection/ObjectIntMap;", "ColorUtilsCompanion", "()Landroidx/collection/ObjectIntMap;", "Landroidx/collection/MutableObjectIntMap;", "", "ColorUtils", "Landroidx/collection/MutableObjectIntMap;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ObjectIntMapKt {
    private static final MutableObjectIntMap<Object> ColorUtils = new MutableObjectIntMap<>(0);

    public static final <K> ObjectIntMap<K> ColorUtilsCompanion() {
        MutableObjectIntMap<Object> mutableObjectIntMap = ColorUtils;
        Intrinsics.checkNotNull(mutableObjectIntMap, "");
        return mutableObjectIntMap;
    }
}

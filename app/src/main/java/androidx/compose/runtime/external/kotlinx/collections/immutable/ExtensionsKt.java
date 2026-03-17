package androidx.compose.runtime.external.kotlinx.collections.immutable;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"K", "V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap;", "IsEnabledMessageCompanion", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap;", "E", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "FlutterError", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet;", "ColorUtilsCompanion", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ExtensionsKt {
    public static final <E> PersistentList<E> FlutterError() {
        return UtilsKt.IsEnabledMessage();
    }

    public static final <E> PersistentSet<E> ColorUtilsCompanion() {
        PersistentOrderedSet.Companion companion_ = PersistentOrderedSet.INSTANCE;
        return PersistentOrderedSet.Companion.ColorUtils();
    }

    public static final <K, V> PersistentMap<K, V> IsEnabledMessageCompanion() {
        PersistentHashMap.Companion companion = PersistentHashMap.INSTANCE;
        return PersistentHashMap.Companion.ColorUtils();
    }
}

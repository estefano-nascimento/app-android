package androidx.compose.ui.modifier;

import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a-\u0010\u0007\u001a\u00020\u0000\"\u0004\b\u0000\u0010\u00032\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/modifier/ModifierLocalMap;", "ColorUtils", "()Landroidx/compose/ui/modifier/ModifierLocalMap;", "T", "Lkotlin/Pair;", "Landroidx/compose/ui/modifier/ModifierLocal;", "p0", "IsEnabledMessageCompanion", "(Lkotlin/Pair;)Landroidx/compose/ui/modifier/ModifierLocalMap;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ModifierLocalModifierNodeKt {
    public static final ModifierLocalMap ColorUtils() {
        return EmptyMap.INSTANCE;
    }

    public static final <T> ModifierLocalMap IsEnabledMessageCompanion(Pair<? extends ModifierLocal<T>, ? extends T> pair) {
        SingleLocalMap singleLocalMap = new SingleLocalMap(pair.getFirst());
        ModifierLocal<T> first = pair.getFirst();
        T second = pair.getSecond();
        if (first != singleLocalMap.IsEnabledMessageCompanion) {
            throw new IllegalStateException("Check failed.".toString());
        }
        singleLocalMap.IsEnabledMessageCompanion(second);
        return singleLocalMap;
    }
}

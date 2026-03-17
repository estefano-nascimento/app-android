package androidx.compose.ui.modifier;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0090\u0002¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\n\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0090\u0002¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/compose/ui/modifier/EmptyMap;", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "<init>", "()V", "Landroidx/compose/ui/modifier/ModifierLocal;", "p0", "", "IsEnabledMessage", "(Landroidx/compose/ui/modifier/ModifierLocal;)Z", "T", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/modifier/ModifierLocal;)Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class EmptyMap extends ModifierLocalMap {
    public static final EmptyMap INSTANCE = new EmptyMap();

    @Override // androidx.compose.ui.modifier.ModifierLocalMap
    public final boolean IsEnabledMessage(ModifierLocal<?> p0) {
        return false;
    }

    private EmptyMap() {
        super(null);
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalMap
    public final <T> T IsEnabledMessageCompanion(ModifierLocal<T> p0) {
        throw new IllegalStateException("".toString());
    }
}

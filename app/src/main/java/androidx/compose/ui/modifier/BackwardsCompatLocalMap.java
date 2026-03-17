package androidx.compose.ui.modifier;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\b\u001a\u00020\u00072\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0090\u0002¢\u0006\u0004\b\b\u0010\tJ&\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0090\u0002¢\u0006\u0004\b\u000b\u0010\fR \u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006@\u0007X\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010\r\"\u0004\b\u000b\u0010\u0005"}, d2 = {"Landroidx/compose/ui/modifier/BackwardsCompatLocalMap;", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "Landroidx/compose/ui/modifier/ModifierLocalProvider;", "p0", "<init>", "(Landroidx/compose/ui/modifier/ModifierLocalProvider;)V", "Landroidx/compose/ui/modifier/ModifierLocal;", "", "IsEnabledMessage", "(Landroidx/compose/ui/modifier/ModifierLocal;)Z", "T", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/modifier/ModifierLocal;)Ljava/lang/Object;", "Landroidx/compose/ui/modifier/ModifierLocalProvider;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BackwardsCompatLocalMap extends ModifierLocalMap {
    private ModifierLocalProvider<?> IsEnabledMessageCompanion;

    public BackwardsCompatLocalMap(ModifierLocalProvider<?> modifierLocalProvider) {
        super(null);
        this.IsEnabledMessageCompanion = modifierLocalProvider;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalMap
    public final <T> T IsEnabledMessageCompanion(ModifierLocal<T> p0) {
        if (p0 != this.IsEnabledMessageCompanion.ColorUtilsCompanion()) {
            throw new IllegalStateException("Check failed.".toString());
        }
        return (T) this.IsEnabledMessageCompanion.IsEnabledMessage();
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalMap
    public final boolean IsEnabledMessage(ModifierLocal<?> p0) {
        return p0 == this.IsEnabledMessageCompanion.ColorUtilsCompanion();
    }

    public final void IsEnabledMessageCompanion(ModifierLocalProvider<?> modifierLocalProvider) {
        this.IsEnabledMessageCompanion = modifierLocalProvider;
    }
}

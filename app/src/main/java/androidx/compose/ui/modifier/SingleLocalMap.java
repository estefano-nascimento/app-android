package androidx.compose.ui.modifier;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0090\u0002¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\n\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0090\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR/\u0010\f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000e8C@CX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0007\u0010\u0011\"\u0004\b\n\u0010\u0012"}, d2 = {"Landroidx/compose/ui/modifier/SingleLocalMap;", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "Landroidx/compose/ui/modifier/ModifierLocal;", "p0", "<init>", "(Landroidx/compose/ui/modifier/ModifierLocal;)V", "", "IsEnabledMessage", "(Landroidx/compose/ui/modifier/ModifierLocal;)Z", "T", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/modifier/ModifierLocal;)Ljava/lang/Object;", "ColorUtilsCompanion", "Landroidx/compose/ui/modifier/ModifierLocal;", "", "ColorUtils", "Landroidx/compose/runtime/MutableState;", "()Ljava/lang/Object;", "(Ljava/lang/Object;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SingleLocalMap extends ModifierLocalMap {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableState ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final ModifierLocal<?> IsEnabledMessageCompanion;

    public SingleLocalMap(ModifierLocal<?> modifierLocal) {
        super(null);
        this.IsEnabledMessageCompanion = modifierLocal;
        this.ColorUtilsCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
    }

    private final Object IsEnabledMessage() {
        return this.ColorUtilsCompanion.IsEnabledMessage();
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalMap
    public final <T> T IsEnabledMessageCompanion(ModifierLocal<T> p0) {
        if (p0 != this.IsEnabledMessageCompanion) {
            throw new IllegalStateException("Check failed.".toString());
        }
        T t = (T) IsEnabledMessage();
        if (t == null) {
            return null;
        }
        return t;
    }

    final void IsEnabledMessageCompanion(Object obj) {
        this.ColorUtilsCompanion.IsEnabledMessage(obj);
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalMap
    public final boolean IsEnabledMessage(ModifierLocal<?> p0) {
        return p0 == this.IsEnabledMessageCompanion;
    }
}

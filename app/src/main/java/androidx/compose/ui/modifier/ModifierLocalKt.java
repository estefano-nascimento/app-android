package androidx.compose.ui.modifier;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lkotlin/Function0;", "p0", "Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "ColorUtils", "(Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/modifier/ProvidableModifierLocal;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ModifierLocalKt {
    public static final <T> ProvidableModifierLocal<T> ColorUtils(Function0<? extends T> function0) {
        return new ProvidableModifierLocal<>(function0);
    }
}

package androidx.compose.ui.modifier;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00028\u00008'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/modifier/ModifierLocalProvider;", "T", "Landroidx/compose/ui/Modifier$Element;", "Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "ColorUtilsCompanion", "()Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "IsEnabledMessage", "()Ljava/lang/Object;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface ModifierLocalProvider<T> extends Modifier.Element {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    ProvidableModifierLocal<T> ColorUtilsCompanion();

    T IsEnabledMessage();
}

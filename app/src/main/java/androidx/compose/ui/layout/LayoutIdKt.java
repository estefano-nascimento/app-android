package androidx.compose.ui.layout;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u00058G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/Modifier;", "", "p0", "IsEnabledMessage", "(Landroidx/compose/ui/Modifier;Ljava/lang/Object;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/layout/Measurable;", "ColorUtils", "(Landroidx/compose/ui/layout/Measurable;)Ljava/lang/Object;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LayoutIdKt {
    public static final Modifier IsEnabledMessage(Modifier modifier, Object obj) {
        return modifier.FlutterError(new LayoutIdElement(obj));
    }

    public static final Object ColorUtils(Measurable measurable) {
        Object objFlutterError = measurable.getICustomTabsServiceDefault();
        LayoutIdParentData layoutIdParentData = objFlutterError instanceof LayoutIdParentData ? (LayoutIdParentData) objFlutterError : null;
        if (layoutIdParentData != null) {
            return layoutIdParentData.getIsEnabledMessage();
        }
        return null;
    }
}

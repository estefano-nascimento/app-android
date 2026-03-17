package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/PathEffect;", "Landroid/graphics/PathEffect;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/graphics/PathEffect;)Landroid/graphics/PathEffect;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidPathEffect_androidKt {
    public static final android.graphics.PathEffect IsEnabledMessageCompanion(PathEffect pathEffect) {
        Intrinsics.checkNotNull(pathEffect, "");
        return ((AndroidPathEffect) pathEffect).getColorUtils();
    }
}

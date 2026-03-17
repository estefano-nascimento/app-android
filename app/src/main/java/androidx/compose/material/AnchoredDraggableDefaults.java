package androidx.compose.material;

import androidx.compose.animation.core.SpringSpec;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048G¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/material/AnchoredDraggableDefaults;", "", "<init>", "()V", "Landroidx/compose/animation/core/SpringSpec;", "", "ColorUtils", "Landroidx/compose/animation/core/SpringSpec;", "IsEnabledMessage", "()Landroidx/compose/animation/core/SpringSpec;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AnchoredDraggableDefaults {
    public static final AnchoredDraggableDefaults INSTANCE = new AnchoredDraggableDefaults();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final SpringSpec<Float> IsEnabledMessageCompanion = new SpringSpec<>(0.0f, 0.0f, null, 7, null);

    private AnchoredDraggableDefaults() {
    }

    public static SpringSpec<Float> IsEnabledMessage() {
        return IsEnabledMessageCompanion;
    }
}

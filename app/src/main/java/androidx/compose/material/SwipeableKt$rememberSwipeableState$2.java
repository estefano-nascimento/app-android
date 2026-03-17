package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpec;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "T", "Landroidx/compose/material/SwipeableState;", "ColorUtils", "()Landroidx/compose/material/SwipeableState;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class SwipeableKt$rememberSwipeableState$2<T> extends Lambda implements Function0<SwipeableState<T>> {
    final /* synthetic */ AnimationSpec<Float> $ColorUtils;
    final /* synthetic */ T $ColorUtilsCompanion;
    final /* synthetic */ Function1<T, Boolean> $IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
    public final SwipeableState<T> invoke() {
        return new SwipeableState<>(this.$ColorUtilsCompanion, this.$ColorUtils, this.$IsEnabledMessage);
    }
}

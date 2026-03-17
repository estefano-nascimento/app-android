package androidx.compose.material3;

import androidx.compose.ui.unit.Density;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018BF\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0017\u0010\u000b\u001a\u0013\u0012\t\u0012\u00070\t¢\u0006\u0002\b\n\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\f\u0010\rR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e8\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0011\u001a\u00020\u00048\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017"}, d2 = {"Landroidx/compose/material3/SwipeToDismissBoxState;", "", "Landroidx/compose/material3/SwipeToDismissBoxValue;", "p0", "Landroidx/compose/ui/unit/Density;", "p1", "Lkotlin/Function1;", "", "p2", "", "Lkotlin/ParameterName;", "p3", "<init>", "(Landroidx/compose/material3/SwipeToDismissBoxValue;Landroidx/compose/ui/unit/Density;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/material3/AnchoredDraggableState;", "IsEnabledMessageCompanion", "Landroidx/compose/material3/AnchoredDraggableState;", "ColorUtilsCompanion", "()Landroidx/compose/material3/AnchoredDraggableState;", "ColorUtils", "IsEnabledMessage", "Landroidx/compose/ui/unit/Density;", "FlutterError", "()Landroidx/compose/ui/unit/Density;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SwipeToDismissBoxState {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Density ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final AnchoredDraggableState<SwipeToDismissBoxValue> ColorUtils;

    public SwipeToDismissBoxState(SwipeToDismissBoxValue swipeToDismissBoxValue, Density density, Function1<? super SwipeToDismissBoxValue, Boolean> function1, Function1<? super Float, Float> function12) {
        this.ColorUtilsCompanion = density;
        AnchoredDraggableDefaults anchoredDraggableDefaults = AnchoredDraggableDefaults.INSTANCE;
        this.ColorUtils = new AnchoredDraggableState<>(swipeToDismissBoxValue, function12, new Function0<Float>() { // from class: androidx.compose.material3.SwipeToDismissBoxState$anchoredDraggableState$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final Float invoke() {
                return Float.valueOf(this.IsEnabledMessage.getColorUtilsCompanion().IsEnabledMessageCompanion(SwipeToDismissBoxKt.FlutterError));
            }

            {
                super(0);
            }
        }, AnchoredDraggableDefaults.IsEnabledMessageCompanion(), function1);
    }

    /* JADX INFO: renamed from: androidx.compose.material3.SwipeToDismissBoxState$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/material3/SwipeToDismissBoxValue;", "p0", "", "IsEnabledMessageCompanion", "(Landroidx/compose/material3/SwipeToDismissBoxValue;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function1<SwipeToDismissBoxValue, Boolean> {
        public static final AnonymousClass1 ColorUtils = new AnonymousClass1();

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(SwipeToDismissBoxValue swipeToDismissBoxValue) {
            return Boolean.TRUE;
        }

        AnonymousClass1() {
            super(1);
        }
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final Density getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public final AnchoredDraggableState<SwipeToDismissBoxValue> ColorUtilsCompanion() {
        return this.ColorUtils;
    }
}

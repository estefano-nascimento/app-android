package androidx.compose.material;

import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000f8\u0000@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Landroidx/compose/material/DrawerState;", "", "Landroidx/compose/material/DrawerValue;", "p0", "Lkotlin/Function1;", "", "p1", "<init>", "(Landroidx/compose/material/DrawerValue;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/material/AnchoredDraggableState;", "ColorUtilsCompanion", "Landroidx/compose/material/AnchoredDraggableState;", "ColorUtils", "()Landroidx/compose/material/AnchoredDraggableState;", "FlutterError", "Landroidx/compose/ui/unit/Density;", "IsEnabledMessage", "Landroidx/compose/ui/unit/Density;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DrawerState {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final AnchoredDraggableState<DrawerValue> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    Density ColorUtils;

    public DrawerState(DrawerValue drawerValue, Function1<? super DrawerValue, Boolean> function1) {
        this.FlutterError = new AnchoredDraggableState<>(drawerValue, new Function1<Float, Float>() { // from class: androidx.compose.material.DrawerState$anchoredDraggableState$1
            public final Float ColorUtils(float f) {
                return Float.valueOf(DrawerState.ColorUtilsCompanion(this.IsEnabledMessageCompanion).IsEnabledMessageCompanion(DrawerKt.ColorUtilsCompanion));
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Float invoke(Float f) {
                return ColorUtils(f.floatValue());
            }

            {
                super(1);
            }
        }, new Function0<Float>() { // from class: androidx.compose.material.DrawerState$anchoredDraggableState$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public final Float invoke() {
                return Float.valueOf(DrawerState.ColorUtilsCompanion(this.ColorUtilsCompanion).IsEnabledMessageCompanion(DrawerKt.ColorUtils));
            }

            {
                super(0);
            }
        }, DrawerKt.IsEnabledMessageCompanion, function1);
    }

    public static final /* synthetic */ Density ColorUtilsCompanion(DrawerState drawerState) {
        Density density = drawerState.ColorUtils;
        if (density != null) {
            return density;
        }
        StringBuilder sb = new StringBuilder("The density on DrawerState (");
        sb.append(drawerState);
        sb.append(") was not set. Did you use DrawerState with the Drawer composable?");
        throw new IllegalArgumentException(sb.toString().toString());
    }

    /* JADX INFO: renamed from: androidx.compose.material.DrawerState$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/material/DrawerValue;", "p0", "", "IsEnabledMessage", "(Landroidx/compose/material/DrawerValue;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function1<DrawerValue, Boolean> {
        public static final AnonymousClass1 IsEnabledMessageCompanion = new AnonymousClass1();

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(DrawerValue drawerValue) {
            return Boolean.TRUE;
        }

        AnonymousClass1() {
            super(1);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/compose/material/DrawerState$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/material/DrawerValue;", "", "p0", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/material/DrawerState;", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/Saver;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static Saver<DrawerState, DrawerValue> IsEnabledMessageCompanion(final Function1<? super DrawerValue, Boolean> p0) {
            return SaverKt.ColorUtilsCompanion(new Function2<SaverScope, DrawerState, DrawerValue>() { // from class: androidx.compose.material.DrawerState$Companion$Saver$1
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
                public final DrawerValue invoke(SaverScope saverScope, DrawerState drawerState) {
                    return drawerState.FlutterError.WakelockPlusApiCompanion();
                }
            }, new Function1<DrawerValue, DrawerState>() { // from class: androidx.compose.material.DrawerState$Companion$Saver$2
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                public final DrawerState invoke(DrawerValue drawerValue) {
                    return new DrawerState(drawerValue, p0);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }
            });
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final AnchoredDraggableState<DrawerValue> ColorUtils() {
        return this.FlutterError;
    }
}

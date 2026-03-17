package androidx.compose.material;

import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.unit.Density;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0000@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u001a\u0010\n\u001a\u00020\u00118\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014"}, d2 = {"Landroidx/compose/material/BottomDrawerState;", "", "Landroidx/compose/material/BottomDrawerValue;", "p0", "Lkotlin/Function1;", "", "p1", "<init>", "(Landroidx/compose/material/BottomDrawerValue;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/material/AnchoredDraggableState;", "ColorUtilsCompanion", "Landroidx/compose/material/AnchoredDraggableState;", "()Landroidx/compose/material/AnchoredDraggableState;", "FlutterError", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/unit/Density;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "IsEnabledMessage", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "()Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BottomDrawerState {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final AnchoredDraggableState<BottomDrawerValue> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    Density IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final NestedScrollConnection ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int ColorUtils = 8;

    @Deprecated(message = "This constructor is deprecated. Density must be provided by the component. Please use the constructor that provides a [Density].", replaceWith = @ReplaceWith(expression = "\n            BottomDrawerState(\n                initialValue = initialValue,\n                density =,\n                confirmStateChange = confirmStateChange\n            )\n            ", imports = {}))
    public BottomDrawerState(BottomDrawerValue bottomDrawerValue, Function1<? super BottomDrawerValue, Boolean> function1) {
        AnchoredDraggableState<BottomDrawerValue> anchoredDraggableState = new AnchoredDraggableState<>(bottomDrawerValue, new Function1<Float, Float>() { // from class: androidx.compose.material.BottomDrawerState$anchoredDraggableState$1
            public final Float IsEnabledMessage(float f) {
                return Float.valueOf(BottomDrawerState.ColorUtils(this.IsEnabledMessageCompanion).IsEnabledMessageCompanion(DrawerKt.ColorUtilsCompanion));
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Float invoke(Float f) {
                return IsEnabledMessage(f.floatValue());
            }

            {
                super(1);
            }
        }, new Function0<Float>() { // from class: androidx.compose.material.BottomDrawerState$anchoredDraggableState$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final Float invoke() {
                return Float.valueOf(BottomDrawerState.ColorUtils(this.FlutterError).IsEnabledMessageCompanion(DrawerKt.ColorUtils));
            }

            {
                super(0);
            }
        }, DrawerKt.IsEnabledMessageCompanion, function1);
        this.FlutterError = anchoredDraggableState;
        this.ColorUtilsCompanion = DrawerKt.IsEnabledMessage(anchoredDraggableState);
    }

    public static final /* synthetic */ Density ColorUtils(BottomDrawerState bottomDrawerState) {
        Density density = bottomDrawerState.IsEnabledMessageCompanion;
        if (density != null) {
            return density;
        }
        StringBuilder sb = new StringBuilder("The density on BottomDrawerState (");
        sb.append(bottomDrawerState);
        sb.append(") was not set. Did you use BottomDrawer with the BottomDrawer composable?");
        throw new IllegalArgumentException(sb.toString().toString());
    }

    /* JADX INFO: renamed from: androidx.compose.material.BottomDrawerState$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/material/BottomDrawerValue;", "p0", "", "IsEnabledMessage", "(Landroidx/compose/material/BottomDrawerValue;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function1<BottomDrawerValue, Boolean> {
        public static final AnonymousClass1 ColorUtils = new AnonymousClass1();

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(BottomDrawerValue bottomDrawerValue) {
            return Boolean.TRUE;
        }

        AnonymousClass1() {
            super(1);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Landroidx/compose/material/BottomDrawerState$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Density;", "p0", "Lkotlin/Function1;", "Landroidx/compose/material/BottomDrawerValue;", "", "p1", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/material/BottomDrawerState;", "ColorUtilsCompanion", "(Landroidx/compose/ui/unit/Density;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/Saver;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static Saver<BottomDrawerState, BottomDrawerValue> ColorUtilsCompanion(final Density p0, final Function1<? super BottomDrawerValue, Boolean> p1) {
            return SaverKt.ColorUtilsCompanion(new Function2<SaverScope, BottomDrawerState, BottomDrawerValue>() { // from class: androidx.compose.material.BottomDrawerState$Companion$Saver$1
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                public final BottomDrawerValue invoke(SaverScope saverScope, BottomDrawerState bottomDrawerState) {
                    return bottomDrawerState.ColorUtilsCompanion().WakelockPlusApiCompanion();
                }
            }, new Function1<BottomDrawerValue, BottomDrawerState>() { // from class: androidx.compose.material.BottomDrawerState$Companion$Saver$2
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
                public final BottomDrawerState invoke(BottomDrawerValue bottomDrawerValue) {
                    return DrawerKt.IsEnabledMessageCompanion(bottomDrawerValue, p0, p1);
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

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final NestedScrollConnection getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public final AnchoredDraggableState<BottomDrawerValue> ColorUtilsCompanion() {
        return this.FlutterError;
    }
}

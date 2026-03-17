package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000eR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f8\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R/\u0010\u0012\u001a\u0004\u0018\u00010\u00142\b\u0010\u0003\u001a\u0004\u0018\u00010\u00148A@AX\u0081\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0010\u0010\u0016\"\u0004\b\u0012\u0010\u0017R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u00188\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019"}, d2 = {"Landroidx/compose/material3/DrawerState;", "", "Landroidx/compose/material3/DrawerValue;", "p0", "Lkotlin/Function1;", "", "p1", "<init>", "(Landroidx/compose/material3/DrawerValue;Lkotlin/jvm/functions/Function1;)V", "", "ColorUtils", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "IsEnabledMessageCompanion", "()F", "Landroidx/compose/material3/AnchoredDraggableState;", "ColorUtilsCompanion", "Landroidx/compose/material3/AnchoredDraggableState;", "IsEnabledMessage", "()Landroidx/compose/material3/AnchoredDraggableState;", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/ui/unit/Density;", "(Landroidx/compose/ui/unit/Density;)V", "Landroidx/compose/runtime/State;", "Landroidx/compose/runtime/State;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DrawerState {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final AnchoredDraggableState<DrawerValue> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final State<Float> ColorUtilsCompanion = new State<Float>() { // from class: androidx.compose.material3.DrawerState$offset$1
        @Override // androidx.compose.runtime.State
        /* JADX INFO: renamed from: IsEnabledMessage */
        public final /* synthetic */ Float getIsEnabledMessage() {
            return Float.valueOf(this.IsEnabledMessageCompanion.IsEnabledMessage().WakelockPlusApiCompanion());
        }
    };

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableState IsEnabledMessage = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);

    public DrawerState(DrawerValue drawerValue, Function1<? super DrawerValue, Boolean> function1) {
        this.ColorUtils = new AnchoredDraggableState<>(drawerValue, new Function1<Float, Float>() { // from class: androidx.compose.material3.DrawerState$anchoredDraggableState$1
            public final Float ColorUtilsCompanion(float f) {
                return Float.valueOf(f * NavigationDrawerKt.ColorUtilsCompanion);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Float invoke(Float f) {
                return ColorUtilsCompanion(f.floatValue());
            }
        }, new Function0<Float>() { // from class: androidx.compose.material3.DrawerState$anchoredDraggableState$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final Float invoke() {
                return Float.valueOf(DrawerState.ColorUtilsCompanion(this.ColorUtilsCompanion).IsEnabledMessageCompanion(NavigationDrawerKt.IsEnabledMessage));
            }

            {
                super(0);
            }
        }, NavigationDrawerKt.ColorUtils, function1);
    }

    /* JADX INFO: renamed from: androidx.compose.material3.DrawerState$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/material3/DrawerValue;", "p0", "", "ColorUtilsCompanion", "(Landroidx/compose/material3/DrawerValue;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function1<DrawerValue, Boolean> {
        public static final AnonymousClass1 IsEnabledMessageCompanion = new AnonymousClass1();

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(DrawerValue drawerValue) {
            return Boolean.TRUE;
        }

        AnonymousClass1() {
            super(1);
        }
    }

    public final Object ColorUtils(Continuation<? super Unit> continuation) throws Throwable {
        Object objIsEnabledMessageCompanion = AnchoredDraggableState.IsEnabledMessageCompanion(this.ColorUtils, DrawerValue.Closed, new DrawerState$animateTo$3(this, this.ColorUtils.ToggleMessage(), NavigationDrawerKt.ColorUtils, null), continuation);
        if (objIsEnabledMessageCompanion != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objIsEnabledMessageCompanion = Unit.INSTANCE;
        }
        return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
    }

    public final Density ColorUtilsCompanion() {
        return (Density) this.IsEnabledMessage.getIsEnabledMessage();
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/compose/material3/DrawerState$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/material3/DrawerValue;", "", "p0", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/material3/DrawerState;", "FlutterError", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/Saver;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static Saver<DrawerState, DrawerValue> FlutterError(final Function1<? super DrawerValue, Boolean> p0) {
            return SaverKt.ColorUtilsCompanion(new Function2<SaverScope, DrawerState, DrawerValue>() { // from class: androidx.compose.material3.DrawerState$Companion$Saver$1
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
                public final DrawerValue invoke(SaverScope saverScope, DrawerState drawerState) {
                    return drawerState.ColorUtils.ToggleMessageCompanion();
                }
            }, new Function1<DrawerValue, DrawerState>() { // from class: androidx.compose.material3.DrawerState$Companion$Saver$2
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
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

    public final void IsEnabledMessage(Density density) {
        this.IsEnabledMessage.IsEnabledMessage(density);
    }

    public static final /* synthetic */ Density ColorUtilsCompanion(DrawerState drawerState) {
        Density densityColorUtilsCompanion = drawerState.ColorUtilsCompanion();
        if (densityColorUtilsCompanion != null) {
            return densityColorUtilsCompanion;
        }
        StringBuilder sb = new StringBuilder("The density on BottomDrawerState (");
        sb.append(drawerState);
        sb.append(") was not set. Did you use BottomDrawer with the BottomDrawer composable?");
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public final float IsEnabledMessageCompanion() {
        AnchoredDraggableState<DrawerValue> anchoredDraggableState = this.ColorUtils;
        if (!(!Float.isNaN(anchoredDraggableState.WakelockPlusApiCompanion()))) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?".toString());
        }
        return anchoredDraggableState.WakelockPlusApiCompanion();
    }

    public final AnchoredDraggableState<DrawerValue> IsEnabledMessage() {
        return this.ColorUtils;
    }
}

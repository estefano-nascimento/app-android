package androidx.compose.material3;

import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aBC\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fB;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0011\u0010\u0010R\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0001@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0000@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u000f\u001a\u00020\u00028\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0015\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u00028\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u0018"}, d2 = {"Landroidx/compose/material3/SheetState;", "", "", "p0", "Landroidx/compose/ui/unit/Density;", "p1", "Landroidx/compose/material3/SheetValue;", "p2", "Lkotlin/Function1;", "p3", "p4", "<init>", "(ZLandroidx/compose/ui/unit/Density;Landroidx/compose/material3/SheetValue;Lkotlin/jvm/functions/Function1;Z)V", "(ZLandroidx/compose/material3/SheetValue;Lkotlin/jvm/functions/Function1;Z)V", "", "ColorUtils", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IsEnabledMessageCompanion", "Landroidx/compose/material3/AnchoredDraggableState;", "ColorUtilsCompanion", "Landroidx/compose/material3/AnchoredDraggableState;", "IsEnabledMessage", "Landroidx/compose/ui/unit/Density;", "Z", "()Z", "FlutterError", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SheetState {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    AnchoredDraggableState<SheetValue> IsEnabledMessageCompanion;
    private final boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    Density ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean ColorUtils;

    @Deprecated(message = "This constructor is deprecated. Please use the constructor that provides a [Density]", replaceWith = @ReplaceWith(expression = "SheetState(skipPartiallyExpanded, LocalDensity.current, initialValue, confirmValueChange, skipHiddenState)", imports = {}))
    private SheetState(boolean z, SheetValue sheetValue, Function1<? super SheetValue, Boolean> function1, boolean z2) {
        this.FlutterError = z;
        this.ColorUtils = z2;
        if (z && sheetValue == SheetValue.PartiallyExpanded) {
            throw new IllegalArgumentException("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.".toString());
        }
        if (z2 && sheetValue == SheetValue.Hidden) {
            throw new IllegalArgumentException("The initial value must not be set to Hidden if skipHiddenState is set to true.".toString());
        }
        AnchoredDraggableDefaults anchoredDraggableDefaults = AnchoredDraggableDefaults.INSTANCE;
        this.IsEnabledMessageCompanion = new AnchoredDraggableState<>(sheetValue, new Function1<Float, Float>() { // from class: androidx.compose.material3.SheetState$anchoredDraggableState$1
            public final Float IsEnabledMessage(float f) {
                return Float.valueOf(SheetState.FlutterError(this.ColorUtilsCompanion).IsEnabledMessageCompanion(Dp.FlutterError(56.0f)));
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Float invoke(Float f) {
                return IsEnabledMessage(f.floatValue());
            }

            {
                super(1);
            }
        }, new Function0<Float>() { // from class: androidx.compose.material3.SheetState$anchoredDraggableState$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final Float invoke() {
                return Float.valueOf(SheetState.FlutterError(this.FlutterError).IsEnabledMessageCompanion(Dp.FlutterError(125.0f)));
            }

            {
                super(0);
            }
        }, AnchoredDraggableDefaults.IsEnabledMessageCompanion(), function1);
    }

    public static final /* synthetic */ Density FlutterError(SheetState sheetState) {
        Density density = sheetState.ColorUtilsCompanion;
        if (density != null) {
            return density;
        }
        throw new IllegalArgumentException("SheetState did not have a density attached. Are you using SheetState with BottomSheetScaffold or ModalBottomSheet component?".toString());
    }

    public /* synthetic */ SheetState(boolean z, SheetValue sheetValue, AnonymousClass1 anonymousClass1, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? SheetValue.Hidden : sheetValue, (i & 4) != 0 ? new Function1<SheetValue, Boolean>() { // from class: androidx.compose.material3.SheetState.1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(SheetValue sheetValue2) {
                return Boolean.TRUE;
            }
        } : anonymousClass1, (i & 8) != 0 ? false : z2);
    }

    public /* synthetic */ SheetState(boolean z, Density density, SheetValue sheetValue, AnonymousClass2 anonymousClass2, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, density, (i & 4) != 0 ? SheetValue.Hidden : sheetValue, (i & 8) != 0 ? new Function1<SheetValue, Boolean>() { // from class: androidx.compose.material3.SheetState.2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(SheetValue sheetValue2) {
                return Boolean.TRUE;
            }
        } : anonymousClass2, (i & 16) != 0 ? false : z2);
    }

    public SheetState(boolean z, Density density, SheetValue sheetValue, Function1<? super SheetValue, Boolean> function1, boolean z2) {
        this(z, sheetValue, function1, z2);
        this.ColorUtilsCompanion = density;
    }

    public final Object IsEnabledMessageCompanion(Continuation<? super Unit> continuation) throws Throwable {
        if (!(!this.FlutterError)) {
            throw new IllegalStateException("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.".toString());
        }
        Object objIsEnabledMessageCompanion = IsEnabledMessageCompanion(this, SheetValue.PartiallyExpanded, continuation);
        return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
    }

    public final Object ColorUtils(Continuation<? super Unit> continuation) throws Throwable {
        if (!(!this.ColorUtils)) {
            throw new IllegalStateException("Attempted to animate to hidden when skipHiddenState was enabled. Set skipHiddenState to false to use this function.".toString());
        }
        Object objIsEnabledMessageCompanion = IsEnabledMessageCompanion(this, SheetValue.Hidden, continuation);
        return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(SheetState sheetState, SheetValue sheetValue, Continuation continuation) throws Throwable {
        Object objIsEnabledMessageCompanion = AnchoredDraggableKt.IsEnabledMessageCompanion(sheetState.IsEnabledMessageCompanion, sheetValue, sheetState.IsEnabledMessageCompanion.ToggleMessage(), continuation);
        return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/compose/material3/SheetState$Companion;", "", "<init>", "()V", "", "p0", "Lkotlin/Function1;", "Landroidx/compose/material3/SheetValue;", "p1", "Landroidx/compose/ui/unit/Density;", "p2", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/material3/SheetState;", "ColorUtils", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/unit/Density;)Landroidx/compose/runtime/saveable/Saver;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static Saver<SheetState, SheetValue> ColorUtils(final boolean p0, final Function1<? super SheetValue, Boolean> p1, final Density p2) {
            return SaverKt.ColorUtilsCompanion(new Function2<SaverScope, SheetState, SheetValue>() { // from class: androidx.compose.material3.SheetState$Companion$Saver$1
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
                public final SheetValue invoke(SaverScope saverScope, SheetState sheetState) {
                    return sheetState.IsEnabledMessageCompanion.ToggleMessageCompanion();
                }
            }, new Function1<SheetValue, SheetState>() { // from class: androidx.compose.material3.SheetState$Companion$Saver$2
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
                public final SheetState invoke(SheetValue sheetValue) {
                    return new SheetState(p0, p2, sheetValue, p1, false, 16, null);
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

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final boolean getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final boolean getColorUtils() {
        return this.ColorUtils;
    }
}

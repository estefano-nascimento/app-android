package androidx.compose.foundation.layout;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.modifier.ModifierLocalConsumer;
import androidx.compose.ui.modifier.ModifierLocalProvider;
import androidx.compose.ui.modifier.ModifierLocalReadScope;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.unit.ConstraintsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J&\u0010\u0011\u001a\u00020\u0017*\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0015H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0018R+\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048C@CX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u0007R\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u001f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010 R+\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b!\u0010\u001b\"\u0004\b\u0011\u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/layout/InsetsPaddingModifier;", "Landroidx/compose/ui/layout/LayoutModifier;", "Landroidx/compose/ui/modifier/ModifierLocalConsumer;", "Landroidx/compose/ui/modifier/ModifierLocalProvider;", "Landroidx/compose/foundation/layout/WindowInsets;", "p0", "<init>", "(Landroidx/compose/foundation/layout/WindowInsets;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/ui/modifier/ModifierLocalReadScope;", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/modifier/ModifierLocalReadScope;)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "p1", "Landroidx/compose/ui/layout/MeasureResult;", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "ColorUtils", "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/foundation/layout/WindowInsets;", "IsEnabledMessage", "FlutterError", "Landroidx/compose/foundation/layout/WindowInsets;", "Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "()Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InsetsPaddingModifier implements LayoutModifier, ModifierLocalConsumer, ModifierLocalProvider<WindowInsets> {
    private final MutableState ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final WindowInsets IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableState FlutterError;

    public InsetsPaddingModifier(WindowInsets windowInsets) {
        this.IsEnabledMessage = windowInsets;
        this.FlutterError = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(windowInsets, null, 2, null);
        this.ColorUtils = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(windowInsets, null, 2, null);
    }

    private final WindowInsets IsEnabledMessageCompanion() {
        return (WindowInsets) this.FlutterError.getIsEnabledMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // androidx.compose.ui.modifier.ModifierLocalProvider
    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
    public final WindowInsets IsEnabledMessage() {
        return (WindowInsets) this.ColorUtils.getIsEnabledMessage();
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final MeasureResult ColorUtilsCompanion(MeasureScope measureScope, Measurable measurable, long j) {
        MeasureScope measureScope2 = measureScope;
        final int iColorUtilsCompanion = IsEnabledMessageCompanion().ColorUtilsCompanion(measureScope2, measureScope.getColorUtilsCompanion());
        final int iIsEnabledMessage = IsEnabledMessageCompanion().IsEnabledMessage(measureScope2);
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion().IsEnabledMessageCompanion(measureScope2, measureScope.getColorUtilsCompanion()) + iColorUtilsCompanion;
        int iIsEnabledMessageCompanion2 = IsEnabledMessageCompanion().IsEnabledMessageCompanion(measureScope2) + iIsEnabledMessage;
        final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(ConstraintsKt.FlutterError(j, -iIsEnabledMessageCompanion, -iIsEnabledMessageCompanion2));
        return measureScope.IsEnabledMessage(ConstraintsKt.ColorUtilsCompanion(j, placeableColorUtilsCompanion.Messages_gKt + iIsEnabledMessageCompanion), ConstraintsKt.ColorUtils(j, placeableColorUtilsCompanion.IsEnabledMessage + iIsEnabledMessageCompanion2), MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.InsetsPaddingModifier$measure$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                IsEnabledMessageCompanion(placementScope);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.IsEnabledMessage(placeableColorUtilsCompanion, iColorUtilsCompanion, iIsEnabledMessage, 0.0f);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalConsumer
    public final void ColorUtilsCompanion(ModifierLocalReadScope p0) {
        WindowInsets windowInsets = (WindowInsets) p0.ColorUtilsCompanion(WindowInsetsPaddingKt.ColorUtilsCompanion());
        ColorUtilsCompanion(WindowInsetsKt.IsEnabledMessageCompanion(this.IsEnabledMessage, windowInsets));
        IsEnabledMessage(WindowInsetsKt.FlutterError(windowInsets, this.IsEnabledMessage));
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalProvider
    public final ProvidableModifierLocal<WindowInsets> ColorUtilsCompanion() {
        return WindowInsetsPaddingKt.ColorUtilsCompanion();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 instanceof InsetsPaddingModifier) {
            return Intrinsics.areEqual(((InsetsPaddingModifier) p0).IsEnabledMessage, this.IsEnabledMessage);
        }
        return false;
    }

    public final int hashCode() {
        return this.IsEnabledMessage.hashCode();
    }

    private final void ColorUtilsCompanion(WindowInsets windowInsets) {
        this.FlutterError.IsEnabledMessage(windowInsets);
    }

    private final void IsEnabledMessage(WindowInsets windowInsets) {
        this.ColorUtils.IsEnabledMessage(windowInsets);
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ Modifier FlutterError(Modifier modifier) {
        return Modifier.CC.FlutterError(this, modifier);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final /* synthetic */ int IsEnabledMessage(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifier.CC.ColorUtilsCompanion(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final /* synthetic */ int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifier.CC.FlutterError(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final /* synthetic */ int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifier.CC.ColorUtils(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final /* synthetic */ int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifier.CC.IsEnabledMessageCompanion(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ Object ColorUtils(Object obj, Function2 function2) {
        return Modifier.Element.CC.IsEnabledMessageCompanion(this, obj, function2);
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ boolean IsEnabledMessageCompanion(Function1 function1) {
        return Modifier.Element.CC.IsEnabledMessageCompanion(this, function1);
    }
}

package androidx.compose.ui.layout;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u000b\u001a\u00020\n*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/layout/RootMeasurePolicy;", "Landroidx/compose/ui/node/LayoutNode$NoIntrinsicsMeasurePolicy;", "<init>", "()V", "Landroidx/compose/ui/layout/MeasureScope;", "", "Landroidx/compose/ui/layout/Measurable;", "p0", "Landroidx/compose/ui/unit/Constraints;", "p1", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RootMeasurePolicy extends LayoutNode.NoIntrinsicsMeasurePolicy {
    public static final RootMeasurePolicy INSTANCE = new RootMeasurePolicy();

    private RootMeasurePolicy() {
        super("Undefined intrinsics block and it is required");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final MeasureResult IsEnabledMessage(MeasureScope measureScope, List<? extends Measurable> list, long j) {
        if (!list.isEmpty()) {
            if (list.size() == 1) {
                final Placeable placeableColorUtilsCompanion = list.get(0).ColorUtilsCompanion(j);
                return measureScope.IsEnabledMessage(ConstraintsKt.ColorUtilsCompanion(j, placeableColorUtilsCompanion.Messages_gKt), ConstraintsKt.ColorUtils(j, placeableColorUtilsCompanion.IsEnabledMessage), MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.layout.RootMeasurePolicy$measure$2
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                        FlutterError(placementScope);
                        return Unit.INSTANCE;
                    }

                    public final void FlutterError(Placeable.PlacementScope placementScope) {
                        Placeable.PlacementScope.IsEnabledMessageCompanion(placementScope, placeableColorUtilsCompanion, 0, 0);
                    }

                    {
                        super(1);
                    }
                });
            }
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(list.get(i).ColorUtilsCompanion(j));
            }
            final ArrayList arrayList2 = arrayList;
            int size2 = arrayList2.size();
            int iMax = 0;
            int iMax2 = 0;
            for (int i2 = 0; i2 < size2; i2++) {
                Placeable placeable = (Placeable) arrayList2.get(i2);
                iMax = Math.max(placeable.Messages_gKt, iMax);
                iMax2 = Math.max(placeable.IsEnabledMessage, iMax2);
            }
            return measureScope.IsEnabledMessage(ConstraintsKt.ColorUtilsCompanion(j, iMax), ConstraintsKt.ColorUtils(j, iMax2), MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.layout.RootMeasurePolicy$measure$4
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                    FlutterError(placementScope);
                    return Unit.INSTANCE;
                }

                public final void FlutterError(Placeable.PlacementScope placementScope) {
                    List<Placeable> list2 = arrayList2;
                    int size3 = list2.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        Placeable.PlacementScope.IsEnabledMessageCompanion(placementScope, list2.get(i3), 0, 0);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }
            });
        }
        return measureScope.IsEnabledMessage(Constraints.WakelockPlusApi(j), Constraints.ToggleMessage(j), MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.layout.RootMeasurePolicy$measure$1
            public final void IsEnabledMessage(Placeable.PlacementScope placementScope) {
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                IsEnabledMessage(placementScope);
                return Unit.INSTANCE;
            }
        });
    }
}

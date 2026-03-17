package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\f\u001a\u00020\u000b*\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00072\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rR$\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\f\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material3/SegmentedButtonContentMeasurePolicy;", "Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "Lkotlinx/coroutines/CoroutineScope;", "p0", "<init>", "(Lkotlinx/coroutines/CoroutineScope;)V", "Landroidx/compose/ui/layout/MeasureScope;", "", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "p1", "Landroidx/compose/ui/layout/MeasureResult;", "FlutterError", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "IsEnabledMessage", "Landroidx/compose/animation/core/Animatable;", "IsEnabledMessageCompanion", "Ljava/lang/Integer;", "ColorUtils", "Lkotlinx/coroutines/CoroutineScope;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SegmentedButtonContentMeasurePolicy implements MultiContentMeasurePolicy {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CoroutineScope IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    Animatable<Integer, AnimationVector1D> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Integer ColorUtils;

    public SegmentedButtonContentMeasurePolicy(CoroutineScope coroutineScope) {
        this.IsEnabledMessageCompanion = coroutineScope;
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public final MeasureResult FlutterError(final MeasureScope measureScope, List<? extends List<? extends Measurable>> list, long j) {
        Object obj;
        Object obj2;
        Object obj3;
        int i = 0;
        List<? extends Measurable> list2 = list.get(0);
        int i2 = 1;
        List<? extends Measurable> list3 = list.get(1);
        ArrayList arrayList = new ArrayList(list2.size());
        int size = list2.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(list2.get(i3).ColorUtilsCompanion(j));
        }
        final ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList2.get(0);
            int i4 = ((Placeable) obj).Messages_gKt;
            int lastIndex = CollectionsKt.getLastIndex(arrayList2);
            if (lastIndex > 0) {
                int i5 = 1;
                while (true) {
                    Object obj4 = arrayList2.get(i5);
                    int i6 = ((Placeable) obj4).Messages_gKt;
                    if (i4 < i6) {
                        obj = obj4;
                        i4 = i6;
                    }
                    if (i5 == lastIndex) {
                        break;
                    }
                    i5++;
                }
            }
        }
        Placeable placeable = (Placeable) obj;
        int i7 = placeable != null ? placeable.Messages_gKt : 0;
        ArrayList arrayList3 = new ArrayList(list3.size());
        int size2 = list3.size();
        for (int i8 = 0; i8 < size2; i8++) {
            arrayList3.add(list3.get(i8).ColorUtilsCompanion(j));
        }
        final ArrayList arrayList4 = arrayList3;
        if (arrayList4.isEmpty()) {
            obj2 = null;
        } else {
            obj2 = arrayList4.get(0);
            int i9 = ((Placeable) obj2).Messages_gKt;
            int lastIndex2 = CollectionsKt.getLastIndex(arrayList4);
            if (lastIndex2 > 0) {
                int i10 = 1;
                while (true) {
                    Object obj5 = arrayList4.get(i10);
                    int i11 = ((Placeable) obj5).Messages_gKt;
                    if (i9 < i11) {
                        obj2 = obj5;
                        i9 = i11;
                    }
                    if (i10 == lastIndex2) {
                        break;
                    }
                    i10++;
                }
            }
        }
        Placeable placeable2 = (Placeable) obj2;
        Integer numValueOf = placeable2 != null ? Integer.valueOf(placeable2.Messages_gKt) : null;
        if (arrayList4.isEmpty()) {
            obj3 = null;
        } else {
            obj3 = arrayList4.get(0);
            int i12 = ((Placeable) obj3).IsEnabledMessage;
            int lastIndex3 = CollectionsKt.getLastIndex(arrayList4);
            if (lastIndex3 > 0) {
                while (true) {
                    Object obj6 = arrayList4.get(i2);
                    int i13 = ((Placeable) obj6).IsEnabledMessage;
                    if (i12 < i13) {
                        obj3 = obj6;
                        i12 = i13;
                    }
                    if (i2 == lastIndex3) {
                        break;
                    }
                    i2++;
                }
            }
        }
        Placeable placeable3 = (Placeable) obj3;
        int i14 = placeable3 != null ? placeable3.IsEnabledMessage : 0;
        SegmentedButtonDefaults segmentedButtonDefaults = SegmentedButtonDefaults.ColorUtilsCompanion;
        int iMax = Math.max(measureScope.ColorUtils(SegmentedButtonDefaults.ColorUtilsCompanion()), i7);
        int iColorUtils = measureScope.ColorUtils(SegmentedButtonKt.FlutterError);
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        if (i7 == 0) {
            SegmentedButtonDefaults segmentedButtonDefaults2 = SegmentedButtonDefaults.ColorUtilsCompanion;
            i = (-(measureScope.ColorUtils(SegmentedButtonDefaults.ColorUtilsCompanion()) + measureScope.ColorUtils(SegmentedButtonKt.FlutterError))) / 2;
        }
        final int i15 = i;
        Integer num = this.ColorUtils;
        if (num == null) {
            this.ColorUtils = Integer.valueOf(i15);
        } else {
            Animatable<Integer, AnimationVector1D> animatable = this.FlutterError;
            if (animatable == null) {
                Intrinsics.checkNotNull(num);
                IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
                animatable = new Animatable<>(num, VectorConvertersKt.Messages_gKt(), null, null, 12, null);
                this.FlutterError = animatable;
            }
            if (animatable.ColorUtils().intValue() != i15) {
                BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.IsEnabledMessageCompanion, null, null, new SegmentedButtonContentMeasurePolicy$measure$1(animatable, i15, null), 3, null);
            }
        }
        final int i16 = i14;
        return measureScope.IsEnabledMessage(iMax + iColorUtils + iIntValue, i14, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.SegmentedButtonContentMeasurePolicy$measure$2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                ColorUtilsCompanion(placementScope);
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(Placeable.PlacementScope placementScope) {
                List<Placeable> list4 = arrayList2;
                int i17 = i16;
                int size3 = list4.size();
                for (int i18 = 0; i18 < size3; i18++) {
                    Placeable placeable4 = list4.get(i18);
                    Placeable.PlacementScope.IsEnabledMessage(placeable4, 0, (i17 - placeable4.IsEnabledMessage) / 2, 0.0f);
                }
                MeasureScope measureScope2 = measureScope;
                SegmentedButtonDefaults segmentedButtonDefaults3 = SegmentedButtonDefaults.ColorUtilsCompanion;
                int iColorUtils2 = measureScope2.ColorUtils(SegmentedButtonDefaults.ColorUtilsCompanion());
                int iColorUtils3 = measureScope.ColorUtils(SegmentedButtonKt.FlutterError);
                Animatable<Integer, AnimationVector1D> animatable2 = this.FlutterError;
                int iIntValue2 = animatable2 != null ? ((Number) animatable2.ColorUtils.getIsEnabledMessage()).intValue() : i15;
                List<Placeable> list5 = arrayList4;
                int i19 = i16;
                int size4 = list5.size();
                for (int i20 = 0; i20 < size4; i20++) {
                    Placeable placeable5 = list5.get(i20);
                    Placeable.PlacementScope.IsEnabledMessage(placeable5, iColorUtils2 + iColorUtils3 + iIntValue2, (i19 - placeable5.IsEnabledMessage) / 2, 0.0f);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        });
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public final /* synthetic */ int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return MultiContentMeasurePolicy.CC.IsEnabledMessageCompanion(this, intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public final /* synthetic */ int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return MultiContentMeasurePolicy.CC.ColorUtils(this, intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public final /* synthetic */ int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return MultiContentMeasurePolicy.CC.FlutterError(this, intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public final /* synthetic */ int IsEnabledMessage(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return MultiContentMeasurePolicy.CC.ColorUtilsCompanion(this, intrinsicMeasureScope, list, i);
    }
}

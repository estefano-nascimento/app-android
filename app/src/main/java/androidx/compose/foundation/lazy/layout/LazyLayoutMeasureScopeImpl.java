package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.LayoutDirection;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007JH\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u00192\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00190\"2\u0017\u0010$\u001a\u0013\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0%¢\u0006\u0002\b(H\u0096\u0001J(\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020,H\u0016ø\u0001\u0000¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u0019*\u000200H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b1\u00102J\u0017\u0010/\u001a\u00020\u0019*\u000203H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b4\u00105J\u0016\u00106\u001a\u000200*\u000203H\u0016ø\u0001\u0000¢\u0006\u0004\b7\u00108J\u0019\u00106\u001a\u000200*\u00020\tH\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b9\u0010:J\u0019\u00106\u001a\u000200*\u00020\u0019H\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b9\u0010;J\u0016\u0010<\u001a\u00020=*\u00020>H\u0016ø\u0001\u0000¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\t*\u000200H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bB\u0010:J\u0017\u0010A\u001a\u00020\t*\u000203H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bC\u00108J\r\u0010D\u001a\u00020E*\u00020FH\u0097\u0001J\u0016\u0010G\u001a\u00020>*\u00020=H\u0016ø\u0001\u0000¢\u0006\u0004\bH\u0010@J\u0016\u0010I\u001a\u000203*\u000200H\u0016ø\u0001\u0000¢\u0006\u0004\bJ\u0010KJ\u0019\u0010I\u001a\u000203*\u00020\tH\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bL\u0010KJ\u0019\u0010I\u001a\u000203*\u00020\u0019H\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bL\u0010MR\u0014\u0010\b\u001a\u00020\t8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u00020\u0014X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R6\u0010\u0017\u001a*\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u0018j\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a`\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006N"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScopeImpl;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/ui/layout/MeasureScope;", "itemContentFactory", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory;", "subcomposeMeasureScope", "Landroidx/compose/ui/layout/SubcomposeMeasureScope;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory;Landroidx/compose/ui/layout/SubcomposeMeasureScope;)V", "density", "", "getDensity", "()F", "fontScale", "getFontScale", "isLookingAhead", "", "()Z", "itemProvider", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "placeablesCache", "Ljava/util/HashMap;", "", "", "Landroidx/compose/ui/layout/Placeable;", "Lkotlin/collections/HashMap;", TtmlNode.TAG_LAYOUT, "Landroidx/compose/ui/layout/MeasureResult;", "width", "height", "alignmentLines", "", "Landroidx/compose/ui/layout/AlignmentLine;", "placementBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "measure", FirebaseAnalytics.Param.INDEX, "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-0kLqBqw", "(IJ)Ljava/util/List;", "roundToPx", "Landroidx/compose/ui/unit/Dp;", "roundToPx-0680j_4", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "roundToPx--R2X_6o", "(J)I", "toDp", "toDp-GaN1DYA", "(J)F", "toDp-u2uoSUM", "(F)F", "(I)F", "toDpSize", "Landroidx/compose/ui/unit/DpSize;", "Landroidx/compose/ui/geometry/Size;", "toDpSize-k-rfVVM", "(J)J", "toPx", "toPx-0680j_4", "toPx--R2X_6o", "toRect", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/unit/DpRect;", "toSize", "toSize-XkaWNTQ", "toSp", "toSp-0xMU5do", "(F)J", "toSp-kPz2Gy4", "(I)J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyLayoutMeasureScopeImpl implements LazyLayoutMeasureScope, MeasureScope {
    private final LazyLayoutItemProvider ColorUtils;
    private final SubcomposeMeasureScope ColorUtilsCompanion;
    private final HashMap<Integer, List<Placeable>> FlutterError = new HashMap<>();
    private final LazyLayoutItemContentFactory IsEnabledMessage;

    public LazyLayoutMeasureScopeImpl(LazyLayoutItemContentFactory lazyLayoutItemContentFactory, SubcomposeMeasureScope subcomposeMeasureScope) {
        this.IsEnabledMessage = lazyLayoutItemContentFactory;
        this.ColorUtilsCompanion = subcomposeMeasureScope;
        this.ColorUtils = lazyLayoutItemContentFactory.IsEnabledMessageCompanion().invoke();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope
    public final List<Placeable> ColorUtils(int i, long j) {
        List<Placeable> list = this.FlutterError.get(Integer.valueOf(i));
        if (list != null) {
            return list;
        }
        Object objColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion(i);
        List<Measurable> listFlutterError = this.ColorUtilsCompanion.FlutterError(objColorUtilsCompanion, this.IsEnabledMessage.ColorUtilsCompanion(i, objColorUtilsCompanion, this.ColorUtils.IsEnabledMessageCompanion(i)));
        int size = listFlutterError.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(listFlutterError.get(i2).ColorUtilsCompanion(j));
        }
        ArrayList arrayList2 = arrayList;
        this.FlutterError.put(Integer.valueOf(i), arrayList2);
        return arrayList2;
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final float b_(long j) {
        return this.ColorUtilsCompanion.b_(j);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Density
    public final float a_(int i) {
        return this.ColorUtilsCompanion.a_(i);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float ColorUtilsCompanion(float f) {
        return this.ColorUtilsCompanion.ColorUtilsCompanion(f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final long IsEnabledMessage(float f) {
        return this.ColorUtilsCompanion.IsEnabledMessage(f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final long FlutterError(float f) {
        return this.ColorUtilsCompanion.FlutterError(f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final long d_(long j) {
        return this.ColorUtilsCompanion.d_(j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final long c_(long j) {
        return this.ColorUtilsCompanion.c_(j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float IsEnabledMessageCompanion(float f) {
        return this.ColorUtilsCompanion.IsEnabledMessageCompanion(f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float ColorUtils(long j) {
        return this.ColorUtilsCompanion.ColorUtils(j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final int ColorUtils(float f) {
        return this.ColorUtilsCompanion.ColorUtils(f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final int a_(long j) {
        return this.ColorUtilsCompanion.a_(j);
    }

    @Override // androidx.compose.ui.layout.MeasureScope
    public final MeasureResult IsEnabledMessage(int i, int i2, Map<AlignmentLine, Integer> map, Function1<? super Placeable.PlacementScope, Unit> function1) {
        return this.ColorUtilsCompanion.IsEnabledMessage(i, i2, map, function1);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    public final boolean q_() {
        return this.ColorUtilsCompanion.q_();
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final LayoutDirection getColorUtilsCompanion() {
        return this.ColorUtilsCompanion.getColorUtilsCompanion();
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    public final float getIsEnabledMessage() {
        return this.ColorUtilsCompanion.getIsEnabledMessage();
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: ColorUtils */
    public final float getIsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion.getIsEnabledMessageCompanion();
    }
}

package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0013\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010R+\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00078A@AX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0012\u0010\u0014R\u0016\u0010\u0012\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0015R\u0018\u0010\b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u000f\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0016\u001a\u00020\u001b8WX\u0096\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u001cR+\u0010!\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00188C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\b\u0010\u001f\"\u0004\b\u0016\u0010 R.\u0010#\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u001b8A@AX\u0081\u008e\u0002ø\u0001\u0000¢\u0006\u0012\n\u0004\b!\u0010\u0011\u001a\u0004\b\u0016\u0010\u001c\"\u0004\b\u0016\u0010\"R\u0014\u0010\u0019\u001a\u00020$8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010%\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorPainter;", "Landroidx/compose/ui/graphics/painter/Painter;", "Landroidx/compose/ui/graphics/vector/GroupComponent;", "p0", "<init>", "(Landroidx/compose/ui/graphics/vector/GroupComponent;)V", "", "", "ColorUtils", "(F)Z", "Landroidx/compose/ui/graphics/ColorFilter;", "FlutterError", "(Landroidx/compose/ui/graphics/ColorFilter;)Z", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", "Landroidx/compose/runtime/MutableState;", "ColorUtilsCompanion", "()Z", "(Z)V", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage", "Landroidx/compose/ui/graphics/ColorFilter;", "", "Messages_gKt", "I", "Landroidx/compose/ui/geometry/Size;", "()J", "WakelockPlusApiCompanion", "Landroidx/compose/runtime/MutableIntState;", "()I", "(I)V", "ToggleMessageCompanion", "(J)V", "WakelockPlusApi", "Landroidx/compose/ui/graphics/vector/VectorComponent;", "Landroidx/compose/ui/graphics/vector/VectorComponent;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VectorPainter extends Painter {
    public static final int ColorUtilsCompanion = 8;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private float ColorUtilsCompanion;
    private final MutableState FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private ColorFilter ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final VectorComponent Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final MutableState WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final MutableIntState ToggleMessageCompanion;

    public VectorPainter(GroupComponent groupComponent) {
        Size.Companion companion = Size.INSTANCE;
        this.WakelockPlusApi = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Size.ColorUtils(Size.Companion.IsEnabledMessageCompanion()), null, 2, null);
        this.FlutterError = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.FALSE, null, 2, null);
        VectorComponent vectorComponent = new VectorComponent(groupComponent);
        vectorComponent.FlutterError = new Function0<Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorPainter$vector$1$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessageCompanion();
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion() {
                if (this.ColorUtils.IsEnabledMessageCompanion == this.ColorUtils.ColorUtils()) {
                    VectorPainter vectorPainter = this.ColorUtils;
                    vectorPainter.IsEnabledMessage(vectorPainter.ColorUtils() + 1);
                }
            }

            {
                super(0);
            }
        };
        this.Messages_gKt = vectorComponent;
        this.ToggleMessageCompanion = SnapshotIntStateKt.ColorUtils(0);
        this.ColorUtilsCompanion = 1.0f;
        this.IsEnabledMessageCompanion = -1;
    }

    public /* synthetic */ VectorPainter(GroupComponent groupComponent, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new GroupComponent() : groupComponent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long IsEnabledMessage() {
        return ((Size) this.WakelockPlusApi.getIsEnabledMessage()).ColorUtilsCompanion;
    }

    public final void IsEnabledMessage(long j) {
        this.WakelockPlusApi.IsEnabledMessage(Size.ColorUtils(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean ColorUtilsCompanion() {
        return ((Boolean) this.FlutterError.getIsEnabledMessage()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int ColorUtils() {
        return this.ToggleMessageCompanion.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final long getFlutterError() {
        return IsEnabledMessage();
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final void IsEnabledMessageCompanion(DrawScope drawScope) {
        VectorComponent vectorComponent = this.Messages_gKt;
        ColorFilter colorFilterIsEnabledMessageCompanion = this.ColorUtils;
        if (colorFilterIsEnabledMessageCompanion == null) {
            colorFilterIsEnabledMessageCompanion = vectorComponent.IsEnabledMessageCompanion();
        }
        if (!ColorUtilsCompanion() || drawScope.ToggleMessage() != LayoutDirection.Rtl) {
            vectorComponent.ColorUtilsCompanion(drawScope, this.ColorUtilsCompanion, colorFilterIsEnabledMessageCompanion);
        } else {
            long jIsEnabledMessage = drawScope.IsEnabledMessage();
            DrawContext flutterError = drawScope.getFlutterError();
            long jColorUtils = flutterError.ColorUtils();
            flutterError.IsEnabledMessageCompanion().IsEnabledMessage();
            flutterError.getColorUtils().ColorUtils(-1.0f, 1.0f, jIsEnabledMessage);
            vectorComponent.ColorUtilsCompanion(drawScope, this.ColorUtilsCompanion, colorFilterIsEnabledMessageCompanion);
            flutterError.IsEnabledMessageCompanion().ColorUtilsCompanion();
            flutterError.FlutterError(jColorUtils);
        }
        this.IsEnabledMessageCompanion = ColorUtils();
    }

    public final void ColorUtilsCompanion(boolean z) {
        this.FlutterError.IsEnabledMessage(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void IsEnabledMessage(int i) {
        this.ToggleMessageCompanion.IsEnabledMessageCompanion(i);
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean FlutterError(ColorFilter p0) {
        this.ColorUtils = p0;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean ColorUtils(float p0) {
        this.ColorUtilsCompanion = p0;
        return true;
    }

    public VectorPainter() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}

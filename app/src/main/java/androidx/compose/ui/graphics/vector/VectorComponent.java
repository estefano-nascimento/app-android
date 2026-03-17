package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.dynatrace.android.agent.Global;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\n*\u00020\t2\u0006\u0010\u0003\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R%\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0015¢\u0006\u0002\b\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R/\u0010\u000b\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000e8A@AX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019\"\u0004\b\u000b\u0010\u001aR\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u001b8\u0000@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\u001f\u001a\u00020\u00068\u0006@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b!\u0010\"R\u0019\u0010&\u001a\u00020#8\u0002@\u0002X\u0083\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010*\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u000b\u0010)R\u0016\u0010$\u001a\u00020\r8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b&\u0010+R\u0016\u0010'\u001a\u00020\r8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010,\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b,\u0010-R.\u00101\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020#8A@AX\u0081\u008e\u0002ø\u0001\u0000¢\u0006\u0012\n\u0004\b.\u0010\u0018\u001a\u0004\b!\u0010/\"\u0004\b\u001c\u00100\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorComponent;", "Landroidx/compose/ui/graphics/vector/VNode;", "Landroidx/compose/ui/graphics/vector/GroupComponent;", "p0", "<init>", "(Landroidx/compose/ui/graphics/vector/GroupComponent;)V", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "ColorUtils", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", "", "Landroidx/compose/ui/graphics/ColorFilter;", "p1", "ColorUtilsCompanion", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FLandroidx/compose/ui/graphics/ColorFilter;)V", "Landroidx/compose/ui/graphics/vector/DrawCache;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/graphics/vector/DrawCache;", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function1;", "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/ui/graphics/ColorFilter;", "(Landroidx/compose/ui/graphics/ColorFilter;)V", "Lkotlin/Function0;", "FlutterError", "Lkotlin/jvm/functions/Function0;", "", "WakelockPlusApi", "Z", "IsEnabledMessage", "Ljava/lang/String;", "Landroidx/compose/ui/geometry/Size;", "ToggleMessageCompanion", "J", "ToggleMessage", "Messages_gKt", "Landroidx/compose/ui/graphics/vector/GroupComponent;", "()Landroidx/compose/ui/graphics/vector/GroupComponent;", "WakelockPlusApiCompanion", CoreConstants.Wrapper.Type.FLUTTER, "WakelockPlusApiCodec", "Landroidx/compose/ui/graphics/ColorFilter;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()J", "(J)V", "ArtificialStackFrames"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VectorComponent extends VNode {
    private final MutableState ColorUtils;
    private final Function1<DrawScope, Unit> ColorUtilsCompanion;
    Function0<Unit> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    String WakelockPlusApi;
    private final DrawCache IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final GroupComponent WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private float ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private long ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private boolean IsEnabledMessage;
    private ColorFilter WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private float Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final MutableState ArtificialStackFrames;

    public VectorComponent(GroupComponent groupComponent) {
        super(null);
        this.WakelockPlusApiCompanion = groupComponent;
        groupComponent.FlutterError = new Function1<VNode, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComponent.1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(VNode vNode) {
                ColorUtilsCompanion(vNode);
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(VNode vNode) {
                VectorComponent.ColorUtils(VectorComponent.this);
            }

            {
                super(1);
            }
        };
        this.WakelockPlusApi = "";
        this.IsEnabledMessage = true;
        this.IsEnabledMessageCompanion = new DrawCache();
        this.FlutterError = new Function0<Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComponent$invalidateCallback$1
            public final void FlutterError() {
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                FlutterError();
                return Unit.INSTANCE;
            }
        };
        this.ColorUtils = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
        Size.Companion companion = Size.INSTANCE;
        this.ArtificialStackFrames = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Size.ColorUtils(Size.Companion.IsEnabledMessageCompanion()), null, 2, null);
        Size.Companion companion2 = Size.INSTANCE;
        this.ToggleMessage = Size.Companion.IsEnabledMessage();
        this.ToggleMessageCompanion = 1.0f;
        this.Messages_gKt = 1.0f;
        this.ColorUtilsCompanion = new Function1<DrawScope, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComponent$drawVectorBlock$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(DrawScope drawScope) {
                ColorUtils(drawScope);
                return Unit.INSTANCE;
            }

            public final void ColorUtils(DrawScope drawScope) {
                GroupComponent wakelockPlusApiCompanion = this.ColorUtilsCompanion.getWakelockPlusApiCompanion();
                VectorComponent vectorComponent = this.ColorUtilsCompanion;
                float f = vectorComponent.ToggleMessageCompanion;
                float f2 = vectorComponent.Messages_gKt;
                Offset.Companion companion3 = Offset.ColorUtilsCompanion;
                long jIsEnabledMessageCompanion = Offset.Companion.IsEnabledMessageCompanion();
                DrawContext flutterError = drawScope.getFlutterError();
                long jColorUtils = flutterError.ColorUtils();
                flutterError.IsEnabledMessageCompanion().IsEnabledMessage();
                flutterError.getColorUtils().ColorUtils(f, f2, jIsEnabledMessageCompanion);
                wakelockPlusApiCompanion.ColorUtils(drawScope);
                flutterError.IsEnabledMessageCompanion().ColorUtilsCompanion();
                flutterError.FlutterError(jColorUtils);
            }

            {
                super(1);
            }
        };
    }

    public static final /* synthetic */ void ColorUtils(VectorComponent vectorComponent) {
        vectorComponent.IsEnabledMessage = true;
        vectorComponent.FlutterError.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ColorFilter IsEnabledMessageCompanion() {
        return (ColorFilter) this.ColorUtils.getIsEnabledMessage();
    }

    public final void FlutterError(long j) {
        this.ArtificialStackFrames.IsEnabledMessage(Size.ColorUtils(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long IsEnabledMessage() {
        return ((Size) this.ArtificialStackFrames.getIsEnabledMessage()).ColorUtilsCompanion;
    }

    @Override // androidx.compose.ui.graphics.vector.VNode
    public final void ColorUtils(DrawScope drawScope) {
        ColorUtilsCompanion(drawScope, 1.0f, null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Params: \tname: ");
        sb.append(this.WakelockPlusApi);
        sb.append("\n\tviewportWidth: ");
        sb.append(Size.IsEnabledMessage(IsEnabledMessage()));
        sb.append("\n\tviewportHeight: ");
        sb.append(Size.FlutterError(IsEnabledMessage()));
        sb.append(Global.NEWLINE);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public final void ColorUtils(ColorFilter colorFilter) {
        this.ColorUtils.IsEnabledMessage(colorFilter);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(androidx.compose.ui.graphics.drawscope.DrawScope r9, float r10, androidx.compose.ui.graphics.ColorFilter r11) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.vector.VectorComponent.ColorUtilsCompanion(androidx.compose.ui.graphics.drawscope.DrawScope, float, androidx.compose.ui.graphics.ColorFilter):void");
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final GroupComponent getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }
}

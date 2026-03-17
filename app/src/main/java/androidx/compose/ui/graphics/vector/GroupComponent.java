package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.dynatrace.android.agent.Global;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\rH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000b\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u000b\u001a\u00020\u0007*\u00020\u0016H\u0016¢\u0006\u0004\b\u000b\u0010\u0017R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\b\u0010\u0019R\u001b\u0010\u000b\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b \u0010!R0\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010\"8\u0011@\u0011X\u0090\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b\b\u0010%\"\u0004\b\u000b\u0010&R\u0016\u0010)\u001a\u00020'8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010(R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010(R\u001e\u0010,\u001a\u00020'2\u0006\u0010\u0005\u001a\u00020'8\u0007@BX\u0087\u000e¢\u0006\u0006\n\u0004\b+\u0010(R\u0016\u0010.\u001a\u00020\u00138\u0006@GX\u0087\f¢\u0006\u0006\n\u0004\b*\u0010-R\u0016\u0010+\u001a\u00020/8\u0006@GX\u0087\f¢\u0006\u0006\n\u0004\b)\u00100R\u0016\u00101\u001a\u00020/8\u0006@GX\u0087\f¢\u0006\u0006\n\u0004\b.\u00100R\u0016\u00102\u001a\u00020/8\u0006@GX\u0087\f¢\u0006\u0006\n\u0004\b,\u00100R\u0016\u00103\u001a\u00020/8\u0006@GX\u0087\f¢\u0006\u0006\n\u0004\b3\u00100R\u0016\u00104\u001a\u00020/8\u0006@GX\u0087\f¢\u0006\u0006\n\u0004\b2\u00100R!\u00105\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\r8\u0007@BX\u0087\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010 \u001a\u00020/8\u0006@GX\u0087\f¢\u0006\u0006\n\u0004\b1\u00100R\u0016\u0010\u001b\u001a\u00020/8\u0006@GX\u0087\f¢\u0006\u0006\n\u0004\b4\u00100R \u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\"8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b7\u0010$\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/vector/GroupComponent;", "Landroidx/compose/ui/graphics/vector/VNode;", "<init>", "()V", "", "p0", "p1", "", "ColorUtilsCompanion", "(ILandroidx/compose/ui/graphics/vector/VNode;)V", "Landroidx/compose/ui/graphics/Brush;", "ColorUtils", "(Landroidx/compose/ui/graphics/Brush;)V", "Landroidx/compose/ui/graphics/Color;", "IsEnabledMessageCompanion", "(J)V", "(Landroidx/compose/ui/graphics/vector/VNode;)V", "IsEnabledMessage", "(II)V", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", "", "Ljava/util/List;", "Landroidx/compose/ui/graphics/Path;", "ICustomTabsCallback", "Landroidx/compose/ui/graphics/Path;", "", "Landroidx/compose/ui/graphics/vector/PathNode;", "Landroidx/compose/ui/graphics/Matrix;", "CoroutineDebuggingKt", "[F", "Lkotlin/Function1;", "FlutterError", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "", "Z", "ToggleMessageCompanion", "Messages_gKt", "WakelockPlusApiCompanion", "ToggleMessage", "Ljava/lang/String;", "WakelockPlusApi", "", CoreConstants.Wrapper.Type.FLUTTER, "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ArtificialStackFrames", "J", "_CREATION", "_BOUNDARY"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class GroupComponent extends VNode {
    long ArtificialStackFrames;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    boolean ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    List<? extends PathNode> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private float[] ColorUtils;
    Function1<? super VNode, Unit> FlutterError;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private Path IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    boolean Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final List<VNode> ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    String WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    float WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    float WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    float WakelockPlusApiCompanionExternalSyntheticLambda1;
    float WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    boolean ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    float ICustomTabsCallback;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    float CoroutineDebuggingKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    float WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final Function1<VNode, Unit> _BOUNDARY;

    public GroupComponent() {
        super(null);
        this.ColorUtilsCompanion = new ArrayList();
        this.ToggleMessage = true;
        Color.Companion companion = Color.INSTANCE;
        this.ArtificialStackFrames = Color.Companion.FlutterError();
        this.IsEnabledMessageCompanion = VectorKt.FlutterError();
        this.ToggleMessageCompanion = true;
        this._BOUNDARY = new Function1<VNode, Unit>() { // from class: androidx.compose.ui.graphics.vector.GroupComponent$wrappedListener$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(VNode vNode) {
                ColorUtils(vNode);
                return Unit.INSTANCE;
            }

            public final void ColorUtils(VNode vNode) {
                this.IsEnabledMessage.ColorUtils(vNode);
                Function1<? super VNode, Unit> function1 = this.IsEnabledMessage.FlutterError;
                if (function1 != null) {
                    function1.invoke(vNode);
                }
            }

            {
                super(1);
            }
        };
        this.WakelockPlusApi = "";
        this.WakelockPlusApiCodec = 1.0f;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 1.0f;
        this.Messages_gKt = true;
    }

    private final void ColorUtils(Brush p0) {
        if (this.ToggleMessage && p0 != null) {
            if (p0 instanceof SolidColor) {
                IsEnabledMessageCompanion(((SolidColor) p0).getIsEnabledMessage());
                return;
            }
            this.ToggleMessage = false;
            Color.Companion companion = Color.INSTANCE;
            this.ArtificialStackFrames = Color.Companion.FlutterError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ColorUtils(VNode p0) {
        if (p0 instanceof PathComponent) {
            PathComponent pathComponent = (PathComponent) p0;
            ColorUtils(pathComponent.IsEnabledMessage);
            ColorUtils(pathComponent.WakelockPlusApiCompanioncodec2);
        } else if (p0 instanceof GroupComponent) {
            GroupComponent groupComponent = (GroupComponent) p0;
            if (groupComponent.ToggleMessage && this.ToggleMessage) {
                IsEnabledMessageCompanion(groupComponent.ArtificialStackFrames);
                return;
            }
            this.ToggleMessage = false;
            Color.Companion companion = Color.INSTANCE;
            this.ArtificialStackFrames = Color.Companion.FlutterError();
        }
    }

    public final void ColorUtilsCompanion(int p0, VNode p1) {
        if (p0 < this.ColorUtilsCompanion.size()) {
            this.ColorUtilsCompanion.set(p0, p1);
        } else {
            this.ColorUtilsCompanion.add(p1);
        }
        ColorUtils(p1);
        p1.ColorUtils(this._BOUNDARY);
        Function1<VNode, Unit> function1ColorUtilsCompanion = ColorUtilsCompanion();
        if (function1ColorUtilsCompanion != null) {
            function1ColorUtilsCompanion.invoke(this);
        }
    }

    public final void IsEnabledMessage(int p0, int p1) {
        for (int i = 0; i < p1; i++) {
            if (p0 < this.ColorUtilsCompanion.size()) {
                this.ColorUtilsCompanion.get(p0).ColorUtils((Function1<? super VNode, Unit>) null);
                this.ColorUtilsCompanion.remove(p0);
            }
        }
        Function1<VNode, Unit> function1ColorUtilsCompanion = ColorUtilsCompanion();
        if (function1ColorUtilsCompanion != null) {
            function1ColorUtilsCompanion.invoke(this);
        }
    }

    @Override // androidx.compose.ui.graphics.vector.VNode
    public final void ColorUtils(DrawScope drawScope) {
        if (this.Messages_gKt) {
            float[] fArrIsEnabledMessage = this.ColorUtils;
            if (fArrIsEnabledMessage == null) {
                fArrIsEnabledMessage = Matrix.IsEnabledMessage();
                this.ColorUtils = fArrIsEnabledMessage;
            } else {
                Matrix.FlutterError(fArrIsEnabledMessage);
            }
            Matrix.IsEnabledMessageCompanion(fArrIsEnabledMessage, this.WakelockPlusApiCompanion + this.CoroutineDebuggingKt, this.WakelockPlusApiCompanionExternalSyntheticLambda1 + this.ICustomTabsCallback);
            Matrix.IsEnabledMessageCompanion(fArrIsEnabledMessage, this.WakelockPlusApiCompanioncodec2);
            Matrix.IsEnabledMessage(fArrIsEnabledMessage, this.WakelockPlusApiCodec, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            Matrix.IsEnabledMessageCompanion(fArrIsEnabledMessage, -this.WakelockPlusApiCompanion, -this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            this.Messages_gKt = false;
        }
        if (this.ToggleMessageCompanion) {
            if (!this.IsEnabledMessageCompanion.isEmpty()) {
                Path pathColorUtilsCompanion = this.IsEnabledMessage;
                if (pathColorUtilsCompanion == null) {
                    pathColorUtilsCompanion = AndroidPath_androidKt.ColorUtilsCompanion();
                    this.IsEnabledMessage = pathColorUtilsCompanion;
                }
                PathParserKt.ColorUtils(this.IsEnabledMessageCompanion, pathColorUtilsCompanion);
            }
            this.ToggleMessageCompanion = false;
        }
        DrawContext flutterError = drawScope.getFlutterError();
        long jColorUtils = flutterError.ColorUtils();
        flutterError.IsEnabledMessageCompanion().IsEnabledMessage();
        DrawTransform drawTransformIsEnabledMessage = flutterError.IsEnabledMessage();
        float[] fArr = this.ColorUtils;
        if (fArr != null) {
            drawTransformIsEnabledMessage.ColorUtilsCompanion((fArr != null ? Matrix.IsEnabledMessageCompanion(fArr) : null).IsEnabledMessage);
        }
        Path path = this.IsEnabledMessage;
        if ((!this.IsEnabledMessageCompanion.isEmpty()) && path != null) {
            DrawTransform.CC.IsEnabledMessageCompanion(drawTransformIsEnabledMessage, path);
        }
        List<VNode> list = this.ColorUtilsCompanion;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            list.get(i).ColorUtils(drawScope);
        }
        flutterError.IsEnabledMessageCompanion().ColorUtilsCompanion();
        flutterError.FlutterError(jColorUtils);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.WakelockPlusApi);
        List<VNode> list = this.ColorUtilsCompanion;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            VNode vNode = list.get(i);
            sb.append("\t");
            sb.append(vNode.toString());
            sb.append(Global.NEWLINE);
        }
        return sb.toString();
    }

    private final void IsEnabledMessageCompanion(long p0) {
        if (this.ToggleMessage) {
            Color.Companion companion = Color.INSTANCE;
            if (p0 != Color.Companion.FlutterError()) {
                long j = this.ArtificialStackFrames;
                Color.Companion companion2 = Color.INSTANCE;
                if (j == Color.Companion.FlutterError()) {
                    this.ArtificialStackFrames = p0;
                } else {
                    if (VectorKt.IsEnabledMessageCompanion(this.ArtificialStackFrames, p0)) {
                        return;
                    }
                    this.ToggleMessage = false;
                    Color.Companion companion3 = Color.INSTANCE;
                    this.ArtificialStackFrames = Color.Companion.FlutterError();
                }
            }
        }
    }

    @Override // androidx.compose.ui.graphics.vector.VNode
    public final void ColorUtils(Function1<? super VNode, Unit> function1) {
        this.FlutterError = function1;
    }

    @Override // androidx.compose.ui.graphics.vector.VNode
    public final Function1<VNode, Unit> ColorUtilsCompanion() {
        return this.FlutterError;
    }
}

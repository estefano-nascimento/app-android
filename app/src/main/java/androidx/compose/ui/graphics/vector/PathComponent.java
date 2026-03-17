package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.AndroidPathMeasure_androidKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathMeasure;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u0013\u0010\n\u001a\u00020\u0007*\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\b\u001a\u0004\u0018\u00010\f8\u0007@GX\u0086\f¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0010\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0016\u0010\n\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0014R\u0016\u0010\r\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00048\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0015\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR'\u0010\u001d\u001a\u00020 2\u0006\u0010!\u001a\u00020 8\u0006@GX\u0086\u000eø\u0001\u0000¢\u0006\f\n\u0004\b\"\u0010#\"\u0004\b\u0010\u0010$R\u001b\u0010)\u001a\u00020%8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\n\u0010(R\u0016\u0010+\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b*\u0010\u001aR\u0018\u0010,\u001a\u0004\u0018\u00010\f8\u0007@GX\u0087\f¢\u0006\u0006\n\u0004\b\u001f\u0010\u000eR\u0016\u0010-\u001a\u00020\u000f8\u0006@GX\u0087\f¢\u0006\u0006\n\u0004\b)\u0010\u0011R\u0019\u0010/\u001a\u00020.8\u0006@GX\u0087\fø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0017\u0010#R\u0019\u00101\u001a\u0002008\u0006@GX\u0087\fø\u0001\u0000¢\u0006\u0006\n\u0004\b1\u0010#R\u0016\u0010\"\u001a\u00020\u000f8\u0006@GX\u0087\f¢\u0006\u0006\n\u0004\b-\u0010\u0011R\u0016\u0010&\u001a\u00020\u000f8\u0006@GX\u0087\f¢\u0006\u0006\n\u0004\b+\u0010\u0011R\u0018\u0010*\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u0010\u0019\u001a\u00020\u000f8\u0006@GX\u0087\f¢\u0006\u0006\n\u0004\b,\u0010\u0011R\u0016\u00105\u001a\u00020\u000f8\u0006@GX\u0087\f¢\u0006\u0006\n\u0004\b/\u0010\u0011R\u0016\u00106\u001a\u00020\u000f8\u0006@GX\u0087\f¢\u0006\u0006\n\u0004\b5\u0010\u0011\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathComponent;", "Landroidx/compose/ui/graphics/vector/VNode;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "IsEnabledMessage", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "ColorUtils", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", "Landroidx/compose/ui/graphics/Brush;", "FlutterError", "Landroidx/compose/ui/graphics/Brush;", "", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "", "Z", "Messages_gKt", "Ljava/lang/String;", "WakelockPlusApi", "Landroidx/compose/ui/graphics/Path;", "ICustomTabsCallbackDefault", "Landroidx/compose/ui/graphics/Path;", "", "Landroidx/compose/ui/graphics/vector/PathNode;", "ToggleMessage", "Ljava/util/List;", "WakelockPlusApiCompanion", "Landroidx/compose/ui/graphics/PathFillType;", "p0", "_BOUNDARY", "I", "(I)V", "Landroidx/compose/ui/graphics/PathMeasure;", "ICustomTabsCallback", "Lkotlin/Lazy;", "()Landroidx/compose/ui/graphics/PathMeasure;", "ToggleMessageCompanion", "CoroutineDebuggingKt", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/ui/graphics/StrokeCap;", "ArtificialStackFrames", "Landroidx/compose/ui/graphics/StrokeJoin;", "WakelockPlusApiCodec", "Landroidx/compose/ui/graphics/drawscope/Stroke;", "ICustomTabsServiceDefault", "Landroidx/compose/ui/graphics/drawscope/Stroke;", "_CREATION", "ICustomTabsCallback_Parcel"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PathComponent extends VNode {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    float _CREATION;
    boolean ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private Path WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    Brush IsEnabledMessage;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final Path Messages_gKt;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private Stroke CoroutineDebuggingKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    String WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    List<? extends PathNode> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    float WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    int ArtificialStackFrames;
    int WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    Brush WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    float _BOUNDARY;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    float ICustomTabsCallback;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    float ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private int ToggleMessage;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    float ICustomTabsCallback_Parcel;

    public PathComponent() {
        super(null);
        this.WakelockPlusApi = "";
        this.IsEnabledMessageCompanion = 1.0f;
        this.WakelockPlusApiCompanion = VectorKt.FlutterError();
        this.ToggleMessage = VectorKt.ColorUtils();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 1.0f;
        this.ArtificialStackFrames = VectorKt.ColorUtilsCompanion();
        this.WakelockPlusApiCodec = VectorKt.IsEnabledMessage();
        this._BOUNDARY = 4.0f;
        this.ICustomTabsCallbackDefault = 1.0f;
        this.ColorUtilsCompanion = true;
        this.ColorUtils = true;
        Path pathColorUtilsCompanion = AndroidPath_androidKt.ColorUtilsCompanion();
        this.Messages_gKt = pathColorUtilsCompanion;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = pathColorUtilsCompanion;
        this.ToggleMessageCompanion = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<PathMeasure>() { // from class: androidx.compose.ui.graphics.vector.PathComponent$pathMeasure$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public final PathMeasure invoke() {
                return AndroidPathMeasure_androidKt.IsEnabledMessage();
            }
        });
    }

    public final void ColorUtilsCompanion(int i) {
        this.ToggleMessage = i;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(i);
        Function1<VNode, Unit> function1ColorUtilsCompanion = ColorUtilsCompanion();
        if (function1ColorUtilsCompanion != null) {
            function1ColorUtilsCompanion.invoke(this);
        }
    }

    private final PathMeasure ColorUtils() {
        return (PathMeasure) this.ToggleMessageCompanion.getValue();
    }

    private final void IsEnabledMessage() {
        if (this.ICustomTabsCallback_Parcel == 0.0f && this.ICustomTabsCallbackDefault == 1.0f) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = this.Messages_gKt;
            return;
        }
        if (Intrinsics.areEqual(this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.Messages_gKt)) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = AndroidPath_androidKt.ColorUtilsCompanion();
        } else {
            int iIsEnabledMessageCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion();
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.WakelockPlusApiCompanion();
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(iIsEnabledMessageCompanion);
        }
        ColorUtils().FlutterError(this.Messages_gKt);
        float fColorUtils = ColorUtils().ColorUtils();
        float f = this.ICustomTabsCallback_Parcel;
        float f2 = this._CREATION;
        float f3 = ((f + f2) % 1.0f) * fColorUtils;
        float f4 = ((this.ICustomTabsCallbackDefault + f2) % 1.0f) * fColorUtils;
        if (f3 > f4) {
            ColorUtils().IsEnabledMessageCompanion(f3, fColorUtils, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            ColorUtils().IsEnabledMessageCompanion(0.0f, f4, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        } else {
            ColorUtils().IsEnabledMessageCompanion(f3, f4, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
    }

    @Override // androidx.compose.ui.graphics.vector.VNode
    public final void ColorUtils(DrawScope drawScope) {
        if (!this.ColorUtilsCompanion) {
            if (this.FlutterError) {
                IsEnabledMessage();
            }
        } else {
            PathParserKt.ColorUtils(this.WakelockPlusApiCompanion, this.Messages_gKt);
            IsEnabledMessage();
        }
        this.ColorUtilsCompanion = false;
        this.FlutterError = false;
        Brush brush = this.IsEnabledMessage;
        if (brush != null) {
            DrawScope.CC.IsEnabledMessageCompanion(drawScope, this.WakelockPlusApiCompanionExternalSyntheticLambda1, brush, this.IsEnabledMessageCompanion, null, 0, 56);
        }
        Brush brush2 = this.WakelockPlusApiCompanioncodec2;
        if (brush2 != null) {
            Stroke stroke = this.CoroutineDebuggingKt;
            if (this.ColorUtils || stroke == null) {
                stroke = new Stroke(this.ICustomTabsCallback, this._BOUNDARY, this.ArtificialStackFrames, this.WakelockPlusApiCodec, null, 16, null);
                this.CoroutineDebuggingKt = stroke;
                this.ColorUtils = false;
            }
            DrawScope.CC.IsEnabledMessageCompanion(drawScope, this.WakelockPlusApiCompanionExternalSyntheticLambda1, brush2, this.WakelockPlusApiCompanionExternalSyntheticLambda0, stroke, 0, 48);
        }
    }

    public final String toString() {
        return this.Messages_gKt.toString();
    }
}

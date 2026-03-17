package androidx.compose.ui.platform;

import android.graphics.Matrix;
import androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B+\u0012\"\u0010\u0007\u001a\u001e\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u0004\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u0004\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00028\u0000ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00028\u0000ø\u0001\u0000¢\u0006\u0004\b\r\u0010\fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR0\u0010\u0012\u001a\u001e\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u0004\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u0004\u0012\u0004\u0012\u00020\u00060\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001b\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\r\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u0016\u0010\u000e\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u001b\u0010\u0018\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/platform/LayerMatrixCache;", "T", "", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "Landroid/graphics/Matrix;", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/graphics/Matrix;", "IsEnabledMessageCompanion", "(Ljava/lang/Object;)[F", "ColorUtilsCompanion", "ColorUtils", "Landroid/graphics/Matrix;", "IsEnabledMessage", "Lkotlin/jvm/functions/Function2;", "FlutterError", "[F", "", "Z", "WakelockPlusApiCompanion", "WakelockPlusApi", "ToggleMessage", "ToggleMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LayerMatrixCache<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Matrix IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private float[] IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function2<T, Matrix, Unit> FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private Matrix ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private float[] ToggleMessage;
    boolean ColorUtilsCompanion = true;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    boolean ColorUtils = true;
    private boolean WakelockPlusApiCompanion = true;

    /* JADX WARN: Multi-variable type inference failed */
    public LayerMatrixCache(Function2<? super T, ? super Matrix, Unit> function2) {
        this.FlutterError = function2;
    }

    public final float[] ColorUtilsCompanion(T p0) {
        float[] fArrIsEnabledMessage = this.ToggleMessage;
        if (fArrIsEnabledMessage == null) {
            fArrIsEnabledMessage = androidx.compose.ui.graphics.Matrix.IsEnabledMessage();
            this.ToggleMessage = fArrIsEnabledMessage;
        }
        if (!this.ColorUtilsCompanion) {
            return fArrIsEnabledMessage;
        }
        Matrix matrix = this.IsEnabledMessage;
        if (matrix == null) {
            matrix = new Matrix();
            this.IsEnabledMessage = matrix;
        }
        this.FlutterError.invoke(p0, matrix);
        Matrix matrix2 = this.ToggleMessageCompanion;
        if (matrix2 == null || !Intrinsics.areEqual(matrix, matrix2)) {
            AndroidMatrixConversions_androidKt.FlutterError(fArrIsEnabledMessage, matrix);
            this.IsEnabledMessage = matrix2;
            this.ToggleMessageCompanion = matrix;
        }
        this.ColorUtilsCompanion = false;
        return fArrIsEnabledMessage;
    }

    public final float[] IsEnabledMessageCompanion(T p0) {
        float[] fArrIsEnabledMessage = this.IsEnabledMessageCompanion;
        if (fArrIsEnabledMessage == null) {
            fArrIsEnabledMessage = androidx.compose.ui.graphics.Matrix.IsEnabledMessage();
            this.IsEnabledMessageCompanion = fArrIsEnabledMessage;
        }
        if (this.ColorUtils) {
            this.WakelockPlusApiCompanion = InvertMatrixKt.IsEnabledMessage(ColorUtilsCompanion(p0), fArrIsEnabledMessage);
            this.ColorUtils = false;
        }
        if (this.WakelockPlusApiCompanion) {
            return fArrIsEnabledMessage;
        }
        return null;
    }
}

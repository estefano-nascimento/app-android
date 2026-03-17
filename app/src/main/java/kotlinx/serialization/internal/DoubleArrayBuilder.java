package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0013\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR$\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0011@RX\u0090\u000e¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f"}, d2 = {"Lkotlinx/serialization/internal/DoubleArrayBuilder;", "Lkotlinx/serialization/internal/PrimitiveArrayBuilder;", "", "p0", "<init>", "([D)V", "", "", "FlutterError", "(I)V", "ColorUtils", "[D", "IsEnabledMessage", "ColorUtilsCompanion", "I", "()I", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DoubleArrayBuilder extends PrimitiveArrayBuilder<double[]> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    double[] IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    int IsEnabledMessageCompanion;

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public final /* synthetic */ double[] ColorUtils() {
        double[] dArrCopyOf = Arrays.copyOf(this.IsEnabledMessage, this.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(dArrCopyOf, "");
        return dArrCopyOf;
    }

    public DoubleArrayBuilder(double[] dArr) {
        Intrinsics.checkNotNullParameter(dArr, "");
        this.IsEnabledMessage = dArr;
        this.IsEnabledMessageCompanion = dArr.length;
        FlutterError(10);
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public final void FlutterError(int p0) {
        double[] dArr = this.IsEnabledMessage;
        if (dArr.length < p0) {
            double[] dArrCopyOf = Arrays.copyOf(dArr, RangesKt.coerceAtLeast(p0, dArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(dArrCopyOf, "");
            this.IsEnabledMessage = dArrCopyOf;
        }
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}

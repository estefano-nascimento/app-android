package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR$\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0011@RX\u0091\u000e¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\n\u0010\u000f"}, d2 = {"Lkotlinx/serialization/internal/BooleanArrayBuilder;", "Lkotlinx/serialization/internal/PrimitiveArrayBuilder;", "", "p0", "<init>", "([Z)V", "", "", "FlutterError", "(I)V", "ColorUtilsCompanion", "[Z", "IsEnabledMessageCompanion", "IsEnabledMessage", "I", "()I"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BooleanArrayBuilder extends PrimitiveArrayBuilder<boolean[]> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    boolean[] IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    int ColorUtilsCompanion;

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public final /* synthetic */ boolean[] ColorUtils() {
        boolean[] zArrCopyOf = Arrays.copyOf(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(zArrCopyOf, "");
        return zArrCopyOf;
    }

    public BooleanArrayBuilder(boolean[] zArr) {
        Intrinsics.checkNotNullParameter(zArr, "");
        this.IsEnabledMessageCompanion = zArr;
        this.ColorUtilsCompanion = zArr.length;
        FlutterError(10);
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public final void FlutterError(int p0) {
        boolean[] zArr = this.IsEnabledMessageCompanion;
        if (zArr.length < p0) {
            boolean[] zArrCopyOf = Arrays.copyOf(zArr, RangesKt.coerceAtLeast(p0, zArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(zArrCopyOf, "");
            this.IsEnabledMessageCompanion = zArrCopyOf;
        }
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}

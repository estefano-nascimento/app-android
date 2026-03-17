package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.UShortArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.ExperimentalSerializationApi;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\t\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0014\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\b\u0010\tR\u0019\u0010\f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b\n\u0010\u000bR$\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0011@RX\u0090\u000e¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u000e\u0010\u000fø\u0001\u0000\u0082\u0002\b\n\u0002\b\u0019\n\u0002\b!"}, d2 = {"Lkotlinx/serialization/internal/UShortArrayBuilder;", "Lkotlinx/serialization/internal/PrimitiveArrayBuilder;", "Lkotlin/UShortArray;", "p0", "<init>", "([SLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "", "FlutterError", "(I)V", "IsEnabledMessage", "[S", "IsEnabledMessageCompanion", "I", "ColorUtilsCompanion", "()I", "ColorUtils"}, k = 1, mv = {1, 7, 1}, xi = 48)
@ExperimentalSerializationApi
public final class UShortArrayBuilder extends PrimitiveArrayBuilder<UShortArray> {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    short[] IsEnabledMessageCompanion;

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public final /* synthetic */ UShortArray ColorUtils() {
        short[] sArrCopyOf = Arrays.copyOf(this.IsEnabledMessageCompanion, this.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "");
        return UShortArray.m2208boximpl(UShortArray.m2210constructorimpl(sArrCopyOf));
    }

    private UShortArrayBuilder(short[] sArr) {
        this.IsEnabledMessageCompanion = sArr;
        this.ColorUtils = UShortArray.m2216getSizeimpl(sArr);
        FlutterError(10);
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public final void FlutterError(int p0) {
        if (UShortArray.m2216getSizeimpl(this.IsEnabledMessageCompanion) < p0) {
            short[] sArr = this.IsEnabledMessageCompanion;
            short[] sArrCopyOf = Arrays.copyOf(sArr, RangesKt.coerceAtLeast(p0, UShortArray.m2216getSizeimpl(sArr) * 2));
            Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "");
            this.IsEnabledMessageCompanion = UShortArray.m2210constructorimpl(sArrCopyOf);
        }
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }

    public /* synthetic */ UShortArrayBuilder(short[] sArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(sArr);
    }
}

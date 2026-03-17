package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.UByteArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.ExperimentalSerializationApi;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0014\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\b\u0010\tR\u0019\u0010\f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b\n\u0010\u000bR$\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0011@RX\u0090\u000e¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\n\u0010\u000fø\u0001\u0000\u0082\u0002\b\n\u0002\b\u0019\n\u0002\b!"}, d2 = {"Lkotlinx/serialization/internal/UByteArrayBuilder;", "Lkotlinx/serialization/internal/PrimitiveArrayBuilder;", "Lkotlin/UByteArray;", "p0", "<init>", "([BLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "", "FlutterError", "(I)V", "ColorUtilsCompanion", "[B", "ColorUtils", "IsEnabledMessage", "I", "()I"}, k = 1, mv = {1, 7, 1}, xi = 48)
@ExperimentalSerializationApi
public final class UByteArrayBuilder extends PrimitiveArrayBuilder<UByteArray> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    byte[] ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    int ColorUtilsCompanion;

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public final /* synthetic */ UByteArray ColorUtils() {
        byte[] bArrCopyOf = Arrays.copyOf(this.ColorUtils, this.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "");
        return UByteArray.m1945boximpl(UByteArray.m1947constructorimpl(bArrCopyOf));
    }

    private UByteArrayBuilder(byte[] bArr) {
        this.ColorUtils = bArr;
        this.ColorUtilsCompanion = UByteArray.m1953getSizeimpl(bArr);
        FlutterError(10);
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    public final void FlutterError(int p0) {
        if (UByteArray.m1953getSizeimpl(this.ColorUtils) < p0) {
            byte[] bArr = this.ColorUtils;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, RangesKt.coerceAtLeast(p0, UByteArray.m1953getSizeimpl(bArr) * 2));
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "");
            this.ColorUtils = UByteArray.m1947constructorimpl(bArrCopyOf);
        }
    }

    @Override // kotlinx.serialization.internal.PrimitiveArrayBuilder
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public /* synthetic */ UByteArrayBuilder(byte[] bArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr);
    }
}

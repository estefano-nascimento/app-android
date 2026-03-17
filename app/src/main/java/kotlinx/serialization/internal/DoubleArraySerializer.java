package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0013\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/serialization/internal/DoubleArraySerializer;", "Lkotlinx/serialization/KSerializer;", "", "Lkotlinx/serialization/internal/PrimitiveArraySerializer;", "", "Lkotlinx/serialization/internal/DoubleArrayBuilder;", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DoubleArraySerializer extends PrimitiveArraySerializer<Double, double[], DoubleArrayBuilder> implements KSerializer<double[]> {
    public static final DoubleArraySerializer INSTANCE = new DoubleArraySerializer();

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public final /* synthetic */ Object FlutterError(Object obj) {
        double[] dArr = (double[]) obj;
        Intrinsics.checkNotNullParameter(dArr, "");
        return new DoubleArrayBuilder(dArr);
    }

    @Override // kotlinx.serialization.internal.CollectionLikeSerializer, kotlinx.serialization.internal.AbstractCollectionSerializer
    public final /* synthetic */ void FlutterError(CompositeDecoder compositeDecoder, int i, Object obj, boolean z) {
        DoubleArrayBuilder doubleArrayBuilder = (DoubleArrayBuilder) obj;
        Intrinsics.checkNotNullParameter(compositeDecoder, "");
        Intrinsics.checkNotNullParameter(doubleArrayBuilder, "");
        double dColorUtilsCompanion = compositeDecoder.ColorUtilsCompanion(getIsEnabledMessageCompanion(), i);
        DoubleArrayBuilder doubleArrayBuilder2 = doubleArrayBuilder;
        doubleArrayBuilder2.FlutterError(doubleArrayBuilder2.getIsEnabledMessage() + 1);
        double[] dArr = doubleArrayBuilder.IsEnabledMessage;
        int i2 = doubleArrayBuilder.IsEnabledMessageCompanion;
        doubleArrayBuilder.IsEnabledMessageCompanion = i2 + 1;
        dArr[i2] = dColorUtilsCompanion;
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public final /* synthetic */ void IsEnabledMessage(CompositeEncoder compositeEncoder, double[] dArr, int i) {
        double[] dArr2 = dArr;
        Intrinsics.checkNotNullParameter(compositeEncoder, "");
        Intrinsics.checkNotNullParameter(dArr2, "");
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.FlutterError(getIsEnabledMessageCompanion(), i2, dArr2[i2]);
        }
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public final /* synthetic */ int IsEnabledMessageCompanion(Object obj) {
        double[] dArr = (double[]) obj;
        Intrinsics.checkNotNullParameter(dArr, "");
        return dArr.length;
    }

    private DoubleArraySerializer() {
        super(BuiltinSerializersKt.IsEnabledMessageCompanion(DoubleCompanionObject.INSTANCE));
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public final /* bridge */ /* synthetic */ double[] ColorUtils() {
        return new double[0];
    }
}

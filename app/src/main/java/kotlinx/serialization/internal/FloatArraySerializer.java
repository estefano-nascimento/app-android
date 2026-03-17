package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/serialization/internal/FloatArraySerializer;", "Lkotlinx/serialization/KSerializer;", "", "Lkotlinx/serialization/internal/PrimitiveArraySerializer;", "", "Lkotlinx/serialization/internal/FloatArrayBuilder;", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FloatArraySerializer extends PrimitiveArraySerializer<Float, float[], FloatArrayBuilder> implements KSerializer<float[]> {
    public static final FloatArraySerializer INSTANCE = new FloatArraySerializer();

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public final /* synthetic */ Object FlutterError(Object obj) {
        float[] fArr = (float[]) obj;
        Intrinsics.checkNotNullParameter(fArr, "");
        return new FloatArrayBuilder(fArr);
    }

    @Override // kotlinx.serialization.internal.CollectionLikeSerializer, kotlinx.serialization.internal.AbstractCollectionSerializer
    public final /* synthetic */ void FlutterError(CompositeDecoder compositeDecoder, int i, Object obj, boolean z) {
        FloatArrayBuilder floatArrayBuilder = (FloatArrayBuilder) obj;
        Intrinsics.checkNotNullParameter(compositeDecoder, "");
        Intrinsics.checkNotNullParameter(floatArrayBuilder, "");
        float fColorUtils = compositeDecoder.ColorUtils(getIsEnabledMessageCompanion(), i);
        FloatArrayBuilder floatArrayBuilder2 = floatArrayBuilder;
        floatArrayBuilder2.FlutterError(floatArrayBuilder2.getColorUtils() + 1);
        float[] fArr = floatArrayBuilder.FlutterError;
        int i2 = floatArrayBuilder.ColorUtils;
        floatArrayBuilder.ColorUtils = i2 + 1;
        fArr[i2] = fColorUtils;
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public final /* synthetic */ void IsEnabledMessage(CompositeEncoder compositeEncoder, float[] fArr, int i) {
        float[] fArr2 = fArr;
        Intrinsics.checkNotNullParameter(compositeEncoder, "");
        Intrinsics.checkNotNullParameter(fArr2, "");
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.ColorUtilsCompanion(getIsEnabledMessageCompanion(), i2, fArr2[i2]);
        }
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public final /* synthetic */ int IsEnabledMessageCompanion(Object obj) {
        float[] fArr = (float[]) obj;
        Intrinsics.checkNotNullParameter(fArr, "");
        return fArr.length;
    }

    private FloatArraySerializer() {
        super(BuiltinSerializersKt.ColorUtilsCompanion(FloatCompanionObject.INSTANCE));
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public final /* bridge */ /* synthetic */ float[] ColorUtils() {
        return new float[0];
    }
}

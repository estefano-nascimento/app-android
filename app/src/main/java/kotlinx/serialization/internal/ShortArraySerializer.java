package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.ShortCompanionObject;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0017\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/serialization/internal/ShortArraySerializer;", "Lkotlinx/serialization/KSerializer;", "", "Lkotlinx/serialization/internal/PrimitiveArraySerializer;", "", "Lkotlinx/serialization/internal/ShortArrayBuilder;", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ShortArraySerializer extends PrimitiveArraySerializer<Short, short[], ShortArrayBuilder> implements KSerializer<short[]> {
    public static final ShortArraySerializer INSTANCE = new ShortArraySerializer();

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public final /* synthetic */ Object FlutterError(Object obj) {
        short[] sArr = (short[]) obj;
        Intrinsics.checkNotNullParameter(sArr, "");
        return new ShortArrayBuilder(sArr);
    }

    @Override // kotlinx.serialization.internal.CollectionLikeSerializer, kotlinx.serialization.internal.AbstractCollectionSerializer
    public final /* synthetic */ void FlutterError(CompositeDecoder compositeDecoder, int i, Object obj, boolean z) {
        ShortArrayBuilder shortArrayBuilder = (ShortArrayBuilder) obj;
        Intrinsics.checkNotNullParameter(compositeDecoder, "");
        Intrinsics.checkNotNullParameter(shortArrayBuilder, "");
        short sToggleMessage = compositeDecoder.ToggleMessage(getIsEnabledMessageCompanion(), i);
        ShortArrayBuilder shortArrayBuilder2 = shortArrayBuilder;
        shortArrayBuilder2.FlutterError(shortArrayBuilder2.getFlutterError() + 1);
        short[] sArr = shortArrayBuilder.IsEnabledMessageCompanion;
        int i2 = shortArrayBuilder.FlutterError;
        shortArrayBuilder.FlutterError = i2 + 1;
        sArr[i2] = sToggleMessage;
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public final /* synthetic */ void IsEnabledMessage(CompositeEncoder compositeEncoder, short[] sArr, int i) {
        short[] sArr2 = sArr;
        Intrinsics.checkNotNullParameter(compositeEncoder, "");
        Intrinsics.checkNotNullParameter(sArr2, "");
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.ColorUtils(getIsEnabledMessageCompanion(), i2, sArr2[i2]);
        }
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public final /* synthetic */ int IsEnabledMessageCompanion(Object obj) {
        short[] sArr = (short[]) obj;
        Intrinsics.checkNotNullParameter(sArr, "");
        return sArr.length;
    }

    private ShortArraySerializer() {
        super(BuiltinSerializersKt.IsEnabledMessageCompanion(ShortCompanionObject.INSTANCE));
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public final /* bridge */ /* synthetic */ short[] ColorUtils() {
        return new short[0];
    }
}

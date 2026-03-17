package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/serialization/internal/UShortArraySerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlin/UShortArray;", "Lkotlinx/serialization/internal/PrimitiveArraySerializer;", "Lkotlin/UShort;", "Lkotlinx/serialization/internal/UShortArrayBuilder;", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
@ExperimentalSerializationApi
public final class UShortArraySerializer extends PrimitiveArraySerializer<UShort, UShortArray, UShortArrayBuilder> implements KSerializer<UShortArray> {
    public static final UShortArraySerializer INSTANCE = new UShortArraySerializer();

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public final /* synthetic */ Object FlutterError(Object obj) {
        short[] storage = ((UShortArray) obj).getStorage();
        Intrinsics.checkNotNullParameter(storage, "");
        return new UShortArrayBuilder(storage, null);
    }

    @Override // kotlinx.serialization.internal.CollectionLikeSerializer, kotlinx.serialization.internal.AbstractCollectionSerializer
    public final /* synthetic */ void FlutterError(CompositeDecoder compositeDecoder, int i, Object obj, boolean z) {
        UShortArrayBuilder uShortArrayBuilder = (UShortArrayBuilder) obj;
        Intrinsics.checkNotNullParameter(compositeDecoder, "");
        Intrinsics.checkNotNullParameter(uShortArrayBuilder, "");
        short sM2157constructorimpl = UShort.m2157constructorimpl(compositeDecoder.Messages_gKt(getIsEnabledMessageCompanion(), i).ArtificialStackFrames());
        UShortArrayBuilder uShortArrayBuilder2 = uShortArrayBuilder;
        uShortArrayBuilder2.FlutterError(uShortArrayBuilder2.getColorUtils() + 1);
        short[] sArr = uShortArrayBuilder.IsEnabledMessageCompanion;
        int i2 = uShortArrayBuilder.ColorUtils;
        uShortArrayBuilder.ColorUtils = i2 + 1;
        UShortArray.m2220set01HTLdE(sArr, i2, sM2157constructorimpl);
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public final /* synthetic */ void IsEnabledMessage(CompositeEncoder compositeEncoder, UShortArray uShortArray, int i) {
        short[] storage = uShortArray.getStorage();
        Intrinsics.checkNotNullParameter(compositeEncoder, "");
        Intrinsics.checkNotNullParameter(storage, "");
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.FlutterError(getIsEnabledMessageCompanion(), i2).IsEnabledMessage(UShortArray.m2215getMh2AYeg(storage, i2));
        }
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public final /* synthetic */ int IsEnabledMessageCompanion(Object obj) {
        short[] storage = ((UShortArray) obj).getStorage();
        Intrinsics.checkNotNullParameter(storage, "");
        return UShortArray.m2216getSizeimpl(storage);
    }

    private UShortArraySerializer() {
        super(BuiltinSerializersKt.FlutterError(UShort.INSTANCE));
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public final /* synthetic */ UShortArray ColorUtils() {
        return UShortArray.m2208boximpl(UShortArray.m2209constructorimpl(0));
    }
}

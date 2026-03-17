package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/serialization/internal/UByteArraySerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlin/UByteArray;", "Lkotlinx/serialization/internal/PrimitiveArraySerializer;", "Lkotlin/UByte;", "Lkotlinx/serialization/internal/UByteArrayBuilder;", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
@ExperimentalSerializationApi
public final class UByteArraySerializer extends PrimitiveArraySerializer<UByte, UByteArray, UByteArrayBuilder> implements KSerializer<UByteArray> {
    public static final UByteArraySerializer INSTANCE = new UByteArraySerializer();

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public final /* synthetic */ Object FlutterError(Object obj) {
        byte[] storage = ((UByteArray) obj).getStorage();
        Intrinsics.checkNotNullParameter(storage, "");
        return new UByteArrayBuilder(storage, null);
    }

    @Override // kotlinx.serialization.internal.CollectionLikeSerializer, kotlinx.serialization.internal.AbstractCollectionSerializer
    public final /* synthetic */ void FlutterError(CompositeDecoder compositeDecoder, int i, Object obj, boolean z) {
        UByteArrayBuilder uByteArrayBuilder = (UByteArrayBuilder) obj;
        Intrinsics.checkNotNullParameter(compositeDecoder, "");
        Intrinsics.checkNotNullParameter(uByteArrayBuilder, "");
        byte bM1890constructorimpl = UByte.m1890constructorimpl(compositeDecoder.Messages_gKt(getIsEnabledMessageCompanion(), i).IsEnabledMessage());
        UByteArrayBuilder uByteArrayBuilder2 = uByteArrayBuilder;
        uByteArrayBuilder2.FlutterError(uByteArrayBuilder2.getColorUtilsCompanion() + 1);
        byte[] bArr = uByteArrayBuilder.ColorUtils;
        int i2 = uByteArrayBuilder.ColorUtilsCompanion;
        uByteArrayBuilder.ColorUtilsCompanion = i2 + 1;
        UByteArray.m1957setVurrAj0(bArr, i2, bM1890constructorimpl);
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public final /* synthetic */ void IsEnabledMessage(CompositeEncoder compositeEncoder, UByteArray uByteArray, int i) {
        byte[] storage = uByteArray.getStorage();
        Intrinsics.checkNotNullParameter(compositeEncoder, "");
        Intrinsics.checkNotNullParameter(storage, "");
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.FlutterError(getIsEnabledMessageCompanion(), i2).IsEnabledMessageCompanion(UByteArray.m1952getw2LRezQ(storage, i2));
        }
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public final /* synthetic */ int IsEnabledMessageCompanion(Object obj) {
        byte[] storage = ((UByteArray) obj).getStorage();
        Intrinsics.checkNotNullParameter(storage, "");
        return UByteArray.m1953getSizeimpl(storage);
    }

    private UByteArraySerializer() {
        super(BuiltinSerializersKt.ColorUtils(UByte.INSTANCE));
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public final /* synthetic */ UByteArray ColorUtils() {
        return UByteArray.m1945boximpl(UByteArray.m1946constructorimpl(0));
    }
}

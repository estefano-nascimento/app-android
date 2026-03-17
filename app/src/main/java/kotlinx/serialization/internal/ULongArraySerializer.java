package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/serialization/internal/ULongArraySerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlin/ULongArray;", "Lkotlinx/serialization/internal/PrimitiveArraySerializer;", "Lkotlin/ULong;", "Lkotlinx/serialization/internal/ULongArrayBuilder;", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
@ExperimentalSerializationApi
public final class ULongArraySerializer extends PrimitiveArraySerializer<ULong, ULongArray, ULongArrayBuilder> implements KSerializer<ULongArray> {
    public static final ULongArraySerializer INSTANCE = new ULongArraySerializer();

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public final /* synthetic */ Object FlutterError(Object obj) {
        long[] storage = ((ULongArray) obj).getStorage();
        Intrinsics.checkNotNullParameter(storage, "");
        return new ULongArrayBuilder(storage, null);
    }

    @Override // kotlinx.serialization.internal.CollectionLikeSerializer, kotlinx.serialization.internal.AbstractCollectionSerializer
    public final /* synthetic */ void FlutterError(CompositeDecoder compositeDecoder, int i, Object obj, boolean z) {
        ULongArrayBuilder uLongArrayBuilder = (ULongArrayBuilder) obj;
        Intrinsics.checkNotNullParameter(compositeDecoder, "");
        Intrinsics.checkNotNullParameter(uLongArrayBuilder, "");
        long jM2050constructorimpl = ULong.m2050constructorimpl(compositeDecoder.Messages_gKt(getIsEnabledMessageCompanion(), i).ToggleMessageCompanion());
        ULongArrayBuilder uLongArrayBuilder2 = uLongArrayBuilder;
        uLongArrayBuilder2.FlutterError(uLongArrayBuilder2.getFlutterError() + 1);
        long[] jArr = uLongArrayBuilder.IsEnabledMessageCompanion;
        int i2 = uLongArrayBuilder.FlutterError;
        uLongArrayBuilder.FlutterError = i2 + 1;
        ULongArray.m2115setk8EXiF4(jArr, i2, jM2050constructorimpl);
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public final /* synthetic */ void IsEnabledMessage(CompositeEncoder compositeEncoder, ULongArray uLongArray, int i) {
        long[] storage = uLongArray.getStorage();
        Intrinsics.checkNotNullParameter(compositeEncoder, "");
        Intrinsics.checkNotNullParameter(storage, "");
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.FlutterError(getIsEnabledMessageCompanion(), i2).IsEnabledMessageCompanion(ULongArray.m2110getsVKNKU(storage, i2));
        }
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public final /* synthetic */ int IsEnabledMessageCompanion(Object obj) {
        long[] storage = ((ULongArray) obj).getStorage();
        Intrinsics.checkNotNullParameter(storage, "");
        return ULongArray.m2111getSizeimpl(storage);
    }

    private ULongArraySerializer() {
        super(BuiltinSerializersKt.ColorUtils(ULong.INSTANCE));
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public final /* synthetic */ ULongArray ColorUtils() {
        return ULongArray.m2103boximpl(ULongArray.m2104constructorimpl(0));
    }
}

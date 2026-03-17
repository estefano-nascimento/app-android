package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/serialization/internal/UIntArraySerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlin/UIntArray;", "Lkotlinx/serialization/internal/PrimitiveArraySerializer;", "Lkotlin/UInt;", "Lkotlinx/serialization/internal/UIntArrayBuilder;", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
@ExperimentalSerializationApi
public final class UIntArraySerializer extends PrimitiveArraySerializer<UInt, UIntArray, UIntArrayBuilder> implements KSerializer<UIntArray> {
    public static final UIntArraySerializer INSTANCE = new UIntArraySerializer();

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public final /* synthetic */ Object FlutterError(Object obj) {
        int[] storage = ((UIntArray) obj).getStorage();
        Intrinsics.checkNotNullParameter(storage, "");
        return new UIntArrayBuilder(storage, null);
    }

    @Override // kotlinx.serialization.internal.CollectionLikeSerializer, kotlinx.serialization.internal.AbstractCollectionSerializer
    public final /* synthetic */ void FlutterError(CompositeDecoder compositeDecoder, int i, Object obj, boolean z) {
        UIntArrayBuilder uIntArrayBuilder = (UIntArrayBuilder) obj;
        Intrinsics.checkNotNullParameter(compositeDecoder, "");
        Intrinsics.checkNotNullParameter(uIntArrayBuilder, "");
        int iM1971constructorimpl = UInt.m1971constructorimpl(compositeDecoder.Messages_gKt(getIsEnabledMessageCompanion(), i).WakelockPlusApi());
        UIntArrayBuilder uIntArrayBuilder2 = uIntArrayBuilder;
        uIntArrayBuilder2.FlutterError(uIntArrayBuilder2.getFlutterError() + 1);
        int[] iArr = uIntArrayBuilder.IsEnabledMessage;
        int i2 = uIntArrayBuilder.FlutterError;
        uIntArrayBuilder.FlutterError = i2 + 1;
        UIntArray.m2036setVXSXFK8(iArr, i2, iM1971constructorimpl);
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public final /* synthetic */ void IsEnabledMessage(CompositeEncoder compositeEncoder, UIntArray uIntArray, int i) {
        int[] storage = uIntArray.getStorage();
        Intrinsics.checkNotNullParameter(compositeEncoder, "");
        Intrinsics.checkNotNullParameter(storage, "");
        for (int i2 = 0; i2 < i; i2++) {
            compositeEncoder.FlutterError(getIsEnabledMessageCompanion(), i2).ColorUtilsCompanion(UIntArray.m2031getpVg5ArA(storage, i2));
        }
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public final /* synthetic */ int IsEnabledMessageCompanion(Object obj) {
        int[] storage = ((UIntArray) obj).getStorage();
        Intrinsics.checkNotNullParameter(storage, "");
        return UIntArray.m2032getSizeimpl(storage);
    }

    private UIntArraySerializer() {
        super(BuiltinSerializersKt.IsEnabledMessage(UInt.INSTANCE));
    }

    @Override // kotlinx.serialization.internal.PrimitiveArraySerializer
    public final /* synthetic */ UIntArray ColorUtils() {
        return UIntArray.m2024boximpl(UIntArray.m2025constructorimpl(0));
    }
}

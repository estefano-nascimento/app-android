package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.UStringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.internal.JsonExceptionsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0006\u001a\u00020\u00058\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lkotlinx/serialization/json/JsonLiteralSerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/json/JsonLiteral;", "<init>", "()V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "ColorUtils", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;"}, k = 1, mv = {1, 7, 1}, xi = 48)
final class JsonLiteralSerializer implements KSerializer<JsonLiteral> {
    public static final JsonLiteralSerializer INSTANCE = new JsonLiteralSerializer();
    private static final SerialDescriptor ColorUtils = SerialDescriptorsKt.ColorUtils("kotlinx.serialization.json.JsonLiteral", PrimitiveKind.STRING.INSTANCE);

    private JsonLiteralSerializer() {
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final /* synthetic */ Object deserialize(Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "");
        JsonElement jsonElementWakelockPlusApiCodec = JsonElementSerializersKt.ColorUtils(decoder).WakelockPlusApiCodec();
        if (!(jsonElementWakelockPlusApiCodec instanceof JsonLiteral)) {
            StringBuilder sb = new StringBuilder("Unexpected JSON element, expected JsonLiteral, had ");
            sb.append(Reflection.getOrCreateKotlinClass(jsonElementWakelockPlusApiCodec.getClass()));
            throw JsonExceptionsKt.IsEnabledMessageCompanion(-1, sb.toString(), jsonElementWakelockPlusApiCodec.toString());
        }
        return (JsonLiteral) jsonElementWakelockPlusApiCodec;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final /* synthetic */ void serialize(Encoder encoder, Object obj) {
        JsonLiteral jsonLiteral = (JsonLiteral) obj;
        Intrinsics.checkNotNullParameter(encoder, "");
        Intrinsics.checkNotNullParameter(jsonLiteral, "");
        JsonElementSerializersKt.IsEnabledMessage(encoder);
        if (!jsonLiteral.ColorUtilsCompanion) {
            JsonLiteral jsonLiteral2 = jsonLiteral;
            Long lWakelockPlusApiCompanion = JsonElementKt.WakelockPlusApiCompanion(jsonLiteral2);
            if (lWakelockPlusApiCompanion != null) {
                encoder.IsEnabledMessageCompanion(lWakelockPlusApiCompanion.longValue());
                return;
            }
            ULong uLongOrNull = UStringsKt.toULongOrNull(jsonLiteral.IsEnabledMessage);
            if (uLongOrNull != null) {
                encoder.IsEnabledMessageCompanion(BuiltinSerializersKt.ColorUtils(ULong.INSTANCE).getIsEnabledMessageCompanion()).IsEnabledMessageCompanion(uLongOrNull.getData());
                return;
            }
            Double dColorUtilsCompanion = JsonElementKt.ColorUtilsCompanion((JsonPrimitive) jsonLiteral2);
            if (dColorUtilsCompanion != null) {
                encoder.FlutterError(dColorUtilsCompanion.doubleValue());
                return;
            }
            Boolean boolFlutterError = JsonElementKt.FlutterError(jsonLiteral2);
            if (boolFlutterError != null) {
                encoder.ColorUtils(boolFlutterError.booleanValue());
                return;
            }
        }
        encoder.FlutterError(jsonLiteral.IsEnabledMessage);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getIsEnabledMessageCompanion() {
        return ColorUtils;
    }
}

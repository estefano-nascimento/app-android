package kotlinx.serialization.json.internal;

import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;
import kotlinx.serialization.internal.JsonInternalDependenciesKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonClassDiscriminator;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\n*\u00020\u000b2\f\u0010\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0000¢\u0006\u0004\b\b\u0010\r"}, d2 = {"Lkotlinx/serialization/descriptors/SerialKind;", "p0", "", "ColorUtilsCompanion", "(Lkotlinx/serialization/descriptors/SerialKind;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/json/Json;", "", "IsEnabledMessage", "(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/Json;)Ljava/lang/String;", "T", "Lkotlinx/serialization/json/JsonDecoder;", "Lkotlinx/serialization/DeserializationStrategy;", "(Lkotlinx/serialization/json/JsonDecoder;Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class PolymorphicKt {
    public static final void ColorUtilsCompanion(SerialKind serialKind) {
        Intrinsics.checkNotNullParameter(serialKind, "");
        if (serialKind instanceof SerialKind.ENUM) {
            throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead".toString());
        }
        if (serialKind instanceof PrimitiveKind) {
            throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead".toString());
        }
        if (serialKind instanceof PolymorphicKind) {
            throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself".toString());
        }
    }

    public static final <T> T IsEnabledMessage(JsonDecoder jsonDecoder, DeserializationStrategy<T> deserializationStrategy) {
        String string;
        JsonPrimitive jsonPrimitiveIsEnabledMessage;
        Intrinsics.checkNotNullParameter(jsonDecoder, "");
        Intrinsics.checkNotNullParameter(deserializationStrategy, "");
        if (!(deserializationStrategy instanceof AbstractPolymorphicSerializer) || jsonDecoder.getFlutterError().ColorUtils.WakelockPlusApiCompanioncodec2) {
            return deserializationStrategy.deserialize(jsonDecoder);
        }
        String strIsEnabledMessage = IsEnabledMessage(deserializationStrategy.getIsEnabledMessageCompanion(), jsonDecoder.getFlutterError());
        JsonElement jsonElementWakelockPlusApiCodec = jsonDecoder.WakelockPlusApiCodec();
        SerialDescriptor isEnabledMessageCompanion = deserializationStrategy.getIsEnabledMessageCompanion();
        if (jsonElementWakelockPlusApiCodec instanceof JsonObject) {
            JsonObject jsonObject = (JsonObject) jsonElementWakelockPlusApiCodec;
            JsonElement jsonElement = (JsonElement) jsonObject.get(strIsEnabledMessage);
            String isEnabledMessage = (jsonElement == null || (jsonPrimitiveIsEnabledMessage = JsonElementKt.IsEnabledMessage(jsonElement)) == null) ? null : jsonPrimitiveIsEnabledMessage.getIsEnabledMessage();
            DeserializationStrategy<? extends T> deserializationStrategyFlutterError = ((AbstractPolymorphicSerializer) deserializationStrategy).FlutterError(jsonDecoder, isEnabledMessage);
            if (deserializationStrategyFlutterError == null) {
                Intrinsics.checkNotNullParameter(jsonObject, "");
                if (isEnabledMessage == null) {
                    string = "missing class discriminator ('null')";
                } else {
                    StringBuilder sb = new StringBuilder("class discriminator '");
                    sb.append(isEnabledMessage);
                    sb.append('\'');
                    string = sb.toString();
                }
                StringBuilder sb2 = new StringBuilder("Polymorphic serializer was not found for ");
                sb2.append(string);
                throw JsonExceptionsKt.IsEnabledMessageCompanion(-1, sb2.toString(), jsonObject.toString());
            }
            return (T) TreeJsonDecoderKt.ColorUtils(jsonDecoder.getFlutterError(), strIsEnabledMessage, jsonObject, deserializationStrategyFlutterError);
        }
        StringBuilder sb3 = new StringBuilder("Expected ");
        sb3.append(Reflection.getOrCreateKotlinClass(JsonObject.class));
        sb3.append(" as the serialized body of ");
        sb3.append(isEnabledMessageCompanion.getWakelockPlusApiCompanionExternalSyntheticLambda1());
        sb3.append(", but had ");
        sb3.append(Reflection.getOrCreateKotlinClass(jsonElementWakelockPlusApiCodec.getClass()));
        throw JsonExceptionsKt.ColorUtils(-1, sb3.toString());
    }

    public static final String IsEnabledMessage(SerialDescriptor serialDescriptor, Json json) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        Intrinsics.checkNotNullParameter(json, "");
        for (Annotation annotation : serialDescriptor.ColorUtilsCompanion()) {
            if (annotation instanceof JsonClassDiscriminator) {
                return ((JsonClassDiscriminator) annotation).getColorUtilsCompanion();
            }
        }
        return json.ColorUtils.ColorUtils;
    }

    public static final /* synthetic */ void ColorUtils(SerializationStrategy serializationStrategy, SerializationStrategy serializationStrategy2, String str) {
        if ((serializationStrategy instanceof SealedClassSerializer) && JsonInternalDependenciesKt.IsEnabledMessageCompanion(serializationStrategy2.getIsEnabledMessageCompanion()).contains(str)) {
            String wakelockPlusApiCompanionExternalSyntheticLambda1 = serializationStrategy.getIsEnabledMessageCompanion().getWakelockPlusApiCompanionExternalSyntheticLambda1();
            String wakelockPlusApiCompanionExternalSyntheticLambda12 = serializationStrategy2.getIsEnabledMessageCompanion().getWakelockPlusApiCompanionExternalSyntheticLambda1();
            StringBuilder sb = new StringBuilder("Sealed class '");
            sb.append(wakelockPlusApiCompanionExternalSyntheticLambda12);
            sb.append("' cannot be serialized as base class '");
            sb.append(wakelockPlusApiCompanionExternalSyntheticLambda1);
            sb.append("' because it has property name that conflicts with JSON class discriminator '");
            sb.append(str);
            sb.append("'. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
            throw new IllegalStateException(sb.toString().toString());
        }
    }
}

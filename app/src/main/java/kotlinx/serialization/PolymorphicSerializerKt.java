package kotlinx.serialization;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;
import kotlinx.serialization.internal.AbstractPolymorphicSerializerKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a=\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a9\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\f\u0010\r"}, d2 = {"", "T", "Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;", "Lkotlinx/serialization/encoding/CompositeDecoder;", "p0", "", "p1", "Lkotlinx/serialization/DeserializationStrategy;", "ColorUtilsCompanion", "(Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;Lkotlinx/serialization/encoding/CompositeDecoder;Ljava/lang/String;)Lkotlinx/serialization/DeserializationStrategy;", "Lkotlinx/serialization/encoding/Encoder;", "Lkotlinx/serialization/SerializationStrategy;", "ColorUtils", "(Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)Lkotlinx/serialization/SerializationStrategy;"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class PolymorphicSerializerKt {
    @InternalSerializationApi
    public static final <T> DeserializationStrategy<? extends T> ColorUtilsCompanion(AbstractPolymorphicSerializer<T> abstractPolymorphicSerializer, CompositeDecoder compositeDecoder, String str) {
        Intrinsics.checkNotNullParameter(abstractPolymorphicSerializer, "");
        Intrinsics.checkNotNullParameter(compositeDecoder, "");
        DeserializationStrategy<? extends T> deserializationStrategyFlutterError = abstractPolymorphicSerializer.FlutterError(compositeDecoder, str);
        if (deserializationStrategyFlutterError != null) {
            return deserializationStrategyFlutterError;
        }
        AbstractPolymorphicSerializerKt.ColorUtilsCompanion(str, abstractPolymorphicSerializer.ColorUtils());
        throw new KotlinNothingValueException();
    }

    @InternalSerializationApi
    public static final <T> SerializationStrategy<T> ColorUtils(AbstractPolymorphicSerializer<T> abstractPolymorphicSerializer, Encoder encoder, T t) {
        Intrinsics.checkNotNullParameter(abstractPolymorphicSerializer, "");
        Intrinsics.checkNotNullParameter(encoder, "");
        Intrinsics.checkNotNullParameter(t, "");
        SerializationStrategy<T> serializationStrategyColorUtilsCompanion = abstractPolymorphicSerializer.ColorUtilsCompanion(encoder, t);
        if (serializationStrategyColorUtilsCompanion != null) {
            return serializationStrategyColorUtilsCompanion;
        }
        AbstractPolymorphicSerializerKt.ColorUtils(Reflection.getOrCreateKotlinClass(t.getClass()), abstractPolymorphicSerializer.ColorUtils());
        throw new KotlinNothingValueException();
    }
}

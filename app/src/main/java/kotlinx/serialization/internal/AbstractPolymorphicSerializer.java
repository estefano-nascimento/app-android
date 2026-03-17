package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KClass;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.PolymorphicSerializerKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\t\b\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000e\u001a\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00112\u0006\u0010\u0007\u001a\u00020\u00102\u0006\u0010\f\u001a\u00028\u0000H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00102\u0006\u0010\f\u001a\u00028\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00178'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;", "", "T", "Lkotlinx/serialization/KSerializer;", "<init>", "()V", "Lkotlinx/serialization/encoding/Decoder;", "p0", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;", "Lkotlinx/serialization/encoding/CompositeDecoder;", "", "p1", "Lkotlinx/serialization/DeserializationStrategy;", "FlutterError", "(Lkotlinx/serialization/encoding/CompositeDecoder;Ljava/lang/String;)Lkotlinx/serialization/DeserializationStrategy;", "Lkotlinx/serialization/encoding/Encoder;", "Lkotlinx/serialization/SerializationStrategy;", "ColorUtilsCompanion", "(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)Lkotlinx/serialization/SerializationStrategy;", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V", "Lkotlin/reflect/KClass;", "ColorUtils", "()Lkotlin/reflect/KClass;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 7, 1}, xi = 48)
@InternalSerializationApi
public abstract class AbstractPolymorphicSerializer<T> implements KSerializer<T> {
    public abstract KClass<T> ColorUtils();

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder p0, T p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        SerializationStrategy<? super T> serializationStrategyColorUtils = PolymorphicSerializerKt.ColorUtils(this, p0, p1);
        SerialDescriptor descriptor = getIsEnabledMessageCompanion();
        CompositeEncoder compositeEncoderFlutterError = p0.FlutterError(descriptor);
        compositeEncoderFlutterError.ColorUtils(getIsEnabledMessageCompanion(), 0, serializationStrategyColorUtils.getIsEnabledMessageCompanion().getWakelockPlusApiCompanionExternalSyntheticLambda1());
        SerialDescriptor descriptor2 = getIsEnabledMessageCompanion();
        Intrinsics.checkNotNull(serializationStrategyColorUtils, "");
        compositeEncoderFlutterError.ColorUtilsCompanion(descriptor2, 1, serializationStrategyColorUtils, p1);
        compositeEncoderFlutterError.ColorUtils(descriptor);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final T deserialize(Decoder p0) {
        T t;
        Intrinsics.checkNotNullParameter(p0, "");
        SerialDescriptor descriptor = getIsEnabledMessageCompanion();
        CompositeDecoder compositeDecoderFlutterError = p0.FlutterError(descriptor);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
            t = (T) compositeDecoderFlutterError.IsEnabledMessage(getIsEnabledMessageCompanion(), 1, PolymorphicSerializerKt.ColorUtilsCompanion(this, compositeDecoderFlutterError, compositeDecoderFlutterError.ToggleMessageCompanion(getIsEnabledMessageCompanion(), 0)), null);
        } else {
            Object objIsEnabledMessage = null;
            while (true) {
                int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(getIsEnabledMessageCompanion());
                if (iWakelockPlusApiCompanion != -1) {
                    if (iWakelockPlusApiCompanion == 0) {
                        objectRef.element = (T) compositeDecoderFlutterError.ToggleMessageCompanion(getIsEnabledMessageCompanion(), iWakelockPlusApiCompanion);
                    } else if (iWakelockPlusApiCompanion == 1) {
                        T t2 = objectRef.element;
                        if (t2 == null) {
                            throw new IllegalArgumentException("Cannot read polymorphic value before its type token".toString());
                        }
                        objectRef.element = t2;
                        objIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(getIsEnabledMessageCompanion(), iWakelockPlusApiCompanion, PolymorphicSerializerKt.ColorUtilsCompanion(this, compositeDecoderFlutterError, (String) objectRef.element), null);
                    } else {
                        StringBuilder sb = new StringBuilder("Invalid index in polymorphic deserialization of ");
                        String str = (String) objectRef.element;
                        if (str == null) {
                            str = "unknown class";
                        }
                        sb.append(str);
                        sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                        sb.append(iWakelockPlusApiCompanion);
                        throw new SerializationException(sb.toString());
                    }
                } else if (objIsEnabledMessage != null) {
                    Intrinsics.checkNotNull(objIsEnabledMessage, "");
                    t = (T) objIsEnabledMessage;
                } else {
                    StringBuilder sb2 = new StringBuilder("Polymorphic value has not been read for class ");
                    sb2.append((String) objectRef.element);
                    throw new IllegalArgumentException(sb2.toString().toString());
                }
            }
        }
        compositeDecoderFlutterError.ColorUtils(descriptor);
        return t;
    }

    @InternalSerializationApi
    public DeserializationStrategy<? extends T> FlutterError(CompositeDecoder p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return p0.getToggleMessage().IsEnabledMessage(ColorUtils(), p1);
    }

    @InternalSerializationApi
    public SerializationStrategy<T> ColorUtilsCompanion(Encoder p0, T p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        return p0.ColorUtils().IsEnabledMessageCompanion(ColorUtils(), p1);
    }
}

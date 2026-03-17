package kotlinx.serialization.internal;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00050\u0004B1\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\u0004¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u001a\u0010\u000e\u001a\u00020\u00118\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014"}, d2 = {"Lkotlinx/serialization/internal/TripleSerializer;", "A", "B", CoreConstants.Wrapper.Type.CORDOVA, "Lkotlinx/serialization/KSerializer;", "Lkotlin/Triple;", "p0", "p1", "p2", "<init>", "(Lkotlinx/serialization/KSerializer;Lkotlinx/serialization/KSerializer;Lkotlinx/serialization/KSerializer;)V", "ColorUtilsCompanion", "Lkotlinx/serialization/KSerializer;", "FlutterError", "IsEnabledMessage", "IsEnabledMessageCompanion", "ColorUtils", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TripleSerializer<A, B, C> implements KSerializer<Triple<? extends A, ? extends B, ? extends C>> {
    private final KSerializer<C> ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final KSerializer<A> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final KSerializer<B> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SerialDescriptor IsEnabledMessage;

    public TripleSerializer(KSerializer<A> kSerializer, KSerializer<B> kSerializer2, KSerializer<C> kSerializer3) {
        Intrinsics.checkNotNullParameter(kSerializer, "");
        Intrinsics.checkNotNullParameter(kSerializer2, "");
        Intrinsics.checkNotNullParameter(kSerializer3, "");
        this.FlutterError = kSerializer;
        this.IsEnabledMessageCompanion = kSerializer2;
        this.ColorUtils = kSerializer3;
        this.IsEnabledMessage = SerialDescriptorsKt.IsEnabledMessage("kotlin.Triple", new SerialDescriptor[0], new Function1<ClassSerialDescriptorBuilder, Unit>(this) { // from class: kotlinx.serialization.internal.TripleSerializer$descriptor$1
            final /* synthetic */ TripleSerializer<A, B, C> ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(ClassSerialDescriptorBuilder classSerialDescriptorBuilder) {
                IsEnabledMessage(classSerialDescriptorBuilder);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(ClassSerialDescriptorBuilder classSerialDescriptorBuilder) {
                Intrinsics.checkNotNullParameter(classSerialDescriptorBuilder, "");
                ClassSerialDescriptorBuilder.ColorUtils(classSerialDescriptorBuilder, "first", ((TripleSerializer) this.ColorUtilsCompanion).FlutterError.getIsEnabledMessage());
                ClassSerialDescriptorBuilder.ColorUtils(classSerialDescriptorBuilder, "second", ((TripleSerializer) this.ColorUtilsCompanion).IsEnabledMessageCompanion.getIsEnabledMessage());
                ClassSerialDescriptorBuilder.ColorUtils(classSerialDescriptorBuilder, "third", ((TripleSerializer) this.ColorUtilsCompanion).ColorUtils.getIsEnabledMessage());
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.ColorUtilsCompanion = this;
            }
        });
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final /* synthetic */ Object deserialize(Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "");
        CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(getIsEnabledMessage());
        if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
            Object objIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(getIsEnabledMessage(), 0, this.FlutterError, null);
            Object objIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(getIsEnabledMessage(), 1, this.IsEnabledMessageCompanion, null);
            Object objIsEnabledMessage3 = compositeDecoderFlutterError.IsEnabledMessage(getIsEnabledMessage(), 2, this.ColorUtils, null);
            compositeDecoderFlutterError.ColorUtils(getIsEnabledMessage());
            return new Triple(objIsEnabledMessage, objIsEnabledMessage2, objIsEnabledMessage3);
        }
        Object objIsEnabledMessage4 = TuplesKt.IsEnabledMessage;
        Object objIsEnabledMessage5 = TuplesKt.IsEnabledMessage;
        Object objIsEnabledMessage6 = TuplesKt.IsEnabledMessage;
        while (true) {
            int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(getIsEnabledMessage());
            if (iWakelockPlusApiCompanion == -1) {
                compositeDecoderFlutterError.ColorUtils(getIsEnabledMessage());
                if (objIsEnabledMessage4 == TuplesKt.IsEnabledMessage) {
                    throw new SerializationException("Element 'first' is missing");
                }
                if (objIsEnabledMessage5 == TuplesKt.IsEnabledMessage) {
                    throw new SerializationException("Element 'second' is missing");
                }
                if (objIsEnabledMessage6 == TuplesKt.IsEnabledMessage) {
                    throw new SerializationException("Element 'third' is missing");
                }
                return new Triple(objIsEnabledMessage4, objIsEnabledMessage5, objIsEnabledMessage6);
            }
            if (iWakelockPlusApiCompanion == 0) {
                objIsEnabledMessage4 = compositeDecoderFlutterError.IsEnabledMessage(getIsEnabledMessage(), 0, this.FlutterError, null);
            } else if (iWakelockPlusApiCompanion == 1) {
                objIsEnabledMessage5 = compositeDecoderFlutterError.IsEnabledMessage(getIsEnabledMessage(), 1, this.IsEnabledMessageCompanion, null);
            } else if (iWakelockPlusApiCompanion == 2) {
                objIsEnabledMessage6 = compositeDecoderFlutterError.IsEnabledMessage(getIsEnabledMessage(), 2, this.ColorUtils, null);
            } else {
                StringBuilder sb = new StringBuilder("Unexpected index ");
                sb.append(iWakelockPlusApiCompanion);
                throw new SerializationException(sb.toString());
            }
        }
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final /* synthetic */ void serialize(Encoder encoder, Object obj) {
        Triple triple = (Triple) obj;
        Intrinsics.checkNotNullParameter(encoder, "");
        Intrinsics.checkNotNullParameter(triple, "");
        CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(getIsEnabledMessage());
        compositeEncoderFlutterError.ColorUtilsCompanion(getIsEnabledMessage(), 0, this.FlutterError, triple.getFirst());
        compositeEncoderFlutterError.ColorUtilsCompanion(getIsEnabledMessage(), 1, this.IsEnabledMessageCompanion, triple.getSecond());
        compositeEncoderFlutterError.ColorUtilsCompanion(getIsEnabledMessage(), 2, this.ColorUtils, triple.getThird());
        compositeEncoderFlutterError.ColorUtils(getIsEnabledMessage());
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor, reason: from getter */
    public final SerialDescriptor getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}

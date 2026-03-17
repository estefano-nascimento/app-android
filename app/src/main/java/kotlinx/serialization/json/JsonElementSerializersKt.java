package kotlinx.serialization.json;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/serialization/encoding/Decoder;", "Lkotlinx/serialization/json/JsonDecoder;", "ColorUtils", "(Lkotlinx/serialization/encoding/Decoder;)Lkotlinx/serialization/json/JsonDecoder;"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class JsonElementSerializersKt {
    public static final JsonDecoder ColorUtils(Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "");
        JsonDecoder jsonDecoder = decoder instanceof JsonDecoder ? (JsonDecoder) decoder : null;
        if (jsonDecoder != null) {
            return jsonDecoder;
        }
        StringBuilder sb = new StringBuilder("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got ");
        sb.append(Reflection.getOrCreateKotlinClass(decoder.getClass()));
        throw new IllegalStateException(sb.toString());
    }

    public static final /* synthetic */ SerialDescriptor FlutterError(final Function0 function0) {
        return new SerialDescriptor(function0) { // from class: kotlinx.serialization.json.JsonElementSerializersKt$defer$1

            /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
            private final Lazy IsEnabledMessage;

            {
                this.IsEnabledMessage = LazyKt.lazy(function0);
            }

            @Override // kotlinx.serialization.descriptors.SerialDescriptor
            /* JADX INFO: renamed from: ColorUtils */
            public final boolean getColorUtils() {
                return SerialDescriptor.DefaultImpls.ColorUtilsCompanion();
            }

            @Override // kotlinx.serialization.descriptors.SerialDescriptor
            public final List<Annotation> ColorUtilsCompanion() {
                return SerialDescriptor.DefaultImpls.FlutterError();
            }

            @Override // kotlinx.serialization.descriptors.SerialDescriptor
            public final boolean WakelockPlusApiCompanion() {
                return SerialDescriptor.DefaultImpls.IsEnabledMessage();
            }

            @Override // kotlinx.serialization.descriptors.SerialDescriptor
            /* JADX INFO: renamed from: IsEnabledMessage */
            public final String getWakelockPlusApiCompanionExternalSyntheticLambda1() {
                return ((SerialDescriptor) this.IsEnabledMessage.getValue()).getWakelockPlusApiCompanionExternalSyntheticLambda1();
            }

            @Override // kotlinx.serialization.descriptors.SerialDescriptor
            /* JADX INFO: renamed from: IsEnabledMessageCompanion */
            public final SerialKind getWakelockPlusApiCompanion() {
                return ((SerialDescriptor) this.IsEnabledMessage.getValue()).getWakelockPlusApiCompanion();
            }

            @Override // kotlinx.serialization.descriptors.SerialDescriptor
            /* JADX INFO: renamed from: FlutterError */
            public final int getToggleMessageCompanion() {
                return ((SerialDescriptor) this.IsEnabledMessage.getValue()).getToggleMessageCompanion();
            }

            @Override // kotlinx.serialization.descriptors.SerialDescriptor
            public final String IsEnabledMessage(int p0) {
                return ((SerialDescriptor) this.IsEnabledMessage.getValue()).IsEnabledMessage(p0);
            }

            @Override // kotlinx.serialization.descriptors.SerialDescriptor
            public final int ColorUtils(String p0) {
                Intrinsics.checkNotNullParameter(p0, "");
                return ((SerialDescriptor) this.IsEnabledMessage.getValue()).ColorUtils(p0);
            }

            @Override // kotlinx.serialization.descriptors.SerialDescriptor
            public final List<Annotation> ColorUtils(int p0) {
                return ((SerialDescriptor) this.IsEnabledMessage.getValue()).ColorUtils(p0);
            }

            @Override // kotlinx.serialization.descriptors.SerialDescriptor
            public final SerialDescriptor ColorUtilsCompanion(int p0) {
                return ((SerialDescriptor) this.IsEnabledMessage.getValue()).ColorUtilsCompanion(p0);
            }

            @Override // kotlinx.serialization.descriptors.SerialDescriptor
            public final boolean FlutterError(int p0) {
                return ((SerialDescriptor) this.IsEnabledMessage.getValue()).FlutterError(p0);
            }
        };
    }

    public static final /* synthetic */ void IsEnabledMessage(Encoder encoder) {
        Intrinsics.checkNotNullParameter(encoder, "");
        if ((encoder instanceof JsonEncoder ? (JsonEncoder) encoder : null) != null) {
            return;
        }
        StringBuilder sb = new StringBuilder("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got ");
        sb.append(Reflection.getOrCreateKotlinClass(encoder.getClass()));
        throw new IllegalStateException(sb.toString());
    }
}

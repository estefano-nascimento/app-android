package kotlinx.serialization.encoding;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0005\u001a\u00020\u0010H&¢\u0006\u0004\b\u0005\u0010\u0011J\u0017\u0010\u000e\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\b\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0012H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0007H'¢\u0006\u0004\b\u001d\u0010\tJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH'¢\u0006\u0004\b\u001f\u0010 J#\u0010\u0015\u001a\u00028\u0000\"\u0004\b\u0000\u0010!2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\"H\u0016¢\u0006\u0004\b\u0015\u0010#J\u000f\u0010%\u001a\u00020$H&¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H&¢\u0006\u0004\b(\u0010)R\u0014\u0010\b\u001a\u00020*8'X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,"}, d2 = {"Lkotlinx/serialization/encoding/Decoder;", "", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "p0", "Lkotlinx/serialization/encoding/CompositeDecoder;", "FlutterError", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeDecoder;", "", "IsEnabledMessageCompanion", "()Z", "", "IsEnabledMessage", "()B", "", "ColorUtilsCompanion", "()C", "", "()D", "", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)I", "", "ColorUtils", "()F", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Decoder;", "WakelockPlusApi", "()I", "", "ToggleMessageCompanion", "()J", "Messages_gKt", "", "ToggleMessage", "()Ljava/lang/Void;", "T", "Lkotlinx/serialization/DeserializationStrategy;", "(Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "", "ArtificialStackFrames", "()S", "", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()Ljava/lang/String;", "Lkotlinx/serialization/modules/SerializersModule;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Lkotlinx/serialization/modules/SerializersModule;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface Decoder {
    short ArtificialStackFrames();

    float ColorUtils();

    <T> T ColorUtils(DeserializationStrategy<T> p0);

    char ColorUtilsCompanion();

    int ColorUtilsCompanion(SerialDescriptor p0);

    double FlutterError();

    CompositeDecoder FlutterError(SerialDescriptor p0);

    byte IsEnabledMessage();

    Decoder IsEnabledMessageCompanion(SerialDescriptor p0);

    boolean IsEnabledMessageCompanion();

    @ExperimentalSerializationApi
    boolean Messages_gKt();

    @ExperimentalSerializationApi
    Void ToggleMessage();

    long ToggleMessageCompanion();

    int WakelockPlusApi();

    String WakelockPlusApiCompanionExternalSyntheticLambda0();

    SerializersModule WakelockPlusApiCompanionExternalSyntheticLambda1();

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static <T> T ColorUtils(Decoder decoder, DeserializationStrategy<T> deserializationStrategy) {
            Intrinsics.checkNotNullParameter(deserializationStrategy, "");
            return deserializationStrategy.deserialize(decoder);
        }
    }
}

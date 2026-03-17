package kotlinx.serialization.internal;

import java.lang.Enum;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8WX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lkotlinx/serialization/internal/EnumSerializer;", "", "T", "Lkotlinx/serialization/KSerializer;", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;[Ljava/lang/Enum;)V", "toString", "()Ljava/lang/String;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "ColorUtils", "Lkotlin/Lazy;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "IsEnabledMessage", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "FlutterError", "ColorUtilsCompanion", "[Ljava/lang/Enum;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EnumSerializer<T extends Enum<T>> implements KSerializer<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;
    private final T[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private SerialDescriptor FlutterError;

    public EnumSerializer(final String str, T[] tArr) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(tArr, "");
        this.ColorUtilsCompanion = tArr;
        this.IsEnabledMessage = LazyKt.lazy(new Function0<SerialDescriptor>(this) { // from class: kotlinx.serialization.internal.EnumSerializer$descriptor$2
            final /* synthetic */ EnumSerializer<T> ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final SerialDescriptor invoke() {
                SerialDescriptor serialDescriptor = ((EnumSerializer) this.ColorUtilsCompanion).FlutterError;
                return serialDescriptor == null ? EnumSerializer.FlutterError(this.ColorUtilsCompanion, str) : serialDescriptor;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.ColorUtilsCompanion = this;
            }
        });
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final /* synthetic */ Object deserialize(Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "");
        int iColorUtilsCompanion = decoder.ColorUtilsCompanion(getIsEnabledMessageCompanion());
        if (iColorUtilsCompanion >= 0) {
            T[] tArr = this.ColorUtilsCompanion;
            if (iColorUtilsCompanion < tArr.length) {
                return tArr[iColorUtilsCompanion];
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(iColorUtilsCompanion);
        sb.append(" is not among valid ");
        sb.append(getIsEnabledMessageCompanion().getWakelockPlusApiCompanionExternalSyntheticLambda1());
        sb.append(" enum values, values size is ");
        sb.append(this.ColorUtilsCompanion.length);
        throw new SerializationException(sb.toString());
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final /* synthetic */ void serialize(Encoder encoder, Object obj) {
        Enum r5 = (Enum) obj;
        Intrinsics.checkNotNullParameter(encoder, "");
        Intrinsics.checkNotNullParameter(r5, "");
        int iIndexOf = ArraysKt.indexOf(this.ColorUtilsCompanion, r5);
        if (iIndexOf == -1) {
            StringBuilder sb = new StringBuilder();
            sb.append(r5);
            sb.append(" is not a valid enum ");
            sb.append(getIsEnabledMessageCompanion().getWakelockPlusApiCompanionExternalSyntheticLambda1());
            sb.append(", must be one of ");
            String string = Arrays.toString(this.ColorUtilsCompanion);
            Intrinsics.checkNotNullExpressionValue(string, "");
            sb.append(string);
            throw new SerializationException(sb.toString());
        }
        encoder.IsEnabledMessage(getIsEnabledMessageCompanion(), iIndexOf);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getIsEnabledMessageCompanion() {
        return (SerialDescriptor) this.IsEnabledMessage.getValue();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("kotlinx.serialization.internal.EnumSerializer<");
        sb.append(getIsEnabledMessageCompanion().getWakelockPlusApiCompanionExternalSyntheticLambda1());
        sb.append(Typography.greater);
        return sb.toString();
    }

    public static final /* synthetic */ SerialDescriptor FlutterError(EnumSerializer enumSerializer, String str) {
        EnumDescriptor enumDescriptor = new EnumDescriptor(str, enumSerializer.ColorUtilsCompanion.length);
        for (T t : enumSerializer.ColorUtilsCompanion) {
            enumDescriptor.ColorUtils(t.name(), false);
        }
        return enumDescriptor;
    }
}

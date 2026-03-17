package kotlinx.serialization.internal;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b0\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u0004B%\b\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00028\u00022\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00028\u00022\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u0001H$¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0018\u0010\u0016\u001a\u00028\u0000*\u00028\u00028%X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0012\u001a\u00028\u0001*\u00028\u00028%X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0015\u0082\u0001\u0002\u0017\u0018"}, d2 = {"Lkotlinx/serialization/internal/KeyValueSerializer;", "K", "V", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlinx/serialization/KSerializer;", "p0", "p1", "<init>", "(Lkotlinx/serialization/KSerializer;Lkotlinx/serialization/KSerializer;)V", "Lkotlinx/serialization/encoding/Decoder;", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;", "Lkotlinx/serialization/encoding/Encoder;", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V", "ColorUtils", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "IsEnabledMessage", "Lkotlinx/serialization/KSerializer;", "ColorUtilsCompanion", "(Ljava/lang/Object;)Ljava/lang/Object;", "FlutterError", "Lkotlinx/serialization/internal/MapEntrySerializer;", "Lkotlinx/serialization/internal/PairSerializer;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class KeyValueSerializer<K, V, R> implements KSerializer<R> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final KSerializer<V> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final KSerializer<K> ColorUtilsCompanion;

    protected abstract R ColorUtils(K p0, V p1);

    protected abstract K ColorUtilsCompanion(R r);

    protected abstract V IsEnabledMessage(R r);

    private KeyValueSerializer(KSerializer<K> kSerializer, KSerializer<V> kSerializer2) {
        this.ColorUtilsCompanion = kSerializer;
        this.ColorUtils = kSerializer2;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(Encoder p0, R p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        CompositeEncoder compositeEncoderFlutterError = p0.FlutterError(getIsEnabledMessage());
        compositeEncoderFlutterError.ColorUtilsCompanion(getIsEnabledMessage(), 0, this.ColorUtilsCompanion, ColorUtilsCompanion(p1));
        compositeEncoderFlutterError.ColorUtilsCompanion(getIsEnabledMessage(), 1, this.ColorUtils, IsEnabledMessage(p1));
        compositeEncoderFlutterError.ColorUtils(getIsEnabledMessage());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.DeserializationStrategy
    public R deserialize(Decoder p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        CompositeDecoder compositeDecoderFlutterError = p0.FlutterError(getIsEnabledMessage());
        if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
            return (R) ColorUtils(compositeDecoderFlutterError.IsEnabledMessage(getIsEnabledMessage(), 0, this.ColorUtilsCompanion, null), compositeDecoderFlutterError.IsEnabledMessage(getIsEnabledMessage(), 1, this.ColorUtils, null));
        }
        Object objIsEnabledMessage = TuplesKt.IsEnabledMessage;
        Object objIsEnabledMessage2 = TuplesKt.IsEnabledMessage;
        while (true) {
            int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(getIsEnabledMessage());
            if (iWakelockPlusApiCompanion == -1) {
                compositeDecoderFlutterError.ColorUtils(getIsEnabledMessage());
                if (objIsEnabledMessage == TuplesKt.IsEnabledMessage) {
                    throw new SerializationException("Element 'key' is missing");
                }
                if (objIsEnabledMessage2 == TuplesKt.IsEnabledMessage) {
                    throw new SerializationException("Element 'value' is missing");
                }
                return (R) ColorUtils(objIsEnabledMessage, objIsEnabledMessage2);
            }
            if (iWakelockPlusApiCompanion == 0) {
                objIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(getIsEnabledMessage(), 0, this.ColorUtilsCompanion, null);
            } else {
                if (iWakelockPlusApiCompanion != 1) {
                    StringBuilder sb = new StringBuilder("Invalid index: ");
                    sb.append(iWakelockPlusApiCompanion);
                    throw new SerializationException(sb.toString());
                }
                objIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(getIsEnabledMessage(), 1, this.ColorUtils, null);
            }
        }
    }

    public /* synthetic */ KeyValueSerializer(KSerializer kSerializer, KSerializer kSerializer2, DefaultConstructorMarker defaultConstructorMarker) {
        this(kSerializer, kSerializer2);
    }
}

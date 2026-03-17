package kotlinx.serialization.internal;

import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b7\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u0003*\u0014\b\u0003\u0010\u0005*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042 \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006B%\b\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u00152\u0006\u0010\n\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0013\u001a\u00020\u00188'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00010\b8\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001b\u0082\u0001\u0002\u001e\u001f"}, d2 = {"Lkotlinx/serialization/internal/MapLikeSerializer;", "Key", "Value", "Collection", "", "Builder", "Lkotlinx/serialization/internal/AbstractCollectionSerializer;", "", "Lkotlinx/serialization/KSerializer;", "p0", "p1", "<init>", "(Lkotlinx/serialization/KSerializer;Lkotlinx/serialization/KSerializer;)V", "Lkotlinx/serialization/encoding/CompositeDecoder;", "", "p2", "", "p3", "", "IsEnabledMessageCompanion", "(Lkotlinx/serialization/encoding/CompositeDecoder;ILjava/util/Map;Z)V", "Lkotlinx/serialization/encoding/Encoder;", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/KSerializer;", "IsEnabledMessage", "ColorUtilsCompanion", "Lkotlinx/serialization/internal/HashMapSerializer;", "Lkotlinx/serialization/internal/LinkedHashMapSerializer;"}, k = 1, mv = {1, 7, 1}, xi = 48)
@InternalSerializationApi
public abstract class MapLikeSerializer<Key, Value, Collection, Builder extends Map<Key, Value>> extends AbstractCollectionSerializer<Map.Entry<? extends Key, ? extends Value>, Collection, Builder> {
    private final KSerializer<Value> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final KSerializer<Key> IsEnabledMessage;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public abstract SerialDescriptor getColorUtilsCompanion();

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public final /* synthetic */ void IsEnabledMessageCompanion(CompositeDecoder compositeDecoder, Object obj, int i, int i2) {
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(compositeDecoder, "");
        Intrinsics.checkNotNullParameter(map, "");
        if (i2 < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL".toString());
        }
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, i2 * 2), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return;
        }
        while (true) {
            FlutterError(compositeDecoder, i + first, map, false);
            if (first == last) {
                return;
            } else {
                first += step;
            }
        }
    }

    private MapLikeSerializer(KSerializer<Key> kSerializer, KSerializer<Value> kSerializer2) {
        super(null);
        this.IsEnabledMessage = kSerializer;
        this.ColorUtilsCompanion = kSerializer2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
    public void FlutterError(CompositeDecoder p0, int p1, Builder p2, boolean p3) {
        int iWakelockPlusApiCompanion;
        Object objIsEnabledMessage;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Object objIsEnabledMessage2 = p0.IsEnabledMessage(getColorUtilsCompanion(), p1, this.IsEnabledMessage, null);
        if (p3) {
            iWakelockPlusApiCompanion = p0.WakelockPlusApiCompanion(getColorUtilsCompanion());
            if (iWakelockPlusApiCompanion != p1 + 1) {
                StringBuilder sb = new StringBuilder("Value must follow key in a map, index for key: ");
                sb.append(p1);
                sb.append(", returned index for value: ");
                sb.append(iWakelockPlusApiCompanion);
                throw new IllegalArgumentException(sb.toString().toString());
            }
        } else {
            iWakelockPlusApiCompanion = p1 + 1;
        }
        if (p2.containsKey(objIsEnabledMessage2) && !(this.ColorUtilsCompanion.getColorUtilsCompanion().getIsEnabledMessageCompanion() instanceof PrimitiveKind)) {
            objIsEnabledMessage = p0.IsEnabledMessage(getColorUtilsCompanion(), iWakelockPlusApiCompanion, this.ColorUtilsCompanion, MapsKt.getValue(p2, objIsEnabledMessage2));
        } else {
            objIsEnabledMessage = p0.IsEnabledMessage(getColorUtilsCompanion(), iWakelockPlusApiCompanion, this.ColorUtilsCompanion, null);
        }
        p2.put(objIsEnabledMessage2, objIsEnabledMessage);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(Encoder p0, Collection p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessageCompanion(p1);
        SerialDescriptor colorUtilsCompanion = getColorUtilsCompanion();
        CompositeEncoder compositeEncoderColorUtilsCompanion = p0.ColorUtilsCompanion(colorUtilsCompanion);
        Iterator<Map.Entry<? extends Key, ? extends Value>> itColorUtils = ColorUtils(p1);
        int i = 0;
        while (itColorUtils.hasNext()) {
            Map.Entry<? extends Key, ? extends Value> next = itColorUtils.next();
            Key key = next.getKey();
            Value value = next.getValue();
            compositeEncoderColorUtilsCompanion.ColorUtilsCompanion(getColorUtilsCompanion(), i, this.IsEnabledMessage, key);
            compositeEncoderColorUtilsCompanion.ColorUtilsCompanion(getColorUtilsCompanion(), i + 1, this.ColorUtilsCompanion, value);
            i += 2;
        }
        compositeEncoderColorUtilsCompanion.ColorUtils(colorUtilsCompanion);
    }

    public /* synthetic */ MapLikeSerializer(KSerializer kSerializer, KSerializer kSerializer2, DefaultConstructorMarker defaultConstructorMarker) {
        this(kSerializer, kSerializer2);
    }
}

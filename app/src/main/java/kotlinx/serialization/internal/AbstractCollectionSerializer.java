package kotlinx.serialization.internal;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b7\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00010\u0004B\t\b\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00028\u0002H$¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00018\u0001H\u0007¢\u0006\u0004\b\u000e\u0010\fJ/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00028\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H$¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0007\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00028\u00022\u0006\u0010\u0012\u001a\u00020\u0016H$¢\u0006\u0004\b\u0007\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u0010*\u00028\u0002H$¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001a\u001a\u00020\u0013*\u00028\u00022\u0006\u0010\n\u001a\u00020\u0010H$¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c*\u00028\u0001H$¢\u0006\u0004\b\u001a\u0010\u001dJ\u0013\u0010\u0014\u001a\u00020\u0010*\u00028\u0001H$¢\u0006\u0004\b\u0014\u0010\u0019J\u0013\u0010\u0007\u001a\u00028\u0002*\u00028\u0001H$¢\u0006\u0004\b\u0007\u0010\u001eJ\u0013\u0010\u000e\u001a\u00028\u0001*\u00028\u0002H$¢\u0006\u0004\b\u000e\u0010\u001e\u0082\u0001\u0002\u001f "}, d2 = {"Lkotlinx/serialization/internal/AbstractCollectionSerializer;", "Element", "Collection", "Builder", "Lkotlinx/serialization/KSerializer;", "<init>", "()V", "FlutterError", "()Ljava/lang/Object;", "Lkotlinx/serialization/encoding/Decoder;", "p0", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;", "p1", "ColorUtilsCompanion", "Lkotlinx/serialization/encoding/CompositeDecoder;", "", "p2", "p3", "", "IsEnabledMessageCompanion", "(Lkotlinx/serialization/encoding/CompositeDecoder;Ljava/lang/Object;II)V", "", "(Lkotlinx/serialization/encoding/CompositeDecoder;ILjava/lang/Object;Z)V", "IsEnabledMessage", "(Ljava/lang/Object;)I", "ColorUtils", "(Ljava/lang/Object;I)V", "", "(Ljava/lang/Object;)Ljava/util/Iterator;", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/serialization/internal/CollectionLikeSerializer;", "Lkotlinx/serialization/internal/MapLikeSerializer;"}, k = 1, mv = {1, 7, 1}, xi = 48)
@InternalSerializationApi
public abstract class AbstractCollectionSerializer<Element, Collection, Builder> implements KSerializer<Collection> {
    protected abstract Iterator<Element> ColorUtils(Collection collection);

    protected abstract void ColorUtils(Builder builder, int i);

    protected abstract Collection ColorUtilsCompanion(Builder builder);

    protected abstract Builder FlutterError();

    protected abstract Builder FlutterError(Collection collection);

    protected abstract void FlutterError(CompositeDecoder p0, int p1, Builder p2, boolean p3);

    protected abstract int IsEnabledMessage(Builder builder);

    protected abstract int IsEnabledMessageCompanion(Collection collection);

    protected abstract void IsEnabledMessageCompanion(CompositeDecoder p0, Builder p1, int p2, int p3);

    private AbstractCollectionSerializer() {
    }

    @InternalSerializationApi
    public final Collection ColorUtilsCompanion(Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "");
        Builder builderFlutterError = FlutterError();
        int iIsEnabledMessage = IsEnabledMessage(builderFlutterError);
        CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(getColorUtilsCompanion());
        if (!compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
            while (true) {
                int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(getColorUtilsCompanion());
                if (iWakelockPlusApiCompanion == -1) {
                    break;
                }
                FlutterError(compositeDecoderFlutterError, iWakelockPlusApiCompanion + iIsEnabledMessage, builderFlutterError, true);
            }
        } else {
            int iIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(getColorUtilsCompanion());
            ColorUtils(builderFlutterError, iIsEnabledMessage2);
            IsEnabledMessageCompanion(compositeDecoderFlutterError, builderFlutterError, iIsEnabledMessage, iIsEnabledMessage2);
        }
        compositeDecoderFlutterError.ColorUtils(getColorUtilsCompanion());
        return ColorUtilsCompanion(builderFlutterError);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public Collection deserialize(Decoder p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return ColorUtilsCompanion(p0);
    }

    public /* synthetic */ AbstractCollectionSerializer(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

package kotlinx.serialization.internal;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b0\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0004B\u0017\b\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\n\u001a\u00028\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u00022\u0006\u0010\r\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00142\u0006\u0010\n\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u000f\u001a\u00020\u000e*\u00028\u00022\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000H$¢\u0006\u0004\b\u000f\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d\u0082\u0001\u0003\u001e\u001f "}, d2 = {"Lkotlinx/serialization/internal/CollectionLikeSerializer;", "Element", "Collection", "Builder", "Lkotlinx/serialization/internal/AbstractCollectionSerializer;", "Lkotlinx/serialization/KSerializer;", "p0", "<init>", "(Lkotlinx/serialization/KSerializer;)V", "Lkotlinx/serialization/encoding/CompositeDecoder;", "p1", "", "p2", "p3", "", "IsEnabledMessageCompanion", "(Lkotlinx/serialization/encoding/CompositeDecoder;Ljava/lang/Object;II)V", "", "FlutterError", "(Lkotlinx/serialization/encoding/CompositeDecoder;ILjava/lang/Object;Z)V", "Lkotlinx/serialization/encoding/Encoder;", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V", "(Ljava/lang/Object;ILjava/lang/Object;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "ColorUtilsCompanion", "ColorUtils", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/internal/CollectionSerializer;", "Lkotlinx/serialization/internal/PrimitiveArraySerializer;", "Lkotlinx/serialization/internal/ReferenceArraySerializer;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class CollectionLikeSerializer<Element, Collection, Builder> extends AbstractCollectionSerializer<Element, Collection, Builder> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final KSerializer<Element> IsEnabledMessageCompanion;

    protected abstract void IsEnabledMessageCompanion(Builder builder, int i, Element element);

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public abstract SerialDescriptor getDescriptor();

    private CollectionLikeSerializer(KSerializer<Element> kSerializer) {
        super(null);
        this.IsEnabledMessageCompanion = kSerializer;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(Encoder p0, Collection p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(p1);
        SerialDescriptor descriptor = getDescriptor();
        CompositeEncoder compositeEncoderColorUtilsCompanion = p0.ColorUtilsCompanion(descriptor);
        Iterator<Element> itColorUtils = ColorUtils(p1);
        for (int i = 0; i < iIsEnabledMessageCompanion; i++) {
            compositeEncoderColorUtilsCompanion.ColorUtilsCompanion(getDescriptor(), i, this.IsEnabledMessageCompanion, itColorUtils.next());
        }
        compositeEncoderColorUtilsCompanion.ColorUtils(descriptor);
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    protected final void IsEnabledMessageCompanion(CompositeDecoder p0, Builder p1, int p2, int p3) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (p3 < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL".toString());
        }
        for (int i = 0; i < p3; i++) {
            FlutterError(p0, p2 + i, p1, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    protected void FlutterError(CompositeDecoder p0, int p1, Builder p2, boolean p3) {
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessageCompanion(p2, p1, p0.IsEnabledMessage(getDescriptor(), p1, this.IsEnabledMessageCompanion, null));
    }

    public /* synthetic */ CollectionLikeSerializer(KSerializer kSerializer, DefaultConstructorMarker defaultConstructorMarker) {
        this(kSerializer);
    }
}

package kotlinx.serialization.json.internal;

import io.ktor.http.LinkHeader;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\t\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lkotlinx/serialization/json/internal/JsonIteratorWsSeparated;", "T", "", "", "hasNext", "()Z", LinkHeader.Rel.Next, "()Ljava/lang/Object;", "Lkotlinx/serialization/DeserializationStrategy;", "FlutterError", "Lkotlinx/serialization/DeserializationStrategy;", "ColorUtils", "Lkotlinx/serialization/json/Json;", "IsEnabledMessageCompanion", "Lkotlinx/serialization/json/Json;", "Lkotlinx/serialization/json/internal/ReaderJsonLexer;", "ColorUtilsCompanion", "Lkotlinx/serialization/json/internal/ReaderJsonLexer;"}, k = 1, mv = {1, 7, 1}, xi = 48)
final class JsonIteratorWsSeparated<T> implements Iterator<T>, KMappedMarker {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ReaderJsonLexer FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final DeserializationStrategy<T> ColorUtils;
    private final Json IsEnabledMessageCompanion;

    @Override // java.util.Iterator
    public final T next() {
        return (T) new StreamingJsonDecoder(this.IsEnabledMessageCompanion, WriteMode.OBJ, this.FlutterError, this.ColorUtils.getIsEnabledMessage(), null).ColorUtils(this.ColorUtils);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.FlutterError.ArtificialStackFrames();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

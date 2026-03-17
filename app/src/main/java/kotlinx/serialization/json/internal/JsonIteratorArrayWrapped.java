package kotlinx.serialization.json.internal;

import io.ktor.http.LinkHeader;
import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\r\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\t\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u000f\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012"}, d2 = {"Lkotlinx/serialization/json/internal/JsonIteratorArrayWrapped;", "T", "", "", "hasNext", "()Z", LinkHeader.Rel.Next, "()Ljava/lang/Object;", "Lkotlinx/serialization/DeserializationStrategy;", "IsEnabledMessage", "Lkotlinx/serialization/DeserializationStrategy;", "FlutterError", "Z", "ColorUtilsCompanion", "Lkotlinx/serialization/json/Json;", "ColorUtils", "Lkotlinx/serialization/json/Json;", "Lkotlinx/serialization/json/internal/ReaderJsonLexer;", "Lkotlinx/serialization/json/internal/ReaderJsonLexer;"}, k = 1, mv = {1, 7, 1}, xi = 48)
final class JsonIteratorArrayWrapped<T> implements Iterator<T>, KMappedMarker {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Json IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ReaderJsonLexer ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final DeserializationStrategy<T> FlutterError;

    @Override // java.util.Iterator
    public final T next() {
        if (this.ColorUtilsCompanion) {
            this.ColorUtilsCompanion = false;
        } else {
            this.ColorUtils.IsEnabledMessage(',');
        }
        return (T) new StreamingJsonDecoder(this.IsEnabledMessage, WriteMode.OBJ, this.ColorUtils, this.FlutterError.getIsEnabledMessage(), null).ColorUtils(this.FlutterError);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.ColorUtils.WakelockPlusApiCompanioncodec2() == 9) {
            this.ColorUtils.FlutterError((byte) 9);
            if (this.ColorUtils.ArtificialStackFrames()) {
                if (this.ColorUtils.WakelockPlusApiCompanioncodec2() == 8) {
                    AbstractJsonLexer.FlutterError(this.ColorUtils, "There is a start of the new array after the one parsed to sequence. ARRAY_WRAPPED mode doesn't merge consecutive arrays.\nIf you need to parse a stream of arrays, please use WHITESPACE_SEPARATED mode instead.", 0, null, 6);
                    throw new KotlinNothingValueException();
                }
                this.ColorUtils.ToggleMessageCompanion();
            }
            return false;
        }
        if (this.ColorUtils.ArtificialStackFrames()) {
            return true;
        }
        this.ColorUtils.ColorUtilsCompanion((byte) 9);
        throw new KotlinNothingValueException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

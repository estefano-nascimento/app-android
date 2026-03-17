package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00048\u0017X\u0096\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lkotlinx/serialization/json/internal/JsonPrimitiveDecoder;", "Lkotlinx/serialization/json/internal/AbstractJsonTreeDecoder;", "Lkotlinx/serialization/json/Json;", "p0", "Lkotlinx/serialization/json/JsonPrimitive;", "p1", "<init>", "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/JsonPrimitive;)V", "", "Lkotlinx/serialization/json/JsonElement;", "ColorUtils", "(Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "WakelockPlusApiCompanion", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)I", "IsEnabledMessage", "Lkotlinx/serialization/json/JsonPrimitive;", "FlutterError"}, k = 1, mv = {1, 7, 1}, xi = 48)
final class JsonPrimitiveDecoder extends AbstractJsonTreeDecoder {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final JsonPrimitive FlutterError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonPrimitiveDecoder(Json json, JsonPrimitive jsonPrimitive) {
        super(json, jsonPrimitive, null);
        Intrinsics.checkNotNullParameter(json, "");
        Intrinsics.checkNotNullParameter(jsonPrimitive, "");
        this.FlutterError = jsonPrimitive;
        WakelockPlusApiCompanioncodec2("primitive");
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder
    protected final JsonElement ColorUtils(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 != "primitive") {
            throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag".toString());
        }
        return this.FlutterError;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder
    /* JADX INFO: renamed from: ICustomTabsCallbackDefault */
    public final /* bridge */ /* synthetic */ JsonElement getColorUtilsCompanion() {
        return this.FlutterError;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final int WakelockPlusApiCompanion(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return 0;
    }
}

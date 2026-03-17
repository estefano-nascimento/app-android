package kotlinx.serialization.json.internal;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\n\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\n\u0010\u0013R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\n\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0018\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u00048\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e"}, d2 = {"Lkotlinx/serialization/json/internal/JsonTreeMapDecoder;", "Lkotlinx/serialization/json/internal/JsonTreeDecoder;", "Lkotlinx/serialization/json/Json;", "p0", "Lkotlinx/serialization/json/JsonObject;", "p1", "<init>", "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/JsonObject;)V", "", "Lkotlinx/serialization/json/JsonElement;", "ColorUtils", "(Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "WakelockPlusApiCompanion", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)I", "WakelockPlusApiCompanionExternalSyntheticLambda0", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/String;", "", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "ColorUtilsCompanion", "Ljava/util/List;", "IsEnabledMessageCompanion", "IsEnabledMessage", "I", "FlutterError", "WakelockPlusApi", "Lkotlinx/serialization/json/JsonObject;", "_CREATION", "()Lkotlinx/serialization/json/JsonObject;"}, k = 1, mv = {1, 7, 1}, xi = 48)
final class JsonTreeMapDecoder extends JsonTreeDecoder {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final List<String> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final JsonObject FlutterError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonTreeMapDecoder(Json json, JsonObject jsonObject) {
        super(json, jsonObject, null, null, 12, null);
        Intrinsics.checkNotNullParameter(json, "");
        Intrinsics.checkNotNullParameter(jsonObject, "");
        this.FlutterError = jsonObject;
        List<String> list = CollectionsKt.toList(jsonObject.keySet());
        this.IsEnabledMessageCompanion = list;
        this.IsEnabledMessage = list.size() * 2;
        this.ColorUtils = -1;
    }

    @Override // kotlinx.serialization.json.internal.JsonTreeDecoder, kotlinx.serialization.internal.NamedValueDecoder
    public final String WakelockPlusApiCompanionExternalSyntheticLambda0(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return this.IsEnabledMessageCompanion.get(p1 / 2);
    }

    @Override // kotlinx.serialization.json.internal.JsonTreeDecoder, kotlinx.serialization.json.internal.AbstractJsonTreeDecoder
    protected final JsonElement ColorUtils(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return (JsonElement) (this.ColorUtils % 2 == 0 ? JsonElementKt.ColorUtils(p0) : MapsKt.getValue(this.FlutterError, p0));
    }

    @Override // kotlinx.serialization.json.internal.JsonTreeDecoder, kotlinx.serialization.json.internal.AbstractJsonTreeDecoder
    /* JADX INFO: renamed from: ICustomTabsCallbackDefault */
    public final /* bridge */ /* synthetic */ JsonElement getColorUtilsCompanion() {
        return this.FlutterError;
    }

    @Override // kotlinx.serialization.json.internal.JsonTreeDecoder
    /* JADX INFO: renamed from: _CREATION, reason: from getter */
    public final JsonObject getColorUtilsCompanion() {
        return this.FlutterError;
    }

    @Override // kotlinx.serialization.json.internal.JsonTreeDecoder, kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public final void ColorUtils(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
    }

    @Override // kotlinx.serialization.json.internal.JsonTreeDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public final int WakelockPlusApiCompanion(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        int i = this.ColorUtils;
        if (i >= this.IsEnabledMessage - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.ColorUtils = i2;
        return i2;
    }
}

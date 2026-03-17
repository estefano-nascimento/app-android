package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00048\u0017X\u0096\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lkotlinx/serialization/json/internal/JsonTreeListDecoder;", "Lkotlinx/serialization/json/internal/AbstractJsonTreeDecoder;", "Lkotlinx/serialization/json/Json;", "p0", "Lkotlinx/serialization/json/JsonArray;", "p1", "<init>", "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/JsonArray;)V", "", "Lkotlinx/serialization/json/JsonElement;", "ColorUtils", "(Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "WakelockPlusApiCompanion", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)I", "WakelockPlusApiCompanionExternalSyntheticLambda0", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/String;", "FlutterError", "I", "IsEnabledMessageCompanion", "IsEnabledMessage", "ColorUtilsCompanion", "Lkotlinx/serialization/json/JsonArray;"}, k = 1, mv = {1, 7, 1}, xi = 48)
final class JsonTreeListDecoder extends AbstractJsonTreeDecoder {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final JsonArray IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonTreeListDecoder(Json json, JsonArray jsonArray) {
        super(json, jsonArray, null);
        Intrinsics.checkNotNullParameter(json, "");
        Intrinsics.checkNotNullParameter(jsonArray, "");
        this.IsEnabledMessage = jsonArray;
        this.ColorUtilsCompanion = jsonArray.size();
        this.IsEnabledMessageCompanion = -1;
    }

    @Override // kotlinx.serialization.internal.NamedValueDecoder
    public final String WakelockPlusApiCompanionExternalSyntheticLambda0(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return String.valueOf(p1);
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder
    protected final JsonElement ColorUtils(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        JsonArray jsonArray = this.IsEnabledMessage;
        return jsonArray.ColorUtils.get(Integer.parseInt(p0));
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder
    /* JADX INFO: renamed from: ICustomTabsCallbackDefault */
    public final /* bridge */ /* synthetic */ JsonElement getColorUtilsCompanion() {
        return this.IsEnabledMessage;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final int WakelockPlusApiCompanion(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        int i = this.IsEnabledMessageCompanion;
        if (i >= this.ColorUtilsCompanion - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.IsEnabledMessageCompanion = i2;
        return i2;
    }
}

package kotlinx.serialization.json.internal;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.internal.JsonInternalDependenciesKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.JsonSchemaCacheKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\b\u0012\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u0010\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001cR\u0016\u0010\r\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010 R\u0016\u0010\"\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010!R\u001a\u0010\u001e\u001a\u00020\u00048\u0017X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&"}, d2 = {"Lkotlinx/serialization/json/internal/JsonTreeDecoder;", "Lkotlinx/serialization/json/internal/AbstractJsonTreeDecoder;", "Lkotlinx/serialization/json/Json;", "p0", "Lkotlinx/serialization/json/JsonObject;", "p1", "", "p2", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "p3", "<init>", "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "Lkotlinx/serialization/encoding/CompositeDecoder;", "FlutterError", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeDecoder;", "Lkotlinx/serialization/json/JsonElement;", "ColorUtils", "(Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;", "", "WakelockPlusApiCompanion", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)I", "", "Messages_gKt", "()Z", "WakelockPlusApiCompanionExternalSyntheticLambda0", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/String;", "", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "Z", "IsEnabledMessage", "ColorUtilsCompanion", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Ljava/lang/String;", "I", "IsEnabledMessageCompanion", "ToggleMessage", "Lkotlinx/serialization/json/JsonObject;", "_CREATION", "()Lkotlinx/serialization/json/JsonObject;"}, k = 1, mv = {1, 7, 1}, xi = 48)
class JsonTreeDecoder extends AbstractJsonTreeDecoder {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SerialDescriptor FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final JsonObject ColorUtilsCompanion;

    public /* synthetic */ JsonTreeDecoder(Json json, JsonObject jsonObject, String str, SerialDescriptor serialDescriptor, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(json, jsonObject, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : serialDescriptor);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonTreeDecoder(Json json, JsonObject jsonObject, String str, SerialDescriptor serialDescriptor) {
        super(json, jsonObject, null);
        Intrinsics.checkNotNullParameter(json, "");
        Intrinsics.checkNotNullParameter(jsonObject, "");
        this.ColorUtilsCompanion = jsonObject;
        this.ColorUtils = str;
        this.FlutterError = serialDescriptor;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public int WakelockPlusApiCompanion(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        while (this.IsEnabledMessageCompanion < p0.getToggleMessageCompanion()) {
            int i = this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = i + 1;
            String strWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(p0, i);
            int i2 = this.IsEnabledMessageCompanion - 1;
            this.IsEnabledMessage = false;
            if (!getColorUtilsCompanion().containsKey(strWakelockPlusApiCompanioncodec2)) {
                boolean z = (getFlutterError().ColorUtils.ToggleMessage || p0.FlutterError(i2) || !p0.ColorUtilsCompanion(i2).WakelockPlusApiCompanion()) ? false : true;
                this.IsEnabledMessage = z;
                if (!z) {
                    continue;
                }
            }
            if (this.IsEnabledMessage.FlutterError) {
                Json jsonWakelockPlusApiCompanioncodec2 = getFlutterError();
                SerialDescriptor serialDescriptorColorUtilsCompanion = p0.ColorUtilsCompanion(i2);
                if (serialDescriptorColorUtilsCompanion.WakelockPlusApiCompanion() || !(ColorUtils(strWakelockPlusApiCompanioncodec2) instanceof JsonNull)) {
                    if (Intrinsics.areEqual(serialDescriptorColorUtilsCompanion.getWakelockPlusApiCompanion(), SerialKind.ENUM.INSTANCE)) {
                        JsonElement jsonElementColorUtils = ColorUtils(strWakelockPlusApiCompanioncodec2);
                        JsonPrimitive jsonPrimitive = jsonElementColorUtils instanceof JsonPrimitive ? (JsonPrimitive) jsonElementColorUtils : null;
                        String strColorUtils = jsonPrimitive != null ? JsonElementKt.ColorUtils(jsonPrimitive) : null;
                        if (strColorUtils == null || JsonNamesMapKt.ColorUtilsCompanion(serialDescriptorColorUtilsCompanion, jsonWakelockPlusApiCompanioncodec2, strColorUtils) != -3) {
                        }
                    }
                }
            }
            return i2;
        }
        return -1;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder
    public final boolean Messages_gKt() {
        return !this.IsEnabledMessage && super.Messages_gKt();
    }

    @Override // kotlinx.serialization.internal.NamedValueDecoder
    public String WakelockPlusApiCompanionExternalSyntheticLambda0(SerialDescriptor p0, int p1) {
        Object next;
        Intrinsics.checkNotNullParameter(p0, "");
        String strIsEnabledMessage = p0.IsEnabledMessage(p1);
        if (!this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1 || getColorUtilsCompanion().keySet().contains(strIsEnabledMessage)) {
            return strIsEnabledMessage;
        }
        Map map = (Map) JsonSchemaCacheKt.ColorUtils(getFlutterError()).FlutterError(p0, JsonNamesMapKt.ColorUtils(), new JsonTreeDecoder$elementName$alternativeNamesMap$1(p0));
        Iterator<T> it = getColorUtilsCompanion().keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Integer num = (Integer) map.get((String) next);
            if (num != null && num.intValue() == p1) {
                break;
            }
        }
        String str = (String) next;
        return str == null ? strIsEnabledMessage : str;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder
    protected JsonElement ColorUtils(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return (JsonElement) MapsKt.getValue(getColorUtilsCompanion(), p0);
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder
    public final CompositeDecoder FlutterError(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 == this.FlutterError) {
            return this;
        }
        return super.FlutterError(p0);
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public void ColorUtils(SerialDescriptor p0) {
        Set<String> setPlus;
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.IsEnabledMessage.WakelockPlusApiCompanion || (p0.getWakelockPlusApiCompanion() instanceof PolymorphicKind)) {
            return;
        }
        if (!this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            setPlus = JsonInternalDependenciesKt.IsEnabledMessageCompanion(p0);
        } else {
            Set<String> setIsEnabledMessageCompanion = JsonInternalDependenciesKt.IsEnabledMessageCompanion(p0);
            Map map = (Map) JsonSchemaCacheKt.ColorUtils(getFlutterError()).ColorUtilsCompanion(p0, JsonNamesMapKt.ColorUtils());
            Set setKeySet = map != null ? map.keySet() : null;
            if (setKeySet == null) {
                setKeySet = SetsKt.emptySet();
            }
            setPlus = SetsKt.plus((Set) setIsEnabledMessageCompanion, (Iterable) setKeySet);
        }
        for (String str : getColorUtilsCompanion().keySet()) {
            if (!setPlus.contains(str) && !Intrinsics.areEqual(str, this.ColorUtils)) {
                throw JsonExceptionsKt.IsEnabledMessage(str, getColorUtilsCompanion().toString());
            }
        }
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder
    /* JADX INFO: renamed from: _CREATION, reason: from getter */
    public JsonObject getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}

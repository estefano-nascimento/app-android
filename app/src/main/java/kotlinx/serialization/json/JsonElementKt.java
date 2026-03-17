package kotlinx.serialization.json;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.StringOpsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\t\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\r\u001a\u00020\f*\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000e\"\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u0000*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0017\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\t\u0010\u0011\"\u0015\u0010\u0003\u001a\u00020\u0012*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0013\"\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u0012*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\r\u0010\u0014\"\u0015\u0010\r\u001a\u00020\u0015*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0016\"\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u0015*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\"\u0015\u0010\u001c\u001a\u00020\u001a*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001b\"\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u001a*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e\"\u0015\u0010!\u001a\u00020\u001f*\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\r\u0010 \"\u0015\u0010\u0017\u001a\u00020\u0002*\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\"\"\u0015\u0010%\u001a\u00020#*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u001c\u0010$\"\u0017\u0010'\u001a\u0004\u0018\u00010#*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b!\u0010&"}, d2 = {"", "p0", "Lkotlinx/serialization/json/JsonPrimitive;", "IsEnabledMessageCompanion", "(Ljava/lang/Boolean;)Lkotlinx/serialization/json/JsonPrimitive;", "", "IsEnabledMessage", "(Ljava/lang/Number;)Lkotlinx/serialization/json/JsonPrimitive;", "", "ColorUtils", "(Ljava/lang/String;)Lkotlinx/serialization/json/JsonPrimitive;", "Lkotlinx/serialization/json/JsonElement;", "", "ColorUtilsCompanion", "(Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;)Ljava/lang/Void;", "FlutterError", "(Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/Boolean;", "(Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/String;", "", "(Lkotlinx/serialization/json/JsonPrimitive;)D", "(Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/Double;", "", "(Lkotlinx/serialization/json/JsonPrimitive;)F", "WakelockPlusApi", "(Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/Float;", "Messages_gKt", "", "(Lkotlinx/serialization/json/JsonPrimitive;)I", "ToggleMessage", "ToggleMessageCompanion", "(Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/Integer;", "Lkotlinx/serialization/json/JsonObject;", "(Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonObject;", "WakelockPlusApiCompanion", "(Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;", "", "(Lkotlinx/serialization/json/JsonPrimitive;)J", "WakelockPlusApiCompanionExternalSyntheticLambda0", "(Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/Long;", "WakelockPlusApiCompanionExternalSyntheticLambda1"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class JsonElementKt {
    public static final JsonPrimitive IsEnabledMessageCompanion(Boolean bool) {
        if (bool == null) {
            return JsonNull.INSTANCE;
        }
        return new JsonLiteral(bool, false);
    }

    public static final JsonPrimitive IsEnabledMessage(Number number) {
        if (number == null) {
            return JsonNull.INSTANCE;
        }
        return new JsonLiteral(number, false);
    }

    public static final JsonPrimitive ColorUtils(String str) {
        if (str == null) {
            return JsonNull.INSTANCE;
        }
        return new JsonLiteral(str, true);
    }

    public static final JsonPrimitive IsEnabledMessage(JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "");
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            return jsonPrimitive;
        }
        ColorUtilsCompanion(jsonElement, "JsonPrimitive");
        throw new KotlinNothingValueException();
    }

    public static final JsonObject ColorUtilsCompanion(JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "");
        JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
        if (jsonObject != null) {
            return jsonObject;
        }
        ColorUtilsCompanion(jsonElement, "JsonObject");
        throw new KotlinNothingValueException();
    }

    public static final int Messages_gKt(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "");
        return Integer.parseInt(jsonPrimitive.getIsEnabledMessage());
    }

    public static final Integer ToggleMessageCompanion(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "");
        return StringsKt.toIntOrNull(jsonPrimitive.getIsEnabledMessage());
    }

    public static final long ToggleMessage(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "");
        return Long.parseLong(jsonPrimitive.getIsEnabledMessage());
    }

    public static final Long WakelockPlusApiCompanion(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "");
        return StringsKt.toLongOrNull(jsonPrimitive.getIsEnabledMessage());
    }

    public static final double IsEnabledMessage(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "");
        return Double.parseDouble(jsonPrimitive.getIsEnabledMessage());
    }

    public static final Double ColorUtilsCompanion(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "");
        return StringsKt.toDoubleOrNull(jsonPrimitive.getIsEnabledMessage());
    }

    public static final float IsEnabledMessageCompanion(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "");
        return Float.parseFloat(jsonPrimitive.getIsEnabledMessage());
    }

    public static final Float WakelockPlusApi(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "");
        return StringsKt.toFloatOrNull(jsonPrimitive.getIsEnabledMessage());
    }

    public static final Boolean FlutterError(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "");
        return StringOpsKt.FlutterError(jsonPrimitive.getIsEnabledMessage());
    }

    public static final String ColorUtils(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "");
        if (jsonPrimitive instanceof JsonNull) {
            return null;
        }
        return jsonPrimitive.getIsEnabledMessage();
    }

    private static final Void ColorUtilsCompanion(JsonElement jsonElement, String str) {
        StringBuilder sb = new StringBuilder("Element ");
        sb.append(Reflection.getOrCreateKotlinClass(jsonElement.getClass()));
        sb.append(" is not a ");
        sb.append(str);
        throw new IllegalArgumentException(sb.toString());
    }
}

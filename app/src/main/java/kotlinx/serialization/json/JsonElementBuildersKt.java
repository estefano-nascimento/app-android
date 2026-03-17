package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\u0007\u001a\u0004\u0018\u00010\u000b*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\u000e\u001a%\u0010\u0004\u001a\u0004\u0018\u00010\u000b*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\u000f\u001a4\u0010\u0013\u001a\u0004\u0018\u00010\u000b*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00062\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0002\b\u0012¢\u0006\u0004\b\u0013\u0010\u0014"}, d2 = {"Lkotlinx/serialization/json/JsonArrayBuilder;", "", "p0", "", "IsEnabledMessageCompanion", "(Lkotlinx/serialization/json/JsonArrayBuilder;Ljava/lang/Number;)Z", "", "IsEnabledMessage", "(Lkotlinx/serialization/json/JsonArrayBuilder;Ljava/lang/String;)Z", "Lkotlinx/serialization/json/JsonObjectBuilder;", "p1", "Lkotlinx/serialization/json/JsonElement;", "FlutterError", "(Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/lang/String;Ljava/lang/Boolean;)Lkotlinx/serialization/json/JsonElement;", "(Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/lang/String;Ljava/lang/Number;)Lkotlinx/serialization/json/JsonElement;", "(Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "ColorUtils", "(Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lkotlinx/serialization/json/JsonElement;"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class JsonElementBuildersKt {
    public static final JsonElement FlutterError(JsonObjectBuilder jsonObjectBuilder, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(jsonObjectBuilder, "");
        Intrinsics.checkNotNullParameter(str, "");
        JsonPrimitive jsonPrimitiveIsEnabledMessageCompanion = JsonElementKt.IsEnabledMessageCompanion(bool);
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(jsonPrimitiveIsEnabledMessageCompanion, "");
        return jsonObjectBuilder.IsEnabledMessageCompanion.put(str, jsonPrimitiveIsEnabledMessageCompanion);
    }

    public static final JsonElement IsEnabledMessage(JsonObjectBuilder jsonObjectBuilder, String str, Number number) {
        Intrinsics.checkNotNullParameter(jsonObjectBuilder, "");
        Intrinsics.checkNotNullParameter(str, "");
        JsonPrimitive jsonPrimitiveIsEnabledMessage = JsonElementKt.IsEnabledMessage(number);
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(jsonPrimitiveIsEnabledMessage, "");
        return jsonObjectBuilder.IsEnabledMessageCompanion.put(str, jsonPrimitiveIsEnabledMessage);
    }

    public static final JsonElement IsEnabledMessageCompanion(JsonObjectBuilder jsonObjectBuilder, String str, String str2) {
        Intrinsics.checkNotNullParameter(jsonObjectBuilder, "");
        Intrinsics.checkNotNullParameter(str, "");
        JsonPrimitive jsonPrimitiveColorUtils = JsonElementKt.ColorUtils(str2);
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(jsonPrimitiveColorUtils, "");
        return jsonObjectBuilder.IsEnabledMessageCompanion.put(str, jsonPrimitiveColorUtils);
    }

    public static final boolean IsEnabledMessageCompanion(JsonArrayBuilder jsonArrayBuilder, Number number) {
        Intrinsics.checkNotNullParameter(jsonArrayBuilder, "");
        JsonPrimitive jsonPrimitiveIsEnabledMessage = JsonElementKt.IsEnabledMessage(number);
        Intrinsics.checkNotNullParameter(jsonPrimitiveIsEnabledMessage, "");
        jsonArrayBuilder.IsEnabledMessage.add(jsonPrimitiveIsEnabledMessage);
        return true;
    }

    public static final boolean IsEnabledMessage(JsonArrayBuilder jsonArrayBuilder, String str) {
        Intrinsics.checkNotNullParameter(jsonArrayBuilder, "");
        JsonPrimitive jsonPrimitiveColorUtils = JsonElementKt.ColorUtils(str);
        Intrinsics.checkNotNullParameter(jsonPrimitiveColorUtils, "");
        jsonArrayBuilder.IsEnabledMessage.add(jsonPrimitiveColorUtils);
        return true;
    }

    public static final JsonElement ColorUtils(JsonObjectBuilder jsonObjectBuilder, String str, Function1<? super JsonArrayBuilder, Unit> function1) {
        Intrinsics.checkNotNullParameter(jsonObjectBuilder, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(function1, "");
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        function1.invoke(jsonArrayBuilder);
        JsonArray jsonArray = new JsonArray(jsonArrayBuilder.IsEnabledMessage);
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(jsonArray, "");
        return jsonObjectBuilder.IsEnabledMessageCompanion.put(str, jsonArray);
    }
}

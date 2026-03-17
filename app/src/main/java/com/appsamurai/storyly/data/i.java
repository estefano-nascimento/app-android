package com.appsamurai.storyly.data;

import com.appsamurai.storyly.data.x;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.TreeJsonDecoderKt;

/* JADX INFO: loaded from: classes4.dex */
@Serializable(FlutterError = a.class)
public final class i {
    public static final a f = new a();
    public static final SerialDescriptor g = SerialDescriptorsKt.ColorUtils("StorylyStyle", PrimitiveKind.STRING.INSTANCE);
    public final Float a;
    public final Float b;
    public final Float c;
    public final x d;
    public final Boolean e;

    public static final class a implements KSerializer<i> {
        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) throws Exception {
            x xVar;
            JsonPrimitive jsonPrimitiveC;
            JsonPrimitive jsonPrimitiveC2;
            JsonPrimitive jsonPrimitiveC3;
            JsonPrimitive jsonPrimitiveC4;
            JsonPrimitive jsonPrimitiveC5;
            Intrinsics.checkNotNullParameter(decoder, "");
            Boolean boolFlutterError = null;
            JsonDecoder jsonDecoder = decoder instanceof JsonDecoder ? (JsonDecoder) decoder : null;
            if (jsonDecoder == null) {
                throw new Exception("EnergizedStyle Deserialize Exception: No JsonDecoder found");
            }
            JsonObject jsonObjectB = com.appsamurai.storyly.util.serialization.a.b(jsonDecoder.WakelockPlusApiCodec());
            if (jsonObjectB == null) {
                return null;
            }
            JsonElement jsonElement = (JsonElement) jsonObjectB.get("t_w");
            Float fWakelockPlusApi = (jsonElement == null || (jsonPrimitiveC5 = com.appsamurai.storyly.util.serialization.a.c(jsonElement)) == null) ? null : JsonElementKt.WakelockPlusApi(jsonPrimitiveC5);
            JsonElement jsonElement2 = (JsonElement) jsonObjectB.get("t_h");
            Float fWakelockPlusApi2 = (jsonElement2 == null || (jsonPrimitiveC4 = com.appsamurai.storyly.util.serialization.a.c(jsonElement2)) == null) ? null : JsonElementKt.WakelockPlusApi(jsonPrimitiveC4);
            JsonElement jsonElement3 = (JsonElement) jsonObjectB.get("t_r");
            Float fWakelockPlusApi3 = (jsonElement3 == null || (jsonPrimitiveC3 = com.appsamurai.storyly.util.serialization.a.c(jsonElement3)) == null) ? null : JsonElementKt.WakelockPlusApi(jsonPrimitiveC3);
            JsonElement jsonElement4 = (JsonElement) jsonObjectB.get("sg_c_t_p");
            if (jsonElement4 == null || (jsonPrimitiveC2 = com.appsamurai.storyly.util.serialization.a.c(jsonElement4)) == null) {
                xVar = null;
            } else {
                Json flutterError = ((JsonDecoder) decoder).getFlutterError();
                x.a aVar = x.b;
                Intrinsics.checkNotNullParameter(aVar, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC2, "");
                xVar = (x) TreeJsonDecoderKt.IsEnabledMessageCompanion(flutterError, jsonPrimitiveC2, aVar);
            }
            JsonElement jsonElement5 = (JsonElement) jsonObjectB.get("sg_c_visible");
            if (jsonElement5 != null && (jsonPrimitiveC = com.appsamurai.storyly.util.serialization.a.c(jsonElement5)) != null) {
                boolFlutterError = JsonElementKt.FlutterError(jsonPrimitiveC);
            }
            return new i(fWakelockPlusApi, fWakelockPlusApi2, fWakelockPlusApi3, xVar, boolFlutterError);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: getDescriptor */
        public final SerialDescriptor getIsEnabledMessage() {
            return i.g;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            Intrinsics.checkNotNullParameter(encoder, "");
        }
    }

    public i(Float f2, Float f3, Float f4, x xVar, Boolean bool) {
        this.a = f2;
        this.b = f3;
        this.c = f4;
        this.d = xVar;
        this.e = bool;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EnergizedStyle(thumbnailWidth=");
        sb.append(this.a);
        sb.append(", thumbnailHeight=");
        sb.append(this.b);
        sb.append(", thumbnailRadius=");
        sb.append(this.c);
        sb.append(", coverPosition=");
        sb.append(this.d);
        sb.append(", coverVisible=");
        sb.append(this.e);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        Float f2 = this.a;
        int iHashCode = f2 == null ? 0 : f2.hashCode();
        Float f3 = this.b;
        int iHashCode2 = f3 == null ? 0 : f3.hashCode();
        Float f4 = this.c;
        int iHashCode3 = f4 == null ? 0 : f4.hashCode();
        x xVar = this.d;
        int iHashCode4 = xVar == null ? 0 : xVar.hashCode();
        Boolean bool = this.e;
        return (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + (bool != null ? bool.hashCode() : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.areEqual((Object) this.a, (Object) iVar.a) && Intrinsics.areEqual((Object) this.b, (Object) iVar.b) && Intrinsics.areEqual((Object) this.c, (Object) iVar.c) && this.d == iVar.d && Intrinsics.areEqual(this.e, iVar.e);
    }
}

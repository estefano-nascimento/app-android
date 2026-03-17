package com.appsamurai.storyly.data;

import com.appsamurai.storyly.data.r;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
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

/* JADX INFO: loaded from: classes2.dex */
@Serializable(FlutterError = a.class)
public final class q {
    public static final a c = new a();
    public static final SerialDescriptor d = SerialDescriptorsKt.ColorUtils("Rule", PrimitiveKind.STRING.INSTANCE);
    public r a;
    public int b;

    /* JADX INFO: loaded from: classes4.dex */
    public static final class a implements KSerializer<q> {
        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) throws Exception {
            JsonPrimitive jsonPrimitiveC;
            JsonPrimitive jsonPrimitiveC2;
            Intrinsics.checkNotNullParameter(decoder, "");
            r rVar = null;
            JsonDecoder jsonDecoder = decoder instanceof JsonDecoder ? (JsonDecoder) decoder : null;
            if (jsonDecoder == null) {
                throw new Exception("No JsonDecoder found");
            }
            JsonObject jsonObjectB = com.appsamurai.storyly.util.serialization.a.b(jsonDecoder.WakelockPlusApiCodec());
            if (jsonObjectB == null) {
                throw new Exception("No jsonObject found");
            }
            JsonElement jsonElement = (JsonElement) jsonObjectB.get(TtmlNode.TAG_P);
            Integer numToggleMessageCompanion = (jsonElement == null || (jsonPrimitiveC2 = com.appsamurai.storyly.util.serialization.a.c(jsonElement)) == null) ? null : JsonElementKt.ToggleMessageCompanion(jsonPrimitiveC2);
            if (numToggleMessageCompanion == null) {
                throw new Exception("No condition payload found");
            }
            int iIntValue = numToggleMessageCompanion.intValue();
            JsonElement jsonElement2 = (JsonElement) jsonObjectB.get("t");
            if (jsonElement2 != null && (jsonPrimitiveC = com.appsamurai.storyly.util.serialization.a.c(jsonElement2)) != null) {
                Json flutterError = ((JsonDecoder) decoder).getFlutterError();
                r.a aVar = r.b;
                Intrinsics.checkNotNullParameter(aVar, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC, "");
                rVar = (r) TreeJsonDecoderKt.IsEnabledMessageCompanion(flutterError, jsonPrimitiveC, aVar);
            }
            if (rVar != null) {
                return new q(rVar, iIntValue);
            }
            throw new Exception("No condition type found");
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: getDescriptor */
        public final SerialDescriptor getIsEnabledMessageCompanion() {
            return q.d;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter((q) obj, "");
        }
    }

    public q(r rVar, int i) {
        Intrinsics.checkNotNullParameter(rVar, "");
        this.a = rVar;
        this.b = i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rule(type=");
        sb.append(this.a);
        sb.append(", payload=");
        sb.append(this.b);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.a == qVar.a && this.b == qVar.b;
    }
}

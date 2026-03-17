package com.appsamurai.storyly.data;

import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.q0;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.internal.TreeJsonDecoderKt;

/* JADX INFO: loaded from: classes4.dex */
@Serializable(FlutterError = a.class)
public final class o0 {
    public static final a d = new a();
    public static final SerialDescriptor e = SerialDescriptorsKt.ColorUtils("StorylyItemMedia", PrimitiveKind.STRING.INSTANCE);
    public List<q0> a;
    public String b;
    public List<STRProductItem> c;

    public static final class a implements KSerializer<o0> {
        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) throws Exception {
            JsonElement jsonElement;
            JsonArray jsonArrayA;
            Intrinsics.checkNotNullParameter(decoder, "");
            ArrayList arrayList = null;
            JsonDecoder jsonDecoder = decoder instanceof JsonDecoder ? (JsonDecoder) decoder : null;
            if (jsonDecoder == null) {
                throw new Exception("No JsonDecoder found");
            }
            JsonObject jsonObjectB = com.appsamurai.storyly.util.serialization.a.b(jsonDecoder.WakelockPlusApiCodec());
            if (jsonObjectB == null) {
                throw new Exception("No jsonObject found");
            }
            JsonElement jsonElement2 = (JsonElement) jsonObjectB.get(LinkHeader.Parameters.Media);
            JsonObject jsonObjectB2 = jsonElement2 == null ? null : com.appsamurai.storyly.util.serialization.a.b(jsonElement2);
            if (jsonObjectB2 != null && (jsonElement = (JsonElement) jsonObjectB2.get("layers")) != null && (jsonArrayA = com.appsamurai.storyly.util.serialization.a.a(jsonElement)) != null) {
                arrayList = new ArrayList();
                for (JsonElement jsonElement3 : jsonArrayA) {
                    Json flutterError = ((JsonDecoder) decoder).getFlutterError();
                    q0.a aVar = q0.q;
                    Intrinsics.checkNotNullParameter(aVar, "");
                    Intrinsics.checkNotNullParameter(jsonElement3, "");
                    q0 q0Var = (q0) TreeJsonDecoderKt.IsEnabledMessageCompanion(flutterError, jsonElement3, aVar);
                    if (q0Var != null) {
                        arrayList.add(q0Var);
                    }
                }
            }
            if (arrayList != null) {
                return new o0(arrayList);
            }
            throw new Exception("No layers found");
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: getDescriptor */
        public final SerialDescriptor getIsEnabledMessageCompanion() {
            return o0.e;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter((o0) obj, "");
        }
    }

    public o0(List<q0> list) {
        this.a = list;
    }

    public /* synthetic */ o0(List list, int i) {
        this(null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyItemMedia(layers=");
        sb.append(this.a);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        List<q0> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o0) && Intrinsics.areEqual(this.a, ((o0) obj).a);
    }

    public o0() {
        this(null, 1);
    }
}

package com.appsamurai.storyly.data;

import com.appsamurai.storyly.data.a;
import com.appsamurai.storyly.data.b1;
import com.appsamurai.storyly.data.e1;
import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.data.r0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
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
public final class f0 {
    public static final a h = new a();
    public static final SerialDescriptor i = SerialDescriptorsKt.ColorUtils("StorylyData", PrimitiveKind.STRING.INSTANCE);
    public List<i0> a;
    public final com.appsamurai.storyly.data.a b;
    public final e1 c;
    public final Map<Integer, Exception> d;
    public final b1 e;
    public final r0 f;
    public final JsonObject g;

    public static final class a implements KSerializer<f0> {
        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) throws Exception {
            ArrayList arrayList;
            b1 b1Var;
            com.appsamurai.storyly.data.a aVar;
            e1 e1Var;
            r0 r0Var;
            JsonObject jsonObjectB;
            JsonObject jsonObjectB2;
            JsonObject jsonObjectB3;
            JsonObject jsonObjectB4;
            JsonArray jsonArrayA;
            i0 i0Var;
            Intrinsics.checkNotNullParameter(decoder, "");
            JsonDecoder jsonDecoder = decoder instanceof JsonDecoder ? (JsonDecoder) decoder : null;
            if (jsonDecoder == null) {
                throw new Exception("No JsonDecoder found");
            }
            JsonObject jsonObjectB5 = com.appsamurai.storyly.util.serialization.a.b(jsonDecoder.WakelockPlusApiCodec());
            if (jsonObjectB5 == null) {
                throw new Exception("No jsonObject found");
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            JsonElement jsonElement = (JsonElement) jsonObjectB5.get("story_groups");
            if (jsonElement == null || (jsonArrayA = com.appsamurai.storyly.util.serialization.a.a(jsonElement)) == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                int i = 0;
                for (JsonElement jsonElement2 : jsonArrayA) {
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    JsonElement jsonElement3 = jsonElement2;
                    try {
                        Json jsonWakelockPlusApiCompanioncodec2 = ((JsonDecoder) decoder).WakelockPlusApiCompanioncodec2();
                        i0.a aVar2 = i0.C;
                        Intrinsics.checkNotNullParameter(aVar2, "");
                        Intrinsics.checkNotNullParameter(jsonElement3, "");
                        i0Var = (i0) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec2, jsonElement3, aVar2);
                    } catch (Exception e) {
                        e.printStackTrace();
                        linkedHashMap.put(Integer.valueOf(i), e);
                        i0Var = null;
                    }
                    if (i0Var != null) {
                        arrayList.add(i0Var);
                    }
                    i++;
                }
            }
            if (arrayList == null) {
                throw new Exception("No Story Group");
            }
            JsonElement jsonElement4 = (JsonElement) jsonObjectB5.get("style");
            if (jsonElement4 == null || (jsonObjectB4 = com.appsamurai.storyly.util.serialization.a.b(jsonElement4)) == null) {
                b1Var = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec22 = ((JsonDecoder) decoder).WakelockPlusApiCompanioncodec2();
                b1.a aVar3 = b1.V;
                Intrinsics.checkNotNullParameter(aVar3, "");
                Intrinsics.checkNotNullParameter(jsonObjectB4, "");
                b1Var = (b1) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec22, jsonObjectB4, aVar3);
            }
            JsonElement jsonElement5 = (JsonElement) jsonObjectB5.get("ad");
            if (jsonElement5 == null || (jsonObjectB3 = com.appsamurai.storyly.util.serialization.a.b(jsonElement5)) == null) {
                aVar = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec23 = ((JsonDecoder) decoder).WakelockPlusApiCompanioncodec2();
                a.C0145a c0145a = a.C0145a.a;
                Intrinsics.checkNotNullParameter(c0145a, "");
                Intrinsics.checkNotNullParameter(jsonObjectB3, "");
                aVar = (com.appsamurai.storyly.data.a) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec23, jsonObjectB3, c0145a);
            }
            JsonElement jsonElement6 = (JsonElement) jsonObjectB5.get("user");
            if (jsonElement6 == null || (jsonObjectB2 = com.appsamurai.storyly.util.serialization.a.b(jsonElement6)) == null) {
                e1Var = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec24 = ((JsonDecoder) decoder).WakelockPlusApiCompanioncodec2();
                e1.a aVar4 = e1.a.a;
                Intrinsics.checkNotNullParameter(aVar4, "");
                Intrinsics.checkNotNullParameter(jsonObjectB2, "");
                e1Var = (e1) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec24, jsonObjectB2, aVar4);
            }
            JsonElement jsonElement7 = (JsonElement) jsonObjectB5.get("nudge_settings");
            if (jsonElement7 == null || (jsonObjectB = com.appsamurai.storyly.util.serialization.a.b(jsonElement7)) == null) {
                r0Var = null;
            } else {
                Json jsonWakelockPlusApiCompanioncodec25 = ((JsonDecoder) decoder).WakelockPlusApiCompanioncodec2();
                r0.a aVar5 = r0.a.a;
                Intrinsics.checkNotNullParameter(aVar5, "");
                Intrinsics.checkNotNullParameter(jsonObjectB, "");
                r0Var = (r0) TreeJsonDecoderKt.IsEnabledMessageCompanion(jsonWakelockPlusApiCompanioncodec25, jsonObjectB, aVar5);
            }
            return new f0(arrayList, aVar, e1Var, linkedHashMap.isEmpty() ? null : linkedHashMap, b1Var, r0Var, jsonObjectB5);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        public final SerialDescriptor getDescriptor() {
            return f0.i;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter((f0) obj, "");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f0(List<i0> list, com.appsamurai.storyly.data.a aVar, e1 e1Var, Map<Integer, ? extends Exception> map, b1 b1Var, r0 r0Var, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(list, "");
        this.a = list;
        this.b = aVar;
        this.c = e1Var;
        this.d = map;
        this.e = b1Var;
        this.f = r0Var;
        this.g = jsonObject;
    }

    public final void a(List<i0> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.a = list;
    }
}

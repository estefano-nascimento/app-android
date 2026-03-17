package com.appsamurai.storyly.data;

import com.appsamurai.storyly.ShareType;
import com.appsamurai.storyly.Story;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryType;
import com.appsamurai.storyly.data.f1;
import com.appsamurai.storyly.data.o0;
import com.appsamurai.storyly.data.z;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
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
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.TreeJsonDecoderKt;

/* JADX INFO: loaded from: classes4.dex */
@Serializable(FlutterError = a.class)
public final class m0 {
    public static final a B = new a();
    public static final SerialDescriptor C = SerialDescriptorsKt.ColorUtils("StorylyItem", PrimitiveKind.STRING.INSTANCE);
    public final Lazy A;
    public String a;
    public String b;
    public final String c;
    public final String d;
    public String e;
    public String f;
    public String g;
    public final ShareType h;
    public Long i;
    public StoryType j;
    public final Long k;
    public List<? extends List<z>> l;
    public String m;
    public JsonObject n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f46o;
    public boolean p;
    public boolean q;
    public boolean r;
    public long s;
    public long t;
    public String u;
    public boolean v;
    public final Lazy w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Lazy f47x;
    public o0 y;
    public o0 z;

    public static final class a implements KSerializer<m0> {
        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) throws Exception {
            ArrayList arrayList;
            ShareType shareType;
            JsonPrimitive jsonPrimitiveC;
            JsonPrimitive jsonPrimitiveC2;
            Long lWakelockPlusApiCompanion;
            JsonPrimitive jsonPrimitiveC3;
            JsonPrimitive jsonPrimitiveC4;
            JsonPrimitive jsonPrimitiveC5;
            JsonPrimitive jsonPrimitiveC6;
            JsonPrimitive jsonPrimitiveC7;
            JsonPrimitive jsonPrimitiveC8;
            JsonPrimitive jsonPrimitiveC9;
            String strColorUtils;
            JsonPrimitive jsonPrimitiveC10;
            JsonArray jsonArrayA;
            ArrayList arrayList2;
            JsonPrimitive jsonPrimitiveC11;
            String strColorUtils2;
            Date date;
            JsonPrimitive jsonPrimitiveC12;
            Intrinsics.checkNotNullParameter(decoder, "");
            StoryType storyType = null;
            JsonDecoder jsonDecoder = decoder instanceof JsonDecoder ? (JsonDecoder) decoder : null;
            if (jsonDecoder == null) {
                throw new Exception("No JsonDecoder found");
            }
            JsonObject jsonObjectColorUtilsCompanion = JsonElementKt.ColorUtilsCompanion(jsonDecoder.WakelockPlusApiCodec());
            if (!(jsonObjectColorUtilsCompanion instanceof JsonObject)) {
                jsonObjectColorUtilsCompanion = null;
            }
            if (jsonObjectColorUtilsCompanion == null) {
                throw new Exception("No jsonObject found");
            }
            JsonElement jsonElement = (JsonElement) jsonObjectColorUtilsCompanion.get("story_id");
            String strColorUtils3 = (jsonElement == null || (jsonPrimitiveC12 = com.appsamurai.storyly.util.serialization.a.c(jsonElement)) == null) ? null : JsonElementKt.ColorUtils(jsonPrimitiveC12);
            if (strColorUtils3 == null) {
                throw new Exception("No story_id found");
            }
            JsonElement jsonElement2 = (JsonElement) jsonObjectColorUtilsCompanion.get(FirebaseAnalytics.Param.END_DATE);
            Long lValueOf = (jsonElement2 == null || (jsonPrimitiveC11 = com.appsamurai.storyly.util.serialization.a.c(jsonElement2)) == null || (strColorUtils2 = JsonElementKt.ColorUtils(jsonPrimitiveC11)) == null || (date = com.appsamurai.storyly.util.i.b().parse(strColorUtils2)) == null) ? null : Long.valueOf(date.getTime());
            Long l = lValueOf == null ? null : lValueOf;
            JsonElement jsonElement3 = (JsonElement) jsonObjectColorUtilsCompanion.get("conditions");
            if (jsonElement3 == null || (jsonArrayA = com.appsamurai.storyly.util.serialization.a.a(jsonElement3)) == null) {
                arrayList = null;
            } else {
                ArrayList arrayList3 = new ArrayList();
                Iterator<JsonElement> it = jsonArrayA.iterator();
                while (it.hasNext()) {
                    JsonArray jsonArrayA2 = com.appsamurai.storyly.util.serialization.a.a(it.next());
                    if (jsonArrayA2 == null) {
                        arrayList2 = null;
                    } else {
                        arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArrayA2, 10));
                        for (JsonElement jsonElement4 : jsonArrayA2) {
                            Json flutterError = ((JsonDecoder) decoder).getFlutterError();
                            z.a aVar = z.a.a;
                            Intrinsics.checkNotNullParameter(aVar, "");
                            Intrinsics.checkNotNullParameter(jsonElement4, "");
                            arrayList2.add((z) TreeJsonDecoderKt.IsEnabledMessageCompanion(flutterError, jsonElement4, aVar));
                        }
                    }
                    if (arrayList2 != null) {
                        arrayList3.add(arrayList2);
                    }
                }
                arrayList = arrayList3;
            }
            JsonElement jsonElement5 = (JsonElement) jsonObjectColorUtilsCompanion.get("preview_url");
            String strColorUtils4 = (jsonElement5 == null || (jsonPrimitiveC10 = com.appsamurai.storyly.util.serialization.a.c(jsonElement5)) == null) ? null : JsonElementKt.ColorUtils(jsonPrimitiveC10);
            JsonElement jsonElement6 = (JsonElement) jsonObjectColorUtilsCompanion.get("title");
            String str = (jsonElement6 == null || (jsonPrimitiveC9 = com.appsamurai.storyly.util.serialization.a.c(jsonElement6)) == null || (strColorUtils = JsonElementKt.ColorUtils(jsonPrimitiveC9)) == null) ? "" : strColorUtils;
            JsonElement jsonElement7 = (JsonElement) jsonObjectColorUtilsCompanion.get("name");
            String strColorUtils5 = (jsonElement7 == null || (jsonPrimitiveC8 = com.appsamurai.storyly.util.serialization.a.c(jsonElement7)) == null) ? null : JsonElementKt.ColorUtils(jsonPrimitiveC8);
            JsonElement jsonElement8 = (JsonElement) jsonObjectColorUtilsCompanion.get("alt_text");
            String strColorUtils6 = (jsonElement8 == null || (jsonPrimitiveC7 = com.appsamurai.storyly.util.serialization.a.c(jsonElement8)) == null) ? null : JsonElementKt.ColorUtils(jsonPrimitiveC7);
            JsonElement jsonElement9 = (JsonElement) jsonObjectColorUtilsCompanion.get("thumbnail_url");
            String strColorUtils7 = (jsonElement9 == null || (jsonPrimitiveC6 = com.appsamurai.storyly.util.serialization.a.c(jsonElement9)) == null) ? null : JsonElementKt.ColorUtils(jsonPrimitiveC6);
            JsonElement jsonElement10 = (JsonElement) jsonObjectColorUtilsCompanion.get("video_url");
            String strColorUtils8 = (jsonElement10 == null || (jsonPrimitiveC5 = com.appsamurai.storyly.util.serialization.a.c(jsonElement10)) == null) ? null : JsonElementKt.ColorUtils(jsonPrimitiveC5);
            JsonElement jsonElement11 = (JsonElement) jsonObjectColorUtilsCompanion.get("image_url");
            String strColorUtils9 = (jsonElement11 == null || (jsonPrimitiveC4 = com.appsamurai.storyly.util.serialization.a.c(jsonElement11)) == null) ? null : JsonElementKt.ColorUtils(jsonPrimitiveC4);
            JsonElement jsonElement12 = (JsonElement) jsonObjectColorUtilsCompanion.get(FirebaseAnalytics.Event.SHARE);
            if (jsonElement12 == null || (jsonPrimitiveC3 = com.appsamurai.storyly.util.serialization.a.c(jsonElement12)) == null) {
                shareType = null;
            } else {
                Json flutterError2 = ((JsonDecoder) decoder).getFlutterError();
                KSerializer<ShareType> kSerializerSerializer = ShareType.INSTANCE.serializer();
                Intrinsics.checkNotNullParameter(kSerializerSerializer, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC3, "");
                shareType = (ShareType) TreeJsonDecoderKt.IsEnabledMessageCompanion(flutterError2, jsonPrimitiveC3, kSerializerSerializer);
            }
            if (shareType == null) {
                shareType = ShareType.Disabled;
            }
            ShareType shareType2 = shareType;
            JsonElement jsonElement13 = (JsonElement) jsonObjectColorUtilsCompanion.get("duration");
            long jLongValue = (jsonElement13 == null || (jsonPrimitiveC2 = com.appsamurai.storyly.util.serialization.a.c(jsonElement13)) == null || (lWakelockPlusApiCompanion = JsonElementKt.WakelockPlusApiCompanion(jsonPrimitiveC2)) == null) ? 7000L : lWakelockPlusApiCompanion.longValue();
            JsonElement jsonElement14 = (JsonElement) jsonObjectColorUtilsCompanion.get("type");
            if (jsonElement14 != null && (jsonPrimitiveC = com.appsamurai.storyly.util.serialization.a.c(jsonElement14)) != null) {
                Json flutterError3 = ((JsonDecoder) decoder).getFlutterError();
                KSerializer<StoryType> kSerializerSerializer2 = StoryType.INSTANCE.serializer();
                Intrinsics.checkNotNullParameter(kSerializerSerializer2, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC, "");
                storyType = (StoryType) TreeJsonDecoderKt.IsEnabledMessageCompanion(flutterError3, jsonPrimitiveC, kSerializerSerializer2);
            }
            return new m0(strColorUtils3, str, strColorUtils5, strColorUtils6, strColorUtils7, strColorUtils8, strColorUtils9, shareType2, Long.valueOf(jLongValue), storyType == null ? StoryType.Image : storyType, l, arrayList, strColorUtils4, jsonObjectColorUtilsCompanion);
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: getDescriptor */
        public final SerialDescriptor getColorUtils() {
            return m0.C;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter((m0) obj, "");
        }
    }

    public static final class c extends Lambda implements Function0<o0> {
        @Override // kotlin.jvm.functions.Function0
        public final o0 invoke() {
            v0 v0Var;
            m0 m0Var = m0.this;
            o0 o0Var = m0Var.y;
            if (o0Var != null) {
                m0Var.z = o0Var;
                return o0Var;
            }
            try {
                Json json = (Json) m0Var.w.getValue();
                o0.a aVar = o0.d;
                JsonObject jsonObject = m0.this.n;
                Intrinsics.checkNotNullParameter(aVar, "");
                Intrinsics.checkNotNullParameter(jsonObject, "");
                o0 o0Var2 = (o0) TreeJsonDecoderKt.IsEnabledMessageCompanion(json, jsonObject, aVar);
                m0 m0Var2 = m0.this;
                List<q0> list = o0Var2.a;
                if (list != null) {
                    for (q0 q0Var : list) {
                        if (m0Var2.j == StoryType.Video) {
                            p0 p0Var = q0Var == null ? null : q0Var.j;
                            f1 f1Var = p0Var instanceof f1 ? (f1) p0Var : null;
                            f1.b bVar = f1Var == null ? null : f1Var.e;
                            if (bVar == f1.b.Long) {
                                StoryType storyType = StoryType.LongVideo;
                                Intrinsics.checkNotNullParameter(storyType, "");
                                m0Var2.j = storyType;
                            } else if (bVar == f1.b.Live) {
                                StoryType storyType2 = StoryType.Live;
                                Intrinsics.checkNotNullParameter(storyType2, "");
                                m0Var2.j = storyType2;
                            }
                        }
                        if (((q0Var == null || (v0Var = q0Var.k) == null) ? null : v0Var.a) != null) {
                            m0Var2.q = true;
                        }
                        if (CollectionsKt.listOf((Object[]) new StoryType[]{StoryType.LongVideo, StoryType.Live}).contains(m0Var2.j) && m0Var2.q) {
                            break;
                        }
                    }
                }
                m0.this.z = o0Var2;
                return o0Var2;
            } catch (Exception e) {
                m0.this.u = e.getMessage();
                return null;
            }
        }

        public c() {
            super(0);
        }
    }

    public m0(String str, String str2, String str3, String str4, String str5, String str6, String str7, ShareType shareType, Long l, StoryType storyType, Long l2, List<? extends List<z>> list, String str8, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(storyType, "");
        Intrinsics.checkNotNullParameter(jsonObject, "");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = shareType;
        this.i = l;
        this.j = storyType;
        this.k = l2;
        this.l = list;
        this.m = str8;
        this.n = jsonObject;
        this.f46o = -1;
        this.r = true;
        this.w = LazyKt.lazy(b.a);
        this.f47x = LazyKt.lazy(new c());
        this.A = LazyKt.lazy(new d());
    }

    public final o0 a() {
        return (o0) this.f47x.getValue();
    }

    public final Story b() {
        ArrayList arrayList;
        List<q0> list;
        String str = this.a;
        int i = this.f46o;
        String str2 = this.b;
        String str3 = this.c;
        boolean z = this.p;
        long j = this.s;
        String str4 = this.m;
        o0 o0Var = this.z;
        if (o0Var == null || (list = o0Var.a) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (q0 q0Var : list) {
                StoryComponent storyComponentA = q0Var == null ? null : q0Var.j.a(q0Var);
                if (storyComponentA != null) {
                    arrayList.add(storyComponentA);
                }
            }
        }
        o0 o0Var2 = this.z;
        return new Story(str, i, str2, str3, z, Long.valueOf(j), str4, arrayList, o0Var2 == null ? null : o0Var2.b, o0Var2 == null ? null : o0Var2.c);
    }

    public static final class b extends Lambda implements Function0<Json> {
        public static final b a = new b();

        @Override // kotlin.jvm.functions.Function0
        public final Json invoke() {
            return JsonKt.IsEnabledMessageCompanion(n0.a);
        }

        public b() {
            super(0);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyItem(storyId=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", name=");
        sb.append((Object) this.c);
        sb.append(", altText=");
        sb.append((Object) this.d);
        sb.append(", thumbnailUrl=");
        sb.append((Object) this.e);
        sb.append(", videoUrl=");
        sb.append((Object) this.f);
        sb.append(", imageUrl=");
        sb.append((Object) this.g);
        sb.append(", shareType=");
        sb.append(this.h);
        sb.append(", duration=");
        sb.append(this.i);
        sb.append(", type=");
        sb.append(this.j);
        sb.append(", endDate=");
        sb.append(this.k);
        sb.append(", conditions=");
        sb.append(this.l);
        sb.append(", previewUrl=");
        sb.append((Object) this.m);
        sb.append(", rawData=");
        sb.append(this.n);
        sb.append(')');
        return sb.toString();
    }

    public static final class d extends Lambda implements Function0<com.appsamurai.storyly.util.n> {
        /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final com.appsamurai.storyly.util.n invoke() {
            /*
                r7 = this;
                com.appsamurai.storyly.data.m0 r0 = com.appsamurai.storyly.data.m0.this
                com.appsamurai.storyly.data.o0 r0 = r0.a()
                r1 = 0
                if (r0 == 0) goto L5c
                java.util.List<com.appsamurai.storyly.data.q0> r0 = r0.a
                if (r0 == 0) goto L5c
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                java.util.Iterator r0 = r0.iterator()
            L16:
                boolean r3 = r0.hasNext()
                if (r3 == 0) goto L55
                java.lang.Object r3 = r0.next()
                com.appsamurai.storyly.data.q0 r3 = (com.appsamurai.storyly.data.q0) r3
                if (r3 == 0) goto L4e
                com.appsamurai.storyly.data.p0 r4 = r3.j
                boolean r5 = r4 instanceof com.appsamurai.storyly.data.k0
                if (r5 == 0) goto L3a
                com.appsamurai.storyly.data.k0 r4 = (com.appsamurai.storyly.data.k0) r4
                com.appsamurai.storyly.data.v r5 = r4.a
                if (r5 == 0) goto L4e
                com.appsamurai.storyly.data.t r4 = r4.b
                if (r4 == 0) goto L4e
                com.appsamurai.storyly.util.n r6 = new com.appsamurai.storyly.util.n
                r6.<init>(r3, r5, r4)
                goto L4f
            L3a:
                boolean r5 = r4 instanceof com.appsamurai.storyly.data.f1
                if (r5 == 0) goto L4e
                com.appsamurai.storyly.data.f1 r4 = (com.appsamurai.storyly.data.f1) r4
                com.appsamurai.storyly.data.v r5 = r4.a
                if (r5 == 0) goto L4e
                com.appsamurai.storyly.data.t r4 = r4.b
                if (r4 == 0) goto L4e
                com.appsamurai.storyly.util.n r6 = new com.appsamurai.storyly.util.n
                r6.<init>(r3, r5, r4)
                goto L4f
            L4e:
                r6 = r1
            L4f:
                if (r6 == 0) goto L16
                r2.add(r6)
                goto L16
            L55:
                java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r2)
                r1 = r0
                com.appsamurai.storyly.util.n r1 = (com.appsamurai.storyly.util.n) r1
            L5c:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.data.m0.d.invoke():java.lang.Object");
        }

        public d() {
            super(0);
        }
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        int iHashCode2 = this.b.hashCode();
        String str = this.c;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        String str2 = this.d;
        int iHashCode4 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.e;
        int iHashCode5 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.f;
        int iHashCode6 = str4 == null ? 0 : str4.hashCode();
        String str5 = this.g;
        int iHashCode7 = str5 == null ? 0 : str5.hashCode();
        ShareType shareType = this.h;
        int iHashCode8 = shareType == null ? 0 : shareType.hashCode();
        Long l = this.i;
        int iHashCode9 = l == null ? 0 : l.hashCode();
        int iHashCode10 = this.j.hashCode();
        Long l2 = this.k;
        int iHashCode11 = l2 == null ? 0 : l2.hashCode();
        List<? extends List<z>> list = this.l;
        int iHashCode12 = list == null ? 0 : list.hashCode();
        String str6 = this.m;
        return (((((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + (str6 != null ? str6.hashCode() : 0)) * 31) + this.n.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return Intrinsics.areEqual(this.a, m0Var.a) && Intrinsics.areEqual(this.b, m0Var.b) && Intrinsics.areEqual(this.c, m0Var.c) && Intrinsics.areEqual(this.d, m0Var.d) && Intrinsics.areEqual(this.e, m0Var.e) && Intrinsics.areEqual(this.f, m0Var.f) && Intrinsics.areEqual(this.g, m0Var.g) && this.h == m0Var.h && Intrinsics.areEqual(this.i, m0Var.i) && this.j == m0Var.j && Intrinsics.areEqual(this.k, m0Var.k) && Intrinsics.areEqual(this.l, m0Var.l) && Intrinsics.areEqual(this.m, m0Var.m) && Intrinsics.areEqual(this.n, m0Var.n);
    }
}

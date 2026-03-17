package com.appsamurai.storyly.data;

import com.appsamurai.storyly.ShareType;
import com.appsamurai.storyly.StoryGroup;
import com.appsamurai.storyly.StoryGroupBadgeStyle;
import com.appsamurai.storyly.StoryGroupStyle;
import com.appsamurai.storyly.StoryGroupType;
import com.appsamurai.storyly.StoryType;
import com.appsamurai.storyly.data.a0;
import com.appsamurai.storyly.data.j0;
import com.appsamurai.storyly.data.m0;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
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
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.TreeJsonDecoderKt;

/* JADX INFO: loaded from: classes4.dex */
@Serializable(FlutterError = a.class)
public final class i0 {
    public static final a C = new a();
    public static final SerialDescriptor D = SerialDescriptorsKt.ColorUtils("StorylyGroupItem", PrimitiveKind.STRING.INSTANCE);
    public int A;
    public final Lazy B;
    public final String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public List<m0> f;
    public final StoryGroupType g;
    public boolean h;
    public final Long i;
    public final Map<String, String> j;
    public j0 k;
    public String l;
    public boolean m;
    public List<String> n;

    /* JADX INFO: renamed from: o */
    public a0 f43o;
    public List<? extends List<n>> p;
    public long q;
    public long r;
    public long s;
    public String t;
    public boolean u;
    public Integer v;
    public m0 w;

    /* JADX INFO: renamed from: x */
    public Integer f44x;
    public Map<String, String> y;
    public boolean z;

    public static final class a implements KSerializer<i0> {
        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) throws Exception {
            StoryGroupType storyGroupType;
            List mutableList;
            Map map;
            j0 j0Var;
            String str;
            j0 j0Var2;
            List list;
            StoryGroupType storyGroupType2;
            boolean z;
            Long l;
            Map map2;
            List list2;
            Map map3;
            List list3;
            StoryGroupType storyGroupType3;
            boolean z2;
            Long l2;
            String strColorUtils;
            String strColorUtils2;
            JsonPrimitive jsonPrimitiveC;
            Integer numToggleMessageCompanion;
            JsonPrimitive jsonPrimitiveC2;
            JsonPrimitive jsonPrimitiveC3;
            JsonPrimitive jsonPrimitiveC4;
            a0 a0Var;
            ArrayList arrayList;
            JsonPrimitive jsonPrimitiveC5;
            Long lWakelockPlusApiCompanion;
            JsonPrimitive jsonPrimitiveC6;
            Long lWakelockPlusApiCompanion2;
            JsonPrimitive jsonPrimitiveC7;
            Long lWakelockPlusApiCompanion3;
            JsonArray jsonArrayA;
            JsonObject jsonObjectB;
            JsonPrimitive jsonPrimitiveC8;
            Boolean boolFlutterError;
            JsonPrimitive jsonPrimitiveC9;
            JsonObject jsonObjectB2;
            JsonObject jsonObjectB3;
            String strColorUtils3;
            JsonPrimitive jsonPrimitiveC10;
            String strColorUtils4;
            Date date;
            JsonPrimitive jsonPrimitiveC11;
            Boolean boolFlutterError2;
            JsonArray jsonArrayA2;
            JsonPrimitive jsonPrimitiveC12;
            JsonPrimitive jsonPrimitiveC13;
            JsonPrimitive jsonPrimitiveC14;
            JsonPrimitive jsonPrimitiveC15;
            JsonPrimitive jsonPrimitiveC16;
            Integer numToggleMessageCompanion2;
            JsonPrimitive jsonPrimitiveC17;
            Intrinsics.checkNotNullParameter(decoder, "");
            JsonDecoder jsonDecoder = decoder instanceof JsonDecoder ? (JsonDecoder) decoder : null;
            if (jsonDecoder == null) {
                throw new Exception("StorylyGroupItem Deserialize Exception: No JsonDecoder found");
            }
            JsonObject jsonObjectB4 = com.appsamurai.storyly.util.serialization.a.b(jsonDecoder.WakelockPlusApiCodec());
            if (jsonObjectB4 == null) {
                throw new Exception("StorylyGroupItem Deserialize Exception: No jsonObject found");
            }
            JsonElement jsonElement = (JsonElement) jsonObjectB4.get("type");
            if (jsonElement == null || (jsonPrimitiveC17 = com.appsamurai.storyly.util.serialization.a.c(jsonElement)) == null) {
                storyGroupType = null;
            } else {
                Json flutterError = ((JsonDecoder) decoder).getFlutterError();
                KSerializer<StoryGroupType> kSerializerSerializer = StoryGroupType.INSTANCE.serializer();
                Intrinsics.checkNotNullParameter(kSerializerSerializer, "");
                Intrinsics.checkNotNullParameter(jsonPrimitiveC17, "");
                storyGroupType = (StoryGroupType) TreeJsonDecoderKt.IsEnabledMessageCompanion(flutterError, jsonPrimitiveC17, kSerializerSerializer);
            }
            if (storyGroupType == null) {
                storyGroupType = StoryGroupType.Default;
            }
            StoryGroupType storyGroupType4 = storyGroupType;
            JsonElement jsonElement2 = (JsonElement) jsonObjectB4.get(FirebaseAnalytics.Param.GROUP_ID);
            String string = (jsonElement2 == null || (jsonPrimitiveC16 = com.appsamurai.storyly.util.serialization.a.c(jsonElement2)) == null || (numToggleMessageCompanion2 = JsonElementKt.ToggleMessageCompanion(jsonPrimitiveC16)) == null) ? null : numToggleMessageCompanion2.toString();
            if (string == null) {
                throw new Exception("StorylyGroupItem Deserialize Exception: No group_id found");
            }
            JsonElement jsonElement3 = (JsonElement) jsonObjectB4.get("title");
            String strColorUtils5 = (jsonElement3 == null || (jsonPrimitiveC15 = com.appsamurai.storyly.util.serialization.a.c(jsonElement3)) == null) ? null : JsonElementKt.ColorUtils(jsonPrimitiveC15);
            if (strColorUtils5 == null) {
                throw new Exception("StorylyGroupItem Deserialize Exception: No title found");
            }
            JsonElement jsonElement4 = (JsonElement) jsonObjectB4.get("icon_image_url");
            String strColorUtils6 = (jsonElement4 == null || (jsonPrimitiveC14 = com.appsamurai.storyly.util.serialization.a.c(jsonElement4)) == null) ? null : JsonElementKt.ColorUtils(jsonPrimitiveC14);
            JsonElement jsonElement5 = (JsonElement) jsonObjectB4.get("icon_video_url");
            String strColorUtils7 = (jsonElement5 == null || (jsonPrimitiveC13 = com.appsamurai.storyly.util.serialization.a.c(jsonElement5)) == null) ? null : JsonElementKt.ColorUtils(jsonPrimitiveC13);
            JsonElement jsonElement6 = (JsonElement) jsonObjectB4.get("icon_thumbnail_url");
            String strColorUtils8 = (jsonElement6 == null || (jsonPrimitiveC12 = com.appsamurai.storyly.util.serialization.a.c(jsonElement6)) == null) ? null : JsonElementKt.ColorUtils(jsonPrimitiveC12);
            if ((strColorUtils6 == null || strColorUtils6.length() == 0) && ((strColorUtils7 == null || strColorUtils7.length() == 0) && (strColorUtils8 == null || StringsKt.isBlank(strColorUtils8)))) {
                throw new Exception("StorylyGroupItem Deserialize Exception: No media url found");
            }
            JsonElement jsonElement7 = (JsonElement) jsonObjectB4.get("stories");
            if (jsonElement7 == null || (jsonArrayA2 = com.appsamurai.storyly.util.serialization.a.a(jsonElement7)) == null) {
                mutableList = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                int i = 0;
                for (JsonElement jsonElement8 : jsonArrayA2) {
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    JsonElement jsonElement9 = jsonElement8;
                    Json flutterError2 = ((JsonDecoder) decoder).getFlutterError();
                    m0.a aVar = m0.B;
                    Intrinsics.checkNotNullParameter(aVar, "");
                    Intrinsics.checkNotNullParameter(jsonElement9, "");
                    m0 m0Var = (m0) TreeJsonDecoderKt.IsEnabledMessageCompanion(flutterError2, jsonElement9, aVar);
                    m0Var.f46o = i;
                    Unit unit = Unit.INSTANCE;
                    arrayList2.add(m0Var);
                    i++;
                }
                mutableList = CollectionsKt.toMutableList((Collection) arrayList2);
            }
            if (mutableList == null) {
                throw new Exception("StorylyListGroupItem Deserialize Exception: No stories found");
            }
            JsonElement jsonElement10 = (JsonElement) jsonObjectB4.get("pinned");
            boolean zBooleanValue = (jsonElement10 == null || (jsonPrimitiveC11 = com.appsamurai.storyly.util.serialization.a.c(jsonElement10)) == null || (boolFlutterError2 = JsonElementKt.FlutterError(jsonPrimitiveC11)) == null) ? false : boolFlutterError2.booleanValue();
            JsonElement jsonElement11 = (JsonElement) jsonObjectB4.get(FirebaseAnalytics.Param.END_DATE);
            Long lValueOf = (jsonElement11 == null || (jsonPrimitiveC10 = com.appsamurai.storyly.util.serialization.a.c(jsonElement11)) == null || (strColorUtils4 = JsonElementKt.ColorUtils(jsonPrimitiveC10)) == null || (date = com.appsamurai.storyly.util.i.b().parse(strColorUtils4)) == null) ? null : Long.valueOf(date.getTime());
            Long l3 = lValueOf == null ? null : lValueOf;
            JsonElement jsonElement12 = (JsonElement) jsonObjectB4.get("thematic_icons");
            if (jsonElement12 == null || (jsonObjectB3 = com.appsamurai.storyly.util.serialization.a.b(jsonElement12)) == null) {
                map = null;
            } else {
                ArrayList arrayList3 = new ArrayList(jsonObjectB3.size());
                for (Map.Entry<String, JsonElement> entry : jsonObjectB3.entrySet()) {
                    String key = entry.getKey();
                    JsonPrimitive jsonPrimitiveC18 = com.appsamurai.storyly.util.serialization.a.c(entry.getValue());
                    if (jsonPrimitiveC18 == null || (strColorUtils3 = JsonElementKt.ColorUtils(jsonPrimitiveC18)) == null) {
                        strColorUtils3 = strColorUtils6;
                    }
                    arrayList3.add(TuplesKt.to(key, strColorUtils3));
                }
                map = MapsKt.toMap(arrayList3);
            }
            JsonElement jsonElement13 = (JsonElement) jsonObjectB4.get("style");
            if (jsonElement13 == null || (jsonObjectB2 = com.appsamurai.storyly.util.serialization.a.b(jsonElement13)) == null) {
                j0Var = null;
            } else {
                Json flutterError3 = ((JsonDecoder) decoder).getFlutterError();
                j0.a aVar2 = j0.a.a;
                Intrinsics.checkNotNullParameter(aVar2, "");
                Intrinsics.checkNotNullParameter(jsonObjectB2, "");
                j0Var = (j0) TreeJsonDecoderKt.IsEnabledMessageCompanion(flutterError3, jsonObjectB2, aVar2);
            }
            JsonElement jsonElement14 = (JsonElement) jsonObjectB4.get("name");
            String strColorUtils9 = (jsonElement14 == null || (jsonPrimitiveC9 = com.appsamurai.storyly.util.serialization.a.c(jsonElement14)) == null) ? null : JsonElementKt.ColorUtils(jsonPrimitiveC9);
            JsonElement jsonElement15 = (JsonElement) jsonObjectB4.get("nudge");
            boolean zBooleanValue2 = (jsonElement15 == null || (jsonPrimitiveC8 = com.appsamurai.storyly.util.serialization.a.c(jsonElement15)) == null || (boolFlutterError = JsonElementKt.FlutterError(jsonPrimitiveC8)) == null) ? false : boolFlutterError.booleanValue();
            JsonElement jsonElement16 = (JsonElement) jsonObjectB4.get("products");
            JsonObject jsonObjectB5 = jsonElement16 == null ? null : com.appsamurai.storyly.util.serialization.a.b(jsonElement16);
            if (jsonObjectB5 == null) {
                j0Var2 = j0Var;
                str = strColorUtils9;
                list = mutableList;
                storyGroupType2 = storyGroupType4;
                z = zBooleanValue;
                l = l3;
                map2 = map;
                list2 = null;
            } else {
                str = strColorUtils9;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<Map.Entry<String, JsonElement>> it = jsonObjectB5.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<String, JsonElement> next = it.next();
                    Iterator<Map.Entry<String, JsonElement>> it2 = it;
                    JsonElement value = next.getValue();
                    j0 j0Var3 = j0Var;
                    JsonObject jsonObject = value instanceof JsonObject ? (JsonObject) value : null;
                    if (jsonObject == null) {
                        list3 = mutableList;
                        storyGroupType3 = storyGroupType4;
                        z2 = zBooleanValue;
                        l2 = l3;
                        map3 = map;
                    } else {
                        String key2 = next.getKey();
                        map3 = map;
                        JsonElement jsonElement17 = (JsonElement) jsonObject.get("i");
                        String strColorUtils10 = (jsonElement17 == null || (jsonPrimitiveC4 = com.appsamurai.storyly.util.serialization.a.c(jsonElement17)) == null) ? null : JsonElementKt.ColorUtils(jsonPrimitiveC4);
                        if (strColorUtils10 != null) {
                            l2 = l3;
                            JsonElement jsonElement18 = (JsonElement) jsonObject.get("pid");
                            if (jsonElement18 == null || (jsonPrimitiveC3 = com.appsamurai.storyly.util.serialization.a.c(jsonElement18)) == null) {
                                z2 = zBooleanValue;
                                strColorUtils = null;
                            } else {
                                strColorUtils = JsonElementKt.ColorUtils(jsonPrimitiveC3);
                                z2 = zBooleanValue;
                            }
                            JsonElement jsonElement19 = (JsonElement) jsonObject.get("pgid");
                            if (jsonElement19 == null || (jsonPrimitiveC2 = com.appsamurai.storyly.util.serialization.a.c(jsonElement19)) == null) {
                                storyGroupType3 = storyGroupType4;
                                strColorUtils2 = null;
                            } else {
                                strColorUtils2 = JsonElementKt.ColorUtils(jsonPrimitiveC2);
                                storyGroupType3 = storyGroupType4;
                            }
                            JsonElement jsonElement20 = (JsonElement) jsonObject.get("s");
                            String string2 = (jsonElement20 == null || (jsonPrimitiveC = com.appsamurai.storyly.util.serialization.a.c(jsonElement20)) == null || (numToggleMessageCompanion = JsonElementKt.ToggleMessageCompanion(jsonPrimitiveC)) == null) ? null : numToggleMessageCompanion.toString();
                            n nVar = new n(key2, strColorUtils, strColorUtils2, string2);
                            list3 = mutableList;
                            List list4 = (List) linkedHashMap.get(strColorUtils10);
                            if ((list4 == null ? null : Boolean.valueOf(list4.add(nVar))) == null) {
                                a aVar3 = i0.C;
                                linkedHashMap.put(strColorUtils10, CollectionsKt.mutableListOf(new n(key2, strColorUtils, strColorUtils2, string2)));
                            }
                            map = map3;
                            it = it2;
                            j0Var = j0Var3;
                            l3 = l2;
                            zBooleanValue = z2;
                            storyGroupType4 = storyGroupType3;
                            mutableList = list3;
                        } else {
                            list3 = mutableList;
                            storyGroupType3 = storyGroupType4;
                            z2 = zBooleanValue;
                            l2 = l3;
                        }
                    }
                    map = map3;
                    it = it2;
                    j0Var = j0Var3;
                    l3 = l2;
                    zBooleanValue = z2;
                    storyGroupType4 = storyGroupType3;
                    mutableList = list3;
                }
                j0Var2 = j0Var;
                list = mutableList;
                storyGroupType2 = storyGroupType4;
                z = zBooleanValue;
                l = l3;
                map2 = map;
                list2 = CollectionsKt.toList(linkedHashMap.values());
            }
            JsonElement jsonElement21 = (JsonElement) jsonObjectB4.get("sponsored");
            if (jsonElement21 == null || (jsonObjectB = com.appsamurai.storyly.util.serialization.a.b(jsonElement21)) == null) {
                a0Var = null;
            } else {
                Json flutterError4 = ((JsonDecoder) decoder).getFlutterError();
                a0.a aVar4 = a0.a.a;
                Intrinsics.checkNotNullParameter(aVar4, "");
                Intrinsics.checkNotNullParameter(jsonObjectB, "");
                a0Var = (a0) TreeJsonDecoderKt.IsEnabledMessageCompanion(flutterError4, jsonObjectB, aVar4);
            }
            JsonElement jsonElement22 = (JsonElement) jsonObjectB4.get("user_fields");
            if (jsonElement22 == null || (jsonArrayA = com.appsamurai.storyly.util.serialization.a.a(jsonElement22)) == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                Iterator<JsonElement> it3 = jsonArrayA.iterator();
                while (it3.hasNext()) {
                    JsonPrimitive jsonPrimitiveC19 = com.appsamurai.storyly.util.serialization.a.c(it3.next());
                    String strColorUtils11 = jsonPrimitiveC19 == null ? null : JsonElementKt.ColorUtils(jsonPrimitiveC19);
                    if (strColorUtils11 != null) {
                        arrayList.add(strColorUtils11);
                    }
                }
            }
            JsonElement jsonElement23 = (JsonElement) jsonObjectB4.get("impression_c");
            long jLongValue = (jsonElement23 == null || (jsonPrimitiveC7 = com.appsamurai.storyly.util.serialization.a.c(jsonElement23)) == null || (lWakelockPlusApiCompanion3 = JsonElementKt.WakelockPlusApiCompanion(jsonPrimitiveC7)) == null) ? 0L : lWakelockPlusApiCompanion3.longValue();
            JsonElement jsonElement24 = (JsonElement) jsonObjectB4.get("like_c");
            long jLongValue2 = (jsonElement24 == null || (jsonPrimitiveC6 = com.appsamurai.storyly.util.serialization.a.c(jsonElement24)) == null || (lWakelockPlusApiCompanion2 = JsonElementKt.WakelockPlusApiCompanion(jsonPrimitiveC6)) == null) ? 0L : lWakelockPlusApiCompanion2.longValue();
            JsonElement jsonElement25 = (JsonElement) jsonObjectB4.get("share_c");
            return new i0(string, strColorUtils5, strColorUtils6, strColorUtils7, strColorUtils8, list, storyGroupType2, z, l, map2, j0Var2, str, zBooleanValue2, arrayList, a0Var, list2, jLongValue, jLongValue2, (jsonElement25 == null || (jsonPrimitiveC5 = com.appsamurai.storyly.util.serialization.a.c(jsonElement25)) == null || (lWakelockPlusApiCompanion = JsonElementKt.WakelockPlusApiCompanion(jsonPrimitiveC5)) == null) ? 0L : lWakelockPlusApiCompanion.longValue());
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: getDescriptor */
        public final SerialDescriptor getIsEnabledMessage() {
            return i0.D;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter((i0) obj, "");
        }
    }

    public static final class b extends Lambda implements Function0<String> {
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Map<String, String> map = i0.this.y;
            if (map == null) {
                return null;
            }
            SortedMap sortedMap = MapsKt.toSortedMap(map);
            ArrayList arrayList = new ArrayList(sortedMap.size());
            for (Map.Entry entry : sortedMap.entrySet()) {
                arrayList.add(new Pair(entry.getKey(), entry.getValue()));
            }
            return com.appsamurai.storyly.util.k.a(com.appsamurai.storyly.util.k.a(arrayList.toString()));
        }

        public b() {
            super(0);
        }
    }

    public i0(String str, String str2, String str3, String str4, String str5, List<m0> list, StoryGroupType storyGroupType, boolean z, Long l, Map<String, String> map, j0 j0Var, String str6, boolean z2, List<String> list2, a0 a0Var, List<? extends List<n>> list3, long j, long j2, long j3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(storyGroupType, "");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = list;
        this.g = storyGroupType;
        this.h = z;
        this.i = l;
        this.j = map;
        this.k = j0Var;
        this.l = str6;
        this.m = z2;
        this.n = list2;
        this.f43o = a0Var;
        this.p = list3;
        this.q = j;
        this.r = j2;
        this.s = j3;
        this.A = -1;
        this.B = LazyKt.lazy(new b());
    }

    public final StoryGroup e() {
        ArrayList arrayList;
        StoryGroupBadgeStyle storyGroupBadgeStyle;
        StoryGroupStyle storyGroupStyle;
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        String str4 = this.d;
        String str5 = this.e;
        Integer num = this.f44x;
        int iIntValue = num == null ? -1 : num.intValue();
        boolean z = this.u;
        List<m0> list = this.f;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((m0) obj).r) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((m0) it.next()).b());
        }
        boolean z2 = this.h;
        StoryGroupType storyGroupType = this.g;
        j0 j0Var = this.k;
        if (j0Var == null) {
            storyGroupStyle = null;
        } else {
            List<f> list2 = j0Var.a;
            if (list2 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Integer.valueOf(((f) it2.next()).a));
                }
            }
            f fVar = j0Var.b;
            Integer numValueOf = fVar == null ? null : Integer.valueOf(fVar.a);
            h0 h0Var = j0Var.c;
            if (h0Var == null) {
                storyGroupBadgeStyle = null;
            } else {
                String str6 = h0Var.a;
                f fVar2 = h0Var.b;
                Integer numValueOf2 = fVar2 == null ? null : Integer.valueOf(fVar2.a);
                f fVar3 = h0Var.c;
                storyGroupBadgeStyle = new StoryGroupBadgeStyle(str6, numValueOf2, fVar3 == null ? null : Integer.valueOf(fVar3.a), h0Var.d, h0Var.e);
            }
            storyGroupStyle = new StoryGroupStyle(arrayList, numValueOf, storyGroupBadgeStyle);
        }
        return new StoryGroup(str, str2, str3, str4, str5, iIntValue, z, arrayList3, z2, storyGroupType, storyGroupStyle, this.l, this.m);
    }

    public final void g() {
        Iterator<m0> it = this.f.iterator();
        boolean z = false;
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            m0 next = it.next();
            if (!next.p && next.r) {
                if (i == -1) {
                    break;
                }
            } else {
                i++;
            }
        }
        z = true;
        this.u = z;
    }

    public final i0 a() {
        String str;
        ArrayList arrayList;
        ShareType shareType;
        Long l;
        StoryType storyType;
        Long l2;
        String str2;
        String str3;
        String str4 = this.a;
        String str5 = this.b;
        String str6 = this.c;
        String str7 = this.d;
        String str8 = this.e;
        List<m0> list = this.f;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m0 m0Var = (m0) it.next();
            String str9 = m0Var.a;
            String str10 = m0Var.b;
            String str11 = m0Var.c;
            String str12 = m0Var.d;
            String str13 = m0Var.e;
            String str14 = m0Var.f;
            String str15 = m0Var.g;
            Iterator it2 = it;
            ShareType shareType2 = m0Var.h;
            String str16 = str8;
            Long l3 = m0Var.i;
            String str17 = str7;
            StoryType storyType2 = m0Var.j;
            String str18 = str6;
            Long l4 = m0Var.k;
            String str19 = str5;
            ArrayList arrayList3 = new ArrayList();
            List<? extends List<z>> list2 = m0Var.l;
            if (list2 == null) {
                shareType = shareType2;
                str = str4;
                l = l4;
                storyType = storyType2;
                l2 = l3;
                arrayList = arrayList2;
                str2 = str15;
                str3 = str13;
            } else {
                str = str4;
                arrayList = arrayList2;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    List list3 = (List) it3.next();
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it4 = it3;
                    Long l5 = l4;
                    StoryType storyType3 = storyType2;
                    ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                    Iterator it5 = list3.iterator();
                    while (it5.hasNext()) {
                        z zVar = (z) it5.next();
                        z zVar2 = new z(zVar.a, zVar.b, zVar.c, zVar.d, zVar.e);
                        zVar2.f = zVar.f;
                        arrayList6.add(zVar2);
                        it5 = it5;
                        l3 = l3;
                        shareType2 = shareType2;
                        str15 = str15;
                        str13 = str13;
                    }
                    arrayList5.addAll(arrayList6);
                    arrayList4.add(arrayList5);
                    it3 = it4;
                    storyType2 = storyType3;
                    l4 = l5;
                }
                shareType = shareType2;
                l = l4;
                storyType = storyType2;
                l2 = l3;
                str2 = str15;
                str3 = str13;
                arrayList3.addAll(arrayList4);
            }
            Unit unit = Unit.INSTANCE;
            m0 m0Var2 = new m0(str9, str10, str11, str12, str3, str14, str2, shareType, l2, storyType, l, arrayList3, m0Var.m, m0Var.n);
            m0Var2.p = m0Var.p;
            m0Var2.q = m0Var.q;
            m0Var2.r = m0Var.r;
            m0Var2.f46o = m0Var.f46o;
            m0Var2.s = m0Var.s;
            m0Var2.t = m0Var.t;
            m0Var2.y = m0Var.y;
            m0Var2.v = m0Var.v;
            ArrayList arrayList7 = arrayList;
            arrayList7.add(m0Var2);
            arrayList2 = arrayList7;
            it = it2;
            str8 = str16;
            str7 = str17;
            str6 = str18;
            str5 = str19;
            str4 = str;
        }
        String str20 = str4;
        String str21 = str5;
        String str22 = str6;
        String str23 = str7;
        String str24 = str8;
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList2);
        StoryGroupType storyGroupType = this.g;
        boolean z = this.h;
        Long l6 = this.i;
        Map<String, String> map = this.j;
        j0 j0Var = this.k;
        i0 i0Var = new i0(str20, str21, str22, str23, str24, mutableList, storyGroupType, z, l6, map, j0Var == null ? null : new j0(j0Var.a, j0Var.b, j0Var.c, j0Var.d), this.l, this.m, this.n, this.f43o, this.p, this.q, this.r, this.s);
        i0Var.v = this.v;
        i0Var.w = this.w;
        i0Var.f44x = this.f44x;
        i0Var.u = this.u;
        i0Var.y = this.y;
        i0Var.z = this.z;
        i0Var.t = this.t;
        i0Var.A = this.A;
        return i0Var;
    }

    public final int b() {
        Integer num = this.v;
        if (num != null) {
            return num.intValue();
        }
        Iterator<m0> it = this.f.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            m0 next = it.next();
            if (!next.p && next.r) {
                break;
            }
            i++;
        }
        return Math.max(i, 0);
    }

    public final int d() {
        Integer num = this.v;
        if (num == null) {
            Iterator<m0> it = this.f.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (!it.next().p) {
                    break;
                }
                i++;
            }
            return Math.max(i, 0);
        }
        int iIntValue = num.intValue();
        this.v = null;
        return iIntValue;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyGroupItem(groupId=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", iconImageUrl=");
        sb.append((Object) this.c);
        sb.append(", iconVideoUrl=");
        sb.append((Object) this.d);
        sb.append(", iconThumbnailUrl=");
        sb.append((Object) this.e);
        sb.append(", stories=");
        sb.append(this.f);
        sb.append(", type=");
        sb.append(this.g);
        sb.append(", pinned=");
        sb.append(this.h);
        sb.append(", endDate=");
        sb.append(this.i);
        sb.append(", thematicIcons=");
        sb.append(this.j);
        sb.append(", style=");
        sb.append(this.k);
        sb.append(", name=");
        sb.append((Object) this.l);
        sb.append(", nudge=");
        sb.append(this.m);
        sb.append(", userFields=");
        sb.append(this.n);
        sb.append(", sponsoredData=");
        sb.append(this.f43o);
        sb.append(", products=");
        sb.append(this.p);
        sb.append(", impressionCount=");
        sb.append(this.q);
        sb.append(", likeCount=");
        sb.append(this.r);
        sb.append(", shareCount=");
        sb.append(this.s);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        int iHashCode2 = this.b.hashCode();
        String str = this.c;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        String str2 = this.d;
        int iHashCode4 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.e;
        int iHashCode5 = str3 == null ? 0 : str3.hashCode();
        int iHashCode6 = this.f.hashCode();
        int iHashCode7 = this.g.hashCode();
        boolean z = this.h;
        ?? r9 = z;
        if (z) {
            r9 = 1;
        }
        Long l = this.i;
        int iHashCode8 = l == null ? 0 : l.hashCode();
        Map<String, String> map = this.j;
        int iHashCode9 = map == null ? 0 : map.hashCode();
        j0 j0Var = this.k;
        int iHashCode10 = j0Var == null ? 0 : j0Var.hashCode();
        String str4 = this.l;
        int iHashCode11 = str4 == null ? 0 : str4.hashCode();
        boolean z2 = this.m;
        ?? r10 = z2 ? 1 : z2;
        List<String> list = this.n;
        int iHashCode12 = list == null ? 0 : list.hashCode();
        a0 a0Var = this.f43o;
        int iHashCode13 = a0Var == null ? 0 : a0Var.hashCode();
        List<? extends List<n>> list2 = this.p;
        return (((((((((((((((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + r9) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + r10) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + (list2 != null ? list2.hashCode() : 0)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.q)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.r)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.s);
    }

    public final j0 f() {
        return this.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return Intrinsics.areEqual(this.a, i0Var.a) && Intrinsics.areEqual(this.b, i0Var.b) && Intrinsics.areEqual(this.c, i0Var.c) && Intrinsics.areEqual(this.d, i0Var.d) && Intrinsics.areEqual(this.e, i0Var.e) && Intrinsics.areEqual(this.f, i0Var.f) && this.g == i0Var.g && this.h == i0Var.h && Intrinsics.areEqual(this.i, i0Var.i) && Intrinsics.areEqual(this.j, i0Var.j) && Intrinsics.areEqual(this.k, i0Var.k) && Intrinsics.areEqual(this.l, i0Var.l) && this.m == i0Var.m && Intrinsics.areEqual(this.n, i0Var.n) && Intrinsics.areEqual(this.f43o, i0Var.f43o) && Intrinsics.areEqual(this.p, i0Var.p) && this.q == i0Var.q && this.r == i0Var.r && this.s == i0Var.s;
    }

    public final String c() {
        String str = this.t;
        return str == null ? this.a : str;
    }

    public final void a(List<m0> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.f = list;
    }
}

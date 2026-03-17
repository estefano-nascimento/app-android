package com.appsamurai.storyly.data;

import com.appsamurai.storyly.data.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class j {
    public String a;
    public Integer b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public ArrayList<String> h;
    public Double i;
    public Double j;
    public String k;
    public String l;
    public List<l> m;

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ j(int i, @SerialName String str, @SerialName Integer num, @SerialName String str2, @SerialName String str3, @SerialName String str4, @SerialName String str5, @SerialName String str6, @SerialName ArrayList arrayList, @SerialName Double d, @SerialName Double d2, @SerialName String str7, @SerialName String str8, @SerialName List list) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str5;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str6;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = arrayList;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = d;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = d2;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str7;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str8;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = list;
        }
    }

    public j(String str, Integer num, String str2, String str3, String str4, String str5, String str6, ArrayList<String> arrayList, Double d, Double d2, String str7, String str8, List<l> list) {
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = arrayList;
        this.i = d;
        this.j = d2;
        this.k = str7;
        this.l = str8;
        this.m = list;
    }

    public /* synthetic */ j(String str, Integer num, String str2, String str3, String str4, String str5, String str6, ArrayList arrayList, Double d, Double d2, String str7, String str8, List list, int i) {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FallbackProduct(id=");
        sb.append((Object) this.a);
        sb.append(", accountId=");
        sb.append(this.b);
        sb.append(", productId=");
        sb.append((Object) this.c);
        sb.append(", productGroupId=");
        sb.append((Object) this.d);
        sb.append(", title=");
        sb.append((Object) this.e);
        sb.append(", description=");
        sb.append((Object) this.f);
        sb.append(", url=");
        sb.append((Object) this.g);
        sb.append(", imageUrls=");
        sb.append(this.h);
        sb.append(", price=");
        sb.append(this.i);
        sb.append(", salesPrice=");
        sb.append(this.j);
        sb.append(", priceCurrency=");
        sb.append((Object) this.k);
        sb.append(", availability=");
        sb.append((Object) this.l);
        sb.append(", variants=");
        sb.append(this.m);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        Integer num = this.b;
        int iHashCode2 = num == null ? 0 : num.hashCode();
        String str2 = this.c;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.d;
        int iHashCode4 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.e;
        int iHashCode5 = str4 == null ? 0 : str4.hashCode();
        String str5 = this.f;
        int iHashCode6 = str5 == null ? 0 : str5.hashCode();
        String str6 = this.g;
        int iHashCode7 = str6 == null ? 0 : str6.hashCode();
        ArrayList<String> arrayList = this.h;
        int iHashCode8 = arrayList == null ? 0 : arrayList.hashCode();
        Double d = this.i;
        int iHashCode9 = d == null ? 0 : d.hashCode();
        Double d2 = this.j;
        int iHashCode10 = d2 == null ? 0 : d2.hashCode();
        String str7 = this.k;
        int iHashCode11 = str7 == null ? 0 : str7.hashCode();
        String str8 = this.l;
        int iHashCode12 = str8 == null ? 0 : str8.hashCode();
        List<l> list = this.m;
        return (((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + (list != null ? list.hashCode() : 0);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<j> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.FallbackProduct", aVar, 13);
            pluginGeneratedSerialDescriptor.ColorUtils("id", true);
            pluginGeneratedSerialDescriptor.ColorUtils("account_id", true);
            pluginGeneratedSerialDescriptor.ColorUtils("product_id", true);
            pluginGeneratedSerialDescriptor.ColorUtils("product_group_id", true);
            pluginGeneratedSerialDescriptor.ColorUtils("title", true);
            pluginGeneratedSerialDescriptor.ColorUtils("description", true);
            pluginGeneratedSerialDescriptor.ColorUtils("url", true);
            pluginGeneratedSerialDescriptor.ColorUtils("image_urls", true);
            pluginGeneratedSerialDescriptor.ColorUtils(FirebaseAnalytics.Param.PRICE, true);
            pluginGeneratedSerialDescriptor.ColorUtils("sales_price", true);
            pluginGeneratedSerialDescriptor.ColorUtils("price_currency", true);
            pluginGeneratedSerialDescriptor.ColorUtils("availability", true);
            pluginGeneratedSerialDescriptor.ColorUtils("variant", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(IntSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(new ArrayListSerializer(StringSerializer.INSTANCE)), BuiltinSerializersKt.FlutterError(DoubleSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(DoubleSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(new ArrayListSerializer(l.a.a))};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Object objColorUtilsCompanion;
            Object obj;
            Object obj2;
            Object objColorUtilsCompanion2;
            Object objColorUtilsCompanion3;
            Object objColorUtilsCompanion4;
            Object objColorUtilsCompanion5;
            Object objColorUtilsCompanion6;
            Object objColorUtilsCompanion7;
            Object objColorUtilsCompanion8;
            int i;
            Object obj3;
            Object objColorUtilsCompanion9;
            Object objColorUtilsCompanion10;
            Object obj4;
            Object objColorUtilsCompanion11;
            Object obj5;
            Object objColorUtilsCompanion12;
            Object obj6;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            int i2 = 10;
            int i3 = 9;
            char c = '\b';
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                Object objColorUtilsCompanion13 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, StringSerializer.INSTANCE, null);
                Object objColorUtilsCompanion14 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, IntSerializer.INSTANCE, null);
                objColorUtilsCompanion10 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, StringSerializer.INSTANCE, null);
                objColorUtilsCompanion7 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, StringSerializer.INSTANCE, null);
                Object objColorUtilsCompanion15 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, StringSerializer.INSTANCE, null);
                objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 5, StringSerializer.INSTANCE, null);
                objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 6, StringSerializer.INSTANCE, null);
                objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 7, new ArrayListSerializer(StringSerializer.INSTANCE), null);
                objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 8, DoubleSerializer.INSTANCE, null);
                objColorUtilsCompanion8 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 9, DoubleSerializer.INSTANCE, null);
                objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 10, StringSerializer.INSTANCE, null);
                objColorUtilsCompanion9 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 11, StringSerializer.INSTANCE, null);
                obj2 = objColorUtilsCompanion15;
                objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 12, new ArrayListSerializer(l.a.a), null);
                obj = objColorUtilsCompanion13;
                i = 8191;
                obj3 = objColorUtilsCompanion14;
            } else {
                int i4 = 12;
                Object objColorUtilsCompanion16 = null;
                Object objColorUtilsCompanion17 = null;
                Object objColorUtilsCompanion18 = null;
                Object objColorUtilsCompanion19 = null;
                objColorUtilsCompanion = null;
                Object objColorUtilsCompanion20 = null;
                Object objColorUtilsCompanion21 = null;
                Object obj7 = null;
                Object objColorUtilsCompanion22 = null;
                Object obj8 = null;
                Object objColorUtilsCompanion23 = null;
                boolean z = true;
                Object objColorUtilsCompanion24 = null;
                int i5 = 0;
                Object objColorUtilsCompanion25 = null;
                while (z) {
                    int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    switch (iWakelockPlusApiCompanion) {
                        case -1:
                            obj4 = objColorUtilsCompanion21;
                            objColorUtilsCompanion11 = obj7;
                            obj5 = objColorUtilsCompanion16;
                            z = false;
                            objColorUtilsCompanion16 = obj5;
                            i2 = 10;
                            i3 = 9;
                            obj7 = objColorUtilsCompanion11;
                            objColorUtilsCompanion21 = obj4;
                            i4 = 12;
                            c = '\b';
                            break;
                        case 0:
                            obj4 = objColorUtilsCompanion21;
                            Object obj9 = obj7;
                            obj5 = objColorUtilsCompanion16;
                            objColorUtilsCompanion11 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, StringSerializer.INSTANCE, obj9);
                            i5 |= 1;
                            objColorUtilsCompanion16 = obj5;
                            i2 = 10;
                            i3 = 9;
                            obj7 = objColorUtilsCompanion11;
                            objColorUtilsCompanion21 = obj4;
                            i4 = 12;
                            c = '\b';
                            break;
                        case 1:
                            i5 |= 2;
                            obj8 = obj8;
                            i4 = 12;
                            i2 = 10;
                            i3 = 9;
                            c = '\b';
                            objColorUtilsCompanion21 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, IntSerializer.INSTANCE, objColorUtilsCompanion21);
                            break;
                        case 2:
                            objColorUtilsCompanion24 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, StringSerializer.INSTANCE, objColorUtilsCompanion24);
                            i5 |= 4;
                            i4 = 12;
                            i2 = 10;
                            i3 = 9;
                            c = '\b';
                            break;
                        case 3:
                            i5 |= 8;
                            objColorUtilsCompanion22 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, StringSerializer.INSTANCE, objColorUtilsCompanion22);
                            i4 = 12;
                            i2 = 10;
                            i3 = 9;
                            c = '\b';
                            break;
                        case 4:
                            objColorUtilsCompanion12 = obj8;
                            obj6 = objColorUtilsCompanion23;
                            objColorUtilsCompanion16 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, StringSerializer.INSTANCE, objColorUtilsCompanion16);
                            i5 |= 16;
                            obj8 = objColorUtilsCompanion12;
                            objColorUtilsCompanion23 = obj6;
                            i4 = 12;
                            i2 = 10;
                            i3 = 9;
                            c = '\b';
                            break;
                        case 5:
                            objColorUtilsCompanion12 = obj8;
                            obj6 = objColorUtilsCompanion23;
                            objColorUtilsCompanion19 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 5, StringSerializer.INSTANCE, objColorUtilsCompanion19);
                            i5 |= 32;
                            obj8 = objColorUtilsCompanion12;
                            objColorUtilsCompanion23 = obj6;
                            i4 = 12;
                            i2 = 10;
                            i3 = 9;
                            c = '\b';
                            break;
                        case 6:
                            objColorUtilsCompanion23 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 6, StringSerializer.INSTANCE, objColorUtilsCompanion23);
                            i5 |= 64;
                            i4 = 12;
                            i2 = 10;
                            i3 = 9;
                            c = '\b';
                            break;
                        case 7:
                            objColorUtilsCompanion12 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 7, new ArrayListSerializer(StringSerializer.INSTANCE), obj8);
                            i5 |= 128;
                            obj6 = objColorUtilsCompanion23;
                            obj8 = objColorUtilsCompanion12;
                            objColorUtilsCompanion23 = obj6;
                            i4 = 12;
                            i2 = 10;
                            i3 = 9;
                            c = '\b';
                            break;
                        case 8:
                            objColorUtilsCompanion17 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 8, DoubleSerializer.INSTANCE, objColorUtilsCompanion17);
                            i5 |= 256;
                            objColorUtilsCompanion12 = obj8;
                            obj6 = objColorUtilsCompanion23;
                            obj8 = objColorUtilsCompanion12;
                            objColorUtilsCompanion23 = obj6;
                            i4 = 12;
                            i2 = 10;
                            i3 = 9;
                            c = '\b';
                            break;
                        case 9:
                            objColorUtilsCompanion25 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, i3, DoubleSerializer.INSTANCE, objColorUtilsCompanion25);
                            i5 |= 512;
                            objColorUtilsCompanion12 = obj8;
                            obj6 = objColorUtilsCompanion23;
                            obj8 = objColorUtilsCompanion12;
                            objColorUtilsCompanion23 = obj6;
                            i4 = 12;
                            i2 = 10;
                            i3 = 9;
                            c = '\b';
                            break;
                        case 10:
                            objColorUtilsCompanion18 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, i2, StringSerializer.INSTANCE, objColorUtilsCompanion18);
                            i5 |= 1024;
                            objColorUtilsCompanion12 = obj8;
                            obj6 = objColorUtilsCompanion23;
                            obj8 = objColorUtilsCompanion12;
                            objColorUtilsCompanion23 = obj6;
                            i4 = 12;
                            i2 = 10;
                            i3 = 9;
                            c = '\b';
                            break;
                        case 11:
                            objColorUtilsCompanion20 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 11, StringSerializer.INSTANCE, objColorUtilsCompanion20);
                            i5 |= 2048;
                            objColorUtilsCompanion12 = obj8;
                            obj6 = objColorUtilsCompanion23;
                            obj8 = objColorUtilsCompanion12;
                            objColorUtilsCompanion23 = obj6;
                            i4 = 12;
                            i2 = 10;
                            i3 = 9;
                            c = '\b';
                            break;
                        case 12:
                            objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, i4, new ArrayListSerializer(l.a.a), objColorUtilsCompanion);
                            i5 |= 4096;
                            objColorUtilsCompanion12 = obj8;
                            obj6 = objColorUtilsCompanion23;
                            obj8 = objColorUtilsCompanion12;
                            objColorUtilsCompanion23 = obj6;
                            i4 = 12;
                            i2 = 10;
                            i3 = 9;
                            c = '\b';
                            break;
                        default:
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                    }
                }
                obj = obj7;
                obj2 = objColorUtilsCompanion16;
                objColorUtilsCompanion2 = objColorUtilsCompanion17;
                objColorUtilsCompanion3 = obj8;
                objColorUtilsCompanion4 = objColorUtilsCompanion23;
                objColorUtilsCompanion5 = objColorUtilsCompanion18;
                objColorUtilsCompanion6 = objColorUtilsCompanion19;
                objColorUtilsCompanion7 = objColorUtilsCompanion22;
                objColorUtilsCompanion8 = objColorUtilsCompanion25;
                i = i5;
                obj3 = objColorUtilsCompanion21;
                objColorUtilsCompanion9 = objColorUtilsCompanion20;
                objColorUtilsCompanion10 = objColorUtilsCompanion24;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new j(i, (String) obj, (Integer) obj3, (String) objColorUtilsCompanion10, (String) objColorUtilsCompanion7, (String) obj2, (String) objColorUtilsCompanion6, (String) objColorUtilsCompanion4, (ArrayList) objColorUtilsCompanion3, (Double) objColorUtilsCompanion2, (Double) objColorUtilsCompanion8, (String) objColorUtilsCompanion5, (String) objColorUtilsCompanion9, (List) objColorUtilsCompanion);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            j jVar = (j) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(jVar, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(jVar, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || jVar.a != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, StringSerializer.INSTANCE, jVar.a);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || jVar.b != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 1, IntSerializer.INSTANCE, jVar.b);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || jVar.c != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 2, StringSerializer.INSTANCE, jVar.c);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || jVar.d != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 3, StringSerializer.INSTANCE, jVar.d);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || jVar.e != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 4, StringSerializer.INSTANCE, jVar.e);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || jVar.f != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 5, StringSerializer.INSTANCE, jVar.f);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || jVar.g != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 6, StringSerializer.INSTANCE, jVar.g);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || jVar.h != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 7, new ArrayListSerializer(StringSerializer.INSTANCE), jVar.h);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || jVar.i != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 8, DoubleSerializer.INSTANCE, jVar.i);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || jVar.j != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 9, DoubleSerializer.INSTANCE, jVar.j);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || jVar.k != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 10, StringSerializer.INSTANCE, jVar.k);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || jVar.l != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 11, StringSerializer.INSTANCE, jVar.l);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || jVar.m != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 12, new ArrayListSerializer(l.a.a), jVar.m);
            }
            compositeEncoderFlutterError.ColorUtils(serialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.FlutterError();
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: getDescriptor */
        public final SerialDescriptor getIsEnabledMessageCompanion() {
            return b;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.areEqual(this.a, jVar.a) && Intrinsics.areEqual(this.b, jVar.b) && Intrinsics.areEqual(this.c, jVar.c) && Intrinsics.areEqual(this.d, jVar.d) && Intrinsics.areEqual(this.e, jVar.e) && Intrinsics.areEqual(this.f, jVar.f) && Intrinsics.areEqual(this.g, jVar.g) && Intrinsics.areEqual(this.h, jVar.h) && Intrinsics.areEqual((Object) this.i, (Object) jVar.i) && Intrinsics.areEqual((Object) this.j, (Object) jVar.j) && Intrinsics.areEqual(this.k, jVar.k) && Intrinsics.areEqual(this.l, jVar.l) && Intrinsics.areEqual(this.m, jVar.m);
    }

    public j() {
        this((String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (ArrayList) null, (Double) null, (Double) null, (String) null, (String) null, (List) null, 8191);
    }
}

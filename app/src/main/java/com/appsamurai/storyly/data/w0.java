package com.appsamurai.storyly.data;

import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryProductCatalogComponent;
import com.appsamurai.storyly.data.f;
import com.appsamurai.storyly.data.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class w0 extends u0 {
    public final f a;
    public final f b;
    public final f c;
    public final f d;
    public final f e;
    public final f f;
    public final String g;
    public final Boolean h;
    public List<y> i;
    public Boolean j;
    public Boolean k;

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ w0(int i, @SerialName f fVar, @SerialName f fVar2, @SerialName f fVar3, @SerialName f fVar4, @SerialName f fVar5, @SerialName f fVar6, @SerialName String str, @SerialName Boolean bool, @SerialName List list, @SerialName Boolean bool2, @SerialName Boolean bool3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = fVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = fVar2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = fVar3;
        }
        if ((i & 8) == 0) {
            this.d = new f(-16777216);
        } else {
            this.d = fVar4;
        }
        if ((i & 16) == 0) {
            this.e = new f(-1);
        } else {
            this.e = fVar5;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = fVar6;
        }
        if ((i & 64) == 0) {
            this.g = "";
        } else {
            this.g = str;
        }
        if ((i & 128) == 0) {
            this.h = Boolean.TRUE;
        } else {
            this.h = bool;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = list;
        }
        if ((i & 512) == 0) {
            this.j = Boolean.TRUE;
        } else {
            this.j = bool2;
        }
        if ((i & 1024) == 0) {
            this.k = Boolean.TRUE;
        } else {
            this.k = bool3;
        }
    }

    @Override // com.appsamurai.storyly.data.p0
    public final StoryComponent a(q0 q0Var) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(q0Var, "");
        String str = q0Var.i;
        List<y> list = this.i;
        if (list == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((y) it.next()).d);
            }
        }
        v0 v0Var = q0Var.k;
        return new StoryProductCatalogComponent(str, arrayList, v0Var != null ? CollectionsKt.flatten(v0Var.b()) : null, q0Var.f50o);
    }

    public final int hashCode() {
        f fVar = this.a;
        int i = fVar == null ? 0 : fVar.a;
        f fVar2 = this.b;
        int i2 = fVar2 == null ? 0 : fVar2.a;
        f fVar3 = this.c;
        int i3 = fVar3 == null ? 0 : fVar3.a;
        f fVar4 = this.d;
        int i4 = fVar4 == null ? 0 : fVar4.a;
        f fVar5 = this.e;
        int i5 = fVar5 == null ? 0 : fVar5.a;
        f fVar6 = this.f;
        int i6 = fVar6 == null ? 0 : fVar6.a;
        String str = this.g;
        int iHashCode = str == null ? 0 : str.hashCode();
        Boolean bool = this.h;
        int iHashCode2 = bool == null ? 0 : bool.hashCode();
        List<y> list = this.i;
        int iHashCode3 = list == null ? 0 : list.hashCode();
        Boolean bool2 = this.j;
        int iHashCode4 = bool2 == null ? 0 : bool2.hashCode();
        Boolean bool3 = this.k;
        return (((((((((((((((((((i * 31) + i2) * 31) + i3) * 31) + i4) * 31) + i5) * 31) + i6) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + (bool3 != null ? bool3.hashCode() : 0);
    }

    public /* synthetic */ w0(f fVar, f fVar2, f fVar3, f fVar4, f fVar5, f fVar6, String str, Boolean bool, List list, Boolean bool2, Boolean bool3, int i) {
        this(null, null, null, (i & 8) != 0 ? new f(-16777216) : null, (i & 16) != 0 ? new f(-1) : null, null, (i & 64) != 0 ? "" : null, (i & 128) != 0 ? Boolean.TRUE : null, null, (i & 512) != 0 ? Boolean.TRUE : null, (i & 1024) != 0 ? Boolean.TRUE : null);
    }

    public w0(f fVar, f fVar2, f fVar3, f fVar4, f fVar5, f fVar6, String str, Boolean bool, List<y> list, Boolean bool2, Boolean bool3) {
        this.a = fVar;
        this.b = fVar2;
        this.c = fVar3;
        this.d = fVar4;
        this.e = fVar5;
        this.f = fVar6;
        this.g = str;
        this.h = bool;
        this.i = list;
        this.j = bool2;
        this.k = bool3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyProductListLayer(bgColor=");
        sb.append(this.a);
        sb.append(", borderColor=");
        sb.append(this.b);
        sb.append(", textColor=");
        sb.append(this.c);
        sb.append(", buttonBgColor=");
        sb.append(this.d);
        sb.append(", buttonTextColor=");
        sb.append(this.e);
        sb.append(", oldPriceColor=");
        sb.append(this.f);
        sb.append(", catalogButtonText=");
        sb.append((Object) this.g);
        sb.append(", isProductTitleVisible=");
        sb.append(this.h);
        sb.append(", staticProducts=");
        sb.append(this.i);
        sb.append(", isProductSalesPriceVisible=");
        sb.append(this.j);
        sb.append(", isProductPriceVisible=");
        sb.append(this.k);
        sb.append(')');
        return sb.toString();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<w0> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.StorylyProductListLayer", aVar, 11);
            pluginGeneratedSerialDescriptor.ColorUtils("bg_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("border_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("text_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("button_bg_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("button_text_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("old_price_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("c_b_text", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_title_visible", true);
            pluginGeneratedSerialDescriptor.ColorUtils("s_products", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_s_price_visible", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_price_visible", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            f.a aVar = f.b;
            return new KSerializer[]{BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(BooleanSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(new ArrayListSerializer(y.a.a)), BuiltinSerializersKt.FlutterError(BooleanSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(BooleanSerializer.INSTANCE)};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Object obj;
            Object objColorUtilsCompanion;
            Object objColorUtilsCompanion2;
            Object objColorUtilsCompanion3;
            int i;
            Object objColorUtilsCompanion4;
            Object objColorUtilsCompanion5;
            Object objColorUtilsCompanion6;
            Object objColorUtilsCompanion7;
            Object objColorUtilsCompanion8;
            Object objColorUtilsCompanion9;
            Object objColorUtilsCompanion10;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            int i2 = 10;
            int i3 = 9;
            int i4 = 7;
            int i5 = 8;
            Object objColorUtilsCompanion11 = null;
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                f.a aVar = f.b;
                objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, aVar, null);
                objColorUtilsCompanion10 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, aVar, null);
                objColorUtilsCompanion9 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, aVar, null);
                objColorUtilsCompanion7 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, aVar, null);
                Object objColorUtilsCompanion12 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, aVar, null);
                objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 5, aVar, null);
                objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 6, StringSerializer.INSTANCE, null);
                objColorUtilsCompanion8 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 7, BooleanSerializer.INSTANCE, null);
                objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 8, new ArrayListSerializer(y.a.a), null);
                objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 9, BooleanSerializer.INSTANCE, null);
                objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 10, BooleanSerializer.INSTANCE, null);
                i = 2047;
                obj = objColorUtilsCompanion12;
            } else {
                int i6 = 0;
                boolean z = true;
                Object objColorUtilsCompanion13 = null;
                Object objColorUtilsCompanion14 = null;
                Object objColorUtilsCompanion15 = null;
                Object objColorUtilsCompanion16 = null;
                Object objColorUtilsCompanion17 = null;
                Object objColorUtilsCompanion18 = null;
                Object objColorUtilsCompanion19 = null;
                Object objColorUtilsCompanion20 = null;
                Object objColorUtilsCompanion21 = null;
                Object objColorUtilsCompanion22 = null;
                while (z) {
                    int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    switch (iWakelockPlusApiCompanion) {
                        case -1:
                            z = false;
                            i3 = 9;
                            i4 = 7;
                            i5 = 8;
                            break;
                        case 0:
                            i6 |= 1;
                            objColorUtilsCompanion20 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, f.b, objColorUtilsCompanion20);
                            i2 = 10;
                            i3 = 9;
                            i4 = 7;
                            i5 = 8;
                            break;
                        case 1:
                            objColorUtilsCompanion11 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, f.b, objColorUtilsCompanion11);
                            i6 |= 2;
                            i2 = 10;
                            i3 = 9;
                            i4 = 7;
                            i5 = 8;
                            break;
                        case 2:
                            objColorUtilsCompanion18 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, f.b, objColorUtilsCompanion18);
                            i6 |= 4;
                            i2 = 10;
                            i3 = 9;
                            i4 = 7;
                            i5 = 8;
                            break;
                        case 3:
                            objColorUtilsCompanion21 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, f.b, objColorUtilsCompanion21);
                            i6 |= 8;
                            i2 = 10;
                            i3 = 9;
                            i4 = 7;
                            i5 = 8;
                            break;
                        case 4:
                            objColorUtilsCompanion22 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, f.b, objColorUtilsCompanion22);
                            i6 |= 16;
                            i2 = 10;
                            i3 = 9;
                            i4 = 7;
                            break;
                        case 5:
                            objColorUtilsCompanion14 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 5, f.b, objColorUtilsCompanion14);
                            i6 |= 32;
                            i2 = 10;
                            i3 = 9;
                            break;
                        case 6:
                            objColorUtilsCompanion19 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 6, StringSerializer.INSTANCE, objColorUtilsCompanion19);
                            i6 |= 64;
                            i2 = 10;
                            break;
                        case 7:
                            objColorUtilsCompanion16 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, i4, BooleanSerializer.INSTANCE, objColorUtilsCompanion16);
                            i6 |= 128;
                            i2 = 10;
                            break;
                        case 8:
                            objColorUtilsCompanion17 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, i5, new ArrayListSerializer(y.a.a), objColorUtilsCompanion17);
                            i6 |= 256;
                            i2 = 10;
                            break;
                        case 9:
                            objColorUtilsCompanion15 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, i3, BooleanSerializer.INSTANCE, objColorUtilsCompanion15);
                            i6 |= 512;
                            break;
                        case 10:
                            objColorUtilsCompanion13 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, i2, BooleanSerializer.INSTANCE, objColorUtilsCompanion13);
                            i6 |= 1024;
                            break;
                        default:
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                    }
                }
                obj = objColorUtilsCompanion22;
                objColorUtilsCompanion = objColorUtilsCompanion13;
                objColorUtilsCompanion2 = objColorUtilsCompanion15;
                objColorUtilsCompanion3 = objColorUtilsCompanion17;
                i = i6;
                objColorUtilsCompanion4 = objColorUtilsCompanion20;
                objColorUtilsCompanion5 = objColorUtilsCompanion14;
                objColorUtilsCompanion6 = objColorUtilsCompanion19;
                objColorUtilsCompanion7 = objColorUtilsCompanion21;
                objColorUtilsCompanion8 = objColorUtilsCompanion16;
                objColorUtilsCompanion9 = objColorUtilsCompanion18;
                objColorUtilsCompanion10 = objColorUtilsCompanion11;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new w0(i, (f) objColorUtilsCompanion4, (f) objColorUtilsCompanion10, (f) objColorUtilsCompanion9, (f) objColorUtilsCompanion7, (f) obj, (f) objColorUtilsCompanion5, (String) objColorUtilsCompanion6, (Boolean) objColorUtilsCompanion8, (List) objColorUtilsCompanion3, (Boolean) objColorUtilsCompanion2, (Boolean) objColorUtilsCompanion);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            w0 w0Var = (w0) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(w0Var, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(w0Var, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || w0Var.a != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, f.b, w0Var.a);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || w0Var.b != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 1, f.b, w0Var.b);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || w0Var.c != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 2, f.b, w0Var.c);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !Intrinsics.areEqual(w0Var.d, new f(-16777216))) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 3, f.b, w0Var.d);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !Intrinsics.areEqual(w0Var.e, new f(-1))) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 4, f.b, w0Var.e);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || w0Var.f != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 5, f.b, w0Var.f);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !Intrinsics.areEqual(w0Var.g, "")) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 6, StringSerializer.INSTANCE, w0Var.g);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !Intrinsics.areEqual(w0Var.h, Boolean.TRUE)) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 7, BooleanSerializer.INSTANCE, w0Var.h);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || w0Var.i != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 8, new ArrayListSerializer(y.a.a), w0Var.i);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !Intrinsics.areEqual(w0Var.j, Boolean.TRUE)) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 9, BooleanSerializer.INSTANCE, w0Var.j);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !Intrinsics.areEqual(w0Var.k, Boolean.TRUE)) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 10, BooleanSerializer.INSTANCE, w0Var.k);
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
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return Intrinsics.areEqual(this.a, w0Var.a) && Intrinsics.areEqual(this.b, w0Var.b) && Intrinsics.areEqual(this.c, w0Var.c) && Intrinsics.areEqual(this.d, w0Var.d) && Intrinsics.areEqual(this.e, w0Var.e) && Intrinsics.areEqual(this.f, w0Var.f) && Intrinsics.areEqual(this.g, w0Var.g) && Intrinsics.areEqual(this.h, w0Var.h) && Intrinsics.areEqual(this.i, w0Var.i) && Intrinsics.areEqual(this.j, w0Var.j) && Intrinsics.areEqual(this.k, w0Var.k);
    }

    public w0() {
        this((f) null, (f) null, (f) null, (f) null, (f) null, (f) null, (String) null, (Boolean) null, (List) null, (Boolean) null, (Boolean) null, 2047);
    }
}

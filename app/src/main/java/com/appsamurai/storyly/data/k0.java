package com.appsamurai.storyly.data;

import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryComponentType;
import com.appsamurai.storyly.data.f;
import com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener;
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
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.EnumSerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class k0 extends u0 {
    public final v a;
    public final t b;
    public final int c;
    public String d;
    public final f e;
    public final List<f> f;
    public final float g;
    public final String h;
    public final boolean i;
    public final String j;
    public final b k;

    public enum b {
        Color,
        Gradient,
        ImageUrl
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ k0(int i, @SerialName v vVar, @SerialName t tVar, @SerialName int i2, @SerialName String str, @SerialName f fVar, @SerialName List list, @SerialName float f, @SerialName String str2, @SerialName boolean z, @SerialName String str3, b bVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = vVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = tVar;
        }
        if ((i & 4) == 0) {
            this.c = 1;
        } else {
            this.c = i2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = fVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = list;
        }
        if ((i & 64) == 0) {
            this.g = 0.0f;
        } else {
            this.g = f;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str2;
        }
        if ((i & 256) == 0) {
            this.i = false;
        } else {
            this.i = z;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str3;
        }
        if ((i & 1024) == 0) {
            this.k = this.e != null ? b.Color : this.f != null ? b.Gradient : b.ImageUrl;
        } else {
            this.k = bVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    public final int hashCode() {
        v vVar = this.a;
        int iHashCode = vVar == null ? 0 : vVar.hashCode();
        t tVar = this.b;
        int iHashCode2 = tVar == null ? 0 : tVar.hashCode();
        int i = this.c;
        String str = this.d;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        f fVar = this.e;
        int i2 = fVar == null ? 0 : fVar.a;
        List<f> list = this.f;
        int iHashCode4 = list == null ? 0 : list.hashCode();
        int iFloatToIntBits = Float.floatToIntBits(this.g);
        String str2 = this.h;
        int iHashCode5 = str2 == null ? 0 : str2.hashCode();
        boolean z = this.i;
        ?? r9 = z;
        if (z) {
            r9 = 1;
        }
        String str3 = this.j;
        return (((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + i) * 31) + iHashCode3) * 31) + i2) * 31) + iHashCode4) * 31) + iFloatToIntBits) * 31) + iHashCode5) * 31) + r9) * 31) + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.appsamurai.storyly.data.p0
    public final StoryComponent a(q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        return new StoryComponent(q0Var.i, StoryComponentType.Image, q0Var.f50o);
    }

    public /* synthetic */ k0(v vVar, t tVar, int i, String str, f fVar, List list, float f, String str2, boolean z, String str3, int i2) {
        this(null, null, (i2 & 4) != 0 ? 1 : i, null, null, null, (i2 & 64) != 0 ? 0.0f : f, null, (i2 & 256) != 0 ? false : z, null);
    }

    public k0(v vVar, t tVar, int i, String str, f fVar, List<f> list, float f, String str2, boolean z, String str3) {
        b bVar;
        this.a = vVar;
        this.b = tVar;
        this.c = i;
        this.d = str;
        this.e = fVar;
        this.f = list;
        this.g = f;
        this.h = str2;
        this.i = z;
        this.j = str3;
        if (fVar != null) {
            bVar = b.Color;
        } else if (list != null) {
            bVar = b.Gradient;
        } else {
            bVar = b.ImageUrl;
        }
        this.k = bVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyImageLayer(sizing=");
        sb.append(this.a);
        sb.append(", position=");
        sb.append(this.b);
        sb.append(", contentMode=");
        sb.append(this.c);
        sb.append(", imageUrl=");
        sb.append((Object) this.d);
        sb.append(", backgroundColor=");
        sb.append(this.e);
        sb.append(", gradientColors=");
        sb.append(this.f);
        sb.append(", borderRadius=");
        sb.append(this.g);
        sb.append(", actionUrl=");
        sb.append((Object) this.h);
        sb.append(", isBackground=");
        sb.append(this.i);
        sb.append(", altText=");
        sb.append((Object) this.j);
        sb.append(')');
        return sb.toString();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<k0> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.StorylyImageLayer", aVar, 11);
            pluginGeneratedSerialDescriptor.ColorUtils("sizing", true);
            pluginGeneratedSerialDescriptor.ColorUtils("position", true);
            pluginGeneratedSerialDescriptor.ColorUtils("content_mode", true);
            pluginGeneratedSerialDescriptor.ColorUtils("image_url", true);
            pluginGeneratedSerialDescriptor.ColorUtils("bg_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("gradient_colors", true);
            pluginGeneratedSerialDescriptor.ColorUtils("border_radius", true);
            pluginGeneratedSerialDescriptor.ColorUtils("outlink", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_bg", true);
            pluginGeneratedSerialDescriptor.ColorUtils("alt_text", true);
            pluginGeneratedSerialDescriptor.ColorUtils("imageSource", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            f.a aVar = f.b;
            return new KSerializer[]{BuiltinSerializersKt.FlutterError(v.b), BuiltinSerializersKt.FlutterError(t.b), IntSerializer.INSTANCE, BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(new ArrayListSerializer(aVar)), FloatSerializer.INSTANCE, BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), new EnumSerializer("com.appsamurai.storyly.data.StorylyImageLayer.ImageSourceType", b.values())};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Object objColorUtilsCompanion;
            Object obj;
            Object objIsEnabledMessage;
            Object objColorUtilsCompanion2;
            boolean z;
            int i;
            Object objColorUtilsCompanion3;
            Object objColorUtilsCompanion4;
            int i2;
            float f;
            Object objColorUtilsCompanion5;
            Object objColorUtilsCompanion6;
            char c;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            int i3 = 9;
            char c2 = 7;
            int i4 = 8;
            int i5 = 0;
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, v.b, null);
                objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, t.b, null);
                int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, 2);
                objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, StringSerializer.INSTANCE, null);
                f.a aVar = f.b;
                Object objColorUtilsCompanion7 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, aVar, null);
                objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 5, new ArrayListSerializer(aVar), null);
                float fColorUtils = compositeDecoderFlutterError.ColorUtils(serialDescriptor, 6);
                objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 7, StringSerializer.INSTANCE, null);
                boolean zIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 8);
                objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 9, StringSerializer.INSTANCE, null);
                objIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 10, new EnumSerializer("com.appsamurai.storyly.data.StorylyImageLayer.ImageSourceType", b.values()), null);
                f = fColorUtils;
                z = zIsEnabledMessage;
                i2 = 2047;
                obj = objColorUtilsCompanion7;
                i = iWakelockPlusApiCompanion;
            } else {
                int i6 = 10;
                float fColorUtils2 = 0.0f;
                boolean z2 = true;
                Object objColorUtilsCompanion8 = null;
                Object objColorUtilsCompanion9 = null;
                Object objIsEnabledMessage2 = null;
                Object objColorUtilsCompanion10 = null;
                Object objColorUtilsCompanion11 = null;
                Object objColorUtilsCompanion12 = null;
                Object objColorUtilsCompanion13 = null;
                Object objColorUtilsCompanion14 = null;
                boolean zIsEnabledMessage2 = false;
                int iWakelockPlusApiCompanion2 = 0;
                while (z2) {
                    int iWakelockPlusApiCompanion3 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    switch (iWakelockPlusApiCompanion3) {
                        case -1:
                            z2 = false;
                            i3 = 9;
                            c2 = 7;
                            i4 = 8;
                            break;
                        case 0:
                            i5 |= 1;
                            objColorUtilsCompanion12 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, v.b, objColorUtilsCompanion12);
                            i6 = 10;
                            i3 = 9;
                            c2 = 7;
                            i4 = 8;
                            break;
                        case 1:
                            objColorUtilsCompanion13 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, t.b, objColorUtilsCompanion13);
                            i5 |= 2;
                            c2 = c2;
                            i6 = 10;
                            i3 = 9;
                            i4 = 8;
                            break;
                        case 2:
                            c = c2;
                            iWakelockPlusApiCompanion2 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, 2);
                            i5 |= 4;
                            c2 = c;
                            i6 = 10;
                            i3 = 9;
                            break;
                        case 3:
                            c = c2;
                            objColorUtilsCompanion11 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, StringSerializer.INSTANCE, objColorUtilsCompanion11);
                            i5 |= 8;
                            c2 = c;
                            i6 = 10;
                            i3 = 9;
                            break;
                        case 4:
                            c = c2;
                            objColorUtilsCompanion9 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, f.b, objColorUtilsCompanion9);
                            i5 |= 16;
                            c2 = c;
                            i6 = 10;
                            i3 = 9;
                            break;
                        case 5:
                            c = c2;
                            objColorUtilsCompanion14 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 5, new ArrayListSerializer(f.b), objColorUtilsCompanion14);
                            i5 |= 32;
                            c2 = c;
                            i6 = 10;
                            i3 = 9;
                            break;
                        case 6:
                            fColorUtils2 = compositeDecoderFlutterError.ColorUtils(serialDescriptor, 6);
                            i5 |= 64;
                            c2 = c2;
                            break;
                        case 7:
                            objColorUtilsCompanion8 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 7, StringSerializer.INSTANCE, objColorUtilsCompanion8);
                            i5 |= 128;
                            c2 = 7;
                            break;
                        case 8:
                            zIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, i4);
                            i5 |= 256;
                            c2 = 7;
                            break;
                        case 9:
                            objColorUtilsCompanion10 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, i3, StringSerializer.INSTANCE, objColorUtilsCompanion10);
                            i5 |= 512;
                            c2 = 7;
                            break;
                        case 10:
                            objIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, i6, new EnumSerializer("com.appsamurai.storyly.data.StorylyImageLayer.ImageSourceType", b.values()), objIsEnabledMessage2);
                            i5 |= 1024;
                            c2 = 7;
                            break;
                        default:
                            throw new UnknownFieldException(iWakelockPlusApiCompanion3);
                    }
                }
                objColorUtilsCompanion = objColorUtilsCompanion12;
                obj = objColorUtilsCompanion9;
                objIsEnabledMessage = objIsEnabledMessage2;
                objColorUtilsCompanion2 = objColorUtilsCompanion11;
                z = zIsEnabledMessage2;
                i = iWakelockPlusApiCompanion2;
                objColorUtilsCompanion3 = objColorUtilsCompanion13;
                objColorUtilsCompanion4 = objColorUtilsCompanion8;
                i2 = i5;
                f = fColorUtils2;
                objColorUtilsCompanion5 = objColorUtilsCompanion14;
                objColorUtilsCompanion6 = objColorUtilsCompanion10;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new k0(i2, (v) objColorUtilsCompanion, (t) objColorUtilsCompanion3, i, (String) objColorUtilsCompanion2, (f) obj, (List) objColorUtilsCompanion5, f, (String) objColorUtilsCompanion4, z, (String) objColorUtilsCompanion6, (b) objIsEnabledMessage);
        }

        /* JADX WARN: Removed duplicated region for block: B:62:0x00f5  */
        @Override // kotlinx.serialization.SerializationStrategy
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void serialize(kotlinx.serialization.encoding.Encoder r5, java.lang.Object r6) {
            /*
                Method dump skipped, instruction units count: 267
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.data.k0.a.serialize(kotlinx.serialization.encoding.Encoder, java.lang.Object):void");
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
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.a == k0Var.a && this.b == k0Var.b && this.c == k0Var.c && Intrinsics.areEqual(this.d, k0Var.d) && Intrinsics.areEqual(this.e, k0Var.e) && Intrinsics.areEqual(this.f, k0Var.f) && Intrinsics.areEqual((Object) Float.valueOf(this.g), (Object) Float.valueOf(k0Var.g)) && Intrinsics.areEqual(this.h, k0Var.h) && this.i == k0Var.i && Intrinsics.areEqual(this.j, k0Var.j);
    }

    public k0() {
        this(null, null, 0, null, null, null, 0.0f, null, false, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED);
    }
}

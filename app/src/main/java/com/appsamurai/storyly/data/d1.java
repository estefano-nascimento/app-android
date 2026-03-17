package com.appsamurai.storyly.data;

import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryComponentType;
import com.appsamurai.storyly.config.styling.c;
import com.appsamurai.storyly.data.f;
import com.appsamurai.storyly.util.font.g;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Required;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class d1 extends p0 {
    public String a;
    public final Float b;
    public final Float c;
    public final Integer d;
    public final f e;
    public final int f;
    public final com.appsamurai.storyly.config.styling.b g;
    public final int h;
    public final f i;
    public final String j;
    public final com.appsamurai.storyly.util.font.g k;
    public final com.appsamurai.storyly.config.styling.c l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ d1(int i, @SerialName @Required String str, @SerialName Float f, @SerialName Float f2, @SerialName Integer num, @SerialName f fVar, @SerialName int i2, @SerialName com.appsamurai.storyly.config.styling.b bVar, @SerialName int i3, @SerialName f fVar2, @SerialName String str2, @SerialName com.appsamurai.storyly.util.font.g gVar, @SerialName com.appsamurai.storyly.config.styling.c cVar, SerializationConstructorMarker serializationConstructorMarker) {
        super(i);
        if (1 != (i & 1)) {
            PluginExceptionsKt.IsEnabledMessageCompanion(i, 1, a.a.getColorUtilsCompanion());
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = Float.valueOf(0.0f);
        } else {
            this.b = f;
        }
        if ((i & 4) == 0) {
            this.c = Float.valueOf(0.0f);
        } else {
            this.c = f2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num;
        }
        if ((i & 16) == 0) {
            this.e = new f(-1);
        } else {
            this.e = fVar;
        }
        if ((i & 32) == 0) {
            this.f = 0;
        } else {
            this.f = i2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = bVar;
        }
        if ((i & 128) == 0) {
            this.h = 0;
        } else {
            this.h = i3;
        }
        if ((i & 256) == 0) {
            this.i = new f(0);
        } else {
            this.i = fVar2;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str2;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = gVar;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = cVar;
        }
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        Float f = this.b;
        int iHashCode2 = f == null ? 0 : f.hashCode();
        Float f2 = this.c;
        int iHashCode3 = f2 == null ? 0 : f2.hashCode();
        Integer num = this.d;
        int iHashCode4 = num == null ? 0 : num.hashCode();
        int i = this.e.a;
        int i2 = this.f;
        com.appsamurai.storyly.config.styling.b bVar = this.g;
        int iHashCode5 = bVar == null ? 0 : bVar.hashCode();
        int i3 = this.h;
        int i4 = this.i.a;
        String str = this.j;
        int iHashCode6 = str == null ? 0 : str.hashCode();
        com.appsamurai.storyly.util.font.g gVar = this.k;
        int iHashCode7 = gVar == null ? 0 : gVar.hashCode();
        com.appsamurai.storyly.config.styling.c cVar = this.l;
        return (((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + i) * 31) + i2) * 31) + iHashCode5) * 31) + i3) * 31) + i4) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + (cVar != null ? cVar.hashCode() : 0);
    }

    @Override // com.appsamurai.storyly.data.p0
    public final StoryComponent a(q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        return new StoryComponent(q0Var.i, StoryComponentType.Text, q0Var.f50o);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<d1> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.StorylyTextLayer", aVar, 12);
            pluginGeneratedSerialDescriptor.ColorUtils("text", false);
            pluginGeneratedSerialDescriptor.ColorUtils("line_h", true);
            pluginGeneratedSerialDescriptor.ColorUtils("f_s", true);
            pluginGeneratedSerialDescriptor.ColorUtils("l_c", true);
            pluginGeneratedSerialDescriptor.ColorUtils("text_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("text_alignment", true);
            pluginGeneratedSerialDescriptor.ColorUtils("t_bg_t", true);
            pluginGeneratedSerialDescriptor.ColorUtils("t_v_a", true);
            pluginGeneratedSerialDescriptor.ColorUtils("text_span_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("text_font_name", true);
            pluginGeneratedSerialDescriptor.ColorUtils("font", true);
            pluginGeneratedSerialDescriptor.ColorUtils("text_style", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            f.a aVar = f.b;
            return new KSerializer[]{StringSerializer.INSTANCE, BuiltinSerializersKt.FlutterError(FloatSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(FloatSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(IntSerializer.INSTANCE), aVar, IntSerializer.INSTANCE, BuiltinSerializersKt.FlutterError(com.appsamurai.storyly.config.styling.b.b), IntSerializer.INSTANCE, aVar, BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(g.a.a), BuiltinSerializersKt.FlutterError(c.a.a)};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Object objColorUtilsCompanion;
            Object obj;
            int i;
            Object objColorUtilsCompanion2;
            Object objIsEnabledMessage;
            String str;
            Object objColorUtilsCompanion3;
            Object obj2;
            Object objColorUtilsCompanion4;
            Object objColorUtilsCompanion5;
            Object objIsEnabledMessage2;
            int i2;
            int i3;
            char c;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            int i4 = 10;
            int i5 = 9;
            int i6 = 7;
            int i7 = 8;
            int i8 = 0;
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                String strToggleMessageCompanion = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 0);
                objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, FloatSerializer.INSTANCE, null);
                Object objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, FloatSerializer.INSTANCE, null);
                Object objColorUtilsCompanion7 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, IntSerializer.INSTANCE, null);
                f.a aVar = f.b;
                objIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 4, aVar, null);
                int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, 5);
                objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 6, com.appsamurai.storyly.config.styling.b.b, null);
                int iWakelockPlusApiCompanion2 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, 7);
                objIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 8, aVar, null);
                objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 9, StringSerializer.INSTANCE, null);
                objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 10, g.a.a, null);
                i = iWakelockPlusApiCompanion2;
                i3 = iWakelockPlusApiCompanion;
                obj = objColorUtilsCompanion6;
                objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 11, c.a.a, null);
                str = strToggleMessageCompanion;
                obj2 = objColorUtilsCompanion7;
                i2 = 4095;
            } else {
                int i9 = 11;
                boolean z = true;
                Object objColorUtilsCompanion8 = null;
                Object objIsEnabledMessage3 = null;
                Object objColorUtilsCompanion9 = null;
                objColorUtilsCompanion = null;
                Object objIsEnabledMessage4 = null;
                String strToggleMessageCompanion2 = null;
                Object objColorUtilsCompanion10 = null;
                Object objColorUtilsCompanion11 = null;
                Object objColorUtilsCompanion12 = null;
                Object objColorUtilsCompanion13 = null;
                int iWakelockPlusApiCompanion3 = 0;
                int iWakelockPlusApiCompanion4 = 0;
                while (z) {
                    int iWakelockPlusApiCompanion5 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    switch (iWakelockPlusApiCompanion5) {
                        case -1:
                            z = false;
                            i9 = 11;
                            i4 = 10;
                            i5 = 9;
                            i6 = 7;
                            i7 = 8;
                            break;
                        case 0:
                            strToggleMessageCompanion2 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 0);
                            i8 |= 1;
                            i9 = 11;
                            i4 = 10;
                            i5 = 9;
                            i6 = 7;
                            i7 = 8;
                            break;
                        case 1:
                            objColorUtilsCompanion10 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, FloatSerializer.INSTANCE, objColorUtilsCompanion10);
                            i8 |= 2;
                            i9 = 11;
                            i4 = 10;
                            i5 = 9;
                            i6 = 7;
                            i7 = 8;
                            break;
                        case 2:
                            objColorUtilsCompanion11 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, FloatSerializer.INSTANCE, objColorUtilsCompanion11);
                            i8 |= 4;
                            i9 = 11;
                            i4 = 10;
                            i5 = 9;
                            i6 = 7;
                            i7 = 8;
                            break;
                        case 3:
                            objColorUtilsCompanion12 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, IntSerializer.INSTANCE, objColorUtilsCompanion12);
                            i8 |= 8;
                            i9 = 11;
                            i4 = 10;
                            i5 = 9;
                            i6 = 7;
                            break;
                        case 4:
                            objIsEnabledMessage4 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 4, f.b, objIsEnabledMessage4);
                            i8 |= 16;
                            i9 = 11;
                            i4 = 10;
                            i5 = 9;
                            break;
                        case 5:
                            c = 6;
                            iWakelockPlusApiCompanion4 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, 5);
                            i8 |= 32;
                            i9 = 11;
                            i4 = 10;
                            break;
                        case 6:
                            c = 6;
                            i8 |= 64;
                            objColorUtilsCompanion13 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 6, com.appsamurai.storyly.config.styling.b.b, objColorUtilsCompanion13);
                            i9 = 11;
                            i4 = 10;
                            break;
                        case 7:
                            iWakelockPlusApiCompanion3 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, i6);
                            i8 |= 128;
                            break;
                        case 8:
                            objIsEnabledMessage3 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, i7, f.b, objIsEnabledMessage3);
                            i8 |= 256;
                            break;
                        case 9:
                            objColorUtilsCompanion8 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, i5, StringSerializer.INSTANCE, objColorUtilsCompanion8);
                            i8 |= 512;
                            break;
                        case 10:
                            objColorUtilsCompanion9 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, i4, g.a.a, objColorUtilsCompanion9);
                            i8 |= 1024;
                            break;
                        case 11:
                            objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, i9, c.a.a, objColorUtilsCompanion);
                            i8 |= 2048;
                            break;
                        default:
                            throw new UnknownFieldException(iWakelockPlusApiCompanion5);
                    }
                }
                obj = objColorUtilsCompanion11;
                i = iWakelockPlusApiCompanion3;
                objColorUtilsCompanion2 = objColorUtilsCompanion9;
                objIsEnabledMessage = objIsEnabledMessage4;
                str = strToggleMessageCompanion2;
                objColorUtilsCompanion3 = objColorUtilsCompanion13;
                obj2 = objColorUtilsCompanion12;
                objColorUtilsCompanion4 = objColorUtilsCompanion10;
                objColorUtilsCompanion5 = objColorUtilsCompanion8;
                objIsEnabledMessage2 = objIsEnabledMessage3;
                i2 = i8;
                i3 = iWakelockPlusApiCompanion4;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new d1(i2, str, (Float) objColorUtilsCompanion4, (Float) obj, (Integer) obj2, (f) objIsEnabledMessage, i3, (com.appsamurai.storyly.config.styling.b) objColorUtilsCompanion3, i, (f) objIsEnabledMessage2, (String) objColorUtilsCompanion5, (com.appsamurai.storyly.util.font.g) objColorUtilsCompanion2, (com.appsamurai.storyly.config.styling.c) objColorUtilsCompanion, null);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            d1 d1Var = (d1) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(d1Var, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(d1Var, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            p0.a(d1Var, compositeEncoderFlutterError, serialDescriptor);
            compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, d1Var.a);
            boolean zIsEnabledMessage = compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor);
            Float fValueOf = Float.valueOf(0.0f);
            if (zIsEnabledMessage || !Intrinsics.areEqual((Object) d1Var.b, (Object) fValueOf)) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 1, FloatSerializer.INSTANCE, d1Var.b);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !Intrinsics.areEqual((Object) d1Var.c, (Object) fValueOf)) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 2, FloatSerializer.INSTANCE, d1Var.c);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || d1Var.d != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 3, IntSerializer.INSTANCE, d1Var.d);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !Intrinsics.areEqual(d1Var.e, new f(-1))) {
                compositeEncoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, f.b, d1Var.e);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || d1Var.f != 0) {
                compositeEncoderFlutterError.IsEnabledMessageCompanion(serialDescriptor, 5, d1Var.f);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || d1Var.g != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 6, com.appsamurai.storyly.config.styling.b.b, d1Var.g);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || d1Var.h != 0) {
                compositeEncoderFlutterError.IsEnabledMessageCompanion(serialDescriptor, 7, d1Var.h);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !Intrinsics.areEqual(d1Var.i, new f(0))) {
                compositeEncoderFlutterError.ColorUtilsCompanion(serialDescriptor, 8, f.b, d1Var.i);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || d1Var.j != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 9, StringSerializer.INSTANCE, d1Var.j);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || d1Var.k != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 10, g.a.a, d1Var.k);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || d1Var.l != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 11, c.a.a, d1Var.l);
            }
            compositeEncoderFlutterError.ColorUtils(serialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.FlutterError();
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: getDescriptor */
        public final SerialDescriptor getColorUtilsCompanion() {
            return b;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyTextLayer(text=");
        sb.append(this.a);
        sb.append(", lineHeight=");
        sb.append(this.b);
        sb.append(", fontSize=");
        sb.append(this.c);
        sb.append(", lineCount=");
        sb.append(this.d);
        sb.append(", textColor=");
        sb.append(this.e);
        sb.append(", textHorizontalAlignment=");
        sb.append(this.f);
        sb.append(", textBackgroundType=");
        sb.append(this.g);
        sb.append(", textVerticalAlignment=");
        sb.append(this.h);
        sb.append(", textSpanColor=");
        sb.append(this.i);
        sb.append(", textFontName=");
        sb.append((Object) this.j);
        sb.append(", font=");
        sb.append(this.k);
        sb.append(", textStyle=");
        sb.append(this.l);
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        return Intrinsics.areEqual(this.a, d1Var.a) && Intrinsics.areEqual((Object) this.b, (Object) d1Var.b) && Intrinsics.areEqual((Object) this.c, (Object) d1Var.c) && Intrinsics.areEqual(this.d, d1Var.d) && Intrinsics.areEqual(this.e, d1Var.e) && this.f == d1Var.f && this.g == d1Var.g && this.h == d1Var.h && Intrinsics.areEqual(this.i, d1Var.i) && Intrinsics.areEqual(this.j, d1Var.j) && Intrinsics.areEqual(this.k, d1Var.k) && this.l == d1Var.l;
    }
}

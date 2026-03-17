package com.appsamurai.storyly.data;

import com.appsamurai.storyly.StoryButtonComponent;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.data.f;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class c0 extends u0 {
    public String a;
    public final int b;
    public final f c;
    public final int d;
    public final f e;
    public final f f;
    public final int g;
    public final int h;
    public String i;
    public final boolean j;
    public final boolean k;

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ c0(int i, @SerialName @Required String str, @SerialName int i2, @SerialName f fVar, @SerialName int i3, @SerialName f fVar2, @SerialName f fVar3, @SerialName int i4, @SerialName int i5, @SerialName String str2, @SerialName boolean z, @SerialName boolean z2) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.IsEnabledMessageCompanion(i, 1, a.a.getIsEnabledMessageCompanion());
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = 1;
        } else {
            this.b = i2;
        }
        if ((i & 4) == 0) {
            this.c = new f(-1);
        } else {
            this.c = fVar;
        }
        if ((i & 8) == 0) {
            this.d = 0;
        } else {
            this.d = i3;
        }
        if ((i & 16) == 0) {
            this.e = com.appsamurai.storyly.config.styling.a.COLOR_189FFF.b();
        } else {
            this.e = fVar2;
        }
        if ((i & 32) == 0) {
            this.f = new f(0);
        } else {
            this.f = fVar3;
        }
        if ((i & 64) == 0) {
            this.g = 0;
        } else {
            this.g = i4;
        }
        if ((i & 128) == 0) {
            this.h = 0;
        } else {
            this.h = i5;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str2;
        }
        if ((i & 512) == 0) {
            this.j = false;
        } else {
            this.j = z;
        }
        if ((i & 1024) == 0) {
            this.k = false;
        } else {
            this.k = z2;
        }
    }

    @Override // com.appsamurai.storyly.data.p0
    public final StoryComponent a(q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        String str = q0Var.i;
        String str2 = this.a;
        String str3 = this.i;
        v0 v0Var = q0Var.k;
        return new StoryButtonComponent(str, str2, str3, v0Var == null ? null : CollectionsKt.flatten(v0Var.b()), q0Var.f50o);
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
        int i = this.b;
        int i2 = this.c.a;
        int i3 = this.d;
        int i4 = this.e.a;
        int i5 = this.f.a;
        int i6 = this.g;
        int i7 = this.h;
        String str = this.i;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        boolean z = this.j;
        ?? r9 = z;
        if (z) {
            r9 = 1;
        }
        boolean z2 = this.k;
        return (((((((((((((((((((iHashCode * 31) + i) * 31) + i2) * 31) + i3) * 31) + i4) * 31) + i5) * 31) + i6) * 31) + i7) * 31) + iHashCode2) * 31) + r9) * 31) + (z2 ? 1 : z2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<c0> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.StorylyButtonActionLayer", aVar, 11);
            pluginGeneratedSerialDescriptor.ColorUtils("text", false);
            pluginGeneratedSerialDescriptor.ColorUtils("text_alignment", true);
            pluginGeneratedSerialDescriptor.ColorUtils("text_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("text_size", true);
            pluginGeneratedSerialDescriptor.ColorUtils("bg_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("border_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("border_thickness", true);
            pluginGeneratedSerialDescriptor.ColorUtils("border_radius", true);
            pluginGeneratedSerialDescriptor.ColorUtils("outlink", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_bold", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_italic", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            f.a aVar = f.b;
            IntSerializer intSerializer = IntSerializer.INSTANCE;
            BooleanSerializer booleanSerializer = BooleanSerializer.INSTANCE;
            return new KSerializer[]{StringSerializer.INSTANCE, IntSerializer.INSTANCE, aVar, intSerializer, aVar, aVar, intSerializer, intSerializer, BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), booleanSerializer, booleanSerializer};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            int i;
            boolean zIsEnabledMessage;
            Object objIsEnabledMessage;
            Object objIsEnabledMessage2;
            Object objColorUtilsCompanion;
            boolean z;
            Object objIsEnabledMessage3;
            int i2;
            int i3;
            String str;
            int i4;
            int i5;
            char c;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            int i6 = 10;
            int i7 = 9;
            int i8 = 7;
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                String strToggleMessageCompanion = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 0);
                int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, 1);
                f.a aVar = f.b;
                objIsEnabledMessage3 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 2, aVar, null);
                int iWakelockPlusApiCompanion2 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, 3);
                objIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 4, aVar, null);
                objIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 5, aVar, null);
                int iWakelockPlusApiCompanion3 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, 6);
                int iWakelockPlusApiCompanion4 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, 7);
                objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 8, StringSerializer.INSTANCE, null);
                boolean zIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 9);
                zIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 10);
                z = zIsEnabledMessage2;
                i2 = iWakelockPlusApiCompanion4;
                i4 = iWakelockPlusApiCompanion3;
                i5 = iWakelockPlusApiCompanion2;
                i3 = iWakelockPlusApiCompanion;
                i = 2047;
                str = strToggleMessageCompanion;
            } else {
                boolean z2 = true;
                Object objIsEnabledMessage4 = null;
                Object objColorUtilsCompanion2 = null;
                String strToggleMessageCompanion2 = null;
                Object objIsEnabledMessage5 = null;
                boolean zIsEnabledMessage3 = false;
                i = 0;
                int iWakelockPlusApiCompanion5 = 0;
                int iWakelockPlusApiCompanion6 = 0;
                int iWakelockPlusApiCompanion7 = 0;
                int iWakelockPlusApiCompanion8 = 0;
                boolean zIsEnabledMessage4 = false;
                Object objIsEnabledMessage6 = null;
                while (z2) {
                    int iWakelockPlusApiCompanion9 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    switch (iWakelockPlusApiCompanion9) {
                        case -1:
                            z2 = false;
                            i6 = 10;
                            i7 = 9;
                            break;
                        case 0:
                            strToggleMessageCompanion2 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 0);
                            i |= 1;
                            i6 = 10;
                            i7 = 9;
                            i8 = 7;
                            break;
                        case 1:
                            iWakelockPlusApiCompanion8 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, 1);
                            i |= 2;
                            i6 = 10;
                            i7 = 9;
                            i8 = 7;
                            break;
                        case 2:
                            objIsEnabledMessage6 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 2, f.b, objIsEnabledMessage6);
                            i |= 4;
                            i6 = 10;
                            i7 = 9;
                            i8 = 7;
                            break;
                        case 3:
                            c = 4;
                            iWakelockPlusApiCompanion7 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, 3);
                            i |= 8;
                            i6 = 10;
                            i7 = 9;
                            break;
                        case 4:
                            c = 4;
                            i |= 16;
                            objIsEnabledMessage5 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 4, f.b, objIsEnabledMessage5);
                            i6 = 10;
                            i7 = 9;
                            break;
                        case 5:
                            objIsEnabledMessage4 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 5, f.b, objIsEnabledMessage4);
                            i |= 32;
                            break;
                        case 6:
                            iWakelockPlusApiCompanion6 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, 6);
                            i |= 64;
                            break;
                        case 7:
                            iWakelockPlusApiCompanion5 = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor, i8);
                            i |= 128;
                            break;
                        case 8:
                            objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 8, StringSerializer.INSTANCE, objColorUtilsCompanion2);
                            i |= 256;
                            break;
                        case 9:
                            zIsEnabledMessage4 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, i7);
                            i |= 512;
                            break;
                        case 10:
                            zIsEnabledMessage3 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, i6);
                            i |= 1024;
                            break;
                        default:
                            throw new UnknownFieldException(iWakelockPlusApiCompanion9);
                    }
                }
                Object obj = objIsEnabledMessage5;
                zIsEnabledMessage = zIsEnabledMessage3;
                objIsEnabledMessage = obj;
                objIsEnabledMessage2 = objIsEnabledMessage4;
                objColorUtilsCompanion = objColorUtilsCompanion2;
                z = zIsEnabledMessage4;
                objIsEnabledMessage3 = objIsEnabledMessage6;
                i2 = iWakelockPlusApiCompanion5;
                i3 = iWakelockPlusApiCompanion8;
                str = strToggleMessageCompanion2;
                i4 = iWakelockPlusApiCompanion6;
                i5 = iWakelockPlusApiCompanion7;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new c0(i, str, i3, (f) objIsEnabledMessage3, i5, (f) objIsEnabledMessage, (f) objIsEnabledMessage2, i4, i2, (String) objColorUtilsCompanion, z, zIsEnabledMessage);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            c0 c0Var = (c0) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(c0Var, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(c0Var, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, c0Var.a);
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || c0Var.b != 1) {
                compositeEncoderFlutterError.IsEnabledMessageCompanion(serialDescriptor, 1, c0Var.b);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !Intrinsics.areEqual(c0Var.c, new f(-1))) {
                compositeEncoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, f.b, c0Var.c);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || c0Var.d != 0) {
                compositeEncoderFlutterError.IsEnabledMessageCompanion(serialDescriptor, 3, c0Var.d);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !Intrinsics.areEqual(c0Var.e, com.appsamurai.storyly.config.styling.a.COLOR_189FFF.b())) {
                compositeEncoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, f.b, c0Var.e);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !Intrinsics.areEqual(c0Var.f, new f(0))) {
                compositeEncoderFlutterError.ColorUtilsCompanion(serialDescriptor, 5, f.b, c0Var.f);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || c0Var.g != 0) {
                compositeEncoderFlutterError.IsEnabledMessageCompanion(serialDescriptor, 6, c0Var.g);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || c0Var.h != 0) {
                compositeEncoderFlutterError.IsEnabledMessageCompanion(serialDescriptor, 7, c0Var.h);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || c0Var.i != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 8, StringSerializer.INSTANCE, c0Var.i);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || c0Var.j) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 9, c0Var.j);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || c0Var.k) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 10, c0Var.k);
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

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyButtonActionLayer(buttonText=");
        sb.append(this.a);
        sb.append(", textAlignment=");
        sb.append(this.b);
        sb.append(", textColor=");
        sb.append(this.c);
        sb.append(", textSize=");
        sb.append(this.d);
        sb.append(", backgroundColor=");
        sb.append(this.e);
        sb.append(", borderColor=");
        sb.append(this.f);
        sb.append(", borderThickness=");
        sb.append(this.g);
        sb.append(", borderRadius=");
        sb.append(this.h);
        sb.append(", actionUrl=");
        sb.append((Object) this.i);
        sb.append(", isBold=");
        sb.append(this.j);
        sb.append(", isItalic=");
        sb.append(this.k);
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return Intrinsics.areEqual(this.a, c0Var.a) && this.b == c0Var.b && Intrinsics.areEqual(this.c, c0Var.c) && this.d == c0Var.d && Intrinsics.areEqual(this.e, c0Var.e) && Intrinsics.areEqual(this.f, c0Var.f) && this.g == c0Var.g && this.h == c0Var.h && Intrinsics.areEqual(this.i, c0Var.i) && this.j == c0Var.j && this.k == c0Var.k;
    }
}

package com.appsamurai.storyly.data;

import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryEmojiComponent;
import com.appsamurai.storyly.data.f;
import com.google.android.flexbox.FlexItem;
import java.util.List;
import java.util.Map;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class g0 extends p0 {
    public final List<String> a;
    public String b;
    public f c;
    public f d;
    public f e;
    public f f;
    public final Map<String, Integer> g;
    public final boolean h;
    public final boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ g0(int i, @SerialName @Required List list, @SerialName String str, @SerialName f fVar, @SerialName f fVar2, @SerialName f fVar3, @SerialName f fVar4, @SerialName Map map, @SerialName boolean z, @SerialName boolean z2, SerializationConstructorMarker serializationConstructorMarker) {
        super(i);
        if (1 != (i & 1)) {
            PluginExceptionsKt.IsEnabledMessageCompanion(i, 1, a.a.getIsEnabledMessageCompanion());
        }
        this.a = list;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = fVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = fVar2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = fVar3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = fVar4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = map;
        }
        if ((i & 128) == 0) {
            this.h = false;
        } else {
            this.h = z;
        }
        if ((i & 256) == 0) {
            this.i = true;
        } else {
            this.i = z2;
        }
    }

    @Override // com.appsamurai.storyly.data.p0
    public final StoryComponent a(q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        return new StoryEmojiComponent(q0Var.i, this.a, -1, q0Var.f50o);
    }

    public final f b() {
        f fVar = this.f;
        if (fVar == null) {
            return (Intrinsics.areEqual(d(), "Dark") ? com.appsamurai.storyly.config.styling.a.COLOR_424242 : com.appsamurai.storyly.config.styling.a.COLOR_E0E0E0).b();
        }
        return fVar;
    }

    public final f c() {
        f fVar = this.e;
        return fVar == null ? Intrinsics.areEqual(d(), "Dark") ? new f(-16777216) : new f(-1) : fVar;
    }

    public final f e() {
        f fVar = this.d;
        return fVar == null ? Intrinsics.areEqual(d(), "Dark") ? new f(-1) : new f(-16777216) : fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [int] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [int] */
    /* JADX WARN: Type inference failed for: r8v2 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        String str = this.b;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        f fVar = this.c;
        int i = fVar == null ? 0 : fVar.a;
        f fVar2 = this.d;
        int i2 = fVar2 == null ? 0 : fVar2.a;
        f fVar3 = this.e;
        int i3 = fVar3 == null ? 0 : fVar3.a;
        f fVar4 = this.f;
        int i4 = fVar4 == null ? 0 : fVar4.a;
        Map<String, Integer> map = this.g;
        int iHashCode3 = map != null ? map.hashCode() : 0;
        boolean z = this.h;
        ?? r7 = z;
        if (z) {
            r7 = 1;
        }
        boolean z2 = this.i;
        return (((((((((((((((iHashCode * 31) + iHashCode2) * 31) + i) * 31) + i2) * 31) + i3) * 31) + i4) * 31) + iHashCode3) * 31) + r7) * 31) + (z2 ? 1 : z2);
    }

    public final String d() {
        String str = this.b;
        if (str != null) {
            return str;
        }
        f fVar = this.c;
        return (fVar == null || Intrinsics.areEqual(String.format("#%06X", Integer.valueOf(fVar.a & FlexItem.MAX_SIZE)), "#FFFFFF")) ? "Light" : "Dark";
    }

    @Override // com.appsamurai.storyly.data.p0
    public final StoryComponent a(q0 q0Var, int i) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        return new StoryEmojiComponent(q0Var.i, this.a, i, q0Var.f50o);
    }

    public final f a() {
        return (Intrinsics.areEqual(d(), "Dark") ? com.appsamurai.storyly.config.styling.a.COLOR_212121 : com.appsamurai.storyly.config.styling.a.COLOR_F7F7F7).b();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<g0> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.StorylyEmojiLayer", aVar, 9);
            pluginGeneratedSerialDescriptor.ColorUtils("emoji_codes", false);
            pluginGeneratedSerialDescriptor.ColorUtils("theme", true);
            pluginGeneratedSerialDescriptor.ColorUtils("background_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("impression_text_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("selected_background_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("border_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("click_counts", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_result", true);
            pluginGeneratedSerialDescriptor.ColorUtils("r_p_v", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            f.a aVar = f.b;
            BooleanSerializer booleanSerializer = BooleanSerializer.INSTANCE;
            return new KSerializer[]{new ArrayListSerializer(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(new LinkedHashMapSerializer(StringSerializer.INSTANCE, IntSerializer.INSTANCE)), booleanSerializer, booleanSerializer};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Object objColorUtilsCompanion;
            Object objColorUtilsCompanion2;
            Object objColorUtilsCompanion3;
            Object objColorUtilsCompanion4;
            boolean zIsEnabledMessage;
            Object objIsEnabledMessage;
            int i;
            boolean zIsEnabledMessage2;
            Object objColorUtilsCompanion5;
            Object objColorUtilsCompanion6;
            char c;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            int i2 = 7;
            int i3 = 6;
            int i4 = 5;
            int i5 = 8;
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                objIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 0, new ArrayListSerializer(StringSerializer.INSTANCE), null);
                objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, StringSerializer.INSTANCE, null);
                f.a aVar = f.b;
                objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, aVar, null);
                objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, aVar, null);
                objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, aVar, null);
                objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 5, aVar, null);
                Object objColorUtilsCompanion7 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 6, new LinkedHashMapSerializer(StringSerializer.INSTANCE, IntSerializer.INSTANCE), null);
                zIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 7);
                zIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 8);
                objColorUtilsCompanion = objColorUtilsCompanion7;
                i = 511;
            } else {
                boolean z = true;
                boolean zIsEnabledMessage3 = false;
                int i6 = 0;
                Object objColorUtilsCompanion8 = null;
                Object objColorUtilsCompanion9 = null;
                Object objColorUtilsCompanion10 = null;
                Object objColorUtilsCompanion11 = null;
                Object objIsEnabledMessage2 = null;
                Object objColorUtilsCompanion12 = null;
                objColorUtilsCompanion = null;
                boolean zIsEnabledMessage4 = false;
                while (z) {
                    int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    switch (iWakelockPlusApiCompanion) {
                        case -1:
                            z = false;
                            i3 = 6;
                            i4 = 5;
                            break;
                        case 0:
                            objIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 0, new ArrayListSerializer(StringSerializer.INSTANCE), objIsEnabledMessage2);
                            i6 |= 1;
                            i2 = 7;
                            i3 = 6;
                            i4 = 5;
                            i5 = 8;
                            break;
                        case 1:
                            c = 3;
                            objColorUtilsCompanion10 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, StringSerializer.INSTANCE, objColorUtilsCompanion10);
                            i6 |= 2;
                            i2 = 7;
                            i3 = 6;
                            i5 = 8;
                            break;
                        case 2:
                            c = 3;
                            objColorUtilsCompanion12 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, f.b, objColorUtilsCompanion12);
                            i6 |= 4;
                            i2 = 7;
                            i3 = 6;
                            i5 = 8;
                            break;
                        case 3:
                            objColorUtilsCompanion8 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, f.b, objColorUtilsCompanion8);
                            i6 |= 8;
                            i2 = 7;
                            i5 = 8;
                            break;
                        case 4:
                            objColorUtilsCompanion9 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, f.b, objColorUtilsCompanion9);
                            i6 |= 16;
                            i2 = 7;
                            i5 = 8;
                            break;
                        case 5:
                            objColorUtilsCompanion11 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, i4, f.b, objColorUtilsCompanion11);
                            i6 |= 32;
                            i2 = 7;
                            i5 = 8;
                            break;
                        case 6:
                            objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, i3, new LinkedHashMapSerializer(StringSerializer.INSTANCE, IntSerializer.INSTANCE), objColorUtilsCompanion);
                            i6 |= 64;
                            i2 = 7;
                            i5 = 8;
                            break;
                        case 7:
                            zIsEnabledMessage3 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, i2);
                            i6 |= 128;
                            break;
                        case 8:
                            zIsEnabledMessage4 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, i5);
                            i6 |= 256;
                            break;
                        default:
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                    }
                }
                objColorUtilsCompanion2 = objColorUtilsCompanion9;
                objColorUtilsCompanion3 = objColorUtilsCompanion10;
                objColorUtilsCompanion4 = objColorUtilsCompanion11;
                boolean z2 = zIsEnabledMessage4;
                zIsEnabledMessage = zIsEnabledMessage3;
                objIsEnabledMessage = objIsEnabledMessage2;
                i = i6;
                zIsEnabledMessage2 = z2;
                Object obj = objColorUtilsCompanion8;
                objColorUtilsCompanion5 = objColorUtilsCompanion12;
                objColorUtilsCompanion6 = obj;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new g0(i, (List) objIsEnabledMessage, (String) objColorUtilsCompanion3, (f) objColorUtilsCompanion5, (f) objColorUtilsCompanion6, (f) objColorUtilsCompanion2, (f) objColorUtilsCompanion4, (Map) objColorUtilsCompanion, zIsEnabledMessage, zIsEnabledMessage2, null);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            g0 g0Var = (g0) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(g0Var, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(g0Var, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            p0.a(g0Var, compositeEncoderFlutterError, serialDescriptor);
            compositeEncoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, new ArrayListSerializer(StringSerializer.INSTANCE), g0Var.a);
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || g0Var.b != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 1, StringSerializer.INSTANCE, g0Var.b);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || g0Var.c != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 2, f.b, g0Var.c);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || g0Var.d != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 3, f.b, g0Var.d);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || g0Var.e != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 4, f.b, g0Var.e);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || g0Var.f != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 5, f.b, g0Var.f);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || g0Var.g != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 6, new LinkedHashMapSerializer(StringSerializer.INSTANCE, IntSerializer.INSTANCE), g0Var.g);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || g0Var.h) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 7, g0Var.h);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !g0Var.i) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 8, g0Var.i);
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
        StringBuilder sb = new StringBuilder("StorylyEmojiLayer(emojiCodes=");
        sb.append(this.a);
        sb.append(", theme=");
        sb.append((Object) this.b);
        sb.append(", backgroundColor=");
        sb.append(this.c);
        sb.append(", impressionTextColor=");
        sb.append(this.d);
        sb.append(", selectedBgColor=");
        sb.append(this.e);
        sb.append(", borderColor=");
        sb.append(this.f);
        sb.append(", emojiClickNumbers=");
        sb.append(this.g);
        sb.append(", isResult=");
        sb.append(this.h);
        sb.append(", percentVisible=");
        sb.append(this.i);
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Intrinsics.areEqual(this.a, g0Var.a) && Intrinsics.areEqual(this.b, g0Var.b) && Intrinsics.areEqual(this.c, g0Var.c) && Intrinsics.areEqual(this.d, g0Var.d) && Intrinsics.areEqual(this.e, g0Var.e) && Intrinsics.areEqual(this.f, g0Var.f) && Intrinsics.areEqual(this.g, g0Var.g) && this.h == g0Var.h && this.i == g0Var.i;
    }
}

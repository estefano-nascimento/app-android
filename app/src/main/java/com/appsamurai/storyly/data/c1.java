package com.appsamurai.storyly.data;

import androidx.core.graphics.ColorUtils;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StorySwipeComponent;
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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class c1 extends u0 {
    public String a;
    public final f b;
    public final f c;
    public final f d;
    public String e;
    public final boolean f;
    public final boolean g;

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ c1(int i, @SerialName @Required String str, @SerialName f fVar, @SerialName f fVar2, @SerialName f fVar3, @SerialName String str2, @SerialName boolean z, @SerialName boolean z2) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.IsEnabledMessageCompanion(i, 1, a.a.getIsEnabledMessageCompanion());
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = new f(-1);
        } else {
            this.b = fVar;
        }
        if ((i & 4) == 0) {
            this.c = new f(-1);
        } else {
            this.c = fVar2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = fVar3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i & 32) == 0) {
            this.f = false;
        } else {
            this.f = z;
        }
        if ((i & 64) == 0) {
            this.g = false;
        } else {
            this.g = z2;
        }
    }

    @Override // com.appsamurai.storyly.data.p0
    public final StoryComponent a(q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        String str = q0Var.i;
        String str2 = this.a;
        String str3 = this.e;
        v0 v0Var = q0Var.k;
        return new StorySwipeComponent(str, str2, str3, v0Var == null ? null : CollectionsKt.flatten(v0Var.b()), q0Var.f50o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v2 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        int i = this.b.a;
        int i2 = this.c.a;
        f fVar = this.d;
        int i3 = fVar == null ? 0 : fVar.a;
        String str = this.e;
        int iHashCode2 = str != null ? str.hashCode() : 0;
        boolean z = this.f;
        ?? r5 = z;
        if (z) {
            r5 = 1;
        }
        boolean z2 = this.g;
        return (((((((((((iHashCode * 31) + i) * 31) + i2) * 31) + i3) * 31) + iHashCode2) * 31) + r5) * 31) + (z2 ? 1 : z2);
    }

    public final int a() {
        int iA = com.appsamurai.storyly.util.g.a(this.c.a, 1.0f);
        return ColorUtils.IsEnabledMessage(-16777216, iA) <= ColorUtils.IsEnabledMessage(-1, iA) ? -1 : -16777216;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<c1> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.StorylySwipeActionLayer", aVar, 7);
            pluginGeneratedSerialDescriptor.ColorUtils("button_text", false);
            pluginGeneratedSerialDescriptor.ColorUtils("text_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("icon_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("border_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("outlink", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_bold", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_italic", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            f.a aVar = f.b;
            BooleanSerializer booleanSerializer = BooleanSerializer.INSTANCE;
            return new KSerializer[]{StringSerializer.INSTANCE, aVar, aVar, BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), booleanSerializer, booleanSerializer};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            boolean zIsEnabledMessage;
            Object objColorUtilsCompanion;
            boolean z;
            int i;
            String str;
            Object objIsEnabledMessage;
            Object objIsEnabledMessage2;
            Object objColorUtilsCompanion2;
            boolean z2;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            int i2 = 6;
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                String strToggleMessageCompanion = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 0);
                f.a aVar = f.b;
                objIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 1, aVar, null);
                objIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 2, aVar, null);
                objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, aVar, null);
                objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, StringSerializer.INSTANCE, null);
                boolean zIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 5);
                str = strToggleMessageCompanion;
                zIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 6);
                z = zIsEnabledMessage2;
                i = 127;
            } else {
                boolean z3 = true;
                boolean zIsEnabledMessage3 = false;
                int i3 = 0;
                String strToggleMessageCompanion2 = null;
                Object objIsEnabledMessage3 = null;
                Object objIsEnabledMessage4 = null;
                Object objColorUtilsCompanion3 = null;
                Object objColorUtilsCompanion4 = null;
                boolean zIsEnabledMessage4 = false;
                while (z3) {
                    int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    switch (iWakelockPlusApiCompanion) {
                        case -1:
                            z3 = false;
                            break;
                        case 0:
                            z2 = true;
                            strToggleMessageCompanion2 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 0);
                            i3 |= 1;
                            i2 = 6;
                            break;
                        case 1:
                            z2 = true;
                            objIsEnabledMessage3 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 1, f.b, objIsEnabledMessage3);
                            i3 |= 2;
                            i2 = 6;
                            break;
                        case 2:
                            objIsEnabledMessage4 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 2, f.b, objIsEnabledMessage4);
                            i3 |= 4;
                            break;
                        case 3:
                            objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, f.b, objColorUtilsCompanion3);
                            i3 |= 8;
                            break;
                        case 4:
                            objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, StringSerializer.INSTANCE, objColorUtilsCompanion4);
                            i3 |= 16;
                            break;
                        case 5:
                            zIsEnabledMessage4 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 5);
                            i3 |= 32;
                            break;
                        case 6:
                            zIsEnabledMessage3 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, i2);
                            i3 |= 64;
                            break;
                        default:
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                    }
                }
                zIsEnabledMessage = zIsEnabledMessage3;
                objColorUtilsCompanion = objColorUtilsCompanion4;
                z = zIsEnabledMessage4;
                i = i3;
                str = strToggleMessageCompanion2;
                objIsEnabledMessage = objIsEnabledMessage3;
                objIsEnabledMessage2 = objIsEnabledMessage4;
                objColorUtilsCompanion2 = objColorUtilsCompanion3;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new c1(i, str, (f) objIsEnabledMessage, (f) objIsEnabledMessage2, (f) objColorUtilsCompanion2, (String) objColorUtilsCompanion, z, zIsEnabledMessage);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            c1 c1Var = (c1) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(c1Var, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(c1Var, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, c1Var.a);
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !Intrinsics.areEqual(c1Var.b, new f(-1))) {
                compositeEncoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, f.b, c1Var.b);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !Intrinsics.areEqual(c1Var.c, new f(-1))) {
                compositeEncoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, f.b, c1Var.c);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || c1Var.d != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 3, f.b, c1Var.d);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || c1Var.e != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 4, StringSerializer.INSTANCE, c1Var.e);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || c1Var.f) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 5, c1Var.f);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || c1Var.g) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 6, c1Var.g);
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
        StringBuilder sb = new StringBuilder("StorylySwipeActionLayer(buttonText=");
        sb.append(this.a);
        sb.append(", textColor=");
        sb.append(this.b);
        sb.append(", iconColor=");
        sb.append(this.c);
        sb.append(", borderColor=");
        sb.append(this.d);
        sb.append(", actionUrl=");
        sb.append((Object) this.e);
        sb.append(", isBold=");
        sb.append(this.f);
        sb.append(", isItalic=");
        sb.append(this.g);
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return Intrinsics.areEqual(this.a, c1Var.a) && Intrinsics.areEqual(this.b, c1Var.b) && Intrinsics.areEqual(this.c, c1Var.c) && Intrinsics.areEqual(this.d, c1Var.d) && Intrinsics.areEqual(this.e, c1Var.e) && this.f == c1Var.f && this.g == c1Var.g;
    }
}

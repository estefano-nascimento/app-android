package com.appsamurai.storyly.data;

import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryComponentType;
import com.appsamurai.storyly.data.f;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.UByte$$ExternalSyntheticBackport0;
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
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class e0 extends p0 {
    public final String a;
    public final String b;
    public final long c;
    public final Long d;
    public final String e;
    public final String f;
    public final float g;
    public final boolean h;
    public final f i;
    public final f j;
    public final f k;
    public final f l;
    public final f m;
    public final boolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f42o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ e0(int i, @SerialName @Required String str, @SerialName @Required String str2, @SerialName @Required long j, @SerialName Long l, @SerialName String str3, @SerialName String str4, @SerialName float f, @SerialName boolean z, @SerialName f fVar, @SerialName f fVar2, @SerialName f fVar3, @SerialName f fVar4, @SerialName f fVar5, @SerialName boolean z2, @SerialName boolean z3, SerializationConstructorMarker serializationConstructorMarker) {
        super(i);
        if (7 != (i & 7)) {
            PluginExceptionsKt.IsEnabledMessageCompanion(i, 7, a.a.getIsEnabledMessageCompanion());
        }
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = (i & 8) == 0 ? 0L : l;
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        this.g = (i & 64) == 0 ? 0.0f : f;
        if ((i & 128) == 0) {
            this.h = true;
        } else {
            this.h = z;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = fVar;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = fVar2;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = fVar3;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = fVar4;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = fVar5;
        }
        if ((i & 8192) == 0) {
            this.n = true;
        } else {
            this.n = z2;
        }
        this.f42o = (i & 16384) == 0 ? false : z3;
    }

    public final f b() {
        f fVar = this.i;
        return fVar == null ? Intrinsics.areEqual(this.b, "Dark") ? new f(-1) : com.appsamurai.storyly.config.styling.a.COLOR_262626.b() : fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        int iHashCode2 = this.b.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.c);
        Long l = this.d;
        int iHashCode3 = l == null ? 0 : l.hashCode();
        String str = this.e;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        String str2 = this.f;
        int iHashCode5 = str2 == null ? 0 : str2.hashCode();
        int iFloatToIntBits = Float.floatToIntBits(this.g);
        boolean z = this.h;
        ?? r9 = z;
        if (z) {
            r9 = 1;
        }
        f fVar = this.i;
        int i = fVar == null ? 0 : fVar.a;
        f fVar2 = this.j;
        int i2 = fVar2 == null ? 0 : fVar2.a;
        f fVar3 = this.k;
        int i3 = fVar3 == null ? 0 : fVar3.a;
        f fVar4 = this.l;
        int i4 = fVar4 == null ? 0 : fVar4.a;
        f fVar5 = this.m;
        int i5 = fVar5 != null ? fVar5.a : 0;
        boolean z2 = this.n;
        ?? r15 = z2;
        if (z2) {
            r15 = 1;
        }
        boolean z3 = this.f42o;
        ?? r10 = z3;
        if (z3) {
            r10 = 1;
        }
        return (((((((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iM) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iFloatToIntBits) * 31) + r9) * 31) + i) * 31) + i2) * 31) + i3) * 31) + i4) * 31) + i5) * 31) + r15) * 31) + r10;
    }

    @Override // com.appsamurai.storyly.data.p0
    public final StoryComponent a(q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        return new StoryComponent(q0Var.i, StoryComponentType.Countdown, q0Var.f50o);
    }

    public final f a() {
        return Intrinsics.areEqual(this.b, "Dark") ? com.appsamurai.storyly.config.styling.a.COLOR_141414.b() : new f(-1);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<e0> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.StorylyCountDownLayer", aVar, 15);
            pluginGeneratedSerialDescriptor.ColorUtils("title", false);
            pluginGeneratedSerialDescriptor.ColorUtils("theme", false);
            pluginGeneratedSerialDescriptor.ColorUtils(TtmlNode.END, false);
            pluginGeneratedSerialDescriptor.ColorUtils("n_ts", true);
            pluginGeneratedSerialDescriptor.ColorUtils("n_message", true);
            pluginGeneratedSerialDescriptor.ColorUtils("outlink", true);
            pluginGeneratedSerialDescriptor.ColorUtils("sdk_scale", true);
            pluginGeneratedSerialDescriptor.ColorUtils("has_title", true);
            pluginGeneratedSerialDescriptor.ColorUtils("cd_text_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("bg_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("text_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("toast_bg_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("cd_border_color", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_bold", true);
            pluginGeneratedSerialDescriptor.ColorUtils("is_italic", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            LongSerializer longSerializer = LongSerializer.INSTANCE;
            f.a aVar = f.b;
            BooleanSerializer booleanSerializer = BooleanSerializer.INSTANCE;
            return new KSerializer[]{stringSerializer, stringSerializer, longSerializer, BuiltinSerializersKt.FlutterError(longSerializer), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), FloatSerializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), booleanSerializer, booleanSerializer};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Object objColorUtilsCompanion;
            Object objColorUtilsCompanion2;
            long jWakelockPlusApi;
            Object obj;
            Object objColorUtilsCompanion3;
            Object objColorUtilsCompanion4;
            String str;
            boolean z;
            float f;
            boolean zIsEnabledMessage;
            boolean zIsEnabledMessage2;
            String str2;
            int i;
            Object objColorUtilsCompanion5;
            Object objColorUtilsCompanion6;
            Object obj2;
            char c;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            int i2 = 11;
            int i3 = 10;
            int i4 = 9;
            char c2 = '\b';
            String strToggleMessageCompanion = null;
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                String strToggleMessageCompanion2 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 0);
                String strToggleMessageCompanion3 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 1);
                long jWakelockPlusApi2 = compositeDecoderFlutterError.WakelockPlusApi(serialDescriptor, 2);
                objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, LongSerializer.INSTANCE, null);
                Object objColorUtilsCompanion7 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, StringSerializer.INSTANCE, null);
                Object objColorUtilsCompanion8 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 5, StringSerializer.INSTANCE, null);
                float fColorUtils = compositeDecoderFlutterError.ColorUtils(serialDescriptor, 6);
                boolean zIsEnabledMessage3 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 7);
                f.a aVar = f.b;
                Object objColorUtilsCompanion9 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 8, aVar, null);
                objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 9, aVar, null);
                objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 10, aVar, null);
                objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 11, aVar, null);
                objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 12, aVar, null);
                z = zIsEnabledMessage3;
                zIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 13);
                zIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 14);
                jWakelockPlusApi = jWakelockPlusApi2;
                f = fColorUtils;
                objColorUtilsCompanion2 = objColorUtilsCompanion9;
                str = strToggleMessageCompanion3;
                obj2 = objColorUtilsCompanion7;
                str2 = strToggleMessageCompanion2;
                obj = objColorUtilsCompanion8;
                i = 32767;
            } else {
                int i5 = 14;
                boolean z2 = true;
                int i6 = 0;
                boolean zIsEnabledMessage4 = false;
                boolean zIsEnabledMessage5 = false;
                boolean zIsEnabledMessage6 = false;
                Object objColorUtilsCompanion10 = null;
                objColorUtilsCompanion = null;
                Object objColorUtilsCompanion11 = null;
                Object objColorUtilsCompanion12 = null;
                Object objColorUtilsCompanion13 = null;
                objColorUtilsCompanion2 = null;
                String strToggleMessageCompanion4 = null;
                Object objColorUtilsCompanion14 = null;
                Object objColorUtilsCompanion15 = null;
                jWakelockPlusApi = 0;
                float fColorUtils2 = 0.0f;
                while (z2) {
                    int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    switch (iWakelockPlusApiCompanion) {
                        case -1:
                            z2 = false;
                            i5 = 14;
                            i2 = 11;
                            i3 = 10;
                            c2 = '\b';
                            break;
                        case 0:
                            i6 |= 1;
                            strToggleMessageCompanion = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 0);
                            i5 = 14;
                            i2 = 11;
                            i3 = 10;
                            i4 = 9;
                            c2 = '\b';
                            break;
                        case 1:
                            strToggleMessageCompanion4 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 1);
                            i6 |= 2;
                            i5 = 14;
                            i2 = 11;
                            i3 = 10;
                            i4 = 9;
                            c2 = '\b';
                            break;
                        case 2:
                            jWakelockPlusApi = compositeDecoderFlutterError.WakelockPlusApi(serialDescriptor, 2);
                            i6 |= 4;
                            i5 = 14;
                            i2 = 11;
                            i3 = 10;
                            i4 = 9;
                            c2 = '\b';
                            break;
                        case 3:
                            objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, LongSerializer.INSTANCE, objColorUtilsCompanion);
                            i6 |= 8;
                            i5 = 14;
                            i2 = 11;
                            i3 = 10;
                            i4 = 9;
                            c2 = '\b';
                            break;
                        case 4:
                            objColorUtilsCompanion15 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, StringSerializer.INSTANCE, objColorUtilsCompanion15);
                            i6 |= 16;
                            i5 = 14;
                            i2 = 11;
                            i3 = 10;
                            i4 = 9;
                            c2 = '\b';
                            break;
                        case 5:
                            objColorUtilsCompanion14 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 5, StringSerializer.INSTANCE, objColorUtilsCompanion14);
                            i6 |= 32;
                            i5 = 14;
                            i2 = 11;
                            i3 = 10;
                            c2 = '\b';
                            break;
                        case 6:
                            c = c2;
                            fColorUtils2 = compositeDecoderFlutterError.ColorUtils(serialDescriptor, 6);
                            i6 |= 64;
                            c2 = c;
                            i5 = 14;
                            i2 = 11;
                            break;
                        case 7:
                            zIsEnabledMessage4 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 7);
                            i6 |= 128;
                            c2 = c2;
                            i5 = 14;
                            i2 = 11;
                            break;
                        case 8:
                            c = '\b';
                            objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 8, f.b, objColorUtilsCompanion2);
                            i6 |= 256;
                            c2 = c;
                            i5 = 14;
                            i2 = 11;
                            break;
                        case 9:
                            objColorUtilsCompanion12 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, i4, f.b, objColorUtilsCompanion12);
                            i6 |= 512;
                            i5 = 14;
                            c2 = '\b';
                            break;
                        case 10:
                            objColorUtilsCompanion10 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, i3, f.b, objColorUtilsCompanion10);
                            i6 |= 1024;
                            i5 = 14;
                            c2 = '\b';
                            break;
                        case 11:
                            objColorUtilsCompanion11 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, i2, f.b, objColorUtilsCompanion11);
                            i6 |= 2048;
                            i5 = 14;
                            c2 = '\b';
                            break;
                        case 12:
                            objColorUtilsCompanion13 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 12, f.b, objColorUtilsCompanion13);
                            i6 |= 4096;
                            i5 = 14;
                            c2 = '\b';
                            break;
                        case 13:
                            zIsEnabledMessage5 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 13);
                            i6 |= 8192;
                            break;
                        case 14:
                            zIsEnabledMessage6 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, i5);
                            i6 |= 16384;
                            break;
                        default:
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                    }
                }
                obj = objColorUtilsCompanion14;
                objColorUtilsCompanion3 = objColorUtilsCompanion11;
                objColorUtilsCompanion4 = objColorUtilsCompanion12;
                str = strToggleMessageCompanion4;
                z = zIsEnabledMessage4;
                f = fColorUtils2;
                zIsEnabledMessage = zIsEnabledMessage5;
                zIsEnabledMessage2 = zIsEnabledMessage6;
                str2 = strToggleMessageCompanion;
                i = i6;
                objColorUtilsCompanion5 = objColorUtilsCompanion13;
                objColorUtilsCompanion6 = objColorUtilsCompanion10;
                obj2 = objColorUtilsCompanion15;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new e0(i, str2, str, jWakelockPlusApi, (Long) objColorUtilsCompanion, (String) obj2, (String) obj, f, z, (f) objColorUtilsCompanion2, (f) objColorUtilsCompanion4, (f) objColorUtilsCompanion6, (f) objColorUtilsCompanion3, (f) objColorUtilsCompanion5, zIsEnabledMessage, zIsEnabledMessage2, null);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            Long l;
            e0 e0Var = (e0) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(e0Var, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(e0Var, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            p0.a(e0Var, compositeEncoderFlutterError, serialDescriptor);
            compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, e0Var.a);
            compositeEncoderFlutterError.ColorUtils(serialDescriptor, 1, e0Var.b);
            compositeEncoderFlutterError.ColorUtils(serialDescriptor, 2, e0Var.c);
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || (l = e0Var.d) == null || l.longValue() != 0) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 3, LongSerializer.INSTANCE, e0Var.d);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || e0Var.e != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 4, StringSerializer.INSTANCE, e0Var.e);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || e0Var.f != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 5, StringSerializer.INSTANCE, e0Var.f);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !Intrinsics.areEqual((Object) Float.valueOf(e0Var.g), (Object) Float.valueOf(0.0f))) {
                compositeEncoderFlutterError.ColorUtilsCompanion(serialDescriptor, 6, e0Var.g);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !e0Var.h) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 7, e0Var.h);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || e0Var.i != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 8, f.b, e0Var.i);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || e0Var.j != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 9, f.b, e0Var.j);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || e0Var.k != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 10, f.b, e0Var.k);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || e0Var.l != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 11, f.b, e0Var.l);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || e0Var.m != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 12, f.b, e0Var.m);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !e0Var.n) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 13, e0Var.n);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || e0Var.f42o) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 14, e0Var.f42o);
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
        StringBuilder sb = new StringBuilder("StorylyCountDownLayer(title=");
        sb.append(this.a);
        sb.append(", theme=");
        sb.append(this.b);
        sb.append(", end=");
        sb.append(this.c);
        sb.append(", notificationEnd=");
        sb.append(this.d);
        sb.append(", notificationMessage=");
        sb.append((Object) this.e);
        sb.append(", outlink=");
        sb.append((Object) this.f);
        sb.append(", sdkScale=");
        sb.append(this.g);
        sb.append(", hasTitle=");
        sb.append(this.h);
        sb.append(", countDownTextFontColor=");
        sb.append(this.i);
        sb.append(", backgroundColor=");
        sb.append(this.j);
        sb.append(", textColor=");
        sb.append(this.k);
        sb.append(", toastBackgroundColor=");
        sb.append(this.l);
        sb.append(", countDownBorderColor=");
        sb.append(this.m);
        sb.append(", isBold=");
        sb.append(this.n);
        sb.append(", isItalic=");
        sb.append(this.f42o);
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Intrinsics.areEqual(this.a, e0Var.a) && Intrinsics.areEqual(this.b, e0Var.b) && this.c == e0Var.c && Intrinsics.areEqual(this.d, e0Var.d) && Intrinsics.areEqual(this.e, e0Var.e) && Intrinsics.areEqual(this.f, e0Var.f) && Intrinsics.areEqual((Object) Float.valueOf(this.g), (Object) Float.valueOf(e0Var.g)) && this.h == e0Var.h && Intrinsics.areEqual(this.i, e0Var.i) && Intrinsics.areEqual(this.j, e0Var.j) && Intrinsics.areEqual(this.k, e0Var.k) && Intrinsics.areEqual(this.l, e0Var.l) && Intrinsics.areEqual(this.m, e0Var.m) && this.n == e0Var.n && this.f42o == e0Var.f42o;
    }
}

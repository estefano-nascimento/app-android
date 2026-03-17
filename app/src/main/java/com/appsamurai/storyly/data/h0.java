package com.appsamurai.storyly.data;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.appsamurai.storyly.data.f;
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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class h0 {
    public final String a;
    public final f b;
    public final f c;
    public final Long d;
    public final String e;

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ h0(int i, @SerialName String str, @SerialName f fVar, @SerialName f fVar2, @SerialName Long l, @SerialName String str2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = fVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = fVar2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = l;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        f fVar = this.b;
        int i = fVar == null ? 0 : fVar.a;
        f fVar2 = this.c;
        int i2 = fVar2 == null ? 0 : fVar2.a;
        Long l = this.d;
        int iHashCode2 = l == null ? 0 : l.hashCode();
        String str2 = this.e;
        return (((((((iHashCode * 31) + i) * 31) + i2) * 31) + iHashCode2) * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public h0(String str, f fVar, f fVar2, Long l, String str2) {
        this.a = str;
        this.b = fVar;
        this.c = fVar2;
        this.d = l;
        this.e = str2;
    }

    public /* synthetic */ h0(String str, f fVar, f fVar2, Long l, String str2, int i) {
        this(null, null, null, null, null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyGroupBadgeStyle(text=");
        sb.append((Object) this.a);
        sb.append(", textColor=");
        sb.append(this.b);
        sb.append(", backgroundColor=");
        sb.append(this.c);
        sb.append(", endTime=");
        sb.append(this.d);
        sb.append(", template=");
        sb.append((Object) this.e);
        sb.append(')');
        return sb.toString();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<h0> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.StorylyGroupBadgeStyle", aVar, 5);
            pluginGeneratedSerialDescriptor.ColorUtils("t", true);
            pluginGeneratedSerialDescriptor.ColorUtils("t_c", true);
            pluginGeneratedSerialDescriptor.ColorUtils("bg_c", true);
            pluginGeneratedSerialDescriptor.ColorUtils("e_t", true);
            pluginGeneratedSerialDescriptor.ColorUtils(MessagingConstants.ContentCard.UIKeys.TEMPLATE, true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializerFlutterError = BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE);
            f.a aVar = f.b;
            return new KSerializer[]{kSerializerFlutterError, BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(LongSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE)};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Object objColorUtilsCompanion;
            int i;
            Object objColorUtilsCompanion2;
            Object objColorUtilsCompanion3;
            Object objColorUtilsCompanion4;
            Object objColorUtilsCompanion5;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            Object objColorUtilsCompanion6 = null;
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, StringSerializer.INSTANCE, null);
                f.a aVar = f.b;
                Object objColorUtilsCompanion7 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, aVar, null);
                objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, aVar, null);
                objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, LongSerializer.INSTANCE, null);
                objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, StringSerializer.INSTANCE, null);
                objColorUtilsCompanion = objColorUtilsCompanion7;
                i = 31;
            } else {
                int i2 = 0;
                boolean z = true;
                objColorUtilsCompanion = null;
                Object objColorUtilsCompanion8 = null;
                Object objColorUtilsCompanion9 = null;
                Object objColorUtilsCompanion10 = null;
                while (z) {
                    int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    if (iWakelockPlusApiCompanion == -1) {
                        z = false;
                    } else if (iWakelockPlusApiCompanion == 0) {
                        objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, StringSerializer.INSTANCE, objColorUtilsCompanion6);
                        i2 |= 1;
                    } else if (iWakelockPlusApiCompanion == 1) {
                        objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, f.b, objColorUtilsCompanion);
                        i2 |= 2;
                    } else if (iWakelockPlusApiCompanion == 2) {
                        objColorUtilsCompanion8 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, f.b, objColorUtilsCompanion8);
                        i2 |= 4;
                    } else if (iWakelockPlusApiCompanion == 3) {
                        objColorUtilsCompanion9 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, LongSerializer.INSTANCE, objColorUtilsCompanion9);
                        i2 |= 8;
                    } else {
                        if (iWakelockPlusApiCompanion != 4) {
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                        }
                        objColorUtilsCompanion10 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, StringSerializer.INSTANCE, objColorUtilsCompanion10);
                        i2 |= 16;
                    }
                }
                i = i2;
                objColorUtilsCompanion2 = objColorUtilsCompanion6;
                objColorUtilsCompanion3 = objColorUtilsCompanion8;
                objColorUtilsCompanion4 = objColorUtilsCompanion9;
                objColorUtilsCompanion5 = objColorUtilsCompanion10;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new h0(i, (String) objColorUtilsCompanion2, (f) objColorUtilsCompanion, (f) objColorUtilsCompanion3, (Long) objColorUtilsCompanion4, (String) objColorUtilsCompanion5);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            h0 h0Var = (h0) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(h0Var, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(h0Var, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || h0Var.a != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, StringSerializer.INSTANCE, h0Var.a);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || h0Var.b != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 1, f.b, h0Var.b);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || h0Var.c != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 2, f.b, h0Var.c);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || h0Var.d != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 3, LongSerializer.INSTANCE, h0Var.d);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || h0Var.e != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 4, StringSerializer.INSTANCE, h0Var.e);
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
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Intrinsics.areEqual(this.a, h0Var.a) && Intrinsics.areEqual(this.b, h0Var.b) && Intrinsics.areEqual(this.c, h0Var.c) && Intrinsics.areEqual(this.d, h0Var.d) && Intrinsics.areEqual(this.e, h0Var.e);
    }

    public h0() {
        this((String) null, (f) null, (f) null, (Long) null, (String) null, 31);
    }
}

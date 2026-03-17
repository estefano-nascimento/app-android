package com.appsamurai.storyly.data;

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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class l {
    public String a;
    public String b;
    public Integer c;
    public String d;

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ l(int i, @SerialName String str, @SerialName String str2, @SerialName Integer num, @SerialName String str3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
    }

    public l(String str, String str2, Integer num, String str3) {
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = str3;
    }

    public /* synthetic */ l(String str, String str2, Integer num, String str3, int i) {
        this(null, null, null, null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FallbackProductVariant(name=");
        sb.append((Object) this.a);
        sb.append(", value=");
        sb.append((Object) this.b);
        sb.append(", order=");
        sb.append(this.c);
        sb.append(", key=");
        sb.append((Object) this.d);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.b;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        Integer num = this.c;
        int iHashCode3 = num == null ? 0 : num.hashCode();
        String str3 = this.d;
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (str3 != null ? str3.hashCode() : 0);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<l> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.FallbackProductVariant", aVar, 4);
            pluginGeneratedSerialDescriptor.ColorUtils("n", true);
            pluginGeneratedSerialDescriptor.ColorUtils("v", true);
            pluginGeneratedSerialDescriptor.ColorUtils("o", true);
            pluginGeneratedSerialDescriptor.ColorUtils("k", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(IntSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE)};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Object objColorUtilsCompanion;
            Object objColorUtilsCompanion2;
            Object objColorUtilsCompanion3;
            int i;
            Object objColorUtilsCompanion4;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            Object objColorUtilsCompanion5 = null;
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, StringSerializer.INSTANCE, null);
                objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, StringSerializer.INSTANCE, null);
                objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, IntSerializer.INSTANCE, null);
                objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, StringSerializer.INSTANCE, null);
                i = 15;
            } else {
                int i2 = 0;
                boolean z = true;
                Object objColorUtilsCompanion6 = null;
                Object objColorUtilsCompanion7 = null;
                Object objColorUtilsCompanion8 = null;
                while (z) {
                    int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    if (iWakelockPlusApiCompanion == -1) {
                        z = false;
                    } else if (iWakelockPlusApiCompanion == 0) {
                        objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, StringSerializer.INSTANCE, objColorUtilsCompanion5);
                        i2 |= 1;
                    } else if (iWakelockPlusApiCompanion == 1) {
                        objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, StringSerializer.INSTANCE, objColorUtilsCompanion6);
                        i2 |= 2;
                    } else if (iWakelockPlusApiCompanion == 2) {
                        objColorUtilsCompanion7 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, IntSerializer.INSTANCE, objColorUtilsCompanion7);
                        i2 |= 4;
                    } else {
                        if (iWakelockPlusApiCompanion != 3) {
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                        }
                        objColorUtilsCompanion8 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, StringSerializer.INSTANCE, objColorUtilsCompanion8);
                        i2 |= 8;
                    }
                }
                objColorUtilsCompanion = objColorUtilsCompanion6;
                objColorUtilsCompanion2 = objColorUtilsCompanion7;
                objColorUtilsCompanion3 = objColorUtilsCompanion8;
                Object obj = objColorUtilsCompanion5;
                i = i2;
                objColorUtilsCompanion4 = obj;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new l(i, (String) objColorUtilsCompanion4, (String) objColorUtilsCompanion, (Integer) objColorUtilsCompanion2, (String) objColorUtilsCompanion3);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            l lVar = (l) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(lVar, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(lVar, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || lVar.a != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, StringSerializer.INSTANCE, lVar.a);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || lVar.b != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 1, StringSerializer.INSTANCE, lVar.b);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || lVar.c != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 2, IntSerializer.INSTANCE, lVar.c);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || lVar.d != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 3, StringSerializer.INSTANCE, lVar.d);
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
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.areEqual(this.a, lVar.a) && Intrinsics.areEqual(this.b, lVar.b) && Intrinsics.areEqual(this.c, lVar.c) && Intrinsics.areEqual(this.d, lVar.d);
    }

    public l() {
        this((String) null, (String) null, (Integer) null, (String) null, 15);
    }
}

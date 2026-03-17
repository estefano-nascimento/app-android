package com.appsamurai.storyly.data.managers.processing;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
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
public final class b {
    public final String a;
    public final Long b;
    public final String c;
    public final String d;

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ b(int i, String str, Long l, String str2, String str3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l;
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
    }

    public b(String str, Long l, String str2, String str3) {
        this.a = str;
        this.b = l;
        this.c = str2;
        this.d = str3;
    }

    public /* synthetic */ b(String str, Long l, String str2, String str3, int i) {
        this(null, null, null, null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InternalMetaData(eTag=");
        sb.append((Object) this.a);
        sb.append(", cacheEndTs=");
        sb.append(this.b);
        sb.append(", cacheHash=");
        sb.append((Object) this.c);
        sb.append(", sdkVersion=");
        sb.append((Object) this.d);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        Long l = this.b;
        int iHashCode2 = l == null ? 0 : l.hashCode();
        String str2 = this.c;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.d;
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (str3 != null ? str3.hashCode() : 0);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<b> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.managers.processing.InternalMetaData", aVar, 4);
            pluginGeneratedSerialDescriptor.ColorUtils("eTag", true);
            pluginGeneratedSerialDescriptor.ColorUtils("cacheEndTs", true);
            pluginGeneratedSerialDescriptor.ColorUtils("cacheHash", true);
            pluginGeneratedSerialDescriptor.ColorUtils("sdkVersion", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(LongSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE)};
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
                objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, LongSerializer.INSTANCE, null);
                objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, StringSerializer.INSTANCE, null);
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
                        objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, LongSerializer.INSTANCE, objColorUtilsCompanion6);
                        i2 |= 2;
                    } else if (iWakelockPlusApiCompanion == 2) {
                        objColorUtilsCompanion7 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, StringSerializer.INSTANCE, objColorUtilsCompanion7);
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
            return new b(i, (String) objColorUtilsCompanion4, (Long) objColorUtilsCompanion, (String) objColorUtilsCompanion2, (String) objColorUtilsCompanion3);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            b bVar = (b) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(bVar, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(bVar, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || bVar.a != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, StringSerializer.INSTANCE, bVar.a);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || bVar.b != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 1, LongSerializer.INSTANCE, bVar.b);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || bVar.c != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 2, StringSerializer.INSTANCE, bVar.c);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || bVar.d != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 3, StringSerializer.INSTANCE, bVar.d);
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
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.a, bVar.a) && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c) && Intrinsics.areEqual(this.d, bVar.d);
    }

    public b() {
        this((String) null, (Long) null, (String) null, (String) null, 15);
    }
}

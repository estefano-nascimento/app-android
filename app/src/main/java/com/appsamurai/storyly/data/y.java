package com.appsamurai.storyly.data;

import com.google.firebase.analytics.FirebaseAnalytics;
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
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class y {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final List<String> e;

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ y(int i, @SerialName String str, @SerialName String str2, @SerialName String str3, @SerialName String str4, @SerialName List list) {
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
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = list;
        }
    }

    public y(String str, String str2, String str3, String str4, List<String> list) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = list;
    }

    public /* synthetic */ y(String str, String str2, String str3, String str4, List list, int i) {
        this(null, null, null, null, null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StaticProduct(title=");
        sb.append((Object) this.a);
        sb.append(", price=");
        sb.append((Object) this.b);
        sb.append(", salesPrice=");
        sb.append((Object) this.c);
        sb.append(", url=");
        sb.append((Object) this.d);
        sb.append(", imageUrls=");
        sb.append(this.e);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.b;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.c;
        int iHashCode3 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.d;
        int iHashCode4 = str4 == null ? 0 : str4.hashCode();
        List<String> list = this.e;
        return (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + (list != null ? list.hashCode() : 0);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<y> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.StaticProduct", aVar, 5);
            pluginGeneratedSerialDescriptor.ColorUtils("title", true);
            pluginGeneratedSerialDescriptor.ColorUtils(FirebaseAnalytics.Param.PRICE, true);
            pluginGeneratedSerialDescriptor.ColorUtils("sales_price", true);
            pluginGeneratedSerialDescriptor.ColorUtils("url", true);
            pluginGeneratedSerialDescriptor.ColorUtils("image_urls", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(new ArrayListSerializer(StringSerializer.INSTANCE))};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Object objColorUtilsCompanion;
            Object objColorUtilsCompanion2;
            Object objColorUtilsCompanion3;
            Object objColorUtilsCompanion4;
            int i;
            Object objColorUtilsCompanion5;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            Object objColorUtilsCompanion6 = null;
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, StringSerializer.INSTANCE, null);
                objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, StringSerializer.INSTANCE, null);
                objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, StringSerializer.INSTANCE, null);
                objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, StringSerializer.INSTANCE, null);
                objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, new ArrayListSerializer(StringSerializer.INSTANCE), null);
                i = 31;
            } else {
                int i2 = 0;
                boolean z = true;
                Object objColorUtilsCompanion7 = null;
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
                        objColorUtilsCompanion7 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, StringSerializer.INSTANCE, objColorUtilsCompanion7);
                        i2 |= 2;
                    } else if (iWakelockPlusApiCompanion == 2) {
                        objColorUtilsCompanion8 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, StringSerializer.INSTANCE, objColorUtilsCompanion8);
                        i2 |= 4;
                    } else if (iWakelockPlusApiCompanion == 3) {
                        objColorUtilsCompanion9 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, StringSerializer.INSTANCE, objColorUtilsCompanion9);
                        i2 |= 8;
                    } else {
                        if (iWakelockPlusApiCompanion != 4) {
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                        }
                        objColorUtilsCompanion10 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, new ArrayListSerializer(StringSerializer.INSTANCE), objColorUtilsCompanion10);
                        i2 |= 16;
                    }
                }
                objColorUtilsCompanion = objColorUtilsCompanion7;
                objColorUtilsCompanion2 = objColorUtilsCompanion8;
                objColorUtilsCompanion3 = objColorUtilsCompanion9;
                objColorUtilsCompanion4 = objColorUtilsCompanion10;
                Object obj = objColorUtilsCompanion6;
                i = i2;
                objColorUtilsCompanion5 = obj;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new y(i, (String) objColorUtilsCompanion5, (String) objColorUtilsCompanion, (String) objColorUtilsCompanion2, (String) objColorUtilsCompanion3, (List) objColorUtilsCompanion4);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            y yVar = (y) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(yVar, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(yVar, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || yVar.a != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, StringSerializer.INSTANCE, yVar.a);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || yVar.b != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 1, StringSerializer.INSTANCE, yVar.b);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || yVar.c != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 2, StringSerializer.INSTANCE, yVar.c);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || yVar.d != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 3, StringSerializer.INSTANCE, yVar.d);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || yVar.e != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 4, new ArrayListSerializer(StringSerializer.INSTANCE), yVar.e);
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
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Intrinsics.areEqual(this.a, yVar.a) && Intrinsics.areEqual(this.b, yVar.b) && Intrinsics.areEqual(this.c, yVar.c) && Intrinsics.areEqual(this.d, yVar.d) && Intrinsics.areEqual(this.e, yVar.e);
    }

    public y() {
        this((String) null, (String) null, (String) null, (String) null, (List) null, 31);
    }
}

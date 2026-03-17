package com.appsamurai.storyly.util.font;

import android.graphics.Typeface;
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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class g {
    public final String a;
    public final String b;
    public Typeface c;

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ g(int i, @SerialName String str, @SerialName String str2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = "https://fonts.gstatic.com/s/inter/v13/UcCO3FwrK3iLTeHuS_fvQtMwCp50KnMw2boKoduKmMEVuLyfMZhrib2Bg-4.ttf";
        } else {
            this.b = str2;
        }
        this.c = null;
    }

    public g(String str, String str2, Typeface typeface) {
        Intrinsics.checkNotNullParameter(str2, "");
        this.a = str;
        this.b = str2;
        this.c = typeface;
    }

    public /* synthetic */ g(String str, String str2, Typeface typeface, int i) {
        this((String) null, (i & 2) != 0 ? "https://fonts.gstatic.com/s/inter/v13/UcCO3FwrK3iLTeHuS_fvQtMwCp50KnMw2boKoduKmMEVuLyfMZhrib2Bg-4.ttf" : null, (i & 4) != 0 ? null : typeface);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("STRFont(name=");
        sb.append((Object) this.a);
        sb.append(", url=");
        sb.append(this.b);
        sb.append(", typeface=");
        sb.append(this.c);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        int iHashCode2 = this.b.hashCode();
        Typeface typeface = this.c;
        return (((iHashCode * 31) + iHashCode2) * 31) + (typeface != null ? typeface.hashCode() : 0);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<g> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.util.font.STRFont", aVar, 2);
            pluginGeneratedSerialDescriptor.ColorUtils("name", true);
            pluginGeneratedSerialDescriptor.ColorUtils("url", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), StringSerializer.INSTANCE};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            int i;
            String strToggleMessageCompanion;
            Object objColorUtilsCompanion;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            String strToggleMessageCompanion2 = null;
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, StringSerializer.INSTANCE, null);
                strToggleMessageCompanion = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 1);
                i = 3;
            } else {
                int i2 = 0;
                boolean z = true;
                Object objColorUtilsCompanion2 = null;
                while (z) {
                    int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    if (iWakelockPlusApiCompanion == -1) {
                        z = false;
                    } else if (iWakelockPlusApiCompanion == 0) {
                        objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, StringSerializer.INSTANCE, objColorUtilsCompanion2);
                        i2 |= 1;
                    } else {
                        if (iWakelockPlusApiCompanion != 1) {
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                        }
                        strToggleMessageCompanion2 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 1);
                        i2 |= 2;
                    }
                }
                i = i2;
                strToggleMessageCompanion = strToggleMessageCompanion2;
                objColorUtilsCompanion = objColorUtilsCompanion2;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new g(i, (String) objColorUtilsCompanion, strToggleMessageCompanion);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            g gVar = (g) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(gVar, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(gVar, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || gVar.a != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, StringSerializer.INSTANCE, gVar.a);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || !Intrinsics.areEqual(gVar.b, "https://fonts.gstatic.com/s/inter/v13/UcCO3FwrK3iLTeHuS_fvQtMwCp50KnMw2boKoduKmMEVuLyfMZhrib2Bg-4.ttf")) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 1, gVar.b);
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
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.areEqual(this.a, gVar.a) && Intrinsics.areEqual(this.b, gVar.b) && Intrinsics.areEqual(this.c, gVar.c);
    }

    public g() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 7);
    }
}

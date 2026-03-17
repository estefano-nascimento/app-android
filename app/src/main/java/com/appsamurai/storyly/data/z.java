package com.appsamurai.storyly.data;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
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
public final class z {
    public String a;
    public String b;
    public String c;
    public q d;
    public String e;
    public boolean f;

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ z(int i, @SerialName String str, @SerialName String str2, @SerialName String str3, @SerialName q qVar, @SerialName String str4, boolean z) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.IsEnabledMessageCompanion(i, 31, a.a.getIsEnabledMessageCompanion());
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = qVar;
        this.e = str4;
        if ((i & 32) == 0) {
            this.f = false;
        } else {
            this.f = z;
        }
    }

    public z(String str, String str2, String str3, q qVar, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(qVar, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = qVar;
        this.e = str4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StoryCondition(groupId=");
        sb.append(this.a);
        sb.append(", storyId=");
        sb.append(this.b);
        sb.append(", interactiveId=");
        sb.append(this.c);
        sb.append(", rule=");
        sb.append(this.d);
        sb.append(", interactiveType=");
        sb.append(this.e);
        sb.append(')');
        return sb.toString();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<z> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.StoryCondition", aVar, 6);
            pluginGeneratedSerialDescriptor.ColorUtils("g", false);
            pluginGeneratedSerialDescriptor.ColorUtils("s", false);
            pluginGeneratedSerialDescriptor.ColorUtils("i", false);
            pluginGeneratedSerialDescriptor.ColorUtils("r", false);
            pluginGeneratedSerialDescriptor.ColorUtils("t", false);
            pluginGeneratedSerialDescriptor.ColorUtils("isSatisfied", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            return new KSerializer[]{stringSerializer, stringSerializer, stringSerializer, q.c, StringSerializer.INSTANCE, BooleanSerializer.INSTANCE};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            String strToggleMessageCompanion;
            boolean zIsEnabledMessage;
            String str;
            Object objIsEnabledMessage;
            int i;
            String str2;
            String str3;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                String strToggleMessageCompanion2 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 0);
                String strToggleMessageCompanion3 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 1);
                String strToggleMessageCompanion4 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 2);
                objIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 3, q.c, null);
                String strToggleMessageCompanion5 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 4);
                str3 = strToggleMessageCompanion2;
                zIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 5);
                str = strToggleMessageCompanion5;
                strToggleMessageCompanion = strToggleMessageCompanion4;
                str2 = strToggleMessageCompanion3;
                i = 63;
            } else {
                boolean z = true;
                boolean zIsEnabledMessage2 = false;
                String strToggleMessageCompanion6 = null;
                String strToggleMessageCompanion7 = null;
                String strToggleMessageCompanion8 = null;
                strToggleMessageCompanion = null;
                Object objIsEnabledMessage2 = null;
                int i2 = 0;
                while (z) {
                    int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    switch (iWakelockPlusApiCompanion) {
                        case -1:
                            z = false;
                            continue;
                        case 0:
                            strToggleMessageCompanion8 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 0);
                            i2 |= 1;
                            continue;
                        case 1:
                            strToggleMessageCompanion7 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 1);
                            i2 |= 2;
                            break;
                        case 2:
                            strToggleMessageCompanion = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 2);
                            i2 |= 4;
                            break;
                        case 3:
                            objIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 3, q.c, objIsEnabledMessage2);
                            i2 |= 8;
                            break;
                        case 4:
                            strToggleMessageCompanion6 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 4);
                            i2 |= 16;
                            break;
                        case 5:
                            zIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 5);
                            i2 |= 32;
                            break;
                        default:
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                    }
                }
                zIsEnabledMessage = zIsEnabledMessage2;
                str = strToggleMessageCompanion6;
                objIsEnabledMessage = objIsEnabledMessage2;
                i = i2;
                String str4 = strToggleMessageCompanion8;
                str2 = strToggleMessageCompanion7;
                str3 = str4;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new z(i, str3, str2, strToggleMessageCompanion, (q) objIsEnabledMessage, str, zIsEnabledMessage);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            z zVar = (z) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(zVar, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(zVar, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, zVar.a);
            compositeEncoderFlutterError.ColorUtils(serialDescriptor, 1, zVar.b);
            compositeEncoderFlutterError.ColorUtils(serialDescriptor, 2, zVar.c);
            compositeEncoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, q.c, zVar.d);
            compositeEncoderFlutterError.ColorUtils(serialDescriptor, 4, zVar.e);
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || zVar.f) {
                compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor, 5, zVar.f);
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

    public final int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Intrinsics.areEqual(this.a, zVar.a) && Intrinsics.areEqual(this.b, zVar.b) && Intrinsics.areEqual(this.c, zVar.c) && Intrinsics.areEqual(this.d, zVar.d) && Intrinsics.areEqual(this.e, zVar.e);
    }
}

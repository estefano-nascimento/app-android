package com.appsamurai.storyly.data;

import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryComponentType;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class f1 extends p0 {
    public final v a;
    public final t b;
    public String c;
    public String d;
    public final b e;

    @Serializable(FlutterError = a.class)
    public enum b {
        Short("short"),
        Long("long"),
        Live("live");

        public static final a b = new a();
        public static final SerialDescriptor c = SerialDescriptorsKt.ColorUtils("StoryGroupType", PrimitiveKind.STRING.INSTANCE);
        public final String a;

        /* JADX INFO: loaded from: classes4.dex */
        public static final class a implements KSerializer<b> {
            @Override // kotlinx.serialization.DeserializationStrategy
            public final Object deserialize(Decoder decoder) {
                Intrinsics.checkNotNullParameter(decoder, "");
                String strWakelockPlusApiCompanionExternalSyntheticLambda0 = decoder.WakelockPlusApiCompanionExternalSyntheticLambda0();
                b bVar = b.Long;
                if (Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, "long")) {
                    return bVar;
                }
                return !Intrinsics.areEqual(strWakelockPlusApiCompanionExternalSyntheticLambda0, "live") ? b.Short : b.Live;
            }

            @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
            /* JADX INFO: renamed from: getDescriptor */
            public final SerialDescriptor getIsEnabledMessageCompanion() {
                return b.c;
            }

            @Override // kotlinx.serialization.SerializationStrategy
            public final void serialize(Encoder encoder, Object obj) {
                b bVar = (b) obj;
                Intrinsics.checkNotNullParameter(encoder, "");
                Intrinsics.checkNotNullParameter(bVar, "");
                encoder.FlutterError(bVar.a);
            }
        }

        b(String str) {
            this.a = str;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ f1(int i, @SerialName v vVar, @SerialName t tVar, @SerialName String str, @SerialName String str2, @SerialName b bVar, SerializationConstructorMarker serializationConstructorMarker) {
        super(i);
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = vVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = tVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = b.Short;
        } else {
            this.e = bVar;
        }
    }

    @Override // com.appsamurai.storyly.data.p0
    public final StoryComponent a(q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        return new StoryComponent(q0Var.i, StoryComponentType.Video, q0Var.f50o);
    }

    public /* synthetic */ f1(v vVar, t tVar, String str, String str2, b bVar, int i) {
        this(null, null, null, null, (i & 16) != 0 ? b.Short : null);
    }

    public f1(v vVar, t tVar, String str, String str2, b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "");
        this.a = vVar;
        this.b = tVar;
        this.c = str;
        this.d = str2;
        this.e = bVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyVideoLayer(sizing=");
        sb.append(this.a);
        sb.append(", position=");
        sb.append(this.b);
        sb.append(", videoUrl=");
        sb.append((Object) this.c);
        sb.append(", thumbnailUrl=");
        sb.append((Object) this.d);
        sb.append(", videoType=");
        sb.append(this.e);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        v vVar = this.a;
        int iHashCode = vVar == null ? 0 : vVar.hashCode();
        t tVar = this.b;
        int iHashCode2 = tVar == null ? 0 : tVar.hashCode();
        String str = this.c;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        String str2 = this.d;
        return (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (str2 != null ? str2.hashCode() : 0)) * 31) + this.e.hashCode();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<f1> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.StorylyVideoLayer", aVar, 5);
            pluginGeneratedSerialDescriptor.ColorUtils("sizing", true);
            pluginGeneratedSerialDescriptor.ColorUtils("position", true);
            pluginGeneratedSerialDescriptor.ColorUtils("video_url", true);
            pluginGeneratedSerialDescriptor.ColorUtils("thumbnail_url", true);
            pluginGeneratedSerialDescriptor.ColorUtils("video_type", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{BuiltinSerializersKt.FlutterError(v.b), BuiltinSerializersKt.FlutterError(t.b), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE), b.b};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Object objColorUtilsCompanion;
            Object objColorUtilsCompanion2;
            Object objColorUtilsCompanion3;
            Object objIsEnabledMessage;
            int i;
            Object objColorUtilsCompanion4;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            Object objColorUtilsCompanion5 = null;
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, v.b, null);
                objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, t.b, null);
                objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, StringSerializer.INSTANCE, null);
                objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, StringSerializer.INSTANCE, null);
                objIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 4, b.b, null);
                i = 31;
            } else {
                int i2 = 0;
                boolean z = true;
                Object objColorUtilsCompanion6 = null;
                Object objColorUtilsCompanion7 = null;
                Object objColorUtilsCompanion8 = null;
                Object objIsEnabledMessage2 = null;
                while (z) {
                    int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    if (iWakelockPlusApiCompanion == -1) {
                        z = false;
                    } else if (iWakelockPlusApiCompanion == 0) {
                        objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, v.b, objColorUtilsCompanion5);
                        i2 |= 1;
                    } else if (iWakelockPlusApiCompanion == 1) {
                        objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, t.b, objColorUtilsCompanion6);
                        i2 |= 2;
                    } else if (iWakelockPlusApiCompanion == 2) {
                        objColorUtilsCompanion7 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, StringSerializer.INSTANCE, objColorUtilsCompanion7);
                        i2 |= 4;
                    } else if (iWakelockPlusApiCompanion == 3) {
                        objColorUtilsCompanion8 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, StringSerializer.INSTANCE, objColorUtilsCompanion8);
                        i2 |= 8;
                    } else {
                        if (iWakelockPlusApiCompanion != 4) {
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                        }
                        objIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 4, b.b, objIsEnabledMessage2);
                        i2 |= 16;
                    }
                }
                objColorUtilsCompanion = objColorUtilsCompanion6;
                objColorUtilsCompanion2 = objColorUtilsCompanion7;
                objColorUtilsCompanion3 = objColorUtilsCompanion8;
                objIsEnabledMessage = objIsEnabledMessage2;
                Object obj = objColorUtilsCompanion5;
                i = i2;
                objColorUtilsCompanion4 = obj;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new f1(i, (v) objColorUtilsCompanion4, (t) objColorUtilsCompanion, (String) objColorUtilsCompanion2, (String) objColorUtilsCompanion3, (b) objIsEnabledMessage, null);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            f1 f1Var = (f1) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(f1Var, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(f1Var, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            p0.a(f1Var, compositeEncoderFlutterError, serialDescriptor);
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || f1Var.a != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, v.b, f1Var.a);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || f1Var.b != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 1, t.b, f1Var.b);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || f1Var.c != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 2, StringSerializer.INSTANCE, f1Var.c);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || f1Var.d != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 3, StringSerializer.INSTANCE, f1Var.d);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || f1Var.e != b.Short) {
                compositeEncoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, b.b, f1Var.e);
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
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        return this.a == f1Var.a && this.b == f1Var.b && Intrinsics.areEqual(this.c, f1Var.c) && Intrinsics.areEqual(this.d, f1Var.d) && this.e == f1Var.e;
    }

    public f1() {
        this(null, null, null, null, null, 31);
    }
}

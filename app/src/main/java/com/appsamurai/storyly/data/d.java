package com.appsamurai.storyly.data;

import com.appsamurai.storyly.data.o;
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
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class d {
    public final List<o> a;
    public final List<o> b;
    public final List<Float> c;
    public final Long d;
    public final b e;
    public final c f;
    public final String g;

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ d(int i, @SerialName List list, @SerialName List list2, @SerialName List list3, @SerialName Long l, @SerialName b bVar, @SerialName c cVar, @SerialName String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = list3;
        }
        if ((i & 8) == 0) {
            this.d = 600L;
        } else {
            this.d = l;
        }
        if ((i & 16) == 0) {
            this.e = b.Box;
        } else {
            this.e = bVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = cVar;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str;
        }
    }

    public d(List<o> list, List<o> list2, List<Float> list3, Long l, b bVar, c cVar, String str) {
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = l;
        this.e = bVar;
        this.f = cVar;
        this.g = str;
    }

    public /* synthetic */ d(List list, List list2, List list3, Long l, b bVar, c cVar, String str, int i) {
        this(null, null, null, (i & 8) != 0 ? 600L : null, (i & 16) != 0 ? b.Box : null, null, null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimationScheme(enterKeyFrames=");
        sb.append(this.a);
        sb.append(", exitKeyFrames=");
        sb.append(this.b);
        sb.append(", cubicBezier=");
        sb.append(this.c);
        sb.append(", duration=");
        sb.append(this.d);
        sb.append(", animatedBy=");
        sb.append(this.e);
        sb.append(", direction=");
        sb.append(this.f);
        sb.append(", name=");
        sb.append((Object) this.g);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        List<o> list = this.a;
        int iHashCode = list == null ? 0 : list.hashCode();
        List<o> list2 = this.b;
        int iHashCode2 = list2 == null ? 0 : list2.hashCode();
        List<Float> list3 = this.c;
        int iHashCode3 = list3 == null ? 0 : list3.hashCode();
        Long l = this.d;
        int iHashCode4 = l == null ? 0 : l.hashCode();
        b bVar = this.e;
        int iHashCode5 = bVar == null ? 0 : bVar.hashCode();
        c cVar = this.f;
        int iHashCode6 = cVar == null ? 0 : cVar.hashCode();
        String str = this.g;
        return (((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + (str != null ? str.hashCode() : 0);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<d> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.AnimationScheme", aVar, 7);
            pluginGeneratedSerialDescriptor.ColorUtils("en", true);
            pluginGeneratedSerialDescriptor.ColorUtils("ex", true);
            pluginGeneratedSerialDescriptor.ColorUtils("ea", true);
            pluginGeneratedSerialDescriptor.ColorUtils("du", true);
            pluginGeneratedSerialDescriptor.ColorUtils("by", true);
            pluginGeneratedSerialDescriptor.ColorUtils("dir", true);
            pluginGeneratedSerialDescriptor.ColorUtils("n", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            o.a aVar = o.a.a;
            return new KSerializer[]{BuiltinSerializersKt.FlutterError(new ArrayListSerializer(aVar)), BuiltinSerializersKt.FlutterError(new ArrayListSerializer(aVar)), BuiltinSerializersKt.FlutterError(new ArrayListSerializer(FloatSerializer.INSTANCE)), BuiltinSerializersKt.FlutterError(LongSerializer.INSTANCE), BuiltinSerializersKt.FlutterError(b.b), BuiltinSerializersKt.FlutterError(c.b), BuiltinSerializersKt.FlutterError(StringSerializer.INSTANCE)};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Object objColorUtilsCompanion;
            Object objColorUtilsCompanion2;
            Object objColorUtilsCompanion3;
            Object objColorUtilsCompanion4;
            Object objColorUtilsCompanion5;
            Object objColorUtilsCompanion6;
            int i;
            Object objColorUtilsCompanion7;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            int i2 = 6;
            int i3 = 5;
            Object objColorUtilsCompanion8 = null;
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                o.a aVar = o.a.a;
                objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, new ArrayListSerializer(aVar), null);
                objColorUtilsCompanion7 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, new ArrayListSerializer(aVar), null);
                objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, new ArrayListSerializer(FloatSerializer.INSTANCE), null);
                objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, LongSerializer.INSTANCE, null);
                objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, b.b, null);
                objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 5, c.b, null);
                objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 6, StringSerializer.INSTANCE, null);
                i = 127;
            } else {
                int i4 = 0;
                boolean z = true;
                Object objColorUtilsCompanion9 = null;
                Object objColorUtilsCompanion10 = null;
                Object objColorUtilsCompanion11 = null;
                Object objColorUtilsCompanion12 = null;
                Object objColorUtilsCompanion13 = null;
                Object objColorUtilsCompanion14 = null;
                while (z) {
                    int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    switch (iWakelockPlusApiCompanion) {
                        case -1:
                            z = false;
                            i3 = 5;
                            break;
                        case 0:
                            objColorUtilsCompanion11 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, new ArrayListSerializer(o.a.a), objColorUtilsCompanion11);
                            i4 |= 1;
                            i2 = 6;
                            i3 = 5;
                            break;
                        case 1:
                            objColorUtilsCompanion10 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, new ArrayListSerializer(o.a.a), objColorUtilsCompanion10);
                            i4 |= 2;
                            i2 = 6;
                            break;
                        case 2:
                            objColorUtilsCompanion8 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, new ArrayListSerializer(FloatSerializer.INSTANCE), objColorUtilsCompanion8);
                            i4 |= 4;
                            i2 = 6;
                            break;
                        case 3:
                            objColorUtilsCompanion12 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, LongSerializer.INSTANCE, objColorUtilsCompanion12);
                            i4 |= 8;
                            break;
                        case 4:
                            objColorUtilsCompanion13 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 4, b.b, objColorUtilsCompanion13);
                            i4 |= 16;
                            break;
                        case 5:
                            objColorUtilsCompanion14 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, i3, c.b, objColorUtilsCompanion14);
                            i4 |= 32;
                            break;
                        case 6:
                            objColorUtilsCompanion9 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, i2, StringSerializer.INSTANCE, objColorUtilsCompanion9);
                            i4 |= 64;
                            break;
                        default:
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                    }
                }
                objColorUtilsCompanion = objColorUtilsCompanion9;
                objColorUtilsCompanion2 = objColorUtilsCompanion8;
                objColorUtilsCompanion3 = objColorUtilsCompanion11;
                objColorUtilsCompanion4 = objColorUtilsCompanion12;
                objColorUtilsCompanion5 = objColorUtilsCompanion13;
                objColorUtilsCompanion6 = objColorUtilsCompanion14;
                i = i4;
                objColorUtilsCompanion7 = objColorUtilsCompanion10;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new d(i, (List) objColorUtilsCompanion3, (List) objColorUtilsCompanion7, (List) objColorUtilsCompanion2, (Long) objColorUtilsCompanion4, (b) objColorUtilsCompanion5, (c) objColorUtilsCompanion6, (String) objColorUtilsCompanion);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            Long l;
            d dVar = (d) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(dVar, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            Intrinsics.checkNotNullParameter(dVar, "");
            Intrinsics.checkNotNullParameter(compositeEncoderFlutterError, "");
            Intrinsics.checkNotNullParameter(serialDescriptor, "");
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || dVar.a != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 0, new ArrayListSerializer(o.a.a), dVar.a);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || dVar.b != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 1, new ArrayListSerializer(o.a.a), dVar.b);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || dVar.c != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 2, new ArrayListSerializer(FloatSerializer.INSTANCE), dVar.c);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || (l = dVar.d) == null || l.longValue() != 600) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 3, LongSerializer.INSTANCE, dVar.d);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || dVar.e != b.Box) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 4, b.b, dVar.e);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || dVar.f != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 5, c.b, dVar.f);
            }
            if (compositeEncoderFlutterError.IsEnabledMessage(serialDescriptor) || dVar.g != null) {
                compositeEncoderFlutterError.ColorUtils(serialDescriptor, 6, StringSerializer.INSTANCE, dVar.g);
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
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.a, dVar.a) && Intrinsics.areEqual(this.b, dVar.b) && Intrinsics.areEqual(this.c, dVar.c) && Intrinsics.areEqual(this.d, dVar.d) && this.e == dVar.e && this.f == dVar.f && Intrinsics.areEqual(this.g, dVar.g);
    }

    public d() {
        this((List) null, (List) null, (List) null, (Long) null, (b) null, (c) null, (String) null, 127);
    }
}

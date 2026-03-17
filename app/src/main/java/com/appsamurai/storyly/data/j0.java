package com.appsamurai.storyly.data;

import com.appsamurai.storyly.data.f;
import com.appsamurai.storyly.data.h0;
import com.appsamurai.storyly.data.m;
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
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: loaded from: classes2.dex */
@Serializable
public final class j0 {
    public final List<f> a;
    public final f b;
    public final h0 c;
    public final m d;

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ j0(int i, @SerialName List list, @SerialName f fVar, @SerialName h0 h0Var, @SerialName m mVar) {
        Float f = null;
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = fVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = h0Var;
        }
        if ((i & 8) == 0) {
            this.d = new m(f, f, f, 7);
        } else {
            this.d = mVar;
        }
    }

    public final int hashCode() {
        List<f> list = this.a;
        int iHashCode = list == null ? 0 : list.hashCode();
        f fVar = this.b;
        int i = fVar == null ? 0 : fVar.a;
        h0 h0Var = this.c;
        int iHashCode2 = h0Var == null ? 0 : h0Var.hashCode();
        m mVar = this.d;
        return (((((iHashCode * 31) + i) * 31) + iHashCode2) * 31) + (mVar != null ? mVar.hashCode() : 0);
    }

    public j0(List<f> list, f fVar, h0 h0Var, m mVar) {
        this.a = list;
        this.b = fVar;
        this.c = h0Var;
        this.d = mVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ j0(List list, f fVar, h0 h0Var, m mVar, int i) {
        Float f = null;
        this(null, null, null, (i & 8) != 0 ? new m(f, f, f, 7) : null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyGroupStyle(borderUnseenColors=");
        sb.append(this.a);
        sb.append(", textUnseenColor=");
        sb.append(this.b);
        sb.append(", badge=");
        sb.append(this.c);
        sb.append(", focal=");
        sb.append(this.d);
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return Intrinsics.areEqual(this.a, j0Var.a) && Intrinsics.areEqual(this.b, j0Var.b) && Intrinsics.areEqual(this.c, j0Var.c) && Intrinsics.areEqual(this.d, j0Var.d);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<j0> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.StorylyGroupStyle", aVar, 4);
            pluginGeneratedSerialDescriptor.ColorUtils("b_u_c", true);
            pluginGeneratedSerialDescriptor.ColorUtils("t_u_c", true);
            pluginGeneratedSerialDescriptor.ColorUtils("badge", true);
            pluginGeneratedSerialDescriptor.ColorUtils("focal", true);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            f.a aVar = f.b;
            return new KSerializer[]{BuiltinSerializersKt.FlutterError(new ArrayListSerializer(aVar)), BuiltinSerializersKt.FlutterError(aVar), BuiltinSerializersKt.FlutterError(h0.a.a), BuiltinSerializersKt.FlutterError(m.a.a)};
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
                f.a aVar = f.b;
                objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, new ArrayListSerializer(aVar), null);
                objColorUtilsCompanion4 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, aVar, null);
                objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, h0.a.a, null);
                objColorUtilsCompanion3 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, m.a.a, null);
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
                        objColorUtilsCompanion5 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 0, new ArrayListSerializer(f.b), objColorUtilsCompanion5);
                        i2 |= 1;
                    } else if (iWakelockPlusApiCompanion == 1) {
                        objColorUtilsCompanion6 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 1, f.b, objColorUtilsCompanion6);
                        i2 |= 2;
                    } else if (iWakelockPlusApiCompanion == 2) {
                        objColorUtilsCompanion7 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 2, h0.a.a, objColorUtilsCompanion7);
                        i2 |= 4;
                    } else {
                        if (iWakelockPlusApiCompanion != 3) {
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                        }
                        objColorUtilsCompanion8 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, m.a.a, objColorUtilsCompanion8);
                        i2 |= 8;
                    }
                }
                objColorUtilsCompanion = objColorUtilsCompanion5;
                objColorUtilsCompanion2 = objColorUtilsCompanion7;
                objColorUtilsCompanion3 = objColorUtilsCompanion8;
                i = i2;
                objColorUtilsCompanion4 = objColorUtilsCompanion6;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new j0(i, (List) objColorUtilsCompanion, (f) objColorUtilsCompanion4, (h0) objColorUtilsCompanion2, (m) objColorUtilsCompanion3);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
        @Override // kotlinx.serialization.SerializationStrategy
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void serialize(kotlinx.serialization.encoding.Encoder r6, java.lang.Object r7) {
            /*
                r5 = this;
                com.appsamurai.storyly.data.j0 r7 = (com.appsamurai.storyly.data.j0) r7
                java.lang.String r0 = ""
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                kotlinx.serialization.descriptors.SerialDescriptor r1 = com.appsamurai.storyly.data.j0.a.b
                kotlinx.serialization.encoding.CompositeEncoder r6 = r6.FlutterError(r1)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                boolean r0 = r6.IsEnabledMessage(r1)
                if (r0 != 0) goto L23
                java.util.List<com.appsamurai.storyly.data.f> r0 = r7.a
                if (r0 == 0) goto L30
            L23:
                kotlinx.serialization.internal.ArrayListSerializer r0 = new kotlinx.serialization.internal.ArrayListSerializer
                com.appsamurai.storyly.data.f$a r2 = com.appsamurai.storyly.data.f.b
                r0.<init>(r2)
                java.util.List<com.appsamurai.storyly.data.f> r2 = r7.a
                r3 = 0
                r6.ColorUtils(r1, r3, r0, r2)
            L30:
                boolean r0 = r6.IsEnabledMessage(r1)
                if (r0 != 0) goto L3a
                com.appsamurai.storyly.data.f r0 = r7.b
                if (r0 == 0) goto L42
            L3a:
                com.appsamurai.storyly.data.f$a r0 = com.appsamurai.storyly.data.f.b
                com.appsamurai.storyly.data.f r2 = r7.b
                r3 = 1
                r6.ColorUtils(r1, r3, r0, r2)
            L42:
                boolean r0 = r6.IsEnabledMessage(r1)
                if (r0 != 0) goto L4c
                com.appsamurai.storyly.data.h0 r0 = r7.c
                if (r0 == 0) goto L54
            L4c:
                com.appsamurai.storyly.data.h0$a r0 = com.appsamurai.storyly.data.h0.a.a
                com.appsamurai.storyly.data.h0 r2 = r7.c
                r3 = 2
                r6.ColorUtils(r1, r3, r0, r2)
            L54:
                boolean r0 = r6.IsEnabledMessage(r1)
                if (r0 != 0) goto L69
                com.appsamurai.storyly.data.m r0 = r7.d
                com.appsamurai.storyly.data.m r2 = new com.appsamurai.storyly.data.m
                r3 = 7
                r4 = 0
                r2.<init>(r4, r4, r4, r3)
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
                if (r0 != 0) goto L71
            L69:
                com.appsamurai.storyly.data.m$a r0 = com.appsamurai.storyly.data.m.a.a
                com.appsamurai.storyly.data.m r7 = r7.d
                r2 = 3
                r6.ColorUtils(r1, r2, r0, r7)
            L71:
                r6.ColorUtils(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.data.j0.a.serialize(kotlinx.serialization.encoding.Encoder, java.lang.Object):void");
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

    public final m a() {
        return this.d;
    }

    public j0() {
        this((List) null, (f) null, (h0) null, (m) null, 15);
    }
}

package com.appsamurai.storyly.data;

import android.graphics.Color;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes2.dex */
@Serializable(FlutterError = a.class)
public final class f {
    public static final a b = new a();
    public static final SerialDescriptor c = SerialDescriptorsKt.ColorUtils("ColorWrapper", PrimitiveKind.STRING.INSTANCE);
    public final int a;

    /* JADX INFO: loaded from: classes4.dex */
    public static final class a implements KSerializer<f> {
        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Intrinsics.checkNotNullParameter(decoder, "");
            return new f(Color.parseColor(decoder.WakelockPlusApiCompanionExternalSyntheticLambda0()));
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        public final SerialDescriptor getDescriptor() {
            return f.c;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            f fVar = (f) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(fVar, "");
            encoder.FlutterError(Intrinsics.stringPlus("#", Integer.toHexString(fVar.a)));
        }
    }

    public f(int i) {
        this.a = i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ColorWrapper(color=");
        sb.append(this.a);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.a == ((f) obj).a;
    }
}

package com.appsamurai.storyly.data;

import kotlin.collections.ArraysKt;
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
public enum g1 {
    UpRight,
    UpMiddle,
    UpLeft,
    DownLeft,
    DownMiddle,
    DownRight;

    public static final a a = new a();
    public static final SerialDescriptor b = SerialDescriptorsKt.ColorUtils("TooltipPlacement", PrimitiveKind.INT.INSTANCE);

    /* JADX INFO: loaded from: classes4.dex */
    public static final class a implements KSerializer<g1> {
        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Intrinsics.checkNotNullParameter(decoder, "");
            g1[] g1VarArrValues = g1.values();
            int iWakelockPlusApi = decoder.WakelockPlusApi();
            return (iWakelockPlusApi < 0 || iWakelockPlusApi > ArraysKt.getLastIndex(g1VarArrValues)) ? g1.UpMiddle : g1VarArrValues[iWakelockPlusApi];
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: getDescriptor */
        public final SerialDescriptor getIsEnabledMessage() {
            return g1.b;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            g1 g1Var = (g1) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(g1Var, "");
            encoder.ColorUtilsCompanion(g1Var.ordinal());
        }
    }

    public final boolean a() {
        return ArraysKt.contains(new g1[]{DownRight, DownMiddle, DownLeft}, this);
    }
}

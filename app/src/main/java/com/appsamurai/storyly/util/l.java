package com.appsamurai.storyly.util;

import com.appsamurai.storyly.exoplayer2.common.C;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class l {
    public static final String a(long j) {
        DecimalFormat decimalFormat = new DecimalFormat("##.#");
        decimalFormat.setRoundingMode(RoundingMode.DOWN);
        return Math.abs(j / C.NANOS_PER_SECOND) >= 1 ? Intrinsics.stringPlus(decimalFormat.format(Float.valueOf(j / 1.0E9f)), "b") : Math.abs(j / 1000000) >= 1 ? Intrinsics.stringPlus(decimalFormat.format(Float.valueOf(j / 1000000.0f)), "m") : Math.abs(j / 1000) >= 1 ? Intrinsics.stringPlus(decimalFormat.format(Float.valueOf(j / 1000.0f)), "k") : String.valueOf(j);
    }
}

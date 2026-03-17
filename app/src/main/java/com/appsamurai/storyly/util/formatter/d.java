package com.appsamurai.storyly.util.formatter;

import com.dynatrace.android.agent.AdkSettings;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public static final String a(long j) {
        String strValueOf = String.valueOf(j);
        return strValueOf.length() == 1 ? Intrinsics.stringPlus(AdkSettings.PLATFORM_TYPE_MOBILE, strValueOf) : strValueOf;
    }
}

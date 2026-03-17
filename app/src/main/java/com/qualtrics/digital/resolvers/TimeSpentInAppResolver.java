package com.qualtrics.digital.resolvers;

import com.qualtrics.digital.DurationTimer;
import com.samsung.android.sdk.samsungpay.v2.card.AddCardInfo;

/* JADX INFO: loaded from: classes10.dex */
public class TimeSpentInAppResolver {
    private static DurationTimer a = DurationTimer.instance();

    public boolean evaluateTimeSpentInApp(String str, String str2) {
        long j;
        try {
            j = Long.parseLong(str2);
        } catch (Exception unused) {
        }
        return !str.equals(AddCardInfo.PROVIDER_GEMALTO) ? str.equals("LT") && a.getElapsedSeconds() < j : a.getElapsedSeconds() > j;
    }
}

package com.qualtrics.digital;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: renamed from: com.qualtrics.digital.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
interface InterfaceC0383r {
    @POST(ColorUtilsCompanion = "/rum/global")
    Call<Void> a(@Body LatencyReportBody latencyReportBody);
}

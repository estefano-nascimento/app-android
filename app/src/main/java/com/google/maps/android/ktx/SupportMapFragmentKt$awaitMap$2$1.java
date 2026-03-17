package com.google.maps.android.ktx;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import kotlin.Metadata;
import kotlin.Result;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\n\u0010\u0001\u001a\u0006*\u00020\u00000\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/google/android/gms/maps/GoogleMap;", "it", "", "onMapReady", "(Lcom/google/android/gms/maps/GoogleMap;)V"}, k = 3, mv = {1, 4, 0})
public final class SupportMapFragmentKt$awaitMap$2$1 implements OnMapReadyCallback {
    final /* synthetic */ CancellableContinuation $continuation;

    @Override // com.google.android.gms.maps.OnMapReadyCallback
    public final void onMapReady(GoogleMap googleMap) {
        CancellableContinuation cancellableContinuation = this.$continuation;
        Result.Companion companion = Result.INSTANCE;
        cancellableContinuation.resumeWith(Result.m1872constructorimpl(googleMap));
    }

    public SupportMapFragmentKt$awaitMap$2$1(CancellableContinuation cancellableContinuation) {
        this.$continuation = cancellableContinuation;
    }
}

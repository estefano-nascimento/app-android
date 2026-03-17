package com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "run", "()V"}, k = 3, mv = {2, 2, 0})
final class WebViewYouTubePlayer$pause$1 implements Runnable {
    final /* synthetic */ WebViewYouTubePlayer IsEnabledMessage;

    @Override // java.lang.Runnable
    public final void run() {
        this.IsEnabledMessage.loadUrl("javascript:pauseVideo()");
    }

    WebViewYouTubePlayer$pause$1(WebViewYouTubePlayer webViewYouTubePlayer) {
        this.IsEnabledMessage = webViewYouTubePlayer;
    }
}

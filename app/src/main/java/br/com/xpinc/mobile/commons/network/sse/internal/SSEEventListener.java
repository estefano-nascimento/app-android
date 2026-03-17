package br.com.xpinc.mobile.commons.network.sse.internal;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\fH&¢\u0006\u0004\b\u0005\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/sse/internal/SSEEventListener;", "", "", "p0", "", "IsEnabledMessageCompanion", "(Ljava/lang/Throwable;)V", "", "p1", "p2", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "()V", "ColorUtilsCompanion", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SSEEventListener {
    void ColorUtilsCompanion(String p0);

    void IsEnabledMessage(String p0, String p1, String p2);

    void IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(Throwable p0);
}

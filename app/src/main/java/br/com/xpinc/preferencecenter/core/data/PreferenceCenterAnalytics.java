package br.com.xpinc.preferencecenter.core.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\n\u0010\u0006J\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u000b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\fH&¢\u0006\u0004\b\n\u0010\rJ\u000f\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000eJ!\u0010\u000b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\tJ\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\b\u0010\u0006J!\u0010\n\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u000fH&¢\u0006\u0004\b\n\u0010\u0010J)\u0010\u0013\u001a\u00020\u00042\u0018\u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\u00120\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\u000e"}, d2 = {"Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterAnalytics;", "", "", "p0", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "p1", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)V", "FlutterError", "IsEnabledMessage", "", "(Ljava/lang/Throwable;)V", "()V", "", "(Ljava/lang/String;Z)V", "", "Lkotlin/Pair;", "IsEnabledMessageCompanion", "(Ljava/util/List;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PreferenceCenterAnalytics {
    void ColorUtils(String p0);

    void ColorUtils(String p0, String p1);

    void ColorUtilsCompanion(String p0);

    void FlutterError();

    void FlutterError(String p0);

    void FlutterError(String p0, boolean p1);

    void FlutterError(Throwable p0);

    void IsEnabledMessage();

    void IsEnabledMessage(String p0);

    void IsEnabledMessage(String p0, String p1);

    void IsEnabledMessageCompanion(List<Pair<String, Boolean>> p0);
}

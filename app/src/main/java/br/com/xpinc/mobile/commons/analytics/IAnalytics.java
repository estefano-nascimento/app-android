package br.com.xpinc.mobile.commons.analytics;

import android.app.Activity;
import android.os.Bundle;
import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import io.flutter.plugins.firebase.analytics.Constants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "The digital analytics team presented the new version of the pattern of data analytics. It is based in Google Analytics 4 and seeks to standardize how data is produced in all teams and platforms (app, web, others) to let the process more efficient and follow Google's guidelines.", replaceWith = @ReplaceWith(expression = "br.com.xpinc.mobile.commons.analytics.v4.Analytics", imports = {}))
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J-\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0002\b\rH&J+\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00072\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000b¢\u0006\u0002\b\rH&J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0007H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0007H&J3\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000b¢\u0006\u0002\b\rH&JM\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072.\u0010\u001a\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001c0\u001b\"\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001cH&¢\u0006\u0002\u0010\u001dJ$\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00072\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0007H&J\u001c\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00072\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0007H&¨\u0006 "}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "", "sendScreenView", "", "activity", "Landroid/app/Activity;", "screenName", "", "logCustomEvent", "name", "block", "Lkotlin/Function1;", "Landroid/os/Bundle;", "Lkotlin/ExtensionFunctionType;", "logEvent", "Lbr/com/xpinc/mobile/commons/analytics/AnalyticsImpl$AnalyticsParams;", "setUserProperty", "tag", "value", "setUserId", Constants.USER_ID, "sendUTMEvent", "deeplink", "tagEventFromRemote", "analyticsName", "itemName", "data", "", "Lkotlin/Pair;", "(Ljava/lang/String;Ljava/lang/String;[Lkotlin/Pair;)V", "sendScreenViewFromRemote", "suffixScreenName", "analytics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IAnalytics {
    void ColorUtils(String str);

    void ColorUtilsCompanion(String str, String str2, Pair<String, ? extends Object>... pairArr);

    void ColorUtilsCompanion(String str, Function1<? super AnalyticsImpl.AnalyticsParams, AnalyticsImpl.AnalyticsParams> function1);

    void FlutterError(String str, String str2);

    void FlutterError(String str, Function1<? super Bundle, Unit> function1);

    void IsEnabledMessage(Activity activity, String str);

    void IsEnabledMessage(String str, String str2);

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        public static /* synthetic */ void IsEnabledMessage(IAnalytics iAnalytics, Function1 function1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 5;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            iAnalytics.ColorUtilsCompanion("user_interaction", function1);
            int i4 = IsEnabledMessageCompanion + 19;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }

        public static /* synthetic */ void IsEnabledMessageCompanion(IAnalytics iAnalytics, String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 109;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Object obj = null;
            iAnalytics.FlutterError(str, (String) null);
            if (i3 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
    }
}

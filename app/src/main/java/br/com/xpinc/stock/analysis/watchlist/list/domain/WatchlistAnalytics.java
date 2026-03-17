package br.com.xpinc.stock.analysis.watchlist.list.domain;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\fH&J\b\u0010\u0011\u001a\u00020\u0003H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\fH&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\u001c\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018H&¨\u0006\u0019"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/domain/WatchlistAnalytics;", "", "sendScreenView", "", "isBannerEnabled", "", "isAutoList", "sendCreateListBottomSheetView", "sendEditListBottomSheetView", "sendDeleteListSuccessView", "sendLoadSuccessView", "listName", "", "listQuantity", "", "sendErrorScreenView", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "sendScreenViewConnectionError", "sendRetryInteraction", "sendDismissBannerInteraction", "sendCallToActionBannerInteraction", "logConnectionMessage", "message", "throwable", "", "analysis_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface WatchlistAnalytics {
    void ColorUtils();

    void ColorUtilsCompanion();

    void ColorUtilsCompanion(String str);

    void FlutterError();

    void FlutterError(String str);

    void FlutterError(String str, int i);

    void IsEnabledMessage();

    void IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(String str, Throwable th);

    void WakelockPlusApi();

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        public static /* synthetic */ void IsEnabledMessage(WatchlistAnalytics watchlistAnalytics, String str) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 83;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Object obj = null;
            watchlistAnalytics.IsEnabledMessageCompanion(str, null);
            if (i3 != 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = IsEnabledMessage + 19;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }
    }
}

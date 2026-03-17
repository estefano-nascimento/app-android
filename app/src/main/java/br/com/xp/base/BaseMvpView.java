package br.com.xp.base;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\u0004J\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xp/base/BaseMvpView;", "", "", "showLoading", "()V", "hideLoadingNow", "hideLoading", "showDefaultErrorView", "showEmptyView", "hideEmptyView", "hideDefaultErrorView", "showToolbarTitle", "hideToolbarTitle", "", "text", "setDefaultErrorViewText", "(Ljava/lang/String;)V", "", TtmlNode.ATTR_TTS_COLOR, "setupDefaultErrorView", "(Ljava/lang/String;Ljava/lang/Integer;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface BaseMvpView {
    void hideDefaultErrorView();

    void hideEmptyView();

    void hideLoading();

    void hideLoadingNow();

    void hideToolbarTitle();

    void setDefaultErrorViewText(String text);

    void setupDefaultErrorView(String text, Integer color);

    void showDefaultErrorView();

    void showEmptyView();

    void showLoading();

    void showToolbarTitle();

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        public static /* synthetic */ void setupDefaultErrorView$default(BaseMvpView baseMvpView, String str, Integer num, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 53;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setupDefaultErrorView");
            }
            int i6 = i4 + 15;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0 ? (i & 2) != 0 : (i & 3) != 0) {
                num = null;
            }
            baseMvpView.setupDefaultErrorView(str, num);
            int i7 = IsEnabledMessage + 31;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 79 / 0;
            }
        }
    }
}

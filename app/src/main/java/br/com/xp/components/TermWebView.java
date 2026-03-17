package br.com.xp.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.WebView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001#B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ!\u0010\u0010\u001a\u00020\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u001b\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010!"}, d2 = {"Lbr/com/xp/components/TermWebView;", "Landroid/webkit/WebView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xp/components/TermWebView$OnBottomReachedListener;", "bottomReachedListener", "allowedDifference", "", "setOnBottomReachedListener", "(Lbr/com/xp/components/TermWebView$OnBottomReachedListener;I)V", "p0", "p1", "p2", "p3", "onScrollChanged", "(IIII)V", "", "ColorUtils", "()D", "mOnBottomReachedListener", "Lbr/com/xp/components/TermWebView$OnBottomReachedListener;", "getMOnBottomReachedListener", "()Lbr/com/xp/components/TermWebView$OnBottomReachedListener;", "setMOnBottomReachedListener", "(Lbr/com/xp/components/TermWebView$OnBottomReachedListener;)V", "I", "ColorUtilsCompanion", "OnBottomReachedListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermWebView extends WebView {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int ColorUtilsCompanion;
    private OnBottomReachedListener mOnBottomReachedListener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/components/TermWebView$OnBottomReachedListener;", "", "Landroid/view/View;", "p0", "", "IsEnabledMessageCompanion", "(Landroid/view/View;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnBottomReachedListener {
        void IsEnabledMessageCompanion(View p0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TermWebView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TermWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TermWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
    }

    public static /* synthetic */ void setOnBottomReachedListener$default(TermWebView termWebView, OnBottomReachedListener onBottomReachedListener, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 97;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            i = 20;
        }
        termWebView.setOnBottomReachedListener(onBottomReachedListener, i);
        int i6 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // android.webkit.WebView, android.view.View
    protected final void onScrollChanged(int p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        if (ColorUtils() - ((double) (getHeight() + p1)) <= this.ColorUtilsCompanion) {
            int i2 = IsEnabledMessageCompanion + 31;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            OnBottomReachedListener onBottomReachedListener = this.mOnBottomReachedListener;
            if (onBottomReachedListener != null) {
                onBottomReachedListener.IsEnabledMessageCompanion(this);
            }
        }
        super.onScrollChanged(p0, p1, p2, p3);
        int i4 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 3 / 0;
        }
    }

    private final double ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i2 % 128;
        double dFloor = Math.floor(i2 % 2 != 0 ? getContentHeight() + getResources().getDisplayMetrics().density : getContentHeight() * getResources().getDisplayMetrics().density);
        int i3 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return dFloor;
    }

    public final void setOnBottomReachedListener(OnBottomReachedListener bottomReachedListener, int allowedDifference) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.mOnBottomReachedListener = bottomReachedListener;
        this.ColorUtilsCompanion = allowedDifference;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setMOnBottomReachedListener(OnBottomReachedListener onBottomReachedListener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 11;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        this.mOnBottomReachedListener = onBottomReachedListener;
        if (i4 == 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final OnBottomReachedListener getMOnBottomReachedListener() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 65;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        OnBottomReachedListener onBottomReachedListener = this.mOnBottomReachedListener;
        int i5 = i2 + 93;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return onBottomReachedListener;
    }
}

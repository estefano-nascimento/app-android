package br.com.xpinc.financecomponenents.bottomsheet.termbottomsheet;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0010RV\u0010\u0013\u001a6\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u0012\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u0012\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u0012\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u0012\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00118\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xpinc/financecomponenents/bottomsheet/termbottomsheet/BottomSheetWebView;", "Landroid/webkit/WebView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "p0", "p1", "p2", "p3", "", "onScrollChanged", "(IIII)V", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "scrollChangeListener", "Lkotlin/jvm/functions/Function4;", "getScrollChangeListener", "()Lkotlin/jvm/functions/Function4;", "setScrollChangeListener", "(Lkotlin/jvm/functions/Function4;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BottomSheetWebView extends WebView {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> scrollChangeListener;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BottomSheetWebView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ColorUtils + 85;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i5 = ColorUtils + 65;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSheetWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Override // android.webkit.WebView, android.view.View
    protected final void onScrollChanged(int p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            super.onScrollChanged(p0, p1, p2, p3);
            Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> function4 = this.scrollChangeListener;
            if (function4 != null) {
                int i3 = IsEnabledMessage + 115;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                function4.invoke(Integer.valueOf(p0), Integer.valueOf(p1), Integer.valueOf(p2), Integer.valueOf(p3));
                if (i4 == 0) {
                    obj.hashCode();
                    throw null;
                }
            }
            int i5 = ColorUtils + 31;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return;
        }
        super.onScrollChanged(p0, p1, p2, p3);
        obj.hashCode();
        throw null;
    }

    public final void setScrollChangeListener(Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> function4) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.scrollChangeListener = function4;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function4<Integer, Integer, Integer, Integer, Unit> getScrollChangeListener() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Function4 function4 = this.scrollChangeListener;
        if (i3 != 0) {
            int i4 = 21 / 0;
        }
        return function4;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomSheetWebView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomSheetWebView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}

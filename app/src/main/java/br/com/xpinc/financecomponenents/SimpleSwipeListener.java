package br.com.xpinc.financecomponenents;

import com.daimajia.swipe.SwipeLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\rR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\r"}, d2 = {"Lbr/com/xpinc/financecomponenents/SimpleSwipeListener;", "Lcom/daimajia/swipe/SwipeLayout$SwipeListener;", "Lkotlin/Function0;", "", "p0", "p1", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lcom/daimajia/swipe/SwipeLayout;", "IsEnabledMessageCompanion", "(Lcom/daimajia/swipe/SwipeLayout;)V", "IsEnabledMessage", "()V", "Lkotlin/jvm/functions/Function0;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimpleSwipeListener implements SwipeLayout.SwipeListener {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Function0<Unit> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function0<Unit> IsEnabledMessage;

    public SimpleSwipeListener(Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(function0, "");
        Intrinsics.checkNotNullParameter(function02, "");
        this.IsEnabledMessage = function0;
        this.FlutterError = function02;
    }

    @Override // com.daimajia.swipe.SwipeLayout.SwipeListener
    public final void IsEnabledMessageCompanion(SwipeLayout p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.invoke();
            int i3 = 57 / 0;
        } else {
            this.IsEnabledMessage.invoke();
        }
        int i4 = ColorUtilsCompanion + 117;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.daimajia.swipe.SwipeLayout.SwipeListener
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.FlutterError.invoke();
        } else {
            this.FlutterError.invoke();
            throw null;
        }
    }

    @Override // com.daimajia.swipe.SwipeLayout.SwipeListener
    public final void IsEnabledMessage(SwipeLayout p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }
}

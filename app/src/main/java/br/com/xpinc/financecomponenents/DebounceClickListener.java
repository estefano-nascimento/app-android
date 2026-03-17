package br.com.xpinc.financecomponenents;

import android.os.SystemClock;
import android.view.View;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b&\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\t\u0010\u0003R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/financecomponenents/DebounceClickListener;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/view/View;", "p0", "", "onClick", "(Landroid/view/View;)V", "ColorUtilsCompanion", "", "ColorUtils", "J", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class DebounceClickListener implements View.OnClickListener {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private long ColorUtils;

    public abstract void ColorUtilsCompanion();

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u0006*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/financecomponenents/DebounceClickListener$Companion;", "", "<init>", "()V", "Landroid/view/View;", "Lkotlin/Function0;", "", "p0", "IsEnabledMessage", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        public static void IsEnabledMessage(View view, final Function0<Unit> function0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(view, "");
            Intrinsics.checkNotNullParameter(function0, "");
            view.setOnClickListener(new DebounceClickListener() { // from class: br.com.xpinc.financecomponenents.DebounceClickListener$Companion$setOnSafeClickListener$1
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // br.com.xpinc.financecomponenents.DebounceClickListener
                public final void ColorUtilsCompanion() {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 121;
                    IsEnabledMessage = i3 % 128;
                    if (i3 % 2 != 0) {
                        function0.invoke();
                    } else {
                        function0.invoke();
                        throw null;
                    }
                }
            });
            int i2 = ColorUtils + 25;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p0) {
        int i = 2 % 2;
        Callback.onClick_enter(p0);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - this.ColorUtils > 450) {
                int i2 = FlutterError + 71;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    ColorUtilsCompanion();
                    throw null;
                }
                ColorUtilsCompanion();
            }
            this.ColorUtils = jElapsedRealtime;
            Callback.onClick_exit();
            int i3 = IsEnabledMessageCompanion + 117;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = ColorUtilsCompanion + 11;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}

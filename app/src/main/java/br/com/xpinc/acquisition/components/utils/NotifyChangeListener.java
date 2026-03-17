package br.com.xpinc.acquisition.components.utils;

import br.com.xpinc.acquisition.components.utils.ComponentDependencyListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000eJ\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00170\u00138'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0019R/\u0010\n\u001a\u0015\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u001b\u0012\u0004\u0012\u00020\t\u0018\u00010\u001a8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\n\u0010\u001c\"\u0004\b\u0011\u0010\u001dR)\u0010\u0015\u001a\u0015\u0012\t\u0012\u00070\u000f¢\u0006\u0002\b\u001b\u0012\u0004\u0012\u00020\t\u0018\u00010\u001a8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u001e\u0010\u001c"}, d2 = {"Lbr/com/xpinc/acquisition/components/utils/NotifyChangeListener;", "", "<init>", "()V", "", "p0", "", "p1", "p2", "", "IsEnabledMessageCompanion", "(DLjava/lang/String;Ljava/lang/Double;)V", "ColorUtilsCompanion", "(D)V", "(Ljava/lang/String;)V", "", "(ZLjava/lang/String;)V", "ColorUtils", "(Ljava/lang/String;Z)V", "", "Lbr/com/xpinc/acquisition/components/utils/ComponentDependencyListener;", "IsEnabledMessage", "()Ljava/util/List;", "Lbr/com/xpinc/acquisition/components/utils/ComponentValidationListener;", "FlutterError", "Ljava/util/List;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "Lkotlin/jvm/functions/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "WakelockPlusApi"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class NotifyChangeListener {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final List<String> FlutterError = new ArrayList();
    private Function1<? super Double, Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    public Function1<? super Boolean, Unit> IsEnabledMessage;

    public abstract List<ComponentValidationListener> FlutterError();

    public abstract List<ComponentDependencyListener> IsEnabledMessage();

    public final void IsEnabledMessageCompanion(double p0, String p1, Double p2) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p1, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p1, "");
        Function1<? super Double, Unit> function1 = this.IsEnabledMessageCompanion;
        if (function1 != null) {
            function1.invoke(Double.valueOf(p0));
        }
        for (ComponentDependencyListener componentDependencyListener : IsEnabledMessage()) {
            if (!(!componentDependencyListener.IsEnabledMessageCompanion().contains(p1))) {
                int i3 = FlutterError + 23;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                componentDependencyListener.ColorUtilsCompanion(p0, p2);
            }
        }
    }

    public final void ColorUtilsCompanion(double p0) {
        int i = 2 % 2;
        Function1<? super Double, Unit> function1 = this.IsEnabledMessageCompanion;
        if (function1 != null) {
            int i2 = ColorUtils + 53;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                function1.invoke(Double.valueOf(p0));
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            function1.invoke(Double.valueOf(p0));
        }
        Iterator<T> it = IsEnabledMessage().iterator();
        while (it.hasNext()) {
            int i3 = FlutterError + 119;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            ComponentDependencyListener.DefaultImpls.IsEnabledMessageCompanion((ComponentDependencyListener) it.next(), p0);
        }
    }

    public final void IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = ColorUtils + 115;
        FlutterError = i4 % 128;
        while (true) {
            int i5 = i4 % 2;
            for (ComponentDependencyListener componentDependencyListener : IsEnabledMessage()) {
                if (componentDependencyListener.IsEnabledMessageCompanion().contains(p0)) {
                    break;
                }
            }
            return;
            componentDependencyListener.IsEnabledMessage(this.IsEnabledMessageCompanion);
            i4 = FlutterError + 85;
            ColorUtils = i4 % 128;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0046 A[PHI: r1
      0x0046: PHI (r1v9 java.util.List<java.lang.String>) = (r1v4 java.util.List<java.lang.String>), (r1v10 java.util.List<java.lang.String>) binds: [B:8:0x0021, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023 A[PHI: r1
      0x0023: PHI (r1v5 java.util.List<java.lang.String>) = (r1v4 java.util.List<java.lang.String>), (r1v10 java.util.List<java.lang.String>) binds: [B:8:0x0021, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(boolean r4, java.lang.String r5) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.components.utils.NotifyChangeListener.ColorUtils
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.utils.NotifyChangeListener.FlutterError = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            java.util.List<java.lang.String> r1 = r3.FlutterError
            r2 = 77
            int r2 = r2 / 0
            if (r4 == 0) goto L46
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            java.util.List<java.lang.String> r1 = r3.FlutterError
            if (r4 == 0) goto L46
        L23:
            int r4 = br.com.xpinc.acquisition.components.utils.NotifyChangeListener.FlutterError
            int r4 = r4 + 15
            int r2 = r4 % 128
            br.com.xpinc.acquisition.components.utils.NotifyChangeListener.ColorUtils = r2
            int r4 = r4 % r0
            boolean r4 = r1.contains(r5)
            if (r4 == 0) goto L40
            int r4 = br.com.xpinc.acquisition.components.utils.NotifyChangeListener.ColorUtils
            int r4 = r4 + 7
            int r1 = r4 % 128
            br.com.xpinc.acquisition.components.utils.NotifyChangeListener.FlutterError = r1
            int r4 = r4 % r0
            if (r4 != 0) goto L3f
            r4 = 5
            int r4 = r4 % r4
        L3f:
            r1 = 0
        L40:
            if (r1 == 0) goto L49
            r1.add(r5)
            goto L49
        L46:
            r1.remove(r5)
        L49:
            java.util.List r4 = r3.FlutterError()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L53:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L77
            int r5 = br.com.xpinc.acquisition.components.utils.NotifyChangeListener.ColorUtils
            int r5 = r5 + 107
            int r0 = r5 % 128
            br.com.xpinc.acquisition.components.utils.NotifyChangeListener.FlutterError = r0
            int r5 = r5 % 2
            java.lang.Object r5 = r4.next()
            br.com.xpinc.acquisition.components.utils.ComponentValidationListener r5 = (br.com.xpinc.acquisition.components.utils.ComponentValidationListener) r5
            java.util.List<java.lang.String> r0 = r3.FlutterError
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            r5.IsEnabledMessageCompanion(r0)
            goto L53
        L77:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.utils.NotifyChangeListener.IsEnabledMessageCompanion(boolean, java.lang.String):void");
    }

    public final void ColorUtils(String p0, boolean p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Function1<? super Boolean, Unit> function1 = this.IsEnabledMessage;
        if (function1 != null) {
            int i4 = FlutterError + 109;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            function1.invoke(Boolean.valueOf(p1));
        }
        Iterator<T> it = IsEnabledMessage().iterator();
        while (it.hasNext()) {
            int i6 = FlutterError + 117;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                ((ComponentDependencyListener) it.next()).IsEnabledMessageCompanion().contains(p0);
                throw null;
            }
            ComponentDependencyListener componentDependencyListener = (ComponentDependencyListener) it.next();
            if (componentDependencyListener.IsEnabledMessageCompanion().contains(p0) && (componentDependencyListener instanceof ComponentVisibilityListener)) {
                ((ComponentVisibilityListener) componentDependencyListener).IsEnabledMessage(p1);
            }
        }
    }

    public final void ColorUtils(Function1<? super Double, Unit> function1) {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion = function1;
        if (i3 != 0) {
            throw null;
        }
    }
}

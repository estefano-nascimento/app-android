package br.com.xpinc.commons.xpuzzle.di;

import br.com.xpinc.commons.xpuzzle.dynamic.adapter.Dynamic;
import br.com.xpinc.commons.xpuzzle.dynamic.adapter.DynamicAdapter;
import br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import com.qualtrics.digital.u;
import dagger.Module;
import dagger.Provides;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0017\b\u0001\u0010\t\u001a\u0011\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u0007¢\u0006\u0002\b\b0\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/di/XPuzzleModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "", "Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ViewRenderer;", "Lkotlin/jvm/JvmSuppressWildcards;", "p1", "Lbr/com/xpinc/commons/xpuzzle/dynamic/adapter/Dynamic;", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Ljava/util/Set;)Lbr/com/xpinc/commons/xpuzzle/dynamic/adapter/Dynamic;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class XPuzzleModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    public static final XPuzzleModule INSTANCE = new XPuzzleModule();
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    private XPuzzleModule() {
    }

    @Provides
    @JvmStatic
    public static final Dynamic ColorUtilsCompanion(IAnalytics p0, @CommonsXPuzzleRegisterRenderer Set<ViewRenderer<?>> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        DynamicAdapter dynamicAdapter = new DynamicAdapter(p0);
        Iterator<T> it = p1.iterator();
        int i2 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i2 % 128;
        while (true) {
            int i3 = i2 % 2;
            if (!it.hasNext()) {
                return dynamicAdapter;
            }
            ViewRenderer viewRenderer = (ViewRenderer) it.next();
            Intrinsics.checkNotNull(viewRenderer, "");
            int iColorUtilsCompanion = u.b.ColorUtilsCompanion();
            DynamicAdapter.ColorUtilsCompanion(u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -253276876, 253276877, iColorUtilsCompanion, new Object[]{dynamicAdapter, viewRenderer});
            i2 = ColorUtilsCompanion + 125;
            IsEnabledMessage = i2 % 128;
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 121;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}

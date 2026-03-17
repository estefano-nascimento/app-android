package br.com.xpinc.commons.xpuzzle.components;

import android.content.Context;
import android.content.Intent;
import androidx.core.content.ContextCompat;
import br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt;
import br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt;
import br.com.xpinc.commons.xpuzzle.components.model.CollectionShortcutsVO;
import br.com.xpinc.commons.xpuzzle.components.renderer.CollectionShortcutsRendererKt;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStyle;
import br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction;
import br.com.xpinc.mobile.commons.dynamic.extensions.AnalyticsExtensionsKt;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\t\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/view/collectionshortcut/CollectionShortcutsView;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;", "p0", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/commons/xpuzzle/view/collectionshortcut/CollectionShortcutsView;Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;)V", "Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionShortcutsVO;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p1", "ColorUtilsCompanion", "(Lbr/com/xpinc/commons/xpuzzle/view/collectionshortcut/CollectionShortcutsView;Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionShortcutsVO;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CollectionShortcutsComponentViewKt {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final void IsEnabledMessageCompanion(final CollectionShortcutsView collectionShortcutsView, final XPuzzleStyle xPuzzleStyle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(collectionShortcutsView, "");
        collectionShortcutsView.post(new Runnable() { // from class: br.com.xpinc.commons.xpuzzle.components.CollectionShortcutsComponentViewKt$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 77;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                CollectionShortcutsComponentViewKt.ColorUtils(xPuzzleStyle, collectionShortcutsView);
                int i5 = FlutterError + 9;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 84 / 0;
        }
    }

    private static final void FlutterError(XPuzzleStyle xPuzzleStyle, CollectionShortcutsView collectionShortcutsView) {
        int i = 2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(collectionShortcutsView, "");
        if (xPuzzleStyle != null) {
            ViewExtKt.ColorUtilsCompanion(collectionShortcutsView, xPuzzleStyle.getBounds());
            Context context = collectionShortcutsView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            String backgroundColor = xPuzzleStyle.getBackgroundColor();
            if (backgroundColor == null) {
                int i2 = ColorUtils + 71;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 55 / 0;
                }
            } else {
                str = backgroundColor;
            }
            Integer numColorUtils = ContextExtKt.ColorUtils(context, str);
            if (numColorUtils != null) {
                collectionShortcutsView.setBackgroundColor(ContextCompat.getColor(collectionShortcutsView.getContext(), numColorUtils.intValue()));
            }
        }
        int i4 = IsEnabledMessageCompanion + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final void ColorUtilsCompanion(final CollectionShortcutsView collectionShortcutsView, final CollectionShortcutsVO collectionShortcutsVO, final IAnalytics iAnalytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(collectionShortcutsView, "");
        collectionShortcutsView.post(new Runnable() { // from class: br.com.xpinc.commons.xpuzzle.components.CollectionShortcutsComponentViewKt$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 31;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                CollectionShortcutsVO collectionShortcutsVO2 = collectionShortcutsVO;
                if (i4 != 0) {
                    CollectionShortcutsComponentViewKt.IsEnabledMessageCompanion(collectionShortcutsVO2, collectionShortcutsView, iAnalytics);
                    return;
                }
                CollectionShortcutsComponentViewKt.IsEnabledMessageCompanion(collectionShortcutsVO2, collectionShortcutsView, iAnalytics);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IsEnabledMessage(CollectionShortcutsVO collectionShortcutsVO, final CollectionShortcutsView collectionShortcutsView, final IAnalytics iAnalytics) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(collectionShortcutsView, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(collectionShortcutsView, "");
        if (collectionShortcutsVO != null) {
            collectionShortcutsView.setItems(CollectionShortcutsRendererKt.ColorUtilsCompanion(collectionShortcutsVO.getItems()));
            collectionShortcutsView.setOnItemClicked(new Function2() { // from class: br.com.xpinc.commons.xpuzzle.components.CollectionShortcutsComponentViewKt$$ExternalSyntheticLambda2
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessage + 83;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    IAnalytics iAnalytics2 = iAnalytics;
                    if (i5 != 0) {
                        return CollectionShortcutsComponentViewKt.IsEnabledMessage(iAnalytics2, collectionShortcutsView, (String) obj2, (AnalyticsUserInteraction) obj3);
                    }
                    Unit unitIsEnabledMessage = CollectionShortcutsComponentViewKt.IsEnabledMessage(iAnalytics2, collectionShortcutsView, (String) obj2, (AnalyticsUserInteraction) obj3);
                    int i6 = 3 / 0;
                    return unitIsEnabledMessage;
                }
            });
        }
        int i3 = IsEnabledMessageCompanion + 111;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ColorUtilsCompanion(IAnalytics iAnalytics, CollectionShortcutsView collectionShortcutsView, String str, AnalyticsUserInteraction analyticsUserInteraction) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(collectionShortcutsView, "");
        if (iAnalytics != null) {
            int i2 = IsEnabledMessageCompanion + 113;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            AnalyticsExtensionsKt.IsEnabledMessageCompanion(iAnalytics, analyticsUserInteraction);
        }
        if (str == null) {
            int i4 = IsEnabledMessageCompanion + 99;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
            str = "";
        }
        Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(str));
        Context context = collectionShortcutsView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, context);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void ColorUtils(XPuzzleStyle xPuzzleStyle, CollectionShortcutsView collectionShortcutsView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(xPuzzleStyle, collectionShortcutsView);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 99;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(IAnalytics iAnalytics, CollectionShortcutsView collectionShortcutsView, String str, AnalyticsUserInteraction analyticsUserInteraction) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(iAnalytics, collectionShortcutsView, str, analyticsUserInteraction);
        int i4 = ColorUtils + 81;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 30 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(CollectionShortcutsVO collectionShortcutsVO, CollectionShortcutsView collectionShortcutsView, IAnalytics iAnalytics) {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        IsEnabledMessage(collectionShortcutsVO, collectionShortcutsView, iAnalytics);
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 123;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }
}

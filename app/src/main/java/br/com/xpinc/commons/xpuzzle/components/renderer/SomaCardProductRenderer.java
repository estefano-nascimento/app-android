package br.com.xpinc.commons.xpuzzle.components.renderer;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.components.model.SomaCardProductVO;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import br.com.xpinc.commons.xpuzzle.dynamic.renderer.ActionViewRenderer;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction;
import br.com.xpinc.mobile.commons.dynamic.extensions.AnalyticsExtensionsKt;
import br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda56;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.cards.SomaCardProduct;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJK\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00102*\u0010\t\u001a&\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0013\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0013\u0012\u0004\u0012\u00020\f\u0018\u00010\u0011j\u0004\u0018\u0001`\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardProductRenderer;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ActionViewRenderer;", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardProductViewHolder;", "<init>", "()V", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "p0", "p1", "", "p2", "", "p3", "", "ColorUtils", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardProductViewHolder;)V", "Landroid/view/ViewGroup;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/RequestContent;", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lkotlin/jvm/functions/Function2;)Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardProductViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardProductRenderer extends ActionViewRenderer<SomaCardProductViewHolder> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = ~(i7 | i5);
        int i11 = i9 | i10 | (~(i8 | i5));
        int i12 = i10 | i4;
        int i13 = ~i5;
        int i14 = (~(i4 | i13 | i3)) | (~(i7 | i13 | i8)) | (~(i8 | i3 | i5));
        int i15 = i3 + i5 + i + ((-1329026341) * i6) + ((-1277752516) * i2);
        int i16 = i15 * i15;
        int i17 = ((1212708917 * i3) - 1912602624) + ((-659060787) * i5) + ((-1871769704) * i11) + (i12 * 935884852) + (935884852 * i14) + (276824064 * i) + (494927872 * i6) + (1577058304 * i2) + ((-1783103488) * i16);
        int i18 = (i3 * 595972471) + 129777640 + (i5 * 595971967) + (i11 * (-504)) + (i12 * 252) + (i14 * 252) + (i * 595972219) + (i6 * (-1341978823)) + (i2 * 731850196) + (i16 * 1869086720);
        return i17 + ((i18 * i18) * (-846725120)) != 1 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr);
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder ColorUtilsCompanion(ViewGroup viewGroup, IAnalytics iAnalytics, Function2 function2) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaCardProductViewHolder somaCardProductViewHolderIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewGroup, iAnalytics, (Function2<? super String, ? super String, Unit>) function2);
        if (i3 != 0) {
            int i4 = 34 / 0;
        }
        return somaCardProductViewHolderIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ void ColorUtilsCompanion(XPuzzleVO xPuzzleVO, RecyclerView.ViewHolder viewHolder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion();
        FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 322554697, iColorUtilsCompanion, new Object[]{this, xPuzzleVO, (SomaCardProductViewHolder) viewHolder}, -322554696, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion());
        int i4 = FlutterError + 125;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 33 / 0;
        }
    }

    public SomaCardProductRenderer() {
        super("SomaCardProduct");
    }

    private static final void IsEnabledMessageCompanion(SomaCardProductViewHolder somaCardProductViewHolder, SomaCardProductVO somaCardProductVO, SomaCardProductRenderer somaCardProductRenderer, SomaCardProduct somaCardProduct, XPuzzleVO xPuzzleVO) {
        AnalyticsUserInteraction userAction;
        AnalyticsModel analyticsModel;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaCardProductViewHolder, "");
        Intrinsics.checkNotNullParameter(somaCardProductRenderer, "");
        Intrinsics.checkNotNullParameter(somaCardProduct, "");
        Intrinsics.checkNotNullParameter(xPuzzleVO, "");
        IAnalytics iAnalyticsIsEnabledMessage = somaCardProductViewHolder.IsEnabledMessage();
        String action = null;
        if (somaCardProductVO == null || (analyticsModel = somaCardProductVO.getAnalyticsModel()) == null) {
            int i2 = ColorUtilsCompanion + 113;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            userAction = null;
        } else {
            int i4 = ColorUtilsCompanion + 117;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                analyticsModel.getUserAction();
                action.hashCode();
                throw null;
            }
            userAction = analyticsModel.getUserAction();
        }
        AnalyticsExtensionsKt.IsEnabledMessageCompanion(iAnalyticsIsEnabledMessage, userAction);
        Context context = somaCardProduct.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        if (somaCardProductVO != null) {
            int i5 = ColorUtilsCompanion + 107;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            action = somaCardProductVO.getAction();
            int i7 = FlutterError + 103;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        somaCardProductRenderer.ColorUtils(context, action, xPuzzleVO.getTag());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007c A[PHI: r2 r13
      0x007c: PHI (r2v17 br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState) = 
      (r2v4 br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState)
      (r2v20 br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState)
     binds: [B:8:0x0058, B:5:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x007c: PHI (r13v15 com.xpinc.soma.cards.SomaCardProduct) = (r13v6 com.xpinc.soma.cards.SomaCardProduct), (r13v16 com.xpinc.soma.cards.SomaCardProduct) binds: [B:8:0x0058, B:5:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005a A[PHI: r2 r4 r13
      0x005a: PHI (r2v5 br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState) = 
      (r2v4 br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState)
      (r2v20 br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState)
     binds: [B:8:0x0058, B:5:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x005a: PHI (r4v1 java.lang.Object) = (r4v0 java.lang.Object), (r4v13 java.lang.Object) binds: [B:8:0x0058, B:5:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x005a: PHI (r13v7 com.xpinc.soma.cards.SomaCardProduct) = (r13v6 com.xpinc.soma.cards.SomaCardProduct), (r13v16 com.xpinc.soma.cards.SomaCardProduct) binds: [B:8:0x0058, B:5:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtilsCompanion(java.lang.Object[] r13) {
        /*
            Method dump skipped, instruction units count: 347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardProductRenderer.ColorUtilsCompanion(java.lang.Object[]):java.lang.Object");
    }

    private static final void FlutterError(SomaCardProductViewHolder somaCardProductViewHolder, XPuzzleVO xPuzzleVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaCardProductViewHolder, "");
        Intrinsics.checkNotNullParameter(xPuzzleVO, "");
        Function2<String, String, Unit> function2ColorUtils = somaCardProductViewHolder.ColorUtils();
        if (function2ColorUtils != null) {
            int i2 = ColorUtilsCompanion + 61;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String id = xPuzzleVO.getId();
            String path = xPuzzleVO.getPath();
            function2ColorUtils.invoke(id, path != null ? path : "");
            int i4 = ColorUtilsCompanion + 117;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private static SomaCardProductViewHolder IsEnabledMessageCompanion(ViewGroup p0, IAnalytics p1, Function2<? super String, ? super String, Unit> p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        SomaCardProduct somaCardProduct = new SomaCardProduct(context, null, 0, 0, 14, null);
        somaCardProduct.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        SomaCardProductViewHolder somaCardProductViewHolder = new SomaCardProductViewHolder(somaCardProduct, p2, p1);
        int i2 = FlutterError + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return somaCardProductViewHolder;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SomaCardProductViewHolder somaCardProductViewHolder = (SomaCardProductViewHolder) objArr[0];
        SomaCardProductVO somaCardProductVO = (SomaCardProductVO) objArr[1];
        SomaCardProductRenderer somaCardProductRenderer = (SomaCardProductRenderer) objArr[2];
        SomaCardProduct somaCardProduct = (SomaCardProduct) objArr[3];
        XPuzzleVO xPuzzleVO = (XPuzzleVO) objArr[4];
        View view = (View) objArr[5];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ColorUtilsCompanion(somaCardProductViewHolder, somaCardProductVO, somaCardProductRenderer, somaCardProduct, xPuzzleVO, view);
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 89;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private void ColorUtils(XPuzzleVO xPuzzleVO, SomaCardProductViewHolder somaCardProductViewHolder) {
        int iColorUtilsCompanion = WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion();
        FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 322554697, iColorUtilsCompanion, new Object[]{this, xPuzzleVO, somaCardProductViewHolder}, -322554696, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion());
    }

    private static /* synthetic */ void FlutterError(SomaCardProductViewHolder somaCardProductViewHolder, XPuzzleVO xPuzzleVO, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(somaCardProductViewHolder, xPuzzleVO);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 81;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 25 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(SomaCardProductViewHolder somaCardProductViewHolder, SomaCardProductVO somaCardProductVO, SomaCardProductRenderer somaCardProductRenderer, SomaCardProduct somaCardProduct, XPuzzleVO xPuzzleVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(somaCardProductViewHolder, somaCardProductVO, somaCardProductRenderer, somaCardProduct, xPuzzleVO);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 3;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[XPuzzleState.values().length];
            try {
                iArr[XPuzzleState.SUCCESS.ordinal()] = 1;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[XPuzzleState.STATIC.ordinal()] = 2;
                int i = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[XPuzzleState.LOADING.ordinal()] = 3;
                int i2 = ColorUtilsCompanion + 35;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[XPuzzleState.ERROR.ordinal()] = 4;
                int i4 = ColorUtilsCompanion + 19;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i7 = ColorUtilsCompanion + 83;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                throw null;
            }
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaCardProductViewHolder somaCardProductViewHolder, SomaCardProductVO somaCardProductVO, SomaCardProductRenderer somaCardProductRenderer, SomaCardProduct somaCardProduct, XPuzzleVO xPuzzleVO, View view) {
        int iColorUtilsCompanion = WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion();
        FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -1058629972, iColorUtilsCompanion, new Object[]{somaCardProductViewHolder, somaCardProductVO, somaCardProductRenderer, somaCardProduct, xPuzzleVO, view}, 1058629972, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion());
    }

    public static /* synthetic */ void ColorUtils(SomaCardProductViewHolder somaCardProductViewHolder, XPuzzleVO xPuzzleVO, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(somaCardProductViewHolder, xPuzzleVO, view);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 87;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}

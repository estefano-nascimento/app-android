package br.com.xpinc.commons.xpuzzle.components.renderer;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.topaz.heartbeat.sensors.a;
import br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt;
import br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt;
import br.com.xpinc.commons.xpuzzle.components.model.CollectionSomaCardServiceVO;
import br.com.xpinc.commons.xpuzzle.components.model.CollectionSomaCardServicesVO;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStyle;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer;
import br.com.xpinc.commons.xpuzzle.view.collectionservices.CollectionSomaCardServiceView;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import com.xpinc.soma.cards.services.vo.SomaCardServiceVO;
import com.xpinc.soma.view.StateComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJK\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00102*\u0010\t\u001a&\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0013\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0013\u0012\u0004\u0012\u00020\f\u0018\u00010\u0011j\u0004\u0018\u0001`\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00190\u00172\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u0015\u0010\u001aJ\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010\u0006\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u001e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b\r\u0010 J+\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u001e2\b\u0010\u0007\u001a\u0004\u0018\u00010!2\b\u0010\t\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\""}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/CollectionServicesRenderer;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ViewRenderer;", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/CollectionServicesViewHolder;", "<init>", "()V", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "p0", "p1", "", "p2", "", "p3", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;Lbr/com/xpinc/commons/xpuzzle/components/renderer/CollectionServicesViewHolder;)V", "Landroid/view/ViewGroup;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/RequestContent;", "IsEnabledMessage", "(Landroid/view/ViewGroup;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lkotlin/jvm/functions/Function2;)Lbr/com/xpinc/commons/xpuzzle/components/renderer/CollectionServicesViewHolder;", "", "Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaCardServiceVO;", "Lcom/xpinc/soma/cards/services/vo/SomaCardServiceVO;", "(Ljava/util/List;)Ljava/util/List;", "Lcom/xpinc/soma/view/StateComponent$State;", "ColorUtils", "(Lcom/xpinc/soma/view/StateComponent$State;)Ljava/util/List;", "Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;", "(Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView;Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;)V", "Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaCardServicesVO;", "(Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView;Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaCardServicesVO;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CollectionServicesRenderer extends ViewRenderer<CollectionServicesViewHolder> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i6;
        int i9 = (~(i7 | i5)) | (~(i7 | i8));
        int i10 = ~i5;
        int i11 = (~(i6 | i10 | i2)) | i9;
        int i12 = ~(i8 | i10);
        int i13 = i5 + i2 + i3 + ((-1228711472) * i) + ((-141981132) * i4);
        int i14 = i13 * i13;
        int i15 = (((-639131287) * i5) - 2072313856) + (1118068377 * i2) + (i11 * (-1268883816)) + ((-1757199664) * i9) + ((-1268883816) * i12) + ((-1908015104) * i3) + ((-287309824) * i) + ((-1573388288) * i4) + ((-2138374144) * i14);
        int i16 = ((i5 * (-646461497)) - 273503129) + (i2 * (-646460521)) + (i11 * 488) + (i9 * (-976)) + (i12 * 488) + (i3 * (-646461009)) + (i * 1623110960) + (i4 * (-2035004020)) + (i14 * 33882112);
        int i17 = i15 + (i16 * i16 * (-1051394048));
        return i17 != 1 ? i17 != 2 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr) : ColorUtilsCompanion(objArr);
    }

    public CollectionServicesRenderer() {
        super("CollectionServices");
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ViewGroup viewGroup = (ViewGroup) objArr[1];
        IAnalytics iAnalytics = (IAnalytics) objArr[2];
        Function2 function2 = (Function2) objArr[3];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        CollectionServicesViewHolder collectionServicesViewHolderIsEnabledMessage = IsEnabledMessage(viewGroup, iAnalytics, function2);
        if (i3 != 0) {
            int i4 = 71 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return collectionServicesViewHolderIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(XPuzzleVO xPuzzleVO, RecyclerView.ViewHolder viewHolder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(xPuzzleVO, (CollectionServicesViewHolder) viewHolder);
        if (i3 != 0) {
            int i4 = 62 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x01c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ColorUtilsCompanion(final br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO r19, final br.com.xpinc.commons.xpuzzle.components.renderer.CollectionServicesViewHolder r20) {
        /*
            Method dump skipped, instruction units count: 511
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.renderer.CollectionServicesRenderer.ColorUtilsCompanion(br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO, br.com.xpinc.commons.xpuzzle.components.renderer.CollectionServicesViewHolder):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0066 A[PHI: r11
      0x0066: PHI (r11v10 java.lang.String) = (r11v9 java.lang.String), (r11v13 java.lang.String) binds: [B:10:0x0064, B:7:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0070 A[PHI: r11 r12
      0x0070: PHI (r11v12 java.lang.String) = (r11v9 java.lang.String), (r11v13 java.lang.String) binds: [B:10:0x0064, B:7:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x0070: PHI (r12v6 java.lang.String) = (r12v2 java.lang.String), (r12v7 java.lang.String) binds: [B:10:0x0064, B:7:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit FlutterError(br.com.xpinc.commons.xpuzzle.view.collectionservices.CollectionSomaCardServiceView r10, br.com.xpinc.commons.xpuzzle.components.renderer.CollectionServicesRenderer r11, br.com.xpinc.commons.xpuzzle.components.renderer.CollectionServicesViewHolder r12, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO r13) {
        /*
            java.lang.String r0 = ""
            r1 = 2
            int r2 = r1 % r1
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r11 = 1
            java.lang.Object[] r5 = new java.lang.Object[r11]
            com.xpinc.soma.view.StateComponent$State r11 = com.xpinc.soma.view.StateComponent.State.WakelockPlusApi
            r9 = 0
            r5[r9] = r11
            int r8 = br.com.topaz.heartbeat.sensors.a.IsEnabledMessageCompanion()
            int r4 = br.com.topaz.heartbeat.sensors.a.IsEnabledMessageCompanion()
            int r2 = br.com.topaz.heartbeat.sensors.a.IsEnabledMessageCompanion()
            int r6 = br.com.topaz.heartbeat.sensors.a.IsEnabledMessageCompanion()
            r7 = 1992049222(0x76bc4246, float:1.9091719E33)
            r3 = -1992049221(0xffffffff8943bdbb, float:-2.3561482E-33)
            java.lang.Object r11 = ColorUtilsCompanion(r2, r3, r4, r5, r6, r7, r8)
            java.util.List r11 = (java.util.List) r11
            r10.setItems(r11)
            com.xpinc.soma.view.StateComponent$State r11 = com.xpinc.soma.view.StateComponent.State.WakelockPlusApi
            r10.setCurrentState(r11)
            kotlin.jvm.functions.Function2 r10 = r12.FlutterError()
            if (r10 == 0) goto L74
            int r11 = br.com.xpinc.commons.xpuzzle.components.renderer.CollectionServicesRenderer.ColorUtilsCompanion
            int r11 = r11 + 33
            int r12 = r11 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.CollectionServicesRenderer.IsEnabledMessageCompanion = r12
            int r11 = r11 % r1
            if (r11 != 0) goto L5c
            java.lang.String r11 = r13.getId()
            java.lang.String r12 = r13.getPath()
            r13 = 59
            int r13 = r13 / r9
            if (r12 != 0) goto L70
            goto L66
        L5c:
            java.lang.String r11 = r13.getId()
            java.lang.String r12 = r13.getPath()
            if (r12 != 0) goto L70
        L66:
            int r12 = br.com.xpinc.commons.xpuzzle.components.renderer.CollectionServicesRenderer.IsEnabledMessageCompanion
            int r12 = r12 + 7
            int r13 = r12 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.CollectionServicesRenderer.ColorUtilsCompanion = r13
            int r12 = r12 % r1
            goto L71
        L70:
            r0 = r12
        L71:
            r10.invoke(r11, r0)
        L74:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.renderer.CollectionServicesRenderer.FlutterError(br.com.xpinc.commons.xpuzzle.view.collectionservices.CollectionSomaCardServiceView, br.com.xpinc.commons.xpuzzle.components.renderer.CollectionServicesRenderer, br.com.xpinc.commons.xpuzzle.components.renderer.CollectionServicesViewHolder, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO):kotlin.Unit");
    }

    private static CollectionServicesViewHolder IsEnabledMessage(ViewGroup p0, IAnalytics p1, Function2<? super String, ? super String, Unit> p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        CollectionSomaCardServiceView collectionSomaCardServiceView = new CollectionSomaCardServiceView(context, null, 0, 0, 14, null);
        collectionSomaCardServiceView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        CollectionServicesViewHolder collectionServicesViewHolder = new CollectionServicesViewHolder(collectionSomaCardServiceView, p1, p2);
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return collectionServicesViewHolder;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        int i = 2 % 2;
        List listListOf = CollectionsKt.listOf(new SomaCardServiceVO(((StateComponent.State) objArr[0]).name(), null, null, null, null, null, null));
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return listListOf;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static void ColorUtilsCompanion(final CollectionSomaCardServiceView p0, final XPuzzleStyle p1) {
        int i = 2 % 2;
        p0.post(new Runnable() { // from class: br.com.xpinc.commons.xpuzzle.components.renderer.CollectionServicesRenderer$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 39;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                CollectionServicesRenderer.ColorUtils(p1, p0);
                int i5 = IsEnabledMessageCompanion + 89;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IsEnabledMessageCompanion(XPuzzleStyle xPuzzleStyle, CollectionSomaCardServiceView collectionSomaCardServiceView) {
        String str = "";
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(collectionSomaCardServiceView, "");
        if (xPuzzleStyle != null) {
            ViewExtKt.ColorUtilsCompanion(collectionSomaCardServiceView, xPuzzleStyle.getBounds());
            Context context = collectionSomaCardServiceView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            String backgroundColor = xPuzzleStyle.getBackgroundColor();
            if (backgroundColor == null) {
                int i2 = IsEnabledMessageCompanion + 15;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 7 / 0;
                }
            } else {
                str = backgroundColor;
            }
            Integer numColorUtils = ContextExtKt.ColorUtils(context, str);
            if (numColorUtils != null) {
                int i4 = ColorUtilsCompanion + 125;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    collectionSomaCardServiceView.setBackgroundColor(ContextCompat.getColor(collectionSomaCardServiceView.getContext(), numColorUtils.intValue()));
                } else {
                    collectionSomaCardServiceView.setBackgroundColor(ContextCompat.getColor(collectionSomaCardServiceView.getContext(), numColorUtils.intValue()));
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }
        }
    }

    private static void ColorUtils(final CollectionSomaCardServiceView p0, final CollectionSomaCardServicesVO p1, final IAnalytics p2) {
        int i = 2 % 2;
        p0.post(new Runnable() { // from class: br.com.xpinc.commons.xpuzzle.components.renderer.CollectionServicesRenderer$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 105;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                CollectionSomaCardServicesVO collectionSomaCardServicesVO = p1;
                if (i4 != 0) {
                    CollectionServicesRenderer.FlutterError(collectionSomaCardServicesVO, p0, p2);
                    return;
                }
                CollectionServicesRenderer.FlutterError(collectionSomaCardServicesVO, p0, p2);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final void ColorUtils(final CollectionSomaCardServicesVO collectionSomaCardServicesVO, final CollectionSomaCardServiceView collectionSomaCardServiceView, final IAnalytics iAnalytics) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(collectionSomaCardServiceView, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(collectionSomaCardServiceView, "");
        if (collectionSomaCardServicesVO != null) {
            collectionSomaCardServiceView.setOnItemClick(new Function2() { // from class: br.com.xpinc.commons.xpuzzle.components.renderer.CollectionServicesRenderer$$ExternalSyntheticLambda3
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessageCompanion + 57;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    CollectionSomaCardServicesVO collectionSomaCardServicesVO2 = collectionSomaCardServicesVO;
                    if (i5 != 0) {
                        return CollectionServicesRenderer.FlutterError(collectionSomaCardServicesVO2, iAnalytics, collectionSomaCardServiceView, ((Integer) obj).intValue(), (String) obj2);
                    }
                    CollectionServicesRenderer.FlutterError(collectionSomaCardServicesVO2, iAnalytics, collectionSomaCardServiceView, ((Integer) obj).intValue(), (String) obj2);
                    throw null;
                }
            });
        }
        int i3 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0034 A[PHI: r4
      0x0034: PHI (r4v2 java.util.List<br.com.xpinc.commons.xpuzzle.components.model.CollectionSomaCardServiceVO>) = 
      (r4v1 java.util.List<br.com.xpinc.commons.xpuzzle.components.model.CollectionSomaCardServiceVO>)
      (r4v14 java.util.List<br.com.xpinc.commons.xpuzzle.components.model.CollectionSomaCardServiceVO>)
     binds: [B:8:0x0032, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtils(br.com.xpinc.commons.xpuzzle.components.model.CollectionSomaCardServicesVO r4, br.com.xpinc.mobile.commons.analytics.IAnalytics r5, br.com.xpinc.commons.xpuzzle.view.collectionservices.CollectionSomaCardServiceView r6, int r7, java.lang.String r8) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.xpuzzle.components.renderer.CollectionServicesRenderer.ColorUtilsCompanion
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.CollectionServicesRenderer.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r3)
            java.util.List r4 = r4.getItems()
            r1 = 45
            int r1 = r1 / 0
            if (r4 == 0) goto L41
            goto L34
        L25:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r3)
            java.util.List r4 = r4.getItems()
            if (r4 == 0) goto L41
        L34:
            java.lang.Object r4 = kotlin.collections.CollectionsKt.getOrNull(r4, r7)
            br.com.xpinc.commons.xpuzzle.components.model.CollectionSomaCardServiceVO r4 = (br.com.xpinc.commons.xpuzzle.components.model.CollectionSomaCardServiceVO) r4
            if (r4 == 0) goto L41
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel r4 = r4.getAnalytics()
            goto L42
        L41:
            r4 = r2
        L42:
            if (r5 == 0) goto L5f
            int r7 = br.com.xpinc.commons.xpuzzle.components.renderer.CollectionServicesRenderer.IsEnabledMessageCompanion
            int r7 = r7 + 103
            int r1 = r7 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.CollectionServicesRenderer.ColorUtilsCompanion = r1
            int r7 = r7 % r0
            if (r4 == 0) goto L53
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction r2 = r4.getUserAction()
        L53:
            br.com.xpinc.mobile.commons.dynamic.extensions.AnalyticsExtensionsKt.IsEnabledMessageCompanion(r5, r2)
            int r4 = br.com.xpinc.commons.xpuzzle.components.renderer.CollectionServicesRenderer.IsEnabledMessageCompanion
            int r4 = r4 + 61
            int r5 = r4 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.CollectionServicesRenderer.ColorUtilsCompanion = r5
            int r4 = r4 % r0
        L5f:
            android.net.Uri r4 = br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.IsEnabledMessageCompanion(r8)
            android.content.Intent r4 = br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.ColorUtils(r4)
            android.content.Context r5 = r6.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r3)
            br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.IsEnabledMessage(r4, r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.renderer.CollectionServicesRenderer.ColorUtils(br.com.xpinc.commons.xpuzzle.components.model.CollectionSomaCardServicesVO, br.com.xpinc.mobile.commons.analytics.IAnalytics, br.com.xpinc.commons.xpuzzle.view.collectionservices.CollectionSomaCardServiceView, int, java.lang.String):kotlin.Unit");
    }

    private static List<SomaCardServiceVO> IsEnabledMessage(List<CollectionSomaCardServiceVO> p0) {
        int i = 2 % 2;
        List<CollectionSomaCardServiceVO> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        for (CollectionSomaCardServiceVO collectionSomaCardServiceVO : list) {
            arrayList.add(new SomaCardServiceVO(collectionSomaCardServiceVO.getTitle(), collectionSomaCardServiceVO.getDescription(), collectionSomaCardServiceVO.getTag(), collectionSomaCardServiceVO.getAction(), collectionSomaCardServiceVO.getIcon(), null, null));
        }
        ArrayList arrayList2 = arrayList;
        int i4 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return arrayList2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        CollectionSomaCardServiceView collectionSomaCardServiceView = (CollectionSomaCardServiceView) objArr[0];
        CollectionServicesRenderer collectionServicesRenderer = (CollectionServicesRenderer) objArr[1];
        CollectionServicesViewHolder collectionServicesViewHolder = (CollectionServicesViewHolder) objArr[2];
        XPuzzleVO xPuzzleVO = (XPuzzleVO) objArr[3];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(collectionSomaCardServiceView, collectionServicesRenderer, collectionServicesViewHolder, xPuzzleVO);
        }
        FlutterError(collectionSomaCardServiceView, collectionServicesRenderer, collectionServicesViewHolder, xPuzzleVO);
        throw null;
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder ColorUtilsCompanion(ViewGroup viewGroup, IAnalytics iAnalytics, Function2 function2) {
        return (RecyclerView.ViewHolder) ColorUtilsCompanion(a.IsEnabledMessageCompanion(), 1298693187, a.IsEnabledMessageCompanion(), new Object[]{this, viewGroup, iAnalytics, function2}, a.IsEnabledMessageCompanion(), -1298693187, a.IsEnabledMessageCompanion());
    }

    private static List<SomaCardServiceVO> ColorUtils(StateComponent.State p0) {
        return (List) ColorUtilsCompanion(a.IsEnabledMessageCompanion(), -1992049221, a.IsEnabledMessageCompanion(), new Object[]{p0}, a.IsEnabledMessageCompanion(), 1992049222, a.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit ColorUtils(CollectionSomaCardServiceView collectionSomaCardServiceView, CollectionServicesRenderer collectionServicesRenderer, CollectionServicesViewHolder collectionServicesViewHolder, XPuzzleVO xPuzzleVO) {
        return (Unit) ColorUtilsCompanion(a.IsEnabledMessageCompanion(), -747774434, a.IsEnabledMessageCompanion(), new Object[]{collectionSomaCardServiceView, collectionServicesRenderer, collectionServicesViewHolder, xPuzzleVO}, a.IsEnabledMessageCompanion(), 747774436, a.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ void ColorUtils(XPuzzleStyle xPuzzleStyle, CollectionSomaCardServiceView collectionSomaCardServiceView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(xPuzzleStyle, collectionSomaCardServiceView);
        if (i3 == 0) {
            int i4 = 63 / 0;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        static {
            int[] iArr = new int[XPuzzleState.values().length];
            try {
                iArr[XPuzzleState.SUCCESS.ordinal()] = 1;
                int i = ColorUtilsCompanion + 1;
                FlutterError = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[XPuzzleState.STATIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[XPuzzleState.LOADING.ordinal()] = 3;
                int i4 = FlutterError + 89;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i6 = ColorUtilsCompanion + 75;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 15 / 0;
            }
        }
    }

    public static /* synthetic */ Unit FlutterError(CollectionSomaCardServicesVO collectionSomaCardServicesVO, IAnalytics iAnalytics, CollectionSomaCardServiceView collectionSomaCardServiceView, int i, String str) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Unit unitColorUtils = ColorUtils(collectionSomaCardServicesVO, iAnalytics, collectionSomaCardServiceView, i, str);
        if (i4 != 0) {
            int i5 = 75 / 0;
        }
        return unitColorUtils;
    }

    public static /* synthetic */ void FlutterError(CollectionSomaCardServicesVO collectionSomaCardServicesVO, CollectionSomaCardServiceView collectionSomaCardServiceView, IAnalytics iAnalytics) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(collectionSomaCardServicesVO, collectionSomaCardServiceView, iAnalytics);
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}

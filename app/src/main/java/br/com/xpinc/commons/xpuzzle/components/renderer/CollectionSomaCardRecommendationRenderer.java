package br.com.xpinc.commons.xpuzzle.components.renderer;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt;
import br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt;
import br.com.xpinc.commons.xpuzzle.components.model.CollectionSomaCardRecommendationVO;
import br.com.xpinc.commons.xpuzzle.components.model.SomaCardRecommendationItemVO;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStyle;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import br.com.xpinc.commons.xpuzzle.dynamic.renderer.ClickViewRenderer;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction;
import br.com.xpinc.mobile.commons.dynamic.extensions.AnalyticsExtensionsKt;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00102\b\u0010\b\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013JK\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00152*\u0010\n\u001a&\u0012\t\u0012\u00070\u0017¢\u0006\u0002\b\u0018\u0012\t\u0012\u00070\u0017¢\u0006\u0002\b\u0018\u0012\u0004\u0012\u00020\r\u0018\u00010\u0016j\u0004\u0018\u0001`\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001b"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/CollectionSomaCardRecommendationRenderer;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ClickViewRenderer;", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/CollectionSomaCardRecommendationViewHolder;", "Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaCardRecommendationVO;", "<init>", "()V", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "p0", "p1", "", "p2", "", "p3", "", "IsEnabledMessage", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;Lbr/com/xpinc/commons/xpuzzle/components/renderer/CollectionSomaCardRecommendationViewHolder;)V", "Landroidx/recyclerview/widget/RecyclerView;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;", "IsEnabledMessageCompanion", "(Landroidx/recyclerview/widget/RecyclerView;Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;)V", "Landroid/view/ViewGroup;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/RequestContent;", "FlutterError", "(Landroid/view/ViewGroup;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)Lbr/com/xpinc/commons/xpuzzle/components/renderer/CollectionSomaCardRecommendationViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CollectionSomaCardRecommendationRenderer extends ClickViewRenderer<CollectionSomaCardRecommendationViewHolder, CollectionSomaCardRecommendationVO> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder ColorUtilsCompanion(ViewGroup viewGroup, IAnalytics iAnalytics, Function2 function2) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CollectionSomaCardRecommendationViewHolder collectionSomaCardRecommendationViewHolderFlutterError = FlutterError(viewGroup, iAnalytics);
        int i4 = ColorUtils + 21;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return collectionSomaCardRecommendationViewHolderFlutterError;
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ void ColorUtilsCompanion(XPuzzleVO xPuzzleVO, RecyclerView.ViewHolder viewHolder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(xPuzzleVO, (CollectionSomaCardRecommendationViewHolder) viewHolder);
        int i4 = ColorUtils + 49;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public CollectionSomaCardRecommendationRenderer() {
        super("CollectionCardRecommendation");
    }

    private static final Unit FlutterError(CollectionSomaCardRecommendationViewHolder collectionSomaCardRecommendationViewHolder, CollectionSomaCardRecommendationRenderer collectionSomaCardRecommendationRenderer, CollectionSomaCardRecommendationVO collectionSomaCardRecommendationVO, XPuzzleVO xPuzzleVO, SomaCardRecommendationItemVO somaCardRecommendationItemVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        FlutterError = i2 % 128;
        AnalyticsUserInteraction userAction = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(collectionSomaCardRecommendationViewHolder, "");
            Intrinsics.checkNotNullParameter(collectionSomaCardRecommendationRenderer, "");
            Intrinsics.checkNotNullParameter(collectionSomaCardRecommendationVO, "");
            Intrinsics.checkNotNullParameter(xPuzzleVO, "");
            Intrinsics.checkNotNullParameter(somaCardRecommendationItemVO, "");
            collectionSomaCardRecommendationViewHolder.IsEnabledMessageCompanion();
            somaCardRecommendationItemVO.getAnalyticsModel();
            throw null;
        }
        Intrinsics.checkNotNullParameter(collectionSomaCardRecommendationViewHolder, "");
        Intrinsics.checkNotNullParameter(collectionSomaCardRecommendationRenderer, "");
        Intrinsics.checkNotNullParameter(collectionSomaCardRecommendationVO, "");
        Intrinsics.checkNotNullParameter(xPuzzleVO, "");
        Intrinsics.checkNotNullParameter(somaCardRecommendationItemVO, "");
        IAnalytics iAnalyticsIsEnabledMessageCompanion = collectionSomaCardRecommendationViewHolder.IsEnabledMessageCompanion();
        AnalyticsModel analyticsModel = somaCardRecommendationItemVO.getAnalyticsModel();
        if (analyticsModel != null) {
            int i3 = ColorUtils + 21;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                analyticsModel.getUserAction();
                userAction.hashCode();
                throw null;
            }
            userAction = analyticsModel.getUserAction();
        }
        AnalyticsExtensionsKt.IsEnabledMessageCompanion(iAnalyticsIsEnabledMessageCompanion, userAction);
        Context context = collectionSomaCardRecommendationViewHolder.IsEnabledMessage().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        collectionSomaCardRecommendationRenderer.ColorUtilsCompanion(context, collectionSomaCardRecommendationVO, xPuzzleVO.getTag(), collectionSomaCardRecommendationViewHolder.getAdapterPosition(), somaCardRecommendationItemVO.getAction());
        return Unit.INSTANCE;
    }

    private static void IsEnabledMessageCompanion(final RecyclerView p0, final XPuzzleStyle p1) {
        int i = 2 % 2;
        p0.post(new Runnable() { // from class: br.com.xpinc.commons.xpuzzle.components.renderer.CollectionSomaCardRecommendationRenderer$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 45;
                ColorUtils = i3 % 128;
                Object obj = null;
                if (i3 % 2 != 0) {
                    CollectionSomaCardRecommendationRenderer.ColorUtilsCompanion(p1, p0);
                    throw null;
                }
                CollectionSomaCardRecommendationRenderer.ColorUtilsCompanion(p1, p0);
                int i4 = ColorUtilsCompanion + 73;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void FlutterError(XPuzzleStyle xPuzzleStyle, RecyclerView recyclerView) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(recyclerView, "");
        if (xPuzzleStyle != null) {
            ViewExtKt.FlutterError(recyclerView, xPuzzleStyle.getBounds());
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            String backgroundColor = xPuzzleStyle.getBackgroundColor();
            Integer numColorUtils = ContextExtKt.ColorUtils(context, backgroundColor != null ? backgroundColor : "");
            if (numColorUtils != null) {
                int i2 = FlutterError + 29;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                recyclerView.setBackgroundColor(ContextCompat.getColor(recyclerView.getContext(), numColorUtils.intValue()));
            }
        }
        int i4 = ColorUtils + 99;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 68 / 0;
        }
    }

    private static CollectionSomaCardRecommendationViewHolder FlutterError(ViewGroup viewGroup, IAnalytics iAnalytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        RecyclerView recyclerView = new RecyclerView(viewGroup.getContext());
        recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        CollectionSomaCardRecommendationViewHolder collectionSomaCardRecommendationViewHolder = new CollectionSomaCardRecommendationViewHolder(recyclerView, iAnalytics);
        int i2 = ColorUtils + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return collectionSomaCardRecommendationViewHolder;
    }

    private void IsEnabledMessage(final XPuzzleVO xPuzzleVO, final CollectionSomaCardRecommendationViewHolder collectionSomaCardRecommendationViewHolder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPuzzleVO, "");
        Intrinsics.checkNotNullParameter(collectionSomaCardRecommendationViewHolder, "");
        Object objConvertValue = new ObjectMapper().convertValue(xPuzzleVO.getData(), (Class<Object>) CollectionSomaCardRecommendationVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xpinc.commons.xpuzzle.components.model.CollectionSomaCardRecommendationVO");
        }
        final CollectionSomaCardRecommendationVO collectionSomaCardRecommendationVO = (CollectionSomaCardRecommendationVO) objConvertValue;
        collectionSomaCardRecommendationViewHolder.FlutterError(xPuzzleVO, collectionSomaCardRecommendationVO, new Function1() { // from class: br.com.xpinc.commons.xpuzzle.components.renderer.CollectionSomaCardRecommendationRenderer$$ExternalSyntheticLambda1
            private static int IsEnabledMessageCompanion = 0;
            private static int Messages_gKt = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = Messages_gKt + 73;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = CollectionSomaCardRecommendationRenderer.IsEnabledMessage(collectionSomaCardRecommendationViewHolder, this, collectionSomaCardRecommendationVO, xPuzzleVO, (SomaCardRecommendationItemVO) obj);
                int i5 = Messages_gKt + 39;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        IsEnabledMessageCompanion(collectionSomaCardRecommendationViewHolder.IsEnabledMessage(), xPuzzleVO.getStyle());
        int i2 = FlutterError + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(CollectionSomaCardRecommendationViewHolder collectionSomaCardRecommendationViewHolder, CollectionSomaCardRecommendationRenderer collectionSomaCardRecommendationRenderer, CollectionSomaCardRecommendationVO collectionSomaCardRecommendationVO, XPuzzleVO xPuzzleVO, SomaCardRecommendationItemVO somaCardRecommendationItemVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(collectionSomaCardRecommendationViewHolder, collectionSomaCardRecommendationRenderer, collectionSomaCardRecommendationVO, xPuzzleVO, somaCardRecommendationItemVO);
        int i4 = FlutterError + 79;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return unitFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(XPuzzleStyle xPuzzleStyle, RecyclerView recyclerView) {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(xPuzzleStyle, recyclerView);
        if (i3 == 0) {
            throw null;
        }
    }
}

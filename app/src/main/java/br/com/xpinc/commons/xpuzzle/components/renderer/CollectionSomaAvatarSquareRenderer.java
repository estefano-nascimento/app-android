package br.com.xpinc.commons.xpuzzle.components.renderer;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt;
import br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt;
import br.com.xpinc.commons.xpuzzle.components.model.CollectionSomaAvatarSquareVO;
import br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemVO;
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
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00102\b\u0010\b\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013JK\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00152*\u0010\n\u001a&\u0012\t\u0012\u00070\u0017¢\u0006\u0002\b\u0018\u0012\t\u0012\u00070\u0017¢\u0006\u0002\b\u0018\u0012\u0004\u0012\u00020\r\u0018\u00010\u0016j\u0004\u0018\u0001`\u0019H\u0016¢\u0006\u0004\b\u0012\u0010\u001a"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/CollectionSomaAvatarSquareRenderer;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ClickViewRenderer;", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/CollectionSomaAvatarSquareViewHolder;", "Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaAvatarSquareVO;", "<init>", "()V", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "p0", "p1", "", "p2", "", "p3", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;Lbr/com/xpinc/commons/xpuzzle/components/renderer/CollectionSomaAvatarSquareViewHolder;)V", "Landroidx/recyclerview/widget/RecyclerView;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;", "FlutterError", "(Landroidx/recyclerview/widget/RecyclerView;Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;)V", "Landroid/view/ViewGroup;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/RequestContent;", "(Landroid/view/ViewGroup;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)Lbr/com/xpinc/commons/xpuzzle/components/renderer/CollectionSomaAvatarSquareViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CollectionSomaAvatarSquareRenderer extends ClickViewRenderer<CollectionSomaAvatarSquareViewHolder, CollectionSomaAvatarSquareVO> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder ColorUtilsCompanion(ViewGroup viewGroup, IAnalytics iAnalytics, Function2 function2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        CollectionSomaAvatarSquareViewHolder collectionSomaAvatarSquareViewHolderFlutterError = FlutterError(viewGroup, iAnalytics);
        int i4 = ColorUtilsCompanion + 69;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return collectionSomaAvatarSquareViewHolderFlutterError;
        }
        throw null;
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(XPuzzleVO xPuzzleVO, RecyclerView.ViewHolder viewHolder) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(xPuzzleVO, (CollectionSomaAvatarSquareViewHolder) viewHolder);
        if (i3 == 0) {
            int i4 = 7 / 0;
        }
        int i5 = FlutterError + 9;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public CollectionSomaAvatarSquareRenderer() {
        super("CollectionSomaAvatarSquare");
    }

    private static final Unit IsEnabledMessageCompanion(CollectionSomaAvatarSquareViewHolder collectionSomaAvatarSquareViewHolder, CollectionSomaAvatarSquareRenderer collectionSomaAvatarSquareRenderer, CollectionSomaAvatarSquareVO collectionSomaAvatarSquareVO, XPuzzleVO xPuzzleVO, SomaAvatarSquareItemVO somaAvatarSquareItemVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(collectionSomaAvatarSquareViewHolder, "");
        Intrinsics.checkNotNullParameter(collectionSomaAvatarSquareRenderer, "");
        Intrinsics.checkNotNullParameter(collectionSomaAvatarSquareVO, "");
        Intrinsics.checkNotNullParameter(xPuzzleVO, "");
        Intrinsics.checkNotNullParameter(somaAvatarSquareItemVO, "");
        IAnalytics iAnalyticsIsEnabledMessageCompanion = collectionSomaAvatarSquareViewHolder.IsEnabledMessageCompanion();
        AnalyticsModel analyticsModel = somaAvatarSquareItemVO.getAnalyticsModel();
        AnalyticsUserInteraction userAction = null;
        if (analyticsModel != null) {
            int i2 = FlutterError + 11;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                analyticsModel.getUserAction();
                userAction.hashCode();
                throw null;
            }
            userAction = analyticsModel.getUserAction();
        } else {
            int i3 = ColorUtilsCompanion + 37;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
        AnalyticsExtensionsKt.IsEnabledMessageCompanion(iAnalyticsIsEnabledMessageCompanion, userAction);
        Context context = collectionSomaAvatarSquareViewHolder.ColorUtils().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        collectionSomaAvatarSquareRenderer.ColorUtilsCompanion(context, collectionSomaAvatarSquareVO, xPuzzleVO.getTag(), collectionSomaAvatarSquareViewHolder.getAdapterPosition(), somaAvatarSquareItemVO.getAction());
        return Unit.INSTANCE;
    }

    private static void FlutterError(final RecyclerView p0, final XPuzzleStyle p1) {
        int i = 2 % 2;
        p0.post(new Runnable() { // from class: br.com.xpinc.commons.xpuzzle.components.renderer.CollectionSomaAvatarSquareRenderer$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 89;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                CollectionSomaAvatarSquareRenderer.ColorUtils(p1, p0);
                int i5 = FlutterError + 125;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = FlutterError + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final void ColorUtilsCompanion(XPuzzleStyle xPuzzleStyle, RecyclerView recyclerView) {
        int i = 2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(recyclerView, "");
        if (xPuzzleStyle != null) {
            int i2 = ColorUtilsCompanion + 83;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            ViewExtKt.FlutterError(recyclerView, xPuzzleStyle.getBounds());
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            String backgroundColor = xPuzzleStyle.getBackgroundColor();
            if (backgroundColor == null) {
                int i4 = ColorUtilsCompanion + 89;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            } else {
                str = backgroundColor;
            }
            Integer numColorUtils = ContextExtKt.ColorUtils(context, str);
            if (numColorUtils != null) {
                int i6 = FlutterError + 77;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    recyclerView.setBackgroundColor(ContextCompat.getColor(recyclerView.getContext(), numColorUtils.intValue()));
                } else {
                    recyclerView.setBackgroundColor(ContextCompat.getColor(recyclerView.getContext(), numColorUtils.intValue()));
                    int i7 = 19 / 0;
                }
            }
        }
    }

    private static CollectionSomaAvatarSquareViewHolder FlutterError(ViewGroup viewGroup, IAnalytics iAnalytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        RecyclerView recyclerView = new RecyclerView(viewGroup.getContext());
        recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        CollectionSomaAvatarSquareViewHolder collectionSomaAvatarSquareViewHolder = new CollectionSomaAvatarSquareViewHolder(recyclerView, iAnalytics);
        int i2 = ColorUtilsCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return collectionSomaAvatarSquareViewHolder;
    }

    private void ColorUtilsCompanion(final XPuzzleVO xPuzzleVO, final CollectionSomaAvatarSquareViewHolder collectionSomaAvatarSquareViewHolder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPuzzleVO, "");
        Intrinsics.checkNotNullParameter(collectionSomaAvatarSquareViewHolder, "");
        Object objConvertValue = new ObjectMapper().convertValue(xPuzzleVO.getData(), (Class<Object>) CollectionSomaAvatarSquareVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xpinc.commons.xpuzzle.components.model.CollectionSomaAvatarSquareVO");
        }
        final CollectionSomaAvatarSquareVO collectionSomaAvatarSquareVO = (CollectionSomaAvatarSquareVO) objConvertValue;
        collectionSomaAvatarSquareViewHolder.ColorUtilsCompanion(xPuzzleVO, collectionSomaAvatarSquareVO, new Function1() { // from class: br.com.xpinc.commons.xpuzzle.components.renderer.CollectionSomaAvatarSquareRenderer$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int WakelockPlusApi = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 77;
                WakelockPlusApi = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = CollectionSomaAvatarSquareRenderer.FlutterError(collectionSomaAvatarSquareViewHolder, this, collectionSomaAvatarSquareVO, xPuzzleVO, (SomaAvatarSquareItemVO) obj);
                int i5 = WakelockPlusApi + 25;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        });
        FlutterError(collectionSomaAvatarSquareViewHolder.ColorUtils(), xPuzzleVO.getStyle());
        int i2 = FlutterError + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 55 / 0;
        }
    }

    public static /* synthetic */ Unit FlutterError(CollectionSomaAvatarSquareViewHolder collectionSomaAvatarSquareViewHolder, CollectionSomaAvatarSquareRenderer collectionSomaAvatarSquareRenderer, CollectionSomaAvatarSquareVO collectionSomaAvatarSquareVO, XPuzzleVO xPuzzleVO, SomaAvatarSquareItemVO somaAvatarSquareItemVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(collectionSomaAvatarSquareViewHolder, collectionSomaAvatarSquareRenderer, collectionSomaAvatarSquareVO, xPuzzleVO, somaAvatarSquareItemVO);
        int i4 = ColorUtilsCompanion + 97;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void ColorUtils(XPuzzleStyle xPuzzleStyle, RecyclerView recyclerView) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(xPuzzleStyle, recyclerView);
        if (i3 == 0) {
            throw null;
        }
    }
}

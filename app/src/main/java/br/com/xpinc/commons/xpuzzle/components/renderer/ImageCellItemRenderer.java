package br.com.xpinc.commons.xpuzzle.components.renderer;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.components.ImageCellItemComponentViewKt;
import br.com.xpinc.commons.xpuzzle.components.model.ImageCellItemVO;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStateKt;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import br.com.xpinc.commons.xpuzzle.dynamic.renderer.ActionViewRenderer;
import br.com.xpinc.commons.xpuzzle.view.imagecellitem.ImageCellItemView;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJK\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00102*\u0010\t\u001a&\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0013\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0013\u0012\u0004\u0012\u00020\f\u0018\u00010\u0011j\u0004\u0018\u0001`\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/ImageCellItemRenderer;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ActionViewRenderer;", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/ImageCellItemViewHolder;", "<init>", "()V", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "p0", "p1", "", "p2", "", "p3", "", "IsEnabledMessage", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;Lbr/com/xpinc/commons/xpuzzle/components/renderer/ImageCellItemViewHolder;)V", "Landroid/view/ViewGroup;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/RequestContent;", "ColorUtils", "(Landroid/view/ViewGroup;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)Lbr/com/xpinc/commons/xpuzzle/components/renderer/ImageCellItemViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ImageCellItemRenderer extends ActionViewRenderer<ImageCellItemViewHolder> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public ImageCellItemRenderer() {
        super("ImageCellItem");
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder ColorUtilsCompanion(ViewGroup viewGroup, IAnalytics iAnalytics, Function2 function2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ImageCellItemViewHolder imageCellItemViewHolderColorUtils = ColorUtils(viewGroup, iAnalytics);
        int i4 = FlutterError + 65;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return imageCellItemViewHolderColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ void ColorUtilsCompanion(XPuzzleVO xPuzzleVO, RecyclerView.ViewHolder viewHolder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(xPuzzleVO, (ImageCellItemViewHolder) viewHolder);
        if (i3 != 0) {
            int i4 = 94 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void ColorUtils(br.com.xpinc.commons.xpuzzle.components.renderer.ImageCellItemViewHolder r5, br.com.xpinc.commons.xpuzzle.components.model.ImageCellItemVO r6, br.com.xpinc.commons.xpuzzle.components.renderer.ImageCellItemRenderer r7, br.com.xpinc.commons.xpuzzle.view.imagecellitem.ImageCellItemView r8, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            br.com.xpinc.mobile.commons.analytics.IAnalytics r5 = r5.ColorUtils()
            r2 = 0
            if (r6 == 0) goto L32
            int r3 = br.com.xpinc.commons.xpuzzle.components.renderer.ImageCellItemRenderer.ColorUtilsCompanion
            int r3 = r3 + 49
            int r4 = r3 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.ImageCellItemRenderer.FlutterError = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L2e
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel r3 = r6.getAnalyticsModel()
            if (r3 == 0) goto L32
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction r3 = r3.getUserAction()
            goto L33
        L2e:
            r6.getAnalyticsModel()
            throw r2
        L32:
            r3 = r2
        L33:
            br.com.xpinc.mobile.commons.dynamic.extensions.AnalyticsExtensionsKt.IsEnabledMessageCompanion(r5, r3)
            android.content.Context r5 = r8.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r1)
            if (r6 == 0) goto L5f
            int r8 = br.com.xpinc.commons.xpuzzle.components.renderer.ImageCellItemRenderer.ColorUtilsCompanion
            int r8 = r8 + 29
            int r1 = r8 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.ImageCellItemRenderer.FlutterError = r1
            int r8 = r8 % r0
            if (r8 != 0) goto L58
            java.lang.String r6 = r6.getAction()
            int r8 = br.com.xpinc.commons.xpuzzle.components.renderer.ImageCellItemRenderer.ColorUtilsCompanion
            int r8 = r8 + 29
            int r1 = r8 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.ImageCellItemRenderer.FlutterError = r1
            int r8 = r8 % r0
            goto L60
        L58:
            r6.getAction()
            r2.hashCode()
            throw r2
        L5f:
            r6 = r2
        L60:
            java.lang.String r8 = r9.getTag()
            r7.ColorUtils(r5, r6, r8)
            int r5 = br.com.xpinc.commons.xpuzzle.components.renderer.ImageCellItemRenderer.ColorUtilsCompanion
            int r5 = r5 + 83
            int r6 = r5 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.ImageCellItemRenderer.FlutterError = r6
            int r5 = r5 % r0
            if (r5 != 0) goto L73
            return
        L73:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.renderer.ImageCellItemRenderer.ColorUtils(br.com.xpinc.commons.xpuzzle.components.renderer.ImageCellItemViewHolder, br.com.xpinc.commons.xpuzzle.components.model.ImageCellItemVO, br.com.xpinc.commons.xpuzzle.components.renderer.ImageCellItemRenderer, br.com.xpinc.commons.xpuzzle.view.imagecellitem.ImageCellItemView, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO):void");
    }

    private void IsEnabledMessage(final XPuzzleVO xPuzzleVO, final ImageCellItemViewHolder imageCellItemViewHolder) {
        ImageCellItemVO imageCellItemVO;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPuzzleVO, "");
        Intrinsics.checkNotNullParameter(imageCellItemViewHolder, "");
        final ImageCellItemView imageCellItemViewFlutterError = imageCellItemViewHolder.FlutterError();
        XPuzzleState.Companion companion = XPuzzleState.INSTANCE;
        XPuzzleState xPuzzleStateIsEnabledMessageCompanion = XPuzzleState.Companion.IsEnabledMessageCompanion(xPuzzleVO.getState());
        imageCellItemViewFlutterError.setCurrentState(XPuzzleStateKt.FlutterError(xPuzzleStateIsEnabledMessageCompanion));
        ImageCellItemComponentViewKt.ColorUtilsCompanion(imageCellItemViewFlutterError, xPuzzleVO.getStyle());
        Object data = xPuzzleVO.getData();
        if (data != null) {
            Object objConvertValue = new ObjectMapper().convertValue(data, (Class<Object>) ImageCellItemVO.class);
            if (objConvertValue == null) {
                throw new NullPointerException("null cannot be cast to non-null type br.com.xpinc.commons.xpuzzle.components.model.ImageCellItemVO");
            }
            imageCellItemVO = (ImageCellItemVO) objConvertValue;
        } else {
            imageCellItemVO = null;
        }
        int i4 = WhenMappings.$EnumSwitchMapping$0[xPuzzleStateIsEnabledMessageCompanion.ordinal()];
        if (i4 != 1) {
            int i5 = FlutterError + 17;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0 ? i4 != 2 : i4 != 4) {
                imageCellItemViewFlutterError.setOnClickListener(null);
                int i6 = ColorUtilsCompanion + 101;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return;
            }
        }
        final ImageCellItemVO imageCellItemVO2 = imageCellItemVO;
        imageCellItemViewFlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.commons.xpuzzle.components.renderer.ImageCellItemRenderer$$ExternalSyntheticLambda0
            private static int ToggleMessageCompanion = 1;
            private static int WakelockPlusApi;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = 2 % 2;
                int i9 = ToggleMessageCompanion + 113;
                WakelockPlusApi = i9 % 128;
                int i10 = i9 % 2;
                ImageCellItemRenderer.ColorUtilsCompanion(imageCellItemViewHolder, imageCellItemVO2, this, imageCellItemViewFlutterError, xPuzzleVO, view);
                int i11 = ToggleMessageCompanion + 5;
                WakelockPlusApi = i11 % 128;
                if (i11 % 2 != 0) {
                    throw null;
                }
            }
        });
        ImageCellItemComponentViewKt.FlutterError(imageCellItemViewFlutterError, imageCellItemVO);
    }

    private static ImageCellItemViewHolder ColorUtils(ViewGroup viewGroup, IAnalytics iAnalytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ImageCellItemView imageCellItemView = new ImageCellItemView(context, null, 0, 0, 14, null);
        imageCellItemView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        ImageCellItemViewHolder imageCellItemViewHolder = new ImageCellItemViewHolder(imageCellItemView, iAnalytics);
        int i2 = ColorUtilsCompanion + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return imageCellItemViewHolder;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[XPuzzleState.values().length];
            try {
                iArr[XPuzzleState.SUCCESS.ordinal()] = 1;
                int i = ColorUtils + 67;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[XPuzzleState.STATIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = ColorUtils + 27;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ void ColorUtils(ImageCellItemViewHolder imageCellItemViewHolder, ImageCellItemVO imageCellItemVO, ImageCellItemRenderer imageCellItemRenderer, ImageCellItemView imageCellItemView, XPuzzleVO xPuzzleVO, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(imageCellItemViewHolder, imageCellItemVO, imageCellItemRenderer, imageCellItemView, xPuzzleVO);
            Callback.onClick_exit();
            int i4 = FlutterError + 7;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(ImageCellItemViewHolder imageCellItemViewHolder, ImageCellItemVO imageCellItemVO, ImageCellItemRenderer imageCellItemRenderer, ImageCellItemView imageCellItemView, XPuzzleVO xPuzzleVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(imageCellItemViewHolder, imageCellItemVO, imageCellItemRenderer, imageCellItemView, xPuzzleVO, view);
        int i4 = FlutterError + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

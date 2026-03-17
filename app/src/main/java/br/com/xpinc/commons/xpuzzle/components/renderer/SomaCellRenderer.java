package br.com.xpinc.commons.xpuzzle.components.renderer;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.xpviewcomponents.databinding.ItemRadioBinding;
import br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt;
import br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt;
import br.com.xpinc.commons.xpuzzle.components.model.SomaCellImageTypeData;
import br.com.xpinc.commons.xpuzzle.components.model.SomaCellVO;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleBounds;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStateKt;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStyle;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import br.com.xpinc.commons.xpuzzle.dynamic.renderer.ClickViewRenderer;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction;
import br.com.xpinc.mobile.commons.dynamic.extensions.AnalyticsExtensionsKt;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.xpinc.soma.cells.cell.SomaCell;
import com.xpinc.soma.cells.cell.SomaCellControlType;
import com.xpinc.soma.cells.cell.SomaCellImageType;
import com.xpinc.soma.cells.cell.SomaCellSkeletonType;
import com.xpinc.soma.cells.cell.SomaCellSkeletonVO;
import com.xpinc.soma.utils.Style;
import com.xpinc.soma.utils.StyleTextExtensionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 &2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00102\b\u0010\b\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u0007\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0012\u001a\u00020\u00192\b\u0010\u0007\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u0012\u0010\u001aJ!\u0010\u000e\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u001b2\b\u0010\b\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u000e\u0010\u001eJK\u0010$\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u001f2\u0006\u0010\b\u001a\u00020 2*\u0010\n\u001a&\u0012\t\u0012\u00070\u0014¢\u0006\u0002\b\"\u0012\t\u0012\u00070\u0014¢\u0006\u0002\b\"\u0012\u0004\u0012\u00020\r\u0018\u00010!j\u0004\u0018\u0001`#H\u0016¢\u0006\u0004\b$\u0010%"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCellRenderer;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ClickViewRenderer;", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCellViewHolder;", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellVO;", "<init>", "()V", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "p0", "p1", "", "p2", "", "p3", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCellViewHolder;)V", "Lcom/xpinc/soma/cells/cell/SomaCell;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;", "ColorUtils", "(Lcom/xpinc/soma/cells/cell/SomaCell;Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;)V", "", "Lcom/xpinc/soma/cells/cell/SomaCellSkeletonType;", "IsEnabledMessage", "(Ljava/lang/String;)Lcom/xpinc/soma/cells/cell/SomaCellSkeletonType;", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellControlType;", "Lcom/xpinc/soma/cells/cell/SomaCellControlType;", "(Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellControlType;)Lcom/xpinc/soma/cells/cell/SomaCellControlType;", "Landroid/content/Context;", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellImageType;", "Lcom/xpinc/soma/cells/cell/SomaCellImageType;", "(Landroid/content/Context;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellImageType;)Lcom/xpinc/soma/cells/cell/SomaCellImageType;", "Landroid/view/ViewGroup;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/RequestContent;", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCellViewHolder;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCellRenderer extends ClickViewRenderer<SomaCellViewHolder, SomaCellVO> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i6;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = ~i5;
        int i11 = ~(i8 | i10);
        int i12 = i9 | i11;
        int i13 = (~(i5 | i8 | i6)) | (~(i7 | i4)) | (~(i10 | i7));
        int i14 = i6 + i4 + i + ((-1336646162) * i2) + (1706069763 * i3);
        int i15 = i14 * i14;
        int i16 = ((i6 * (-1709230891)) - 203685888) + ((-1709230891) * i4) + ((-1137600936) * i12) + (568800468 * i11) + ((-568800468) * i13) + (2016935936 * i) + ((-602931200) * i2) + ((-1331167232) * i3) + ((-1604583424) * i15);
        int i17 = ((i6 * 112646815) - 831444653) + (i4 * 112646815) + (i12 * 520) + (i11 * (-260)) + (i13 * 260) + (i * 112647075) + (i2 * (-2078048118)) + (i3 * (-2015059991)) + (i15 * (-829161472));
        return i16 + ((i17 * i17) * (-1266417664)) != 1 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr);
    }

    public SomaCellRenderer() {
        super("SomaCell");
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder ColorUtilsCompanion(ViewGroup viewGroup, IAnalytics iAnalytics, Function2 function2) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SomaCellViewHolder somaCellViewHolderIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewGroup, iAnalytics);
        int i4 = ColorUtils + 77;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return somaCellViewHolderIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(XPuzzleVO xPuzzleVO, RecyclerView.ViewHolder viewHolder) {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(xPuzzleVO, (SomaCellViewHolder) viewHolder);
        if (i3 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        AnalyticsUserInteraction userAction;
        SomaCellViewHolder somaCellViewHolder = (SomaCellViewHolder) objArr[0];
        SomaCellVO somaCellVO = (SomaCellVO) objArr[1];
        SomaCellRenderer somaCellRenderer = (SomaCellRenderer) objArr[2];
        SomaCell somaCell = (SomaCell) objArr[3];
        XPuzzleVO xPuzzleVO = (XPuzzleVO) objArr[4];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaCellViewHolder, "");
        Intrinsics.checkNotNullParameter(somaCellVO, "");
        Intrinsics.checkNotNullParameter(somaCellRenderer, "");
        Intrinsics.checkNotNullParameter(somaCell, "");
        Intrinsics.checkNotNullParameter(xPuzzleVO, "");
        IAnalytics iAnalyticsIsEnabledMessageCompanion = somaCellViewHolder.IsEnabledMessageCompanion();
        AnalyticsModel analytics = somaCellVO.getAnalytics();
        if (analytics != null) {
            int i2 = FlutterError + 3;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            userAction = analytics.getUserAction();
            int i4 = FlutterError + 111;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } else {
            int i6 = FlutterError + 125;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            userAction = null;
        }
        AnalyticsExtensionsKt.IsEnabledMessageCompanion(iAnalyticsIsEnabledMessageCompanion, userAction);
        Context context = somaCell.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        somaCellRenderer.ColorUtilsCompanion(context, somaCellVO, xPuzzleVO.getTag(), somaCellViewHolder.getAdapterPosition(), somaCellVO.getAction());
        return Unit.INSTANCE;
    }

    private void ColorUtilsCompanion(final XPuzzleVO xPuzzleVO, final SomaCellViewHolder somaCellViewHolder) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPuzzleVO, "");
        Intrinsics.checkNotNullParameter(somaCellViewHolder, "");
        final SomaCell somaCellColorUtils = somaCellViewHolder.ColorUtils();
        XPuzzleState.Companion companion = XPuzzleState.INSTANCE;
        somaCellColorUtils.setCurrentState(XPuzzleStateKt.FlutterError(XPuzzleState.Companion.IsEnabledMessageCompanion(xPuzzleVO.getState())));
        Object data = xPuzzleVO.getData();
        Object obj = null;
        if (data != null) {
            Object objConvertValue = new ObjectMapper().convertValue(data, (Class<Object>) SomaCellVO.class);
            if (objConvertValue == null) {
                throw new NullPointerException("null cannot be cast to non-null type br.com.xpinc.commons.xpuzzle.components.model.SomaCellVO");
            }
            int i4 = FlutterError;
            int i5 = i4 + 11;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            final SomaCellVO somaCellVO = (SomaCellVO) objConvertValue;
            if (somaCellVO != null) {
                int i7 = i4 + 75;
                ColorUtils = i7 % 128;
                if (i7 % 2 != 0) {
                    somaCellVO.getTitle();
                    obj.hashCode();
                    throw null;
                }
                String title = somaCellVO.getTitle();
                if (title == null) {
                    title = "";
                }
                SpannableStringBuilder spannableStringBuilderIsEnabledMessage = StyleTextExtensionKt.IsEnabledMessage(title, new Style[0]);
                String description = somaCellVO.getDescription();
                SpannableStringBuilder spannableStringBuilderIsEnabledMessage2 = description != null ? StyleTextExtensionKt.IsEnabledMessage(description, new Style[0]) : null;
                Boolean hasDivisor = somaCellVO.getHasDivisor();
                boolean zBooleanValue = hasDivisor != null ? hasDivisor.booleanValue() : false;
                String badgeText = somaCellVO.getBadgeText();
                Context context = somaCellColorUtils.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                somaCellColorUtils.setSomaCellVO(new com.xpinc.soma.cells.cell.SomaCellVO(spannableStringBuilderIsEnabledMessage, spannableStringBuilderIsEnabledMessage2, badgeText, zBooleanValue, ColorUtils(somaCellVO.getControlType()), ColorUtilsCompanion(context, somaCellVO.getImageType()), new Function1() { // from class: br.com.xpinc.commons.xpuzzle.components.renderer.SomaCellRenderer$$ExternalSyntheticLambda0
                    private static int WakelockPlusApi = 1;
                    private static int WakelockPlusApiCompanion;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int i8 = 2 % 2;
                        int i9 = WakelockPlusApi + 79;
                        WakelockPlusApiCompanion = i9 % 128;
                        int i10 = i9 % 2;
                        Unit unitFlutterError = SomaCellRenderer.FlutterError(somaCellViewHolder, somaCellVO, this, somaCellColorUtils, xPuzzleVO);
                        int i11 = WakelockPlusApi + 83;
                        WakelockPlusApiCompanion = i11 % 128;
                        if (i11 % 2 == 0) {
                            return unitFlutterError;
                        }
                        throw null;
                    }
                }));
                somaCellColorUtils.setSomaCellSkeletonVO(new SomaCellSkeletonVO((SomaCellSkeletonType) IsEnabledMessageCompanion(ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), -101795542, ItemRadioBinding.IsEnabledMessage(), 101795543, new Object[]{somaCellVO.getSkeleton()})));
            }
        }
        ColorUtils(somaCellColorUtils, xPuzzleVO.getStyle());
        int i8 = FlutterError + 111;
        ColorUtils = i8 % 128;
        if (i8 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static void ColorUtils(final SomaCell p0, final XPuzzleStyle p1) {
        int i = 2 % 2;
        p0.post(new Runnable() { // from class: br.com.xpinc.commons.xpuzzle.components.renderer.SomaCellRenderer$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 93;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SomaCell somaCell = p0;
                if (i4 == 0) {
                    SomaCellRenderer.IsEnabledMessage(somaCell, p1);
                } else {
                    SomaCellRenderer.IsEnabledMessage(somaCell, p1);
                    int i5 = 62 / 0;
                }
            }
        });
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void FlutterError(SomaCell somaCell, XPuzzleStyle xPuzzleStyle) {
        XPuzzleBounds bounds;
        String backgroundColor;
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(somaCell, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(somaCell, "");
        SomaCell somaCell2 = somaCell;
        if (xPuzzleStyle != null) {
            int i3 = FlutterError + 123;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                xPuzzleStyle.getBounds();
                throw null;
            }
            bounds = xPuzzleStyle.getBounds();
        } else {
            bounds = null;
        }
        ViewExtKt.ColorUtilsCompanion(somaCell2, bounds);
        if (xPuzzleStyle != null) {
            int i4 = ColorUtils + 7;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                xPuzzleStyle.getBackgroundColor();
                throw null;
            }
            backgroundColor = xPuzzleStyle.getBackgroundColor();
        } else {
            backgroundColor = null;
        }
        ViewExtKt.ColorUtils(somaCell2, backgroundColor);
        int i5 = FlutterError + 3;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        String str = (String) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -1405959847:
                    if (!(!str.equals("avatar"))) {
                        return SomaCellSkeletonType.ColorUtilsCompanion;
                    }
                    break;
                case -1003783559:
                    str.equals("textOnly");
                    break;
                case -577741570:
                    if (str.equals("picture")) {
                        int i3 = FlutterError + 123;
                        ColorUtils = i3 % 128;
                        if (i3 % 2 == 0) {
                            return SomaCellSkeletonType.ColorUtils;
                        }
                        SomaCellSkeletonType somaCellSkeletonType = SomaCellSkeletonType.ColorUtils;
                        throw null;
                    }
                    break;
                case 3226745:
                    if (str.equals("icon")) {
                        return SomaCellSkeletonType.FlutterError;
                    }
                    break;
            }
        }
        SomaCellSkeletonType somaCellSkeletonType2 = SomaCellSkeletonType.IsEnabledMessageCompanion;
        int i4 = FlutterError + 35;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return somaCellSkeletonType2;
    }

    private static SomaCellControlType ColorUtils(br.com.xpinc.commons.xpuzzle.components.model.SomaCellControlType p0) {
        String type;
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (p0 != null) {
            type = p0.getType();
            int i3 = FlutterError + 121;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        } else {
            type = null;
        }
        if (Intrinsics.areEqual(type, "more")) {
            return new SomaCellControlType.More(null, 1, null);
        }
        if (!Intrinsics.areEqual(type, "chevronRight")) {
            return SomaCellControlType.None.INSTANCE;
        }
        SomaCellControlType.ChevronRight chevronRight = new SomaCellControlType.ChevronRight(null, 1, null);
        int i5 = FlutterError + 15;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return chevronRight;
    }

    private final SomaCellImageType ColorUtilsCompanion(Context p0, br.com.xpinc.commons.xpuzzle.components.model.SomaCellImageType p1) {
        String type;
        String icon;
        int i = 2 % 2;
        if (p1 != null) {
            int i2 = ColorUtils + 21;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            type = p1.getType();
        } else {
            type = null;
        }
        if (Intrinsics.areEqual(type, "icon")) {
            SomaCellImageTypeData data = p1.getData();
            if (data != null && (icon = data.getIcon()) != null) {
                int i4 = FlutterError + 67;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                Integer numFlutterError = ContextExtKt.FlutterError(p0, icon);
                if (numFlutterError != null) {
                    return new SomaCellImageType.Icon(numFlutterError.intValue(), 0, null, 6, null);
                }
            }
        }
        SomaCellImageType.TextOnly textOnly = SomaCellImageType.TextOnly.INSTANCE;
        int i6 = ColorUtils + 63;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return textOnly;
    }

    private static SomaCellViewHolder IsEnabledMessageCompanion(ViewGroup viewGroup, IAnalytics iAnalytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        SomaCell somaCell = new SomaCell(context, null, 0, 0, 14, null);
        somaCell.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        SomaCellViewHolder somaCellViewHolder = new SomaCellViewHolder(somaCell, iAnalytics);
        int i2 = ColorUtils + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return somaCellViewHolder;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCellRenderer$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static SomaCellSkeletonType IsEnabledMessage(String p0) {
        return (SomaCellSkeletonType) IsEnabledMessageCompanion(ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), -101795542, ItemRadioBinding.IsEnabledMessage(), 101795543, new Object[]{p0});
    }

    private static final Unit IsEnabledMessageCompanion(SomaCellViewHolder somaCellViewHolder, SomaCellVO somaCellVO, SomaCellRenderer somaCellRenderer, SomaCell somaCell, XPuzzleVO xPuzzleVO) {
        return (Unit) IsEnabledMessageCompanion(ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), 711605096, ItemRadioBinding.IsEnabledMessage(), -711605096, new Object[]{somaCellViewHolder, somaCellVO, somaCellRenderer, somaCell, xPuzzleVO});
    }

    static {
        int i = IsEnabledMessage + 51;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit FlutterError(SomaCellViewHolder somaCellViewHolder, SomaCellVO somaCellVO, SomaCellRenderer somaCellRenderer, SomaCell somaCell, XPuzzleVO xPuzzleVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), 711605096, ItemRadioBinding.IsEnabledMessage(), -711605096, new Object[]{somaCellViewHolder, somaCellVO, somaCellRenderer, somaCell, xPuzzleVO});
        int i4 = ColorUtils + 19;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ void IsEnabledMessage(SomaCell somaCell, XPuzzleStyle xPuzzleStyle) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(somaCell, xPuzzleStyle);
        if (i3 == 0) {
            int i4 = 21 / 0;
        }
    }
}

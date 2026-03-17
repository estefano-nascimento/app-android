package br.com.xpinc.commons.xpuzzle.components.renderer;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.commons.xpuzzle.components.R;
import br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt;
import br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt;
import br.com.xpinc.commons.xpuzzle.components.model.SomaDialogVO;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleBounds;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStyle;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction;
import br.com.xpinc.mobile.commons.dynamic.extensions.AnalyticsExtensionsKt;
import br.com.xpinc.mobile.commons.dynamiclink.domain.SelectedDynamicLinkEnvironmentImpl_Factory;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJK\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00102*\u0010\t\u001a&\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0013\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0013\u0012\u0004\u0012\u00020\f\u0018\u00010\u0011j\u0004\u0018\u0001`\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019JE\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000b\u001a\u00020\u00102\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\r\u0010\u001eJ\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0015\u0010 J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\r\u0010 J'\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b#\u0010$"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaDialogRenderer;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ViewRenderer;", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaDialogViewHolder;", "<init>", "()V", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "p0", "p1", "", "p2", "", "p3", "", "IsEnabledMessage", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaDialogViewHolder;)V", "Landroid/view/ViewGroup;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/RequestContent;", "ColorUtils", "(Landroid/view/ViewGroup;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaDialogViewHolder;", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaDialogVO;", "ColorUtilsCompanion", "(Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaDialogViewHolder;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaDialogVO;)V", "Lcom/xpinc/soma/buttons/SomaButton;", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsUserInteraction;", "p4", "p5", "(Lcom/xpinc/soma/buttons/SomaButton;ZLjava/lang/String;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsUserInteraction;Ljava/lang/String;)V", "Lcom/xpinc/soma/dialog/SomaDialog;", "(Lcom/xpinc/soma/dialog/SomaDialog;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaDialogVO;)V", "(Lcom/xpinc/soma/dialog/SomaDialog;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaDialogVO;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "Landroidx/viewbinding/ViewBinding;", "FlutterError", "Landroidx/viewbinding/ViewBinding;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaDialogRenderer extends ViewRenderer<SomaDialogViewHolder> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public ViewBinding IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i6;
        int i8 = ~i4;
        int i9 = (~(i7 | i8)) | (~(i6 | i4)) | (~(i3 | i4));
        int i10 = ~i3;
        int i11 = (~(i10 | i4)) | i6;
        int i12 = (~(i4 | i6 | i3)) | (~(i8 | i10));
        int i13 = i6 + i3 + i2 + ((-373584967) * i) + ((-1711780345) * i5);
        int i14 = i13 * i13;
        int i15 = (i6 * 1075882953) + 1902575616 + (1075882953 * i3) + ((-462509112) * i9) + (925018224 * i11) + (462509112 * i12) + (1538392064 * i2) + ((-375259136) * i) + ((-1109524480) * i5) + (585564160 * i14);
        int i16 = ((i6 * 235012993) - 778813113) + (i3 * 235012993) + (i9 * (-632)) + (i11 * 1264) + (i12 * 632) + (i2 * 235013625) + (i * 915899377) + (i5 * (-1709701169)) + (i14 * 1974403072);
        int i17 = i15 + (i16 * i16 * (-848756736));
        return i17 != 1 ? i17 != 2 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
    }

    public SomaDialogRenderer() {
        super("SomaDialog");
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ViewGroup viewGroup = (ViewGroup) objArr[1];
        IAnalytics iAnalytics = (IAnalytics) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaDialogViewHolder somaDialogViewHolderColorUtils = ColorUtils(viewGroup, iAnalytics);
        int i4 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return somaDialogViewHolderColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ void ColorUtilsCompanion(XPuzzleVO xPuzzleVO, RecyclerView.ViewHolder viewHolder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(xPuzzleVO, (SomaDialogViewHolder) viewHolder);
        int i4 = ColorUtilsCompanion + 69;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static SomaDialogViewHolder ColorUtils(ViewGroup viewGroup, IAnalytics iAnalytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        SomaDialog somaDialog = new SomaDialog(context, null, 0, 0, 14, null);
        somaDialog.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        SomaDialogViewHolder somaDialogViewHolder = new SomaDialogViewHolder(somaDialog, iAnalytics);
        int i2 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return somaDialogViewHolder;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion(br.com.xpinc.commons.xpuzzle.components.renderer.SomaDialogViewHolder r13, br.com.xpinc.commons.xpuzzle.components.model.SomaDialogVO r14) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.renderer.SomaDialogRenderer.ColorUtilsCompanion(br.com.xpinc.commons.xpuzzle.components.renderer.SomaDialogViewHolder, br.com.xpinc.commons.xpuzzle.components.model.SomaDialogVO):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessageCompanion(br.com.xpinc.mobile.commons.analytics.IAnalytics r3, br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction r4, java.lang.String r5, com.xpinc.soma.buttons.SomaButton r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaDialogRenderer.ColorUtilsCompanion
            int r1 = r1 + 33
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaDialogRenderer.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            br.com.xpinc.mobile.commons.dynamic.extensions.AnalyticsExtensionsKt.IsEnabledMessageCompanion(r3, r4)
            r3 = 49
            int r3 = r3 / 0
            if (r5 != 0) goto L35
            goto L2b
        L20:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            br.com.xpinc.mobile.commons.dynamic.extensions.AnalyticsExtensionsKt.IsEnabledMessageCompanion(r3, r4)
            if (r5 != 0) goto L35
        L2b:
            int r3 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaDialogRenderer.IsEnabledMessage
            int r3 = r3 + 33
            int r4 = r3 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaDialogRenderer.ColorUtilsCompanion = r4
            int r3 = r3 % r0
            r5 = r2
        L35:
            android.net.Uri r3 = br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.IsEnabledMessageCompanion(r5)
            android.content.Intent r3 = br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.ColorUtils(r3)
            android.content.Context r4 = r6.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.IsEnabledMessage(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.renderer.SomaDialogRenderer.IsEnabledMessageCompanion(br.com.xpinc.mobile.commons.analytics.IAnalytics, br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction, java.lang.String, com.xpinc.soma.buttons.SomaButton):void");
    }

    private static void IsEnabledMessage(final SomaButton p0, boolean p1, String p2, final IAnalytics p3, final AnalyticsUserInteraction p4, final String p5) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (p1) {
            ViewExtentionKt.FlutterError(p0);
            p0.setText(p2);
            p0.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.commons.xpuzzle.components.renderer.SomaDialogRenderer$$ExternalSyntheticLambda1
                private static int IsEnabledMessageCompanion = 0;
                private static int WakelockPlusApi = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = 2 % 2;
                    int i5 = WakelockPlusApi + 121;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    SomaDialogRenderer.IsEnabledMessageCompanion(p3, p4, p5, p0, view);
                    int i7 = IsEnabledMessageCompanion + 73;
                    WakelockPlusApi = i7 % 128;
                    if (i7 % 2 == 0) {
                        throw null;
                    }
                }
            });
        } else {
            ViewExtentionKt.IsEnabledMessageCompanion(p0);
            int i4 = ColorUtilsCompanion + 79;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 1 / 0;
            }
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Drawable drawable;
        boolean z;
        Integer numColorUtils;
        int iIntValue;
        Context context;
        int iIntValue2;
        int iIntValue3 = 0;
        SomaDialog somaDialog = (SomaDialog) objArr[0];
        SomaDialogVO somaDialogVO = (SomaDialogVO) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String icon = somaDialogVO.getIcon();
        String str = icon;
        if (str == null || StringsKt.isBlank(str)) {
            icon = null;
        }
        if (icon != null) {
            Context context2 = somaDialog.getContext();
            Context context3 = somaDialog.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "");
            Integer numFlutterError = ContextExtKt.FlutterError(context3, icon);
            if (numFlutterError != null) {
                int i4 = ColorUtilsCompanion + 57;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    numFlutterError.intValue();
                    throw null;
                }
                iIntValue2 = numFlutterError.intValue();
            } else {
                int i5 = ColorUtilsCompanion + 5;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 3 % 5;
                }
                iIntValue2 = 0;
            }
            drawable = ContextCompat.getDrawable(context2, iIntValue2);
            int i7 = IsEnabledMessage + 69;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
        } else {
            drawable = null;
        }
        somaDialog.setInfoIconDrawable(drawable);
        String iconColor = somaDialogVO.getIconColor();
        String str2 = iconColor;
        if (str2 != null) {
            int i9 = IsEnabledMessage + 1;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            if (StringsKt.isBlank(str2)) {
                int i11 = IsEnabledMessage + 45;
                ColorUtilsCompanion = i11 % 128;
                int i12 = i11 % 2;
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        if (z) {
            iconColor = null;
        }
        if (iconColor != null) {
            int i13 = ColorUtilsCompanion + 75;
            IsEnabledMessage = i13 % 128;
            if (i13 % 2 != 0) {
                context = somaDialog.getContext();
                Context context4 = somaDialog.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "");
                numColorUtils = ContextExtKt.ColorUtils(context4, iconColor);
                iIntValue = numColorUtils != null ? numColorUtils.intValue() : 1;
                iIntValue3 = Integer.valueOf(ContextCompat.getColor(context, iIntValue)).intValue();
            } else {
                Context context5 = somaDialog.getContext();
                Context context6 = somaDialog.getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "");
                numColorUtils = ContextExtKt.ColorUtils(context6, iconColor);
                if (numColorUtils != null) {
                    context = context5;
                    iIntValue3 = Integer.valueOf(ContextCompat.getColor(context, iIntValue)).intValue();
                } else {
                    iIntValue = 0;
                    context = context5;
                    iIntValue3 = Integer.valueOf(ContextCompat.getColor(context, iIntValue)).intValue();
                }
            }
        }
        somaDialog.setInfoIconColor(iIntValue3);
        return null;
    }

    private static final Unit FlutterError(SomaDialogVO somaDialogVO, SomaDialog somaDialog) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaDialogVO, "");
        Intrinsics.checkNotNullParameter(somaDialog, "");
        String rightButtonAction = somaDialogVO.getRightButtonAction();
        if (rightButtonAction == null) {
            int i4 = IsEnabledMessage + 119;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            rightButtonAction = "";
        }
        Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(rightButtonAction));
        Context context = somaDialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, context);
        return Unit.INSTANCE;
    }

    private static void IsEnabledMessage(final SomaDialog p0, final SomaDialogVO p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            if (!p1.isRightButtonLinkButton()) {
                p0.IsEnabledMessageCompanion(null, null);
                return;
            }
            p0.IsEnabledMessageCompanion(p1.getRightTitleButton(), new Function0() { // from class: br.com.xpinc.commons.xpuzzle.components.renderer.SomaDialogRenderer$$ExternalSyntheticLambda0
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessageCompanion + 49;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    Unit unitColorUtils = SomaDialogRenderer.ColorUtils(p1, p0);
                    int i6 = IsEnabledMessage + 115;
                    IsEnabledMessageCompanion = i6 % 128;
                    if (i6 % 2 == 0) {
                        return unitColorUtils;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
            View contentView = p0.getContentView();
            ViewGroup viewGroup = contentView instanceof ViewGroup ? (ViewGroup) contentView : null;
            if (viewGroup != null) {
                int i3 = IsEnabledMessage + 33;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    viewGroup.removeAllViews();
                    return;
                } else {
                    viewGroup.removeAllViews();
                    throw null;
                }
            }
            return;
        }
        p1.isRightButtonLinkButton();
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(IAnalytics iAnalytics, SomaDialogVO somaDialogVO, SomaDialog somaDialog) {
        AnalyticsUserInteraction userAction;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(somaDialogVO, "");
        Intrinsics.checkNotNullParameter(somaDialog, "");
        AnalyticsModel actionButtonAnalytics = somaDialogVO.getActionButtonAnalytics();
        if (actionButtonAnalytics != null) {
            int i2 = IsEnabledMessage + 49;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                userAction = actionButtonAnalytics.getUserAction();
                int i3 = 32 / 0;
            } else {
                userAction = actionButtonAnalytics.getUserAction();
            }
        } else {
            int i4 = IsEnabledMessage + 57;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 / 5;
            }
            userAction = null;
        }
        AnalyticsExtensionsKt.IsEnabledMessageCompanion(iAnalytics, userAction);
        somaDialog.removeAllViews();
        return Unit.INSTANCE;
    }

    private static void ColorUtilsCompanion(final SomaDialog p0, final SomaDialogVO p1, final IAnalytics p2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (p1.getHasCloseButton()) {
            p0.setActionIconDrawable(ContextCompat.getDrawable(p0.getContext(), R.drawable.FlutterError));
            p0.setActionListener(new Function0() { // from class: br.com.xpinc.commons.xpuzzle.components.renderer.SomaDialogRenderer$$ExternalSyntheticLambda2
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 19;
                    ColorUtils = i5 % 128;
                    if (i5 % 2 != 0) {
                        SomaDialogRenderer.IsEnabledMessage(p2, p1, p0);
                        throw null;
                    }
                    Unit unitIsEnabledMessage = SomaDialogRenderer.IsEnabledMessage(p2, p1, p0);
                    int i6 = ColorUtils + 63;
                    ColorUtilsCompanion = i6 % 128;
                    if (i6 % 2 == 0) {
                        int i7 = 37 / 0;
                    }
                    return unitIsEnabledMessage;
                }
            });
            int i4 = IsEnabledMessage + 113;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        p0.setActionIconDrawable(null);
        p0.setActionListener(null);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaDialogRenderer$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private void IsEnabledMessage(XPuzzleVO xPuzzleVO, SomaDialogViewHolder somaDialogViewHolder) {
        XPuzzleBounds bounds;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPuzzleVO, "");
        Intrinsics.checkNotNullParameter(somaDialogViewHolder, "");
        Object objConvertValue = new ObjectMapper().convertValue(xPuzzleVO.getData(), (Class<Object>) SomaDialogVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xpinc.commons.xpuzzle.components.model.SomaDialogVO");
        }
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SomaDialogVO somaDialogVO = (SomaDialogVO) objConvertValue;
        SomaDialog somaDialogIsEnabledMessage = somaDialogViewHolder.IsEnabledMessage();
        SomaDialog somaDialog = somaDialogIsEnabledMessage;
        XPuzzleStyle style = xPuzzleVO.getStyle();
        if (style != null) {
            int i4 = ColorUtilsCompanion + 15;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            bounds = style.getBounds();
        } else {
            bounds = null;
        }
        ViewExtKt.ColorUtilsCompanion(somaDialog, bounds);
        somaDialogIsEnabledMessage.setTitle(somaDialogVO.getTitle());
        somaDialogIsEnabledMessage.setMessage(somaDialogVO.getDescription());
        int iIsEnabledMessage = SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage();
        IsEnabledMessage(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -452300412, iIsEnabledMessage, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 452300414, new Object[]{somaDialogIsEnabledMessage, somaDialogVO});
        ColorUtilsCompanion(somaDialogIsEnabledMessage, somaDialogVO, somaDialogViewHolder.ColorUtils());
        IsEnabledMessage(somaDialogIsEnabledMessage, somaDialogVO);
        ColorUtilsCompanion(somaDialogViewHolder, somaDialogVO);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        IAnalytics iAnalytics = (IAnalytics) objArr[0];
        AnalyticsUserInteraction analyticsUserInteraction = (AnalyticsUserInteraction) objArr[1];
        String str = (String) objArr[2];
        SomaButton somaButton = (SomaButton) objArr[3];
        View view = (View) objArr[4];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(iAnalytics, analyticsUserInteraction, str, somaButton);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 21;
            IsEnabledMessage = i4 % 128;
            Object obj = null;
            if (i4 % 2 == 0) {
                return null;
            }
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder ColorUtilsCompanion(ViewGroup viewGroup, IAnalytics iAnalytics, Function2 function2) {
        Object[] objArr = {this, viewGroup, iAnalytics, function2};
        return (RecyclerView.ViewHolder) IsEnabledMessage(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -1505823374, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 1505823375, objArr);
    }

    private static /* synthetic */ void ColorUtilsCompanion(IAnalytics iAnalytics, AnalyticsUserInteraction analyticsUserInteraction, String str, SomaButton somaButton, View view) {
        int iIsEnabledMessage = SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage();
        IsEnabledMessage(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 1163911690, iIsEnabledMessage, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -1163911690, new Object[]{iAnalytics, analyticsUserInteraction, str, somaButton, view});
    }

    private static void ColorUtils(SomaDialog p0, SomaDialogVO p1) {
        int iIsEnabledMessage = SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage();
        IsEnabledMessage(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -452300412, iIsEnabledMessage, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 452300414, new Object[]{p0, p1});
    }

    static {
        int i = IsEnabledMessageCompanion + 15;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(IAnalytics iAnalytics, SomaDialogVO somaDialogVO, SomaDialog somaDialog) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(iAnalytics, somaDialogVO, somaDialog);
        if (i3 == 0) {
            int i4 = 97 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(SomaDialogVO somaDialogVO, SomaDialog somaDialog) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(somaDialogVO, somaDialog);
        int i4 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(IAnalytics iAnalytics, AnalyticsUserInteraction analyticsUserInteraction, String str, SomaButton somaButton, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage();
        IsEnabledMessage(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 1163911690, iIsEnabledMessage, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -1163911690, new Object[]{iAnalytics, analyticsUserInteraction, str, somaButton, view});
        int i4 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}

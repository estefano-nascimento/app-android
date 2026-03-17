package br.com.xpinc.stock.commonsui.selectionfilter;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import br.com.xpinc.stock.commonsui.R;
import br.com.xpinc.stock.commonsui.databinding.BottomSheetActionItemBinding;
import br.com.xpinc.stock.commonsui.databinding.ViewBottomSheetActionsBinding;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderItemDialogInfoUIModel;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 12\u00020\u0001:\u0003123B]\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0003\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u0003\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010\u001fJ\u0015\u0010\"\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020!¢\u0006\u0004\b\"\u0010#R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010(\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010&\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010+\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010'R\u0016\u0010\"\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010'R\u001c\u0010-\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010,R\u001c\u0010.\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010,R\u0016\u0010$\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u00100"}, d2 = {"Lbr/com/xpinc/stock/commonsui/selectionfilter/ActionBottomSheet;", "Landroidx/fragment/app/DialogFragment;", "", "p0", "Lbr/com/xpinc/stock/commonsui/selectionfilter/ActionBottomSheet$ActionBottomSheetItem;", "p1", "p2", "p3", "p4", "Lkotlin/Function0;", "", "p5", "p6", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/stock/commonsui/selectionfilter/ActionBottomSheet$ActionBottomSheetItem;Lbr/com/xpinc/stock/commonsui/selectionfilter/ActionBottomSheet$ActionBottomSheetItem;Lbr/com/xpinc/stock/commonsui/selectionfilter/ActionBottomSheet$ActionBottomSheetItem;Lbr/com/xpinc/stock/commonsui/selectionfilter/ActionBottomSheet$ActionBottomSheetItem;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "Landroid/os/Bundle;", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lbr/com/xpinc/stock/commonsui/databinding/BottomSheetActionItemBinding;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/commonsui/databinding/BottomSheetActionItemBinding;Lbr/com/xpinc/stock/commonsui/selectionfilter/ActionBottomSheet$ActionBottomSheetItem;)V", "Landroid/content/DialogInterface;", "onCancel", "(Landroid/content/DialogInterface;)V", "onDismiss", "Landroidx/fragment/app/FragmentManager;", "ColorUtils", "(Landroidx/fragment/app/FragmentManager;)V", "WakelockPlusApiCompanion", "Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/commonsui/selectionfilter/ActionBottomSheet$ActionBottomSheetItem;", "IsEnabledMessageCompanion", "WakelockPlusApi", "ToggleMessage", "FlutterError", "Lkotlin/jvm/functions/Function0;", "ToggleMessageCompanion", "Messages_gKt", "Lbr/com/xpinc/stock/commonsui/databinding/ViewBottomSheetActionsBinding;", "Lbr/com/xpinc/stock/commonsui/databinding/ViewBottomSheetActionsBinding;", "Companion", "Builder", "ActionBottomSheetItem"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ActionBottomSheet extends DialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private ViewBottomSheetActionsBinding WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ActionBottomSheetItem IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ActionBottomSheetItem ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function0<Unit> ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function0<Unit> Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final ActionBottomSheetItem FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final ActionBottomSheetItem ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i3;
        int i8 = ~i;
        int i9 = i8 | i5;
        int i10 = (~(i7 | i8)) | (~(i7 | i5)) | (~i9);
        int i11 = ~i5;
        int i12 = (~(i | i11 | i3)) | (~(i7 | i11 | i8)) | (~(i9 | i3));
        int i13 = ~(i8 | i11 | i3);
        int i14 = i5 + i3 + i2 + ((-973178360) * i6) + (1542423572 * i4);
        int i15 = i14 * i14;
        int i16 = (((-1657973228) * i5) - 1073741824) + ((-187520530) * i3) + ((-735226349) * i10) + (i12 * 735226349) + (735226349 * i13) + ((-922746880) * i2) + (1207959552 * i6) + ((-1275068416) * i4) + (196542464 * i15);
        int i17 = (i5 * (-490823948)) + 944362368 + (i3 * (-490821954)) + (i10 * (-997)) + (i12 * 997) + (i13 * 997) + (i2 * (-490822951)) + (i6 * 2145288392) + (i4 * 779328756) + (i15 * (-1138819072));
        return i16 + ((i17 * i17) * 1440284672) != 1 ? IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    public ActionBottomSheet(String str, ActionBottomSheetItem actionBottomSheetItem, ActionBottomSheetItem actionBottomSheetItem2, ActionBottomSheetItem actionBottomSheetItem3, ActionBottomSheetItem actionBottomSheetItem4, Function0<Unit> function0, Function0<Unit> function02) {
        this.IsEnabledMessage = str;
        this.IsEnabledMessageCompanion = actionBottomSheetItem;
        this.ColorUtilsCompanion = actionBottomSheetItem2;
        this.FlutterError = actionBottomSheetItem3;
        this.ColorUtils = actionBottomSheetItem4;
        this.ToggleMessageCompanion = function0;
        this.Messages_gKt = function02;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/commonsui/selectionfilter/ActionBottomSheet$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ViewBottomSheetActionsBinding viewBottomSheetActionsBindingIsEnabledMessageCompanion = ViewBottomSheetActionsBinding.IsEnabledMessageCompanion(p0, p1);
        this.WakelockPlusApiCompanion = viewBottomSheetActionsBindingIsEnabledMessageCompanion;
        if (viewBottomSheetActionsBindingIsEnabledMessageCompanion == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ToggleMessageCompanion + 41;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 5 / 2;
            }
            viewBottomSheetActionsBindingIsEnabledMessageCompanion = null;
        }
        return viewBottomSheetActionsBindingIsEnabledMessageCompanion.ColorUtils();
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle p0) {
        int i = 2 % 2;
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), R.style.IsEnabledMessage);
        int i2 = Messages_gKt + 87;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 58 / 0;
        }
        return bottomSheetDialog;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        ActionBottomSheet actionBottomSheet = (ActionBottomSheet) objArr[0];
        View view = (View) objArr[1];
        Bundle bundle = (Bundle) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        super.onViewCreated(view, bundle);
        if (actionBottomSheet.IsEnabledMessage != null) {
            ViewBottomSheetActionsBinding viewBottomSheetActionsBinding = actionBottomSheet.WakelockPlusApiCompanion;
            if (viewBottomSheetActionsBinding == null) {
                int i2 = ToggleMessageCompanion + 53;
                Messages_gKt = i2 % 128;
                if (i2 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewBottomSheetActionsBinding = null;
            }
            viewBottomSheetActionsBinding.ColorUtilsCompanion.setText(actionBottomSheet.IsEnabledMessage);
            int i3 = ToggleMessageCompanion + 59;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
        }
        ActionBottomSheetItem actionBottomSheetItem = actionBottomSheet.IsEnabledMessageCompanion;
        if (actionBottomSheetItem != null) {
            int i5 = Messages_gKt + 55;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            ViewBottomSheetActionsBinding viewBottomSheetActionsBinding2 = actionBottomSheet.WakelockPlusApiCompanion;
            if (viewBottomSheetActionsBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewBottomSheetActionsBinding2 = null;
            }
            BottomSheetActionItemBinding bottomSheetActionItemBinding = viewBottomSheetActionsBinding2.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(bottomSheetActionItemBinding, "");
            actionBottomSheet.IsEnabledMessage(bottomSheetActionItemBinding, actionBottomSheetItem);
        }
        ActionBottomSheetItem actionBottomSheetItem2 = actionBottomSheet.ColorUtilsCompanion;
        if (actionBottomSheetItem2 != null) {
            ViewBottomSheetActionsBinding viewBottomSheetActionsBinding3 = actionBottomSheet.WakelockPlusApiCompanion;
            if (viewBottomSheetActionsBinding3 == null) {
                int i7 = Messages_gKt + 121;
                ToggleMessageCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i8 = 10 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
                viewBottomSheetActionsBinding3 = null;
            }
            BottomSheetActionItemBinding bottomSheetActionItemBinding2 = viewBottomSheetActionsBinding3.FlutterError;
            Intrinsics.checkNotNullExpressionValue(bottomSheetActionItemBinding2, "");
            actionBottomSheet.IsEnabledMessage(bottomSheetActionItemBinding2, actionBottomSheetItem2);
        }
        ActionBottomSheetItem actionBottomSheetItem3 = actionBottomSheet.FlutterError;
        if (actionBottomSheetItem3 != null) {
            int i9 = Messages_gKt + 77;
            ToggleMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            ViewBottomSheetActionsBinding viewBottomSheetActionsBinding4 = actionBottomSheet.WakelockPlusApiCompanion;
            if (viewBottomSheetActionsBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewBottomSheetActionsBinding4 = null;
            }
            BottomSheetActionItemBinding bottomSheetActionItemBinding3 = viewBottomSheetActionsBinding4.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(bottomSheetActionItemBinding3, "");
            actionBottomSheet.IsEnabledMessage(bottomSheetActionItemBinding3, actionBottomSheetItem3);
        }
        ActionBottomSheetItem actionBottomSheetItem4 = actionBottomSheet.ColorUtils;
        if (actionBottomSheetItem4 != null) {
            ViewBottomSheetActionsBinding viewBottomSheetActionsBinding5 = actionBottomSheet.WakelockPlusApiCompanion;
            if (viewBottomSheetActionsBinding5 == null) {
                int i11 = ToggleMessageCompanion + 109;
                Messages_gKt = i11 % 128;
                int i12 = i11 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewBottomSheetActionsBinding5 = null;
            }
            BottomSheetActionItemBinding bottomSheetActionItemBinding4 = viewBottomSheetActionsBinding5.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(bottomSheetActionItemBinding4, "");
            actionBottomSheet.IsEnabledMessage(bottomSheetActionItemBinding4, actionBottomSheetItem4);
        }
        return null;
    }

    private static final void ColorUtilsCompanion(ActionBottomSheetItem actionBottomSheetItem, ActionBottomSheet actionBottomSheet) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(actionBottomSheetItem, "");
        Intrinsics.checkNotNullParameter(actionBottomSheet, "");
        actionBottomSheetItem.IsEnabledMessage().invoke();
        actionBottomSheet.dismiss();
        int i4 = ToggleMessageCompanion + 37;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 92 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage(br.com.xpinc.stock.commonsui.databinding.BottomSheetActionItemBinding r6, final br.com.xpinc.stock.commonsui.selectionfilter.ActionBottomSheet.ActionBottomSheetItem r7) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.commonsui.selectionfilter.ActionBottomSheet.Messages_gKt
            int r1 = r1 + 111
            int r2 = r1 % 128
            br.com.xpinc.stock.commonsui.selectionfilter.ActionBottomSheet.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L1b
            androidx.constraintlayout.widget.ConstraintLayout r1 = r6.IsEnabledMessage
            r1.setVisibility(r2)
            java.lang.Integer r1 = r7.IsEnabledMessageCompanion()
            if (r1 == 0) goto L52
            goto L26
        L1b:
            androidx.constraintlayout.widget.ConstraintLayout r1 = r6.IsEnabledMessage
            r1.setVisibility(r2)
            java.lang.Integer r1 = r7.IsEnabledMessageCompanion()
            if (r1 == 0) goto L52
        L26:
            android.widget.ImageView r1 = r6.ColorUtilsCompanion
            android.content.Context r3 = r5.requireContext()
            java.lang.Integer r4 = r7.IsEnabledMessageCompanion()
            int r4 = r4.intValue()
            android.graphics.drawable.Drawable r3 = androidx.appcompat.content.res.AppCompatResources.ColorUtilsCompanion(r3, r4)
            r1.setImageDrawable(r3)
            android.widget.ImageView r1 = r6.ColorUtilsCompanion
            r1.setVisibility(r2)
            android.widget.ImageView r1 = r6.ColorUtilsCompanion
            int r3 = r7.ColorUtilsCompanion()
            r1.setColorFilter(r3)
            int r1 = br.com.xpinc.stock.commonsui.selectionfilter.ActionBottomSheet.Messages_gKt
            int r1 = r1 + 111
            int r3 = r1 % 128
            br.com.xpinc.stock.commonsui.selectionfilter.ActionBottomSheet.ToggleMessageCompanion = r3
            int r1 = r1 % r0
        L52:
            boolean r0 = r7.ColorUtils()
            r0 = r0 ^ 1
            if (r0 == 0) goto L5b
            goto L60
        L5b:
            com.xpinc.soma.toggles.SomaRadioButton r0 = r6.ColorUtils
            r0.setVisibility(r2)
        L60:
            com.xpinc.soma.toggles.SomaRadioButton r0 = r6.ColorUtils
            boolean r1 = r7.FlutterError()
            r0.setChecked(r1)
            com.xpinc.soma.typography.SomaTextView r0 = r6.FlutterError
            java.lang.String r1 = r7.WakelockPlusApi()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r0.setText(r1)
            com.xpinc.soma.typography.SomaTextView r0 = r6.FlutterError
            int r1 = r7.ColorUtilsCompanion()
            r0.setTextColor(r1)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r6.IsEnabledMessage
            br.com.xpinc.stock.commonsui.selectionfilter.ActionBottomSheet$$ExternalSyntheticLambda0 r1 = new br.com.xpinc.stock.commonsui.selectionfilter.ActionBottomSheet$$ExternalSyntheticLambda0
            r1.<init>()
            r0.setOnClickListener(r1)
            com.xpinc.soma.toggles.SomaRadioButton r6 = r6.ColorUtils
            br.com.xpinc.stock.commonsui.selectionfilter.ActionBottomSheet$$ExternalSyntheticLambda1 r0 = new br.com.xpinc.stock.commonsui.selectionfilter.ActionBottomSheet$$ExternalSyntheticLambda1
            r0.<init>()
            r6.setOnClickListener(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commonsui.selectionfilter.ActionBottomSheet.IsEnabledMessage(br.com.xpinc.stock.commonsui.databinding.BottomSheetActionItemBinding, br.com.xpinc.stock.commonsui.selectionfilter.ActionBottomSheet$ActionBottomSheetItem):void");
    }

    private static final void ColorUtils(ActionBottomSheetItem actionBottomSheetItem, ActionBottomSheet actionBottomSheet) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(actionBottomSheetItem, "");
            Intrinsics.checkNotNullParameter(actionBottomSheet, "");
            actionBottomSheetItem.IsEnabledMessage().invoke();
            actionBottomSheet.dismiss();
            throw null;
        }
        Intrinsics.checkNotNullParameter(actionBottomSheetItem, "");
        Intrinsics.checkNotNullParameter(actionBottomSheet, "");
        actionBottomSheetItem.IsEnabledMessage().invoke();
        actionBottomSheet.dismiss();
        int i3 = Messages_gKt + 57;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Function0<Unit> function0 = this.Messages_gKt;
        if (function0 != null) {
            int i2 = Messages_gKt + 115;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            function0.invoke();
            int i4 = ToggleMessageCompanion + 61;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        }
        super.onCancel(p0);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 37;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Function0<Unit> function0 = this.ToggleMessageCompanion;
        if (function0 != null) {
            function0.invoke();
        }
        super.onDismiss(p0);
        int i3 = Messages_gKt + 105;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void ColorUtils(FragmentManager p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.show(p0, "ActionBottomSheet");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        super.show(p0, "ActionBottomSheet");
        int i3 = ToggleMessageCompanion + 45;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 54 / 0;
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007JG\u0010\u0010\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0002\u0010\u0019J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007JG\u0010\u001a\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0002\u0010\u0019J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007JG\u0010\u001b\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0002\u0010\u0019J\u000e\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007JG\u0010\u001c\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001d\u001a\u00020\u00002\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u0014\u0010\u001f\u001a\u00020\u00002\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u0006\u0010 \u001a\u00020!R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lbr/com/xpinc/stock/commonsui/selectionfilter/ActionBottomSheet$Builder;", "", "<init>", "()V", "title", "", "firstActionItem", "Lbr/com/xpinc/stock/commonsui/selectionfilter/ActionBottomSheet$ActionBottomSheetItem;", "secondActionItem", "thirdActionItem", "fourthActionItem", "onDismissListener", "Lkotlin/Function0;", "", "onCancelListener", "setTitle", "setFirstOption", "icon", "", "text", TtmlNode.ATTR_TTS_COLOR, "callback", "selectable", "", "selected", "(Ljava/lang/Integer;Ljava/lang/String;ILkotlin/jvm/functions/Function0;ZZ)Lbr/com/xpinc/stock/commonsui/selectionfilter/ActionBottomSheet$Builder;", "setSecondOption", "setThirdOption", "setFourthOption", "onCancel", "function", "onDismiss", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lbr/com/xpinc/stock/commonsui/selectionfilter/ActionBottomSheet;", "commonsui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private static int Messages_gKt = 0;
        private static int WakelockPlusApi = 1;
        private ActionBottomSheetItem ColorUtils;
        private ActionBottomSheetItem ColorUtilsCompanion;
        private ActionBottomSheetItem FlutterError;
        private Function0<Unit> IsEnabledMessage;
        private Function0<Unit> IsEnabledMessageCompanion;
        private ActionBottomSheetItem ToggleMessage;
        private String ToggleMessageCompanion;

        public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
            Object objFlutterError;
            int i7 = ~i2;
            int i8 = i5 | i7;
            int i9 = ~i;
            int i10 = ~((~i5) | i7);
            int i11 = i2 + i + i3 + (1977613057 * i4) + (454551927 * i6);
            int i12 = i11 * i11;
            int i13 = (i2 * (-1131120504)) + 246467939 + (i * (-1131119078)) + (i8 * (-713)) + (i9 * 713) + (i10 * 713) + ((-1131119791) * i3) + ((-1039407535) * i4) + (1820920743 * i6) + (i12 * 1447034880);
            if ((1378041352 * i2) + 473956352 + (953991674 * i) + (212024839 * i8) + (i9 * (-212024839)) + ((-212024839) * i10) + (1166016512 * i3) + ((-981467136) * i4) + ((-830472192) * i6) + ((-499122176) * i12) + (i13 * i13 * 1170210816) == 1) {
                return IsEnabledMessageCompanion(objArr);
            }
            Builder builder = (Builder) objArr[0];
            Integer num = (Integer) objArr[1];
            String str = (String) objArr[2];
            int iIntValue = ((Number) objArr[3]).intValue();
            Function0 function0 = (Function0) objArr[4];
            int i14 = 2 % 2;
            int i15 = WakelockPlusApi + 29;
            Messages_gKt = i15 % 128;
            int i16 = i15 % 2;
            Integer numValueOf = Integer.valueOf(iIntValue);
            if (i16 != 0) {
                objFlutterError = FlutterError(-1556244096, 1556244097, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{builder, num, str, numValueOf, function0, false, false}, RxAppBarLayout.ColorUtilsCompanion());
            } else {
                objFlutterError = FlutterError(-1556244096, 1556244097, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{builder, num, str, numValueOf, function0, false, false}, RxAppBarLayout.ColorUtilsCompanion());
            }
            return (Builder) objFlutterError;
        }

        public static /* synthetic */ Builder ColorUtilsCompanion(Builder builder, Integer num, String str, int i, Function0 function0) {
            int i2 = 2 % 2;
            int i3 = WakelockPlusApi + 119;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            Builder builderIsEnabledMessageCompanion = builder.IsEnabledMessageCompanion(num, str, i, function0, false, false);
            int i5 = Messages_gKt + 19;
            WakelockPlusApi = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 33 / 0;
            }
            return builderIsEnabledMessageCompanion;
        }

        public final Builder IsEnabledMessageCompanion(Integer num, String str, int i, Function0<Unit> function0, boolean z, boolean z2) {
            int i2 = 2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(function0, "");
            this.ColorUtils = new ActionBottomSheetItem(num, str, i, function0, z, z2);
            int i3 = Messages_gKt + 125;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 != 0) {
                return this;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ Builder IsEnabledMessageCompanion(Builder builder, Integer num, String str, int i, Function0 function0) {
            int i2 = 2 % 2;
            int i3 = WakelockPlusApi + 85;
            Messages_gKt = i3 % 128;
            Builder builderColorUtilsCompanion = i3 % 2 != 0 ? builder.ColorUtilsCompanion(num, str, i, function0, false, false) : builder.ColorUtilsCompanion(num, str, i, function0, false, false);
            int i4 = WakelockPlusApi + 15;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 33 / 0;
            }
            return builderColorUtilsCompanion;
        }

        public final Builder ColorUtilsCompanion(Integer num, String str, int i, Function0<Unit> function0, boolean z, boolean z2) {
            int i2 = 2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(function0, "");
            this.FlutterError = new ActionBottomSheetItem(num, str, i, function0, z, z2);
            int i3 = Messages_gKt + 89;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 27 / 0;
            }
            return this;
        }

        private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
            Builder builder = (Builder) objArr[0];
            Integer num = (Integer) objArr[1];
            String str = (String) objArr[2];
            int iIntValue = ((Number) objArr[3]).intValue();
            Function0 function0 = (Function0) objArr[4];
            ((Boolean) objArr[5]).booleanValue();
            ((Boolean) objArr[6]).booleanValue();
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(function0, "");
            builder.ToggleMessage = new ActionBottomSheetItem(num, str, iIntValue, function0, false, false);
            int i2 = Messages_gKt + 51;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 36 / 0;
            }
            return builder;
        }

        public static /* synthetic */ Builder FlutterError(Builder builder, Integer num, String str, int i, Function0 function0) {
            int i2 = 2 % 2;
            int i3 = WakelockPlusApi + 69;
            Messages_gKt = i3 % 128;
            return i3 % 2 != 0 ? builder.ColorUtils(num, str, i, function0, true, true) : builder.ColorUtils(num, str, i, function0, false, false);
        }

        private Builder ColorUtils(Integer num, String str, int i, Function0<Unit> function0, boolean z, boolean z2) {
            int i2 = 2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(function0, "");
            this.ColorUtilsCompanion = new ActionBottomSheetItem(num, str, i, function0, false, false);
            int i3 = WakelockPlusApi + 29;
            Messages_gKt = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 32 / 0;
            }
            return this;
        }

        public final ActionBottomSheet IsEnabledMessage() {
            int i = 2 % 2;
            ActionBottomSheet actionBottomSheet = new ActionBottomSheet(this.ToggleMessageCompanion, this.ColorUtils, this.FlutterError, this.ToggleMessage, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.IsEnabledMessage);
            int i2 = WakelockPlusApi + 87;
            Messages_gKt = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 68 / 0;
            }
            return actionBottomSheet;
        }

        public final Builder ColorUtilsCompanion(String str) {
            int i = 2 % 2;
            int i2 = Messages_gKt + 55;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            this.ToggleMessageCompanion = str;
            int i4 = WakelockPlusApi + 105;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 5 / 0;
            }
            return this;
        }

        private Builder IsEnabledMessage(Integer num, String str, int i, Function0<Unit> function0, boolean z, boolean z2) {
            return (Builder) FlutterError(-1556244096, 1556244097, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this, num, str, Integer.valueOf(i), function0, Boolean.valueOf(z), Boolean.valueOf(z2)}, RxAppBarLayout.ColorUtilsCompanion());
        }

        public static /* synthetic */ Builder IsEnabledMessage(Builder builder, Integer num, String str, int i, Function0 function0) {
            return (Builder) FlutterError(164996369, -164996369, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{builder, num, str, Integer.valueOf(i), function0}, RxAppBarLayout.ColorUtilsCompanion());
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u000f\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0017\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0015\u0010\u0012R \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u001f\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u001c\u0010\"R\u001a\u0010#\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010!\u001a\u0004\b\u0019\u0010\""}, d2 = {"Lbr/com/xpinc/stock/commonsui/selectionfilter/ActionBottomSheet$ActionBottomSheetItem;", "", "", "p0", "", "p1", "p2", "Lkotlin/Function0;", "", "p3", "", "p4", "p5", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;ILkotlin/jvm/functions/Function0;ZZ)V", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/Integer;", "IsEnabledMessageCompanion", "()Ljava/lang/Integer;", "FlutterError", "WakelockPlusApi", "Ljava/lang/String;", "ColorUtils", "I", "Lkotlin/jvm/functions/Function0;", "IsEnabledMessage", "()Lkotlin/jvm/functions/Function0;", "Z", "()Z", "ToggleMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ActionBottomSheetItem {
        private static int ToggleMessage = 0;
        private static int ToggleMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final int ColorUtilsCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final Integer FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final boolean ToggleMessageCompanion;
        private final boolean IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final Function0<Unit> ColorUtils;

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        private final String IsEnabledMessageCompanion;

        public ActionBottomSheetItem(Integer num, String str, int i, Function0<Unit> function0, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(function0, "");
            this.FlutterError = num;
            this.IsEnabledMessageCompanion = str;
            this.ColorUtilsCompanion = i;
            this.ColorUtils = function0;
            this.IsEnabledMessage = z;
            this.ToggleMessageCompanion = z2;
        }

        public final String toString() {
            int i = 2 % 2;
            Integer num = this.FlutterError;
            String str = this.IsEnabledMessageCompanion;
            int i2 = this.ColorUtilsCompanion;
            Function0<Unit> function0 = this.ColorUtils;
            boolean z = this.IsEnabledMessage;
            boolean z2 = this.ToggleMessageCompanion;
            StringBuilder sb = new StringBuilder("ActionBottomSheetItem(FlutterError=");
            sb.append(num);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(str);
            sb.append(", ColorUtilsCompanion=");
            sb.append(i2);
            sb.append(", ColorUtils=");
            sb.append(function0);
            sb.append(", IsEnabledMessage=");
            sb.append(z);
            sb.append(", ToggleMessageCompanion=");
            sb.append(z2);
            sb.append(")");
            String string = sb.toString();
            int i3 = ToggleMessageCompanion + 103;
            ToggleMessage = i3 % 128;
            if (i3 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i;
            int i2 = 2 % 2;
            int i3 = ToggleMessage;
            int i4 = i3 + 75;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Integer num = this.FlutterError;
            if (num == null) {
                int i6 = i3 + 37;
                ToggleMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                i = 0;
            } else {
                int iHashCode = num.hashCode();
                int i8 = ToggleMessage + 9;
                ToggleMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                i = iHashCode;
            }
            return (((((((((i * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + this.ColorUtilsCompanion) * 31) + this.ColorUtils.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ToggleMessageCompanion);
        }

        public final String WakelockPlusApi() {
            int i = 2 % 2;
            int i2 = ToggleMessage + 77;
            int i3 = i2 % 128;
            ToggleMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.IsEnabledMessageCompanion;
            int i5 = i3 + 21;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean FlutterError() {
            int i = 2 % 2;
            int i2 = ToggleMessage;
            int i3 = i2 + 109;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            boolean z = this.ToggleMessageCompanion;
            int i4 = i2 + 119;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return z;
            }
            throw null;
        }

        public final boolean ColorUtils() {
            boolean z;
            int i = 2 % 2;
            int i2 = ToggleMessage;
            int i3 = i2 + 29;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                z = this.IsEnabledMessage;
                int i4 = 18 / 0;
            } else {
                z = this.IsEnabledMessage;
            }
            int i5 = i2 + 1;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final Integer IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 35;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            Integer num = this.FlutterError;
            if (i3 != 0) {
                int i4 = 16 / 0;
            }
            return num;
        }

        public final int ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ToggleMessage + 43;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.ColorUtilsCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Function0<Unit> IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion;
            int i3 = i2 + 29;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            Function0<Unit> function0 = this.ColorUtils;
            int i5 = i2 + 37;
            ToggleMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return function0;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ToggleMessageCompanion + 35;
                ToggleMessage = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof ActionBottomSheetItem)) {
                return false;
            }
            ActionBottomSheetItem actionBottomSheetItem = (ActionBottomSheetItem) p0;
            if (!Intrinsics.areEqual(this.FlutterError, actionBottomSheetItem.FlutterError)) {
                int i4 = ToggleMessage + 51;
                ToggleMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, actionBottomSheetItem.IsEnabledMessageCompanion)) {
                int i6 = ToggleMessageCompanion + 59;
                ToggleMessage = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            if (this.ColorUtilsCompanion != actionBottomSheetItem.ColorUtilsCompanion) {
                return false;
            }
            if (!Intrinsics.areEqual(this.ColorUtils, actionBottomSheetItem.ColorUtils)) {
                int i8 = ToggleMessageCompanion + 99;
                ToggleMessage = i8 % 128;
                int i9 = i8 % 2;
                return false;
            }
            if (this.IsEnabledMessage != actionBottomSheetItem.IsEnabledMessage) {
                int i10 = ToggleMessageCompanion + 125;
                ToggleMessage = i10 % 128;
                if (i10 % 2 != 0) {
                    int i11 = 76 / 0;
                }
                return false;
            }
            if (this.ToggleMessageCompanion == actionBottomSheetItem.ToggleMessageCompanion) {
                return true;
            }
            int i12 = ToggleMessage + 61;
            int i13 = i12 % 128;
            ToggleMessageCompanion = i13;
            int i14 = i12 % 2;
            int i15 = i13 + 63;
            ToggleMessage = i15 % 128;
            if (i15 % 2 == 0) {
                return false;
            }
            throw null;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        ActionBottomSheetItem actionBottomSheetItem = (ActionBottomSheetItem) objArr[0];
        ActionBottomSheet actionBottomSheet = (ActionBottomSheet) objArr[1];
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 11;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtilsCompanion(actionBottomSheetItem, actionBottomSheet);
                Callback.onClick_exit();
                return null;
            }
            ColorUtilsCompanion(actionBottomSheetItem, actionBottomSheet);
            Callback.onClick_exit();
            int i4 = 92 / 0;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        ColorUtilsCompanion(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 210386661, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), -210386661, new Object[]{this, p0, p1}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
    }

    private static /* synthetic */ void ColorUtils(ActionBottomSheetItem actionBottomSheetItem, ActionBottomSheet actionBottomSheet, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtils(actionBottomSheetItem, actionBottomSheet);
                Callback.onClick_exit();
                int i4 = 34 / 0;
            } else {
                ColorUtils(actionBottomSheetItem, actionBottomSheet);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 81;
        WakelockPlusApiCompanioncodec2 = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void IsEnabledMessage(ActionBottomSheetItem actionBottomSheetItem, ActionBottomSheet actionBottomSheet, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), -969560485, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 969560486, new Object[]{actionBottomSheetItem, actionBottomSheet, view}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ColorUtilsCompanion(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), -969560485, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 969560486, new Object[]{actionBottomSheetItem, actionBottomSheet, view}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
        int i3 = Messages_gKt + 27;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public static /* synthetic */ void FlutterError(ActionBottomSheetItem actionBottomSheetItem, ActionBottomSheet actionBottomSheet, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 1;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(actionBottomSheetItem, actionBottomSheet, view);
        if (i3 == 0) {
            int i4 = 48 / 0;
        }
        int i5 = ToggleMessageCompanion + 33;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }
}

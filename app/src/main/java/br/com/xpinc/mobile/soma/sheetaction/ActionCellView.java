package br.com.xpinc.mobile.soma.sheetaction;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.xpComponents.R;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ViewActionCellBinding;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.xpinc.soma.utils.AttrExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001\"B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\r\"\u0004\b\u0000\u0010\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0013\u001a\u00020\r2\u0016\u0010\u0012\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0011\u0012\u0004\u0012\u00020\r0\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0015\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001dR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010 \u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001dR\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010!\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001d"}, d2 = {"Lbr/com/xpinc/mobile/soma/sheetaction/ActionCellView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "T", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionCellView$ActionViewVO;", "p0", "", "ColorUtils", "(Lbr/com/xpinc/mobile/soma/sheetaction/ActionCellView$ActionViewVO;)V", "Lkotlin/Function1;", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnActionClickListener", "(Lkotlin/jvm/functions/Function1;)V", "IsEnabledMessage", "(I)V", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewActionCellBinding;", "FlutterError", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewActionCellBinding;", "Messages_gKt", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionCellView$ActionViewVO;", "WakelockPlusApiCompanion", "I", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "ToggleMessage", "ToggleMessageCompanion", "ActionViewVO"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ActionCellView extends ConstraintLayout {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int ToggleMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int ColorUtils;
    private ViewActionCellBinding FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private ActionViewVO<?> IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final int ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ActionCellView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ToggleMessageCompanion + 81;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i6 = ToggleMessageCompanion + 7;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionCellView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        context.setTheme(ExtentionsKt.IsEnabledMessageCompanion(context, R.attr.ToggleMessage).resourceId);
        LayoutInflater.from(context).inflate(R.layout.ToggleMessageCompanion, this);
        this.FlutterError = ViewActionCellBinding.IsEnabledMessage(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ColorUtils, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.ColorUtilsCompanion = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.WakelockPlusApi);
        this.IsEnabledMessageCompanion = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.Messages_gKt);
        this.ColorUtils = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.ToggleMessageCompanion);
        this.ToggleMessage = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.ColorUtilsCompanion);
        this.Messages_gKt = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.IsEnabledMessage);
        this.ToggleMessageCompanion = AttrExtensionKt.ColorUtilsCompanion(typedArrayObtainStyledAttributes, R.styleable.WakelockPlusApiCompanion);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0196 A[PHI: r15
      0x0196: PHI (r15v4 int) = (r15v3 int), (r15v9 int) binds: [B:128:0x0194, B:125:0x0189] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x019a A[PHI: r0 r15
      0x019a: PHI (r0v4 br.com.xpinc.mobile.soma.xpComponents.databinding.ViewActionCellBinding) = 
      (r0v1 br.com.xpinc.mobile.soma.xpComponents.databinding.ViewActionCellBinding)
      (r0v5 br.com.xpinc.mobile.soma.xpComponents.databinding.ViewActionCellBinding)
     binds: [B:128:0x0194, B:125:0x0189] A[DONT_GENERATE, DONT_INLINE]
      0x019a: PHI (r15v7 int) = (r15v3 int), (r15v9 int) binds: [B:128:0x0194, B:125:0x0189] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <T> void ColorUtils(br.com.xpinc.mobile.soma.sheetaction.ActionCellView.ActionViewVO<T> r15) {
        /*
            Method dump skipped, instruction units count: 433
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.sheetaction.ActionCellView.ColorUtils(br.com.xpinc.mobile.soma.sheetaction.ActionCellView$ActionViewVO):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setOnActionClickListener(final kotlin.jvm.functions.Function1<? super br.com.xpinc.mobile.soma.sheetaction.ActionViewData<?>, kotlin.Unit> r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.sheetaction.ActionCellView.WakelockPlusApi
            int r1 = r1 + 11
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.sheetaction.ActionCellView.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            boolean r1 = r3.isClickable()
            r2 = 75
            int r2 = r2 / 0
            if (r1 != 0) goto L34
            goto L27
        L1e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            boolean r1 = r3.isClickable()
            if (r1 != 0) goto L34
        L27:
            int r1 = br.com.xpinc.mobile.soma.sheetaction.ActionCellView.ToggleMessageCompanion
            int r1 = r1 + 5
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.sheetaction.ActionCellView.WakelockPlusApi = r2
            int r1 = r1 % r0
            r1 = 1
            r3.setClickable(r1)
        L34:
            br.com.xpinc.mobile.soma.sheetaction.ActionCellView$$ExternalSyntheticLambda0 r1 = new br.com.xpinc.mobile.soma.sheetaction.ActionCellView$$ExternalSyntheticLambda0
            r1.<init>()
            r3.setOnClickListener(r1)
            int r4 = br.com.xpinc.mobile.soma.sheetaction.ActionCellView.WakelockPlusApi
            int r4 = r4 + 113
            int r1 = r4 % 128
            br.com.xpinc.mobile.soma.sheetaction.ActionCellView.ToggleMessageCompanion = r1
            int r4 = r4 % r0
            if (r4 == 0) goto L48
            return
        L48:
            r4 = 0
            r4.hashCode()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.sheetaction.ActionCellView.setOnActionClickListener(kotlin.jvm.functions.Function1):void");
    }

    private static final void IsEnabledMessage(ActionCellView actionCellView, Function1 function1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(actionCellView, "");
        Intrinsics.checkNotNullParameter(function1, "");
        ActionViewVO<?> actionViewVO = actionCellView.IsEnabledMessage;
        if (actionViewVO != null) {
            int i4 = ToggleMessageCompanion + 99;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 != 0) {
                actionViewVO.getAction();
                throw null;
            }
            ActionViewData<?> action = actionViewVO.getAction();
            if (action != null) {
                function1.invoke(action);
            }
        }
        int i5 = ToggleMessageCompanion + 97;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
    }

    private final void IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        ViewActionCellBinding viewActionCellBinding = this.FlutterError;
        if (viewActionCellBinding == null) {
            int i5 = i3 + 121;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            viewActionCellBinding = null;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i6 != 0) {
                viewActionCellBinding.hashCode();
                throw null;
            }
        }
        ViewGroup.LayoutParams layoutParams = viewActionCellBinding.IsEnabledMessage.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).setMarginStart(p0);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B_\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xpinc/mobile/soma/sheetaction/ActionCellView$ActionViewVO;", "T", "", "", "label", "", "labelRs", "labelColor", "arrowColor", "iconTintColor", "icon", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;", "action", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;)V", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "I", "getLabelRs", "()I", "Ljava/lang/Integer;", "getLabelColor", "()Ljava/lang/Integer;", "getArrowColor", "getIconTintColor", "getIcon", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;", "getAction", "()Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ActionViewVO<T> {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        private final ActionViewData<T> action;
        private final Integer arrowColor;
        private final Integer icon;
        private final Integer iconTintColor;
        private final String label;
        private final Integer labelColor;
        private final int labelRs;

        public ActionViewVO(String str, int i, Integer num, Integer num2, Integer num3, Integer num4, ActionViewData<T> actionViewData) {
            this.label = str;
            this.labelRs = i;
            this.labelColor = num;
            this.arrowColor = num2;
            this.iconTintColor = num3;
            this.icon = num4;
            this.action = actionViewData;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ ActionViewVO(String str, int i, Integer num, Integer num2, Integer num3, Integer num4, ActionViewData actionViewData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            int i3;
            Integer num5;
            Integer num6;
            ActionViewData actionViewData2 = null;
            if ((i2 & 1) != 0) {
                int i4 = FlutterError;
                int i5 = i4 + 53;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                int i7 = i4 + 25;
                ColorUtils = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 4 % 3;
                } else {
                    int i9 = 2 % 2;
                }
                str = null;
            }
            if ((i2 & 2) != 0) {
                int i10 = ColorUtils + 97;
                FlutterError = i10 % 128;
                i3 = -1;
                if (i10 % 2 == 0) {
                    int i11 = 83 / 0;
                }
            } else {
                i3 = i;
            }
            Integer num7 = (i2 & 4) != 0 ? null : num;
            if ((i2 & 8) != 0) {
                int i12 = FlutterError + 117;
                int i13 = i12 % 128;
                ColorUtils = i13;
                int i14 = i12 % 2;
                int i15 = i13 + 121;
                FlutterError = i15 % 128;
                int i16 = i15 % 2;
                int i17 = 2 % 2;
                num5 = null;
            } else {
                num5 = num2;
            }
            if ((i2 & 16) != 0) {
                int i18 = FlutterError + 7;
                ColorUtils = i18 % 128;
                if (i18 % 2 != 0) {
                    throw null;
                }
                num6 = null;
            } else {
                num6 = num3;
            }
            Integer num8 = (i2 & 32) != 0 ? null : num4;
            if ((i2 & 64) != 0) {
                int i19 = ColorUtils + 57;
                FlutterError = i19 % 128;
                int i20 = i19 % 2;
            } else {
                actionViewData2 = actionViewData;
            }
            this(str, i3, num7, num5, num6, num8, actionViewData2);
        }

        public final int getLabelRs() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 73;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.labelRs;
            int i6 = i2 + 59;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                return i5;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Integer getLabelColor() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 75;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            Integer num = this.labelColor;
            int i5 = i2 + 61;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return num;
            }
            throw null;
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = FlutterError + 67;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.label;
            int i5 = i3 + 1;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final Integer getIconTintColor() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 121;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            Integer num = this.iconTintColor;
            int i5 = i2 + 45;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return num;
            }
            throw null;
        }

        public final Integer getIcon() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 15;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            Integer num = this.icon;
            int i5 = i2 + 3;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return num;
            }
            throw null;
        }

        public final Integer getArrowColor() {
            int i = 2 % 2;
            int i2 = ColorUtils + 65;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            Integer num = this.arrowColor;
            int i5 = i3 + 55;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return num;
        }

        public final ActionViewData<T> getAction() {
            int i = 2 % 2;
            int i2 = ColorUtils + 111;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            ActionViewData<T> actionViewData = this.action;
            int i5 = i3 + 93;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return actionViewData;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public ActionViewVO() {
            this(null, 0, null, null, null, null, null, 127, null);
        }
    }

    private static /* synthetic */ void IsEnabledMessage(ActionCellView actionCellView, Function1 function1, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(actionCellView, function1);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 31;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActionCellView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActionCellView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(ActionCellView actionCellView, Function1 function1, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 87;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(actionCellView, function1, view);
        int i4 = ToggleMessageCompanion + 29;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }
}

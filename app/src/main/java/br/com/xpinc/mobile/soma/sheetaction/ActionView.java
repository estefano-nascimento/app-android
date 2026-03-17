package br.com.xpinc.mobile.soma.sheetaction;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.widget.TextViewCompat;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.xpComponents.R;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ViewActionBinding;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.xpinc.soma.utils.AttrExtensionKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.digests.Kangaroo;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "You should use ActionCellView")
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002/0B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u0016\u001a\u00020\u0017\"\u0004\b\u0000\u0010\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00180\rJ\u001c\u0010\u001a\u001a\u00020\u0017\"\u0004\b\u0000\u0010\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00180\rH\u0002J\u001a\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0001\u0010\u001e\u001a\u00020\u0007H\u0002J\u0006\u0010\u001f\u001a\u00020\u0000J\u0006\u0010 \u001a\u00020\u0000J\u0006\u0010!\u001a\u00020\u0000J\u0006\u0010\"\u001a\u00020\u0000J\u0006\u0010#\u001a\u00020\u0000J\u001e\u0010$\u001a\u00020\u00172\u0016\u0010%\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030'\u0012\u0004\u0012\u00020\u00170&J\u0010\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u0007H\u0002J6\u0010*\u001a\u00020+2\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00072\b\b\u0002\u0010,\u001a\u00020\u00142\b\b\u0002\u0010-\u001a\u00020\u00142\b\b\u0002\u0010.\u001a\u00020\u0014H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u00020\u00148\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lbr/com/xpinc/mobile/soma/sheetaction/ActionView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewActionBinding;", "entity", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionView$ActionViewVO;", "exclusionColor", "actionItemImageIconColor", "actionItemImageArrowColor", "actionItemBgStrokeColor", "actionItemBgPressedColor", "actionItemCornerRadius", "", "stokeWidth", "bind", "", "T", "vo", "setupTypeStyle", "setupDrawableColor", "imageView", "Landroid/widget/ImageView;", TtmlNode.ATTR_TTS_COLOR, "top", "middle", "bottom", "bottomMarginTop", "single", "setOnActionClickListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lkotlin/Function1;", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;", "changeLabelMargin", "margin", "createBackgroundDrawable", "Landroid/graphics/drawable/StateListDrawable;", "bottomCornerRadius", "topCornerRadius", "generalCornerRadius", "ActionViewVO", "TypeStyle", "xpcomponents_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ActionView extends ConstraintLayout {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private final int ColorUtils;
    private final int ColorUtilsCompanion;
    private final int FlutterError;
    private final float IsEnabledMessage;
    private final int IsEnabledMessageCompanion;
    private final int Messages_gKt;
    private final ViewActionBinding ToggleMessageCompanion;
    private ActionViewVO<?> WakelockPlusApi;
    private final int WakelockPlusApiCompanion;

    public static /* synthetic */ Object ColorUtils(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i2;
        int i9 = (~(i7 | i8)) | (~(i8 | i3));
        int i10 = ~((~i3) | i4 | i2);
        int i11 = i9 | i10;
        int i12 = (~(i3 | i8 | i4)) | i10;
        int i13 = i4 | i2;
        int i14 = i4 + i2 + i5 + ((-1865910757) * i) + ((-1665280692) * i6);
        int i15 = i14 * i14;
        int i16 = ((i4 * (-906343980)) - 215482368) + ((-906343980) * i2) + (i11 * (-2063747539)) + (2063747539 * i12) + ((-2063747539) * i13) + (1324875776 * i5) + ((-1540882432) * i) + ((-912261120) * i6) + (1566179328 * i15);
        int i17 = (i4 * (-52584228)) + 761582770 + (i2 * (-52584228)) + (i11 * 415) + (i12 * (-415)) + (i13 * 415) + (i5 * (-52583813)) + (i * (-195242759)) + (i6 * 1657508740) + (i15 * (-834797568));
        return i16 + ((i17 * i17) * 1251344384) != 1 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ActionView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ToggleMessage + 69;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 2 % 2;
            }
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i5 = ToggleMessage + 63;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            i = i5 % 2 == 0 ? 1 : 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ActionView actionView = this;
        ViewActionBinding viewActionBindingIsEnabledMessageCompanion = ViewActionBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), actionView);
        Intrinsics.checkNotNullExpressionValue(viewActionBindingIsEnabledMessageCompanion, "");
        this.ToggleMessageCompanion = viewActionBindingIsEnabledMessageCompanion;
        context.setTheme(ExtentionsKt.IsEnabledMessageCompanion(context, R.attr.ToggleMessage).resourceId);
        LayoutInflater.from(context).inflate(R.layout.Messages_gKt, actionView);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.WakelockPlusApiCompanioncodec2, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.Messages_gKt = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.ICustomTabsCallback);
        this.ColorUtilsCompanion = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable._CREATION);
        this.FlutterError = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.ICustomTabsCallbackDefault);
        this.IsEnabledMessageCompanion = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.CoroutineDebuggingKt);
        this.ColorUtils = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable._BOUNDARY);
        this.IsEnabledMessage = AttrExtensionKt.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, R.styleable.ICustomTabsCallbackStub);
        this.WakelockPlusApiCompanion = AttrExtensionKt.ColorUtilsCompanion(typedArrayObtainStyledAttributes, R.styleable.ICustomTabsCallbackStubProxy);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009b A[PHI: r2
      0x009b: PHI (r2v13 int) = (r2v12 int), (r2v21 int) binds: [B:44:0x0099, B:41:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <T> void ColorUtils(br.com.xpinc.mobile.soma.sheetaction.ActionView.ActionViewVO<T> r15) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.sheetaction.ActionView.ColorUtils(br.com.xpinc.mobile.soma.sheetaction.ActionView$ActionViewVO):void");
    }

    private final <T> void IsEnabledMessageCompanion(ActionViewVO<T> actionViewVO) {
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 111;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0 ? (i = WhenMappings.$EnumSwitchMapping$0[actionViewVO.getTypeStyle().ordinal()]) == 1 : (i = WhenMappings.$EnumSwitchMapping$0[actionViewVO.getTypeStyle().ordinal()]) == 0) {
            AppCompatImageView appCompatImageView = this.ToggleMessageCompanion.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ColorUtils(Kangaroo.FlutterError(), 1838801179, new Object[]{appCompatImageView, Integer.valueOf(this.Messages_gKt)}, Kangaroo.FlutterError(), -1838801178, Kangaroo.FlutterError(), Kangaroo.FlutterError());
            AppCompatImageView appCompatImageView2 = this.ToggleMessageCompanion.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
            ColorUtils(Kangaroo.FlutterError(), 1838801179, new Object[]{appCompatImageView2, Integer.valueOf(this.Messages_gKt)}, Kangaroo.FlutterError(), -1838801178, Kangaroo.FlutterError(), Kangaroo.FlutterError());
            this.ToggleMessageCompanion.IsEnabledMessage.setTextColor(this.Messages_gKt);
            return;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i5 = i4 + 29;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int i7 = i4 + 85;
        ToggleMessage = i7 % 128;
        int i8 = i7 % 2;
        AppCompatImageView appCompatImageView3 = this.ToggleMessageCompanion.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView3, "");
        ColorUtils(Kangaroo.FlutterError(), 1838801179, new Object[]{appCompatImageView3, Integer.valueOf(this.ColorUtilsCompanion)}, Kangaroo.FlutterError(), -1838801178, Kangaroo.FlutterError(), Kangaroo.FlutterError());
        AppCompatImageView appCompatImageView4 = this.ToggleMessageCompanion.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView4, "");
        ColorUtils(Kangaroo.FlutterError(), 1838801179, new Object[]{appCompatImageView4, Integer.valueOf(this.FlutterError)}, Kangaroo.FlutterError(), -1838801178, Kangaroo.FlutterError(), Kangaroo.FlutterError());
        TextViewCompat.FlutterError(this.ToggleMessageCompanion.IsEnabledMessage, R.style.IsEnabledMessageCompanion);
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ImageView imageView = (ImageView) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            int i2 = ToggleMessage + 17;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            int i3 = i2 % 2;
            imageView.setImageDrawable(DrawableCompat.WakelockPlusApi(drawable.mutate()));
            DrawableCompat.ColorUtils(imageView.getDrawable(), iIntValue);
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final ActionView IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        setBackground(i2 % 2 == 0 ? IsEnabledMessageCompanion(this, 1, -((int) this.IsEnabledMessage), 1.0f, 0.0f, 2.0f, 65) : IsEnabledMessageCompanion(this, 0, -((int) this.IsEnabledMessage), 0.0f, 0.0f, 0.0f, 28));
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return this;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ActionView ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        setBackground(ColorUtilsCompanion(0, 0, 0.0f, 0.0f, 0.0f));
        int i4 = ToggleMessage + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    public final ActionView FlutterError() {
        int i;
        int i2;
        float f;
        float f2;
        int i3 = 2 % 2;
        int i4 = ToggleMessage + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            i = -((int) this.IsEnabledMessage);
            i2 = 0;
            f = 2.0f;
            f2 = 2.0f;
        } else {
            i = -((int) this.IsEnabledMessage);
            i2 = 0;
            f = 0.0f;
            f2 = 0.0f;
        }
        setBackground(IsEnabledMessageCompanion(this, i, i2, f, f2, 0.0f, 28));
        return this;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ActionView actionView = (ActionView) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 29;
        ToggleMessage = i2 % 128;
        actionView.setBackground(i2 % 2 != 0 ? IsEnabledMessageCompanion(actionView, 1, 0, 0.0f, 0.0f, 0.0f, 4) : IsEnabledMessageCompanion(actionView, 0, 0, 0.0f, 0.0f, 0.0f, 4));
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 13 / 0;
        }
        return actionView;
    }

    public final ActionView IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        setBackground(i2 % 2 == 0 ? IsEnabledMessageCompanion(this, 0, 0, 0.0f, 1.0f, 1.0f, 93) : IsEnabledMessageCompanion(this, 0, 0, 0.0f, 0.0f, 0.0f, 28));
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return this;
    }

    public final void setOnActionClickListener(final Function1<? super ActionViewData<?>, Unit> function1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        if (!isClickable()) {
            int i4 = ToggleMessage + 5;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
            setClickable(true);
        }
        setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.sheetaction.ActionView$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 49;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                ActionView.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, function1, view);
                int i9 = FlutterError + 9;
                IsEnabledMessage = i9 % 128;
                if (i9 % 2 == 0) {
                    throw null;
                }
            }
        });
    }

    private static final void IsEnabledMessageCompanion(ActionView actionView, Function1 function1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(actionView, "");
        Intrinsics.checkNotNullParameter(function1, "");
        ActionViewVO<?> actionViewVO = actionView.WakelockPlusApi;
        if (actionViewVO != null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            ActionViewData<?> action = actionViewVO.getAction();
            if (i5 != 0) {
                int i6 = 20 / 0;
                if (action == null) {
                    return;
                }
            } else if (action == null) {
                return;
            }
            function1.invoke(action);
            int i7 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
            ToggleMessage = i7 % 128;
            int i8 = i7 % 2;
        }
    }

    private final void ColorUtils(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        ViewGroup.LayoutParams layoutParams = this.ToggleMessageCompanion.IsEnabledMessage.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).setMarginStart(i);
        int i5 = ToggleMessage + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 70 / 0;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BE\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c"}, d2 = {"Lbr/com/xpinc/mobile/soma/sheetaction/ActionView$ActionViewVO;", "T", "", "", "label", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionView$TypeStyle;", "typeStyle", "", "labelRs", "icon", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;", "action", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/mobile/soma/sheetaction/ActionView$TypeStyle;ILjava/lang/Integer;Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;)V", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionView$TypeStyle;", "getTypeStyle", "()Lbr/com/xpinc/mobile/soma/sheetaction/ActionView$TypeStyle;", "I", "getLabelRs", "()I", "Ljava/lang/Integer;", "getIcon", "()Ljava/lang/Integer;", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;", "getAction", "()Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ActionViewVO<T> {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        private final ActionViewData<T> action;
        private final Integer icon;
        private final String label;
        private final int labelRs;
        private final TypeStyle typeStyle;

        public ActionViewVO(String str, TypeStyle typeStyle, int i, Integer num, ActionViewData<T> actionViewData) {
            Intrinsics.checkNotNullParameter(typeStyle, "");
            this.label = str;
            this.typeStyle = typeStyle;
            this.labelRs = i;
            this.icon = num;
            this.action = actionViewData;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ ActionViewVO(String str, TypeStyle typeStyle, int i, Integer num, ActionViewData actionViewData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            Integer num2;
            String str2 = (i2 & 1) != 0 ? null : str;
            if ((i2 & 2) != 0) {
                typeStyle = TypeStyle.IsEnabledMessageCompanion;
                int i3 = ColorUtils + 87;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 2 % 2;
                }
            }
            TypeStyle typeStyle2 = typeStyle;
            int i5 = (i2 & 4) != 0 ? -1 : i;
            if ((i2 & 8) != 0) {
                int i6 = ColorUtilsCompanion + 113;
                int i7 = i6 % 128;
                ColorUtils = i7;
                int i8 = i6 % 2;
                int i9 = i7 + 107;
                ColorUtilsCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    int i10 = 2 % 2;
                }
                num2 = null;
            } else {
                num2 = num;
            }
            this(str2, typeStyle2, i5, num2, (i2 & 16) != 0 ? null : actionViewData);
        }

        public final TypeStyle getTypeStyle() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 7;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            TypeStyle typeStyle = this.typeStyle;
            int i5 = i2 + 117;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return typeStyle;
        }

        public final int getLabelRs() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 119;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.labelRs;
            int i6 = i2 + 71;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                return i5;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getLabel() {
            String str;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 67;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                str = this.label;
                int i4 = 18 / 0;
            } else {
                str = this.label;
            }
            int i5 = i2 + 51;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final Integer getIcon() {
            Integer num;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 9;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                num = this.icon;
                int i4 = 73 / 0;
            } else {
                num = this.icon;
            }
            int i5 = i2 + 13;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return num;
        }

        public final ActionViewData<T> getAction() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 111;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            ActionViewData<T> actionViewData = this.action;
            int i4 = i2 + 121;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return actionViewData;
        }

        public ActionViewVO() {
            this(null, null, 0, null, null, 31, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/mobile/soma/sheetaction/ActionView$TypeStyle;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessageCompanion", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class TypeStyle extends Enum<TypeStyle> {
        private static final /* synthetic */ TypeStyle[] ColorUtilsCompanion;
        private static final /* synthetic */ EnumEntries FlutterError;
        private static int IsEnabledMessage = 0;
        private static int Messages_gKt = 1;
        private static int ToggleMessageCompanion = 1;
        private static int WakelockPlusApi;
        public static final TypeStyle IsEnabledMessageCompanion = new TypeStyle("Normal", 0);
        public static final TypeStyle ColorUtils = new TypeStyle("Exclusion", 1);

        private TypeStyle(String str, int i) {
            super(str, i);
        }

        static {
            TypeStyle[] typeStyleArrIsEnabledMessage = IsEnabledMessage();
            ColorUtilsCompanion = typeStyleArrIsEnabledMessage;
            FlutterError = EnumEntriesKt.enumEntries(typeStyleArrIsEnabledMessage);
            int i = Messages_gKt + 97;
            WakelockPlusApi = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static TypeStyle valueOf(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 85;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            TypeStyle typeStyle = (TypeStyle) Enum.valueOf(TypeStyle.class, str);
            int i4 = ToggleMessageCompanion + 57;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return typeStyle;
        }

        public static TypeStyle[] values() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 61;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            TypeStyle[] typeStyleArr = (TypeStyle[]) ColorUtilsCompanion.clone();
            int i4 = ToggleMessageCompanion + 93;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 67 / 0;
            }
            return typeStyleArr;
        }

        private static final /* synthetic */ TypeStyle[] IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 11;
            int i3 = i2 % 128;
            ToggleMessageCompanion = i3;
            int i4 = i2 % 2;
            TypeStyle[] typeStyleArr = {IsEnabledMessageCompanion, ColorUtils};
            int i5 = i3 + 39;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return typeStyleArr;
            }
            throw null;
        }
    }

    private static /* synthetic */ StateListDrawable IsEnabledMessageCompanion(ActionView actionView, int i, int i2, float f, float f2, float f3, int i3) {
        int i4 = 2 % 2;
        if ((i3 & 4) != 0) {
            f = actionView.IsEnabledMessage;
        }
        float f4 = f;
        if ((i3 & 8) != 0) {
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            f2 = actionView.IsEnabledMessage;
        }
        float f5 = f2;
        if ((i3 & 16) != 0) {
            int i7 = ToggleMessage + 45;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
            int i8 = i7 % 2;
            f3 = actionView.IsEnabledMessage;
        }
        return actionView.ColorUtilsCompanion(i, i2, f4, f5, f3);
    }

    private final StateListDrawable ColorUtilsCompanion(int i, int i2, float f, float f2, float f3) {
        int i3 = 2 % 2;
        float[] fArr = {f2, f2, f3, f3, f3, f3, f, f};
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColors(new int[]{0, 0});
        gradientDrawable.setCornerRadii(fArr);
        gradientDrawable.setStroke(this.WakelockPlusApiCompanion, this.IsEnabledMessageCompanion);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        int i4 = this.ColorUtils;
        gradientDrawable2.setColors(new int[]{i4, i4});
        gradientDrawable2.setCornerRadii(fArr);
        gradientDrawable2.setStroke(this.WakelockPlusApiCompanion, this.IsEnabledMessageCompanion);
        LayerDrawable layerDrawable = new LayerDrawable(new GradientDrawable[]{gradientDrawable2});
        layerDrawable.setLayerInset(0, 0, i, 0, i2);
        LayerDrawable layerDrawable2 = new LayerDrawable(new GradientDrawable[]{gradientDrawable});
        layerDrawable2.setLayerInset(0, 0, i, 0, i2);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842919}, layerDrawable2);
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, layerDrawable);
        int i5 = ToggleMessage + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            return stateListDrawable;
        }
        throw null;
    }

    public final ActionView ColorUtilsCompanion() {
        return (ActionView) ColorUtils(Kangaroo.FlutterError(), 1384000351, new Object[]{this}, Kangaroo.FlutterError(), -1384000351, Kangaroo.FlutterError(), Kangaroo.FlutterError());
    }

    private static void FlutterError(ImageView imageView, int i) {
        ColorUtils(Kangaroo.FlutterError(), 1838801179, new Object[]{imageView, Integer.valueOf(i)}, Kangaroo.FlutterError(), -1838801178, Kangaroo.FlutterError(), Kangaroo.FlutterError());
    }

    private static /* synthetic */ void ColorUtilsCompanion(ActionView actionView, Function1 function1, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessageCompanion(actionView, function1);
                Callback.onClick_exit();
            } else {
                IsEnabledMessageCompanion(actionView, function1);
                Callback.onClick_exit();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[TypeStyle.values().length];
            try {
                iArr[TypeStyle.ColorUtils.ordinal()] = 1;
                int i = FlutterError + 23;
                IsEnabledMessage = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TypeStyle.IsEnabledMessageCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = IsEnabledMessage + 71;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActionView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(ActionView actionView, Function1 function1, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(actionView, function1, view);
        if (i3 == 0) {
            int i4 = 69 / 0;
        }
        int i5 = ToggleMessage + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 97 / 0;
        }
    }
}

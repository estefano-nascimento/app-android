package com.xpinc.soma.inputs;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.inputs.databinding.SomaUnitsBinding;
import com.xpinc.soma.inputs.listener.MinMaxQuantityListener;
import com.xpinc.soma.inputs.listener.QuantityErrorEnum;
import com.xpinc.soma.inputs.vo.SomaUnitsVO;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 +2\u00020\u0001:\u0001+B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0015\u0010\r\u001a\u00020\u00148CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\r\u0010\u0015R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000f8\u0006@CX\u0087\u000e¢\u0006\f\n\u0004\b\u001d\u0010\u001e\"\u0004\b\u001d\u0010\u0013R*\u0010\"\u001a\u00020 2\u0006\u0010!\u001a\u00020 8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010(\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b*\u0010)"}, d2 = {"Lcom/xpinc/soma/inputs/SomaUnits;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "Landroid/graphics/drawable/Drawable;", "ColorUtilsCompanion", "(Ljava/lang/Integer;Ljava/lang/String;)Landroid/graphics/drawable/Drawable;", "", "disabled", "", "setSomaUnitsDisabled", "(Z)V", "Lcom/xpinc/soma/inputs/databinding/SomaUnitsBinding;", "Lkotlin/Lazy;", "Lcom/xpinc/soma/inputs/listener/MinMaxQuantityListener;", "minMaxListener", "Lcom/xpinc/soma/inputs/listener/MinMaxQuantityListener;", "getMinMaxListener", "()Lcom/xpinc/soma/inputs/listener/MinMaxQuantityListener;", "setMinMaxListener", "(Lcom/xpinc/soma/inputs/listener/MinMaxQuantityListener;)V", "IsEnabledMessage", "Z", "FlutterError", "Lcom/xpinc/soma/inputs/vo/SomaUnitsVO;", "value", "viewObject", "Lcom/xpinc/soma/inputs/vo/SomaUnitsVO;", "getViewObject", "()Lcom/xpinc/soma/inputs/vo/SomaUnitsVO;", "setViewObject", "(Lcom/xpinc/soma/inputs/vo/SomaUnitsVO;)V", "ColorUtils", "I", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaUnits extends ConstraintLayout {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;
    private final Lazy ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int ColorUtils;
    private MinMaxQuantityListener minMaxListener;
    private SomaUnitsVO viewObject;

    public /* synthetic */ SomaUnits(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessage : i, (i3 & 8) != 0 ? R.style.FlutterError : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaUnits(final Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.inputs.SomaUnits$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaUnits.ColorUtils(context, this);
            }
        });
        this.ColorUtilsCompanion = lazy;
        this.viewObject = new SomaUnitsVO(null, null, null, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, null, false, false, 16383, null);
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaControllerCompatCallbackMessageHandler, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver, this.IsEnabledMessageCompanion);
        this.ColorUtils = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallback, this.ColorUtils);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "");
        ((SomaUnitsBinding) value).FlutterError.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.inputs.SomaUnits$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaUnits.IsEnabledMessageCompanion(this.FlutterError, view);
            }
        });
        Object value2 = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "");
        ((SomaUnitsBinding) value2).ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.inputs.SomaUnits$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaUnits.ColorUtilsCompanion(this.ColorUtils, view);
            }
        });
    }

    private final void IsEnabledMessage(boolean z) {
        int i;
        Object value = this.ColorUtilsCompanion.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "");
        AppCompatImageView appCompatImageView = ((SomaUnitsBinding) value).ColorUtilsCompanion;
        Object value2 = this.ColorUtilsCompanion.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "");
        for (AppCompatImageView appCompatImageView2 : CollectionsKt.listOf((Object[]) new AppCompatImageView[]{appCompatImageView, ((SomaUnitsBinding) value2).FlutterError})) {
            appCompatImageView2.setClickable(!z);
            Intrinsics.checkNotNull(appCompatImageView2);
            AppCompatImageView appCompatImageView3 = appCompatImageView2;
            Resources resources = getContext().getResources();
            if (z) {
                i = R.color.FlutterError;
            } else {
                i = R.color.IsEnabledMessage;
            }
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView3, resources.getColor(i));
        }
        this.FlutterError = z;
    }

    private final Drawable ColorUtilsCompanion(Integer p0, String p1) {
        Integer numValueOf;
        int iIntValue;
        if (p0 != null) {
            iIntValue = p0.intValue();
        } else {
            if (p1 != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                numValueOf = Integer.valueOf(ContextExtensionKt.IsEnabledMessageCompanion(context, p1));
            } else {
                numValueOf = null;
            }
            if (numValueOf == null) {
                return null;
            }
            iIntValue = numValueOf.intValue();
        }
        return ContextCompat.getDrawable(getContext(), iIntValue);
    }

    public final void setSomaUnitsDisabled(boolean disabled) {
        IsEnabledMessage(disabled);
    }

    public static /* synthetic */ void ColorUtilsCompanion(SomaUnits somaUnits, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaUnits, "");
            SomaUnitsVO somaUnitsVO = somaUnits.viewObject;
            BigDecimal bigDecimalSubtract = new BigDecimal(String.valueOf(somaUnitsVO.WakelockPlusApi)).subtract(new BigDecimal(String.valueOf(somaUnitsVO.WakelockPlusApiCompanion)));
            Intrinsics.checkNotNullExpressionValue(bigDecimalSubtract, "");
            if (bigDecimalSubtract.compareTo(new BigDecimal(String.valueOf(somaUnitsVO.Messages_gKt))) < 0) {
                MinMaxQuantityListener minMaxQuantityListener = somaUnits.minMaxListener;
                if (minMaxQuantityListener != null) {
                    minMaxQuantityListener.FlutterError(QuantityErrorEnum.ColorUtils);
                }
            } else {
                BigDecimal bigDecimalValueOf = BigDecimal.valueOf(somaUnitsVO.WakelockPlusApi);
                Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf, "");
                BigDecimal bigDecimalValueOf2 = BigDecimal.valueOf(somaUnitsVO.WakelockPlusApiCompanion);
                Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf2, "");
                BigDecimal bigDecimalSubtract2 = bigDecimalValueOf.subtract(bigDecimalValueOf2);
                Intrinsics.checkNotNullExpressionValue(bigDecimalSubtract2, "");
                somaUnits.setViewObject(SomaUnitsVO.IsEnabledMessageCompanion(somaUnits.viewObject, bigDecimalSubtract2.doubleValue()));
                MinMaxQuantityListener minMaxQuantityListener2 = somaUnits.minMaxListener;
                if (minMaxQuantityListener2 != null) {
                    minMaxQuantityListener2.ColorUtils(bigDecimalSubtract2.doubleValue());
                }
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ SomaUnitsBinding ColorUtils(Context context, SomaUnits somaUnits) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(somaUnits, "");
        return SomaUnitsBinding.ColorUtilsCompanion(LayoutInflater.from(context), somaUnits);
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaUnits somaUnits, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaUnits, "");
            SomaUnitsVO somaUnitsVO = somaUnits.viewObject;
            BigDecimal bigDecimalAdd = new BigDecimal(String.valueOf(somaUnitsVO.WakelockPlusApi)).add(new BigDecimal(String.valueOf(somaUnitsVO.WakelockPlusApiCompanion)));
            Intrinsics.checkNotNullExpressionValue(bigDecimalAdd, "");
            if (bigDecimalAdd.compareTo(new BigDecimal(String.valueOf(somaUnitsVO.ToggleMessage))) <= 0 || somaUnitsVO.ToggleMessage <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                BigDecimal bigDecimalAdd2 = new BigDecimal(String.valueOf(somaUnitsVO.WakelockPlusApi)).add(new BigDecimal(String.valueOf(somaUnitsVO.WakelockPlusApiCompanion)));
                Intrinsics.checkNotNullExpressionValue(bigDecimalAdd2, "");
                SomaUnitsVO somaUnitsVO2 = somaUnits.viewObject;
                somaUnits.setViewObject((bigDecimalAdd2.compareTo(new BigDecimal(String.valueOf(somaUnitsVO2.Messages_gKt))) >= 0 || !somaUnitsVO2.WakelockPlusApiCompanionExternalSyntheticLambda1) ? SomaUnitsVO.IsEnabledMessageCompanion(somaUnits.viewObject, bigDecimalAdd2.doubleValue()) : SomaUnitsVO.IsEnabledMessageCompanion(somaUnits.viewObject, somaUnitsVO.Messages_gKt));
                MinMaxQuantityListener minMaxQuantityListener = somaUnits.minMaxListener;
                if (minMaxQuantityListener != null) {
                    minMaxQuantityListener.ColorUtils(somaUnits.viewObject.WakelockPlusApi);
                }
            } else {
                MinMaxQuantityListener minMaxQuantityListener2 = somaUnits.minMaxListener;
                if (minMaxQuantityListener2 != null) {
                    minMaxQuantityListener2.FlutterError(QuantityErrorEnum.FlutterError);
                }
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public final void setViewObject(SomaUnitsVO somaUnitsVO) {
        Intrinsics.checkNotNullParameter(somaUnitsVO, "");
        this.viewObject = somaUnitsVO;
        Object value = this.ColorUtilsCompanion.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "");
        SomaTextView somaTextView = ((SomaUnitsBinding) value).IsEnabledMessageCompanion;
        String string = somaUnitsVO.ColorUtilsCompanion;
        if (string == null) {
            string = getContext().getString(R.string.FlutterError);
            Intrinsics.checkNotNullExpressionValue(string, "");
        }
        somaTextView.setText(string);
        Object value2 = this.ColorUtilsCompanion.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "");
        SomaTextView somaTextView2 = ((SomaUnitsBinding) value2).IsEnabledMessage;
        String str = String.format(new Locale(somaUnitsVO.WakelockPlusApiCodec, somaUnitsVO.WakelockPlusApiCompanionExternalSyntheticLambda0), somaUnitsVO.ToggleMessageCompanion, Arrays.copyOf(new Object[]{Double.valueOf(somaUnitsVO.WakelockPlusApi)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        somaTextView2.setText(str);
        Object value3 = this.ColorUtilsCompanion.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "");
        ((SomaUnitsBinding) value3).ColorUtilsCompanion.setImageDrawable(ColorUtilsCompanion(this.viewObject.ColorUtils, this.viewObject.IsEnabledMessageCompanion));
        Object value4 = this.ColorUtilsCompanion.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "");
        ((SomaUnitsBinding) value4).FlutterError.setImageDrawable(ColorUtilsCompanion(this.viewObject.IsEnabledMessage, this.viewObject.FlutterError));
        if (this.viewObject.WakelockPlusApi > this.viewObject.Messages_gKt) {
            Object value5 = this.ColorUtilsCompanion.getValue();
            Intrinsics.checkNotNullExpressionValue(value5, "");
            AppCompatImageView appCompatImageView = ((SomaUnitsBinding) value5).ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, this.ColorUtils);
        } else {
            Object value6 = this.ColorUtilsCompanion.getValue();
            Intrinsics.checkNotNullExpressionValue(value6, "");
            AppCompatImageView appCompatImageView2 = ((SomaUnitsBinding) value6).ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView2, this.IsEnabledMessageCompanion);
        }
        SomaUnitsVO somaUnitsVO2 = this.viewObject;
        if (somaUnitsVO2.WakelockPlusApi + somaUnitsVO2.WakelockPlusApiCompanion <= somaUnitsVO2.ToggleMessage || somaUnitsVO2.ToggleMessage == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            Object value7 = this.ColorUtilsCompanion.getValue();
            Intrinsics.checkNotNullExpressionValue(value7, "");
            AppCompatImageView appCompatImageView3 = ((SomaUnitsBinding) value7).FlutterError;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView3, "");
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView3, this.ColorUtils);
        } else {
            Object value8 = this.ColorUtilsCompanion.getValue();
            Intrinsics.checkNotNullExpressionValue(value8, "");
            AppCompatImageView appCompatImageView4 = ((SomaUnitsBinding) value8).FlutterError;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView4, "");
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView4, this.IsEnabledMessageCompanion);
        }
        double d = somaUnitsVO.WakelockPlusApiCompanion;
        Object value9 = this.ColorUtilsCompanion.getValue();
        Intrinsics.checkNotNullExpressionValue(value9, "");
        AppCompatImageView appCompatImageView5 = ((SomaUnitsBinding) value9).FlutterError;
        String string2 = getContext().getString(R.string.ColorUtilsCompanion);
        StringBuilder sb = new StringBuilder();
        sb.append(string2);
        sb.append(d);
        appCompatImageView5.setContentDescription(sb.toString());
        Object value10 = this.ColorUtilsCompanion.getValue();
        Intrinsics.checkNotNullExpressionValue(value10, "");
        AppCompatImageView appCompatImageView6 = ((SomaUnitsBinding) value10).ColorUtilsCompanion;
        String string3 = getContext().getString(R.string.IsEnabledMessageCompanion);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string3);
        sb2.append(d);
        appCompatImageView6.setContentDescription(sb2.toString());
        IsEnabledMessage(somaUnitsVO.ArtificialStackFrames);
    }

    public final void setMinMaxListener(MinMaxQuantityListener minMaxQuantityListener) {
        this.minMaxListener = minMaxQuantityListener;
    }

    public final SomaUnitsVO getViewObject() {
        return this.viewObject;
    }

    public final MinMaxQuantityListener getMinMaxListener() {
        return this.minMaxListener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaUnits(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaUnits(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaUnits(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}

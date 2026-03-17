package br.com.xpinc.stock.widget.input.price;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.stock.commons.extensions.ContextExtensionKt;
import br.com.xpinc.stock.commons.extensions.TypedArrayExtensionsKt;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.databinding.InputPriceBinding;
import com.google.android.material.internal.NavigationMenuPresenter;
import com.google.firebase.messaging.Constants;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u0017J\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\nJ\u0015\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\r¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001d\u0010\nR\u0016\u0010\t\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\u001fR\u0016\u0010\u000e\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010!R$\u0010&\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00108G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010\u0013R$\u0010)\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00108G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010$\"\u0004\b(\u0010\u0013R$\u0010,\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00108G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b*\u0010$\"\u0004\b+\u0010\u0013R*\u0010-\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00108\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u0010$\"\u0004\b0\u0010\u0013R.\u00101\u001a\u0004\u0018\u00010\u00142\b\u0010\"\u001a\u0004\u0018\u00010\u00148\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u0010\u0017R.\u00106\u001a\u0004\u0018\u00010\u00142\b\u0010\"\u001a\u0004\u0018\u00010\u00148\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b6\u00102\u001a\u0004\b7\u00104\"\u0004\b8\u0010\u0017R$\u0010:\u001a\u0004\u0018\u0001098\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010@\u001a\u0004\u0018\u0001098\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010;\u001a\u0004\bA\u0010=\"\u0004\bB\u0010?R0\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010C8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0014\u0010\u0012\u001a\u00020J8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\t\u0010K"}, d2 = {"Lbr/com/xpinc/stock/widget/input/price/InputPriceView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "ColorUtils", "()V", "FlutterError", "IsEnabledMessageCompanion", "", "IsEnabledMessage", "()Z", "", "p0", "ColorUtilsCompanion", "(D)V", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "setError", "(Ljava/lang/String;)V", "message", "setSuccess", "enable", "setEnable", "(Z)V", "onDetachedFromWindow", "Lbr/com/xpinc/stock/widget/databinding/InputPriceBinding;", "Lbr/com/xpinc/stock/widget/databinding/InputPriceBinding;", "Lbr/com/xpinc/stock/widget/input/price/InputPricePresenter;", "Lbr/com/xpinc/stock/widget/input/price/InputPricePresenter;", "value", "getMinimumValue", "()D", "setMinimumValue", "minimumValue", "getMaximumValue", "setMaximumValue", "maximumValue", "getCurrentValue", "setCurrentValue", "currentValue", "defaultValue", "D", "getDefaultValue", "setDefaultValue", "hint", "Ljava/lang/String;", "getHint", "()Ljava/lang/String;", "setHint", "prefix", "getPrefix", "setPrefix", "Landroid/content/res/ColorStateList;", "hintColor", "Landroid/content/res/ColorStateList;", "getHintColor", "()Landroid/content/res/ColorStateList;", "setHintColor", "(Landroid/content/res/ColorStateList;)V", "textColor", "getTextColor", "setTextColor", "Lkotlin/Function1;", "onUpdateValue", "Lkotlin/jvm/functions/Function1;", "getOnUpdateValue", "()Lkotlin/jvm/functions/Function1;", "setOnUpdateValue", "(Lkotlin/jvm/functions/Function1;)V", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InputPriceView extends ConstraintLayout {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CompositeDisposable ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private InputPricePresenter IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private InputPriceBinding ColorUtils;
    private double defaultValue;
    private String hint;
    private ColorStateList hintColor;
    private Function1<? super Double, Unit> onUpdateValue;
    private String prefix;
    private ColorStateList textColor;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i5;
        int i9 = (~(i7 | i8)) | i3;
        int i10 = i5 | i7;
        int i11 = (~(i5 | i3)) | (~(i7 | (~i3) | i8)) | (~(i3 | i4));
        int i12 = i3 + i4 + i + (764943627 * i2) + (189947931 * i6);
        int i13 = i12 * i12;
        int i14 = ((i3 * (-973936384)) - 801505280) + ((-973936384) * i4) + (1838296578 * i9) + (1228335359 * i10) + ((-1228335359) * i11) + (2092695552 * i) + ((-1475084288) * i2) + ((-1479278592) * i6) + ((-626393088) * i13);
        int i15 = (i3 * 1860537600) + 224780607 + (i4 * 1860537600) + (i9 * 1034) + (i10 * AppToAppConstants.ERROR_AUTH_CODE_INVALID) + (i11 * 517) + (i * 1860538117) + (i2 * (-1861700041)) + (i6 * (-831392377)) + (i13 * 995229696);
        int i16 = i14 + (i15 * i15 * 1053163520);
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr) : FlutterError(objArr) : ColorUtils(objArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputPriceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessage = new InputPricePresenter();
        this.ColorUtilsCompanion = new CompositeDisposable();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaDescriptionCompatBuilder, 0, 0);
            Intrinsics.checkNotNull(typedArrayObtainStyledAttributes);
            setDefaultValue(TypedArrayExtensionsKt.ColorUtils(typedArrayObtainStyledAttributes, R.styleable.MediaDescriptionCompatApi23Impl, this.IsEnabledMessage.ColorUtils()));
            this.IsEnabledMessage.FlutterError(TypedArrayExtensionsKt.ColorUtils(typedArrayObtainStyledAttributes, R.styleable.MediaMetadataCompat, ((Double) InputPricePresenter.ColorUtilsCompanion(new Object[]{this.IsEnabledMessage}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1817480729, 1817480730, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion())).doubleValue()));
            this.IsEnabledMessage.ColorUtils(TypedArrayExtensionsKt.ColorUtils(typedArrayObtainStyledAttributes, R.styleable.RatingCompatApi19Impl, this.IsEnabledMessage.IsEnabledMessage()));
            this.hintColor = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.MediaDescriptionCompatApi21Impl);
            this.textColor = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.RatingCompatStarStyle);
            setHint(typedArrayObtainStyledAttributes.getString(R.styleable.MediaMetadataCompat1));
            setPrefix(typedArrayObtainStyledAttributes.getString(R.styleable.RatingCompat1));
            typedArrayObtainStyledAttributes.recycle();
            int i = ColorUtilsCompanion + 99;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
            int i3 = 2 % 2;
        }
        ColorUtils();
        int i4 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setMinimumValue(double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.ColorUtils(d);
        int i4 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final double getMinimumValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.IsEnabledMessage();
            throw null;
        }
        double dIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage();
        int i3 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return dIsEnabledMessage;
    }

    public final void setMaximumValue(double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.FlutterError(d);
        int i4 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final double getMaximumValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ((Double) InputPricePresenter.ColorUtilsCompanion(new Object[]{this.IsEnabledMessage}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1817480729, 1817480730, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion())).doubleValue();
        }
        ((Double) InputPricePresenter.ColorUtilsCompanion(new Object[]{this.IsEnabledMessage}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1817480729, 1817480730, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion())).doubleValue();
        throw null;
    }

    public final void setCurrentValue(double d) {
        int i = 2 % 2;
        this.IsEnabledMessage.ColorUtilsCompanion(d);
        if (((Boolean) IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{this}, -1082287333, 1082287335, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils())).booleanValue()) {
            int i2 = ColorUtilsCompanion + 113;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{this, Double.valueOf(d)}, -581326462, 581326465, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
            int i4 = IsEnabledMessage + 123;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 / 3;
            }
        }
    }

    public final double getCurrentValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.ColorUtils();
            throw null;
        }
        double dColorUtils = this.IsEnabledMessage.ColorUtils();
        int i3 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return dColorUtils;
        }
        throw null;
    }

    public final void setDefaultValue(double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.defaultValue = d;
        setCurrentValue(d);
        int i4 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setHint(String str) {
        int i = 2 % 2;
        this.hint = str;
        if (((Boolean) IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{this}, -1082287333, 1082287335, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils())).booleanValue()) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 115;
            ColorUtilsCompanion = i3 % 128;
            InputPriceBinding inputPriceBinding = null;
            if (i3 % 2 != 0) {
                throw null;
            }
            InputPriceBinding inputPriceBinding2 = this.ColorUtils;
            if (inputPriceBinding2 == null) {
                int i4 = i2 + 5;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                inputPriceBinding = inputPriceBinding2;
            }
            inputPriceBinding.IsEnabledMessageCompanion.setHint(str);
        }
    }

    public final void setPrefix(String str) {
        int i = 2 % 2;
        this.prefix = str;
        if (true ^ ((Boolean) IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{this}, -1082287333, 1082287335, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils())).booleanValue()) {
            return;
        }
        InputPriceBinding inputPriceBinding = this.ColorUtils;
        if (inputPriceBinding == null) {
            int i2 = ColorUtilsCompanion + 23;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ColorUtilsCompanion + 25;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            inputPriceBinding = null;
        }
        SomaInputLayout somaInputLayout = inputPriceBinding.IsEnabledMessageCompanion;
        if (str == null) {
            str = "";
        }
        somaInputLayout.setPrefixText(str);
        int i6 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 2 / 5;
        }
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            this.ColorUtils = InputPriceBinding.IsEnabledMessage(ContextExtensionKt.IsEnabledMessageCompanion(context), this);
            IsEnabledMessageCompanion();
            FlutterError();
            int i3 = 32 / 0;
        } else {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            this.ColorUtils = InputPriceBinding.IsEnabledMessage(ContextExtensionKt.IsEnabledMessageCompanion(context2), this);
            IsEnabledMessageCompanion();
            FlutterError();
        }
        int i4 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        InputPriceBinding inputPriceBinding = this.ColorUtils;
        String str = "";
        Object obj = null;
        if (inputPriceBinding == null) {
            int i2 = ColorUtilsCompanion + 35;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            inputPriceBinding = null;
        }
        SomaInputLayout somaInputLayout = inputPriceBinding.IsEnabledMessageCompanion;
        ColorStateList colorStateList = this.hintColor;
        if (colorStateList != null) {
            somaInputLayout.setDefaultHintTextColor(colorStateList);
            somaInputLayout.setHintTextColor(colorStateList);
        }
        ColorStateList colorStateList2 = this.textColor;
        if (colorStateList2 != null) {
            int i4 = IsEnabledMessage + 29;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                somaInputLayout.setPrefixTextColor(colorStateList2);
                obj.hashCode();
                throw null;
            }
            somaInputLayout.setPrefixTextColor(colorStateList2);
            int i5 = IsEnabledMessage + 43;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) somaInputLayout.findViewById(com.google.android.material.R.id.textinput_prefix_text);
        appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        appCompatTextView.setGravity(17);
        String str2 = this.hint;
        if (str2 == null) {
            str2 = "";
        }
        somaInputLayout.setHint(str2);
        String str3 = this.prefix;
        if (str3 == null) {
            int i7 = ColorUtilsCompanion + 71;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 == 0) {
                throw null;
            }
        } else {
            str = str3;
        }
        somaInputLayout.setPrefixText(str);
    }

    private static final boolean ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return ((Boolean) function1.invoke(obj)).booleanValue();
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i3 = 48 / 0;
        return zBooleanValue;
    }

    private static final boolean IsEnabledMessageCompanion(CharSequence charSequence) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(charSequence, "");
            charSequence.length();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(charSequence, "");
        if (charSequence.length() > 0) {
            int i3 = ColorUtilsCompanion + 111;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return true;
        }
        int i5 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 50 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 16 / 0;
        }
    }

    private static final Unit ColorUtils(InputPriceView inputPriceView, CharSequence charSequence) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(inputPriceView, "");
            InputPricePresenter inputPricePresenter = inputPriceView.IsEnabledMessage;
            inputPriceView.setCurrentValue(((Double) InputPricePresenter.ColorUtilsCompanion(new Object[]{charSequence.toString()}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1870623047, -1870623047, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion())).doubleValue());
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(inputPriceView, "");
        InputPricePresenter inputPricePresenter2 = inputPriceView.IsEnabledMessage;
        inputPriceView.setCurrentValue(((Double) InputPricePresenter.ColorUtilsCompanion(new Object[]{charSequence.toString()}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1870623047, -1870623047, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion())).doubleValue());
        Unit unit2 = Unit.INSTANCE;
        int i3 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtils(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            th.printStackTrace();
            return Unit.INSTANCE;
        }
        th.printStackTrace();
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final boolean IsEnabledMessageCompanion(br.com.xpinc.stock.widget.input.price.InputPriceView r3, android.widget.TextView r4, int r5, android.view.KeyEvent r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.input.price.InputPriceView.ColorUtilsCompanion
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.input.price.InputPriceView.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            r1 = 3
            if (r5 == r1) goto L5e
            r1 = 6
            if (r5 == r1) goto L5e
            if (r6 == 0) goto L44
            int r1 = br.com.xpinc.stock.widget.input.price.InputPriceView.ColorUtilsCompanion
            int r1 = r1 + 41
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.input.price.InputPriceView.IsEnabledMessage = r2
            int r1 = r1 % r0
            int r1 = r6.getAction()
            if (r1 != 0) goto L44
            int r1 = br.com.xpinc.stock.widget.input.price.InputPriceView.IsEnabledMessage
            int r1 = r1 + 91
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.input.price.InputPriceView.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L3c
            int r1 = r6.getKeyCode()
            r2 = 21
            if (r1 == r2) goto L5e
            goto L44
        L3c:
            int r1 = r6.getKeyCode()
            r2 = 66
            if (r1 == r2) goto L5e
        L44:
            r6 = 5
            if (r5 != r6) goto L7c
            java.lang.CharSequence r4 = r4.getText()
            java.lang.String r4 = r4.toString()
            br.com.xpinc.stock.widget.input.price.InputPricePresenter r5 = r3.IsEnabledMessage
            r5.ColorUtilsCompanion(r4)
            br.com.xpinc.stock.widget.input.price.InputPricePresenter r4 = r3.IsEnabledMessage
            double r4 = r4.ColorUtils()
            r3.setCurrentValue(r4)
            goto L7c
        L5e:
            if (r6 == 0) goto L66
            boolean r5 = r6.isShiftPressed()
            if (r5 != 0) goto L7c
        L66:
            br.com.xpinc.stock.widget.input.price.InputPricePresenter r5 = r3.IsEnabledMessage
            java.lang.CharSequence r4 = r4.getText()
            java.lang.String r4 = r4.toString()
            r5.ColorUtilsCompanion(r4)
            br.com.xpinc.stock.widget.input.price.InputPricePresenter r4 = r3.IsEnabledMessage
            double r4 = r4.ColorUtils()
            r3.setCurrentValue(r4)
        L7c:
            int r3 = br.com.xpinc.stock.widget.input.price.InputPriceView.IsEnabledMessage
            int r3 = r3 + 39
            int r4 = r3 % 128
            br.com.xpinc.stock.widget.input.price.InputPriceView.ColorUtilsCompanion = r4
            int r3 = r3 % r0
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.input.price.InputPriceView.IsEnabledMessageCompanion(br.com.xpinc.stock.widget.input.price.InputPriceView, android.widget.TextView, int, android.view.KeyEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.input.price.InputPriceView.IsEnabledMessage
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.input.price.InputPriceView.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L17
            br.com.xpinc.stock.widget.databinding.InputPriceBinding r1 = r6.ColorUtils
            r2 = 29
            int r2 = r2 / 0
            if (r1 != 0) goto L2a
            goto L1b
        L17:
            br.com.xpinc.stock.widget.databinding.InputPriceBinding r1 = r6.ColorUtils
            if (r1 != 0) goto L2a
        L1b:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            int r1 = br.com.xpinc.stock.widget.input.price.InputPriceView.ColorUtilsCompanion
            int r1 = r1 + 75
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.input.price.InputPriceView.IsEnabledMessage = r2
            int r1 = r1 % r0
            r1 = 0
        L2a:
            com.xpinc.soma.textfield.SomaEditText r0 = r1.ColorUtilsCompanion
            android.content.res.ColorStateList r1 = r6.textColor
            r0.setTextColor(r1)
            io.reactivex.disposables.CompositeDisposable r1 = r6.ColorUtilsCompanion
            r2 = r0
            android.widget.TextView r2 = (android.widget.TextView) r2
            com.jakewharton.rxbinding2.InitialValueObservable r2 = com.jakewharton.rxbinding2.widget.RxTextView.IsEnabledMessageCompanion(r2)
            br.com.xpinc.stock.widget.input.price.InputPriceView$$ExternalSyntheticLambda0 r3 = new br.com.xpinc.stock.widget.input.price.InputPriceView$$ExternalSyntheticLambda0
            r3.<init>()
            br.com.xpinc.stock.widget.input.price.InputPriceView$$ExternalSyntheticLambda1 r4 = new br.com.xpinc.stock.widget.input.price.InputPriceView$$ExternalSyntheticLambda1
            r4.<init>()
            io.reactivex.Observable r2 = r2.filter(r4)
            io.reactivex.Scheduler r3 = io.reactivex.schedulers.Schedulers.ColorUtilsCompanion()
            io.reactivex.Observable r2 = r2.subscribeOn(r3)
            io.reactivex.Scheduler r3 = io.reactivex.android.schedulers.AndroidSchedulers.ColorUtilsCompanion()
            io.reactivex.Observable r2 = r2.observeOn(r3)
            br.com.xpinc.stock.widget.input.price.InputPriceView$$ExternalSyntheticLambda3 r3 = new br.com.xpinc.stock.widget.input.price.InputPriceView$$ExternalSyntheticLambda3
            br.com.xpinc.stock.widget.input.price.InputPriceView$$ExternalSyntheticLambda2 r4 = new br.com.xpinc.stock.widget.input.price.InputPriceView$$ExternalSyntheticLambda2
            r4.<init>()
            r3.<init>()
            br.com.xpinc.stock.widget.input.price.InputPriceView$$ExternalSyntheticLambda4 r4 = new br.com.xpinc.stock.widget.input.price.InputPriceView$$ExternalSyntheticLambda4
            r4.<init>()
            br.com.xpinc.stock.widget.input.price.InputPriceView$$ExternalSyntheticLambda5 r5 = new br.com.xpinc.stock.widget.input.price.InputPriceView$$ExternalSyntheticLambda5
            r5.<init>()
            io.reactivex.disposables.Disposable r2 = r2.subscribe(r3, r5)
            r1.ColorUtilsCompanion(r2)
            br.com.xpinc.stock.widget.input.price.InputPriceView$$ExternalSyntheticLambda6 r1 = new br.com.xpinc.stock.widget.input.price.InputPriceView$$ExternalSyntheticLambda6
            r1.<init>()
            r0.setOnEditorActionListener(r1)
            br.com.xpinc.stock.widget.input.price.InputPriceView$$ExternalSyntheticLambda7 r1 = new br.com.xpinc.stock.widget.input.price.InputPriceView$$ExternalSyntheticLambda7
            r1.<init>()
            r0.setOnFocusChangeListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.input.price.InputPriceView.IsEnabledMessageCompanion():void");
    }

    private static final void IsEnabledMessageCompanion(InputPriceView inputPriceView, SomaEditText somaEditText) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(inputPriceView, "");
        Intrinsics.checkNotNullParameter(somaEditText, "");
        inputPriceView.IsEnabledMessage.ColorUtilsCompanion(String.valueOf(somaEditText.getText()));
        inputPriceView.setCurrentValue(inputPriceView.IsEnabledMessage.ColorUtils());
        int i4 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final InputPriceView inputPriceView = (InputPriceView) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        int i = 2 % 2;
        InputPriceBinding inputPriceBinding = inputPriceView.ColorUtils;
        Object obj = null;
        if (inputPriceBinding == null) {
            int i2 = ColorUtilsCompanion + 103;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            inputPriceBinding = null;
        }
        String strValueOf = String.valueOf(inputPriceBinding.ColorUtilsCompanion.getText());
        InputPricePresenter inputPricePresenter = inputPriceView.IsEnabledMessage;
        final String strIsEnabledMessage = InputPricePresenter.IsEnabledMessage(dDoubleValue);
        if (!Intrinsics.areEqual(strValueOf, strIsEnabledMessage)) {
            int i4 = ColorUtilsCompanion;
            int i5 = i4 + 19;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            InputPriceBinding inputPriceBinding2 = inputPriceView.ColorUtils;
            if (inputPriceBinding2 == null) {
                int i7 = i4 + 119;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    obj.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                inputPriceBinding2 = null;
            }
            inputPriceBinding2.ColorUtilsCompanion.setTextKeepState(strIsEnabledMessage);
            Function1<? super Double, Unit> function1 = inputPriceView.onUpdateValue;
            if (function1 != null) {
                function1.invoke(Double.valueOf(dDoubleValue));
            }
            InputPriceBinding inputPriceBinding3 = inputPriceView.ColorUtils;
            if (inputPriceBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                inputPriceBinding3 = null;
            }
            inputPriceBinding3.ColorUtilsCompanion.post(new Runnable() { // from class: br.com.xpinc.stock.widget.input.price.InputPriceView$$ExternalSyntheticLambda8
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // java.lang.Runnable
                public final void run() {
                    int i8 = 2 % 2;
                    int i9 = IsEnabledMessage + 39;
                    ColorUtils = i9 % 128;
                    int i10 = i9 % 2;
                    InputPriceView.FlutterError(this.FlutterError, strIsEnabledMessage);
                    int i11 = IsEnabledMessage + 51;
                    ColorUtils = i11 % 128;
                    if (i11 % 2 == 0) {
                        throw null;
                    }
                }
            });
        }
        return null;
    }

    private static final void IsEnabledMessage(InputPriceView inputPriceView, String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(inputPriceView, "");
        try {
            InputPriceBinding inputPriceBinding = inputPriceView.ColorUtils;
            if (inputPriceBinding == null) {
                int i4 = IsEnabledMessage + 105;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i6 = ColorUtilsCompanion + 105;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                inputPriceBinding = null;
            }
            inputPriceBinding.ColorUtilsCompanion.setSelection(str.length());
        } catch (Exception unused) {
        }
    }

    public final void setError(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        InputPriceBinding inputPriceBinding = this.ColorUtils;
        InputPriceBinding inputPriceBinding2 = null;
        if (inputPriceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            inputPriceBinding = null;
        }
        inputPriceBinding.IsEnabledMessageCompanion.setError(str);
        InputPriceBinding inputPriceBinding3 = this.ColorUtils;
        if (inputPriceBinding3 == null) {
            int i2 = ColorUtilsCompanion + 101;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            inputPriceBinding2 = inputPriceBinding3;
        }
        inputPriceBinding2.ColorUtilsCompanion.requestFocus();
        int i4 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 23 / 0;
        }
    }

    public final void setSuccess(String message) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(message, "");
        InputPriceBinding inputPriceBinding = this.ColorUtils;
        InputPriceBinding inputPriceBinding2 = null;
        if (inputPriceBinding == null) {
            int i2 = IsEnabledMessage + 65;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 16 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            inputPriceBinding = null;
        }
        inputPriceBinding.IsEnabledMessageCompanion.setSuccess(message);
        InputPriceBinding inputPriceBinding3 = this.ColorUtils;
        if (inputPriceBinding3 == null) {
            int i4 = IsEnabledMessage + 73;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 != 0) {
                int i6 = 8 / 0;
            }
        } else {
            inputPriceBinding2 = inputPriceBinding3;
        }
        inputPriceBinding2.ColorUtilsCompanion.requestFocus();
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        int i = 2 % 2;
        InputPriceBinding inputPriceBinding = ((InputPriceView) objArr[0]).ColorUtils;
        if (inputPriceBinding == null) {
            int i2 = IsEnabledMessage + 17;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 != 0) {
                throw null;
            }
            inputPriceBinding = null;
        }
        SomaInputLayout somaInputLayout = inputPriceBinding.IsEnabledMessageCompanion;
        SomaInputLayout.ColorUtilsCompanion(somaInputLayout, false, false, false, 7);
        somaInputLayout.setHelperText(null);
        int i4 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 29 / 0;
        }
        return null;
    }

    public final void setEnable(boolean enable) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        setEnabled(enable);
        InputPriceBinding inputPriceBinding = this.ColorUtils;
        InputPriceBinding inputPriceBinding2 = null;
        if (inputPriceBinding == null) {
            int i4 = IsEnabledMessage + 79;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            inputPriceBinding = null;
        }
        inputPriceBinding.ColorUtilsCompanion.setEnabled(enable);
        InputPriceBinding inputPriceBinding3 = this.ColorUtils;
        if (inputPriceBinding3 == null) {
            int i5 = ColorUtilsCompanion + 115;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                inputPriceBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            inputPriceBinding2 = inputPriceBinding3;
        }
        inputPriceBinding2.IsEnabledMessageCompanion.setEnabled(enable);
        int i6 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.ColorUtilsCompanion();
            super.onDetachedFromWindow();
        } else {
            this.ColorUtilsCompanion.ColorUtilsCompanion();
            super.onDetachedFromWindow();
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        CharSequence charSequence = (CharSequence) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return Boolean.valueOf(IsEnabledMessageCompanion(charSequence));
        }
        IsEnabledMessageCompanion(charSequence);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object FlutterError(java.lang.Object[] r5) {
        /*
            r0 = 0
            r5 = r5[r0]
            br.com.xpinc.stock.widget.input.price.InputPriceView r5 = (br.com.xpinc.stock.widget.input.price.InputPriceView) r5
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.stock.widget.input.price.InputPriceView.ColorUtilsCompanion
            int r3 = r2 + 47
            int r4 = r3 % 128
            br.com.xpinc.stock.widget.input.price.InputPriceView.IsEnabledMessage = r4
            int r3 = r3 % r1
            br.com.xpinc.stock.widget.databinding.InputPriceBinding r5 = r5.ColorUtils
            if (r3 != 0) goto L1b
            r3 = 64
            int r3 = r3 / r0
            if (r5 == 0) goto L2c
            goto L1d
        L1b:
            if (r5 == 0) goto L2c
        L1d:
            int r2 = r2 + 109
            int r5 = r2 % 128
            br.com.xpinc.stock.widget.input.price.InputPriceView.IsEnabledMessage = r5
            int r2 = r2 % r1
            int r5 = r5 + 115
            int r0 = r5 % 128
            br.com.xpinc.stock.widget.input.price.InputPriceView.ColorUtilsCompanion = r0
            int r5 = r5 % r1
            r0 = 1
        L2c:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.input.price.InputPriceView.FlutterError(java.lang.Object[]):java.lang.Object");
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = ColorUtilsCompanion + 93;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return Boolean.valueOf(zColorUtilsCompanion);
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public final void setTextColor(ColorStateList colorStateList) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.textColor = colorStateList;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 33;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setOnUpdateValue(Function1<? super Double, Unit> function1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.onUpdateValue = function1;
        if (i4 != 0) {
            int i5 = 57 / 0;
        }
        int i6 = i3 + 99;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setHintColor(ColorStateList colorStateList) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.hintColor = colorStateList;
        int i5 = i3 + 51;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void ColorUtilsCompanion() {
        IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{this}, -1753307479, 1753307480, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }

    public final ColorStateList getTextColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 31;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        ColorStateList colorStateList = this.textColor;
        int i5 = i2 + 103;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 31 / 0;
        }
        return colorStateList;
    }

    public final String getPrefix() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 25;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.prefix;
        int i5 = i2 + 79;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function1<Double, Unit> getOnUpdateValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.onUpdateValue;
        int i5 = i3 + 115;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }

    public final ColorStateList getHintColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorStateList colorStateList = this.hintColor;
        if (i3 != 0) {
            int i4 = 30 / 0;
        }
        return colorStateList;
    }

    public final String getHint() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.hint;
        int i4 = i2 + 97;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final double getDefaultValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.defaultValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(double p0) {
        IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{this, Double.valueOf(p0)}, -581326462, 581326465, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }

    private final boolean IsEnabledMessage() {
        return ((Boolean) IsEnabledMessageCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{this}, -1082287333, 1082287335, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils())).booleanValue();
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        FlutterError(function1, obj);
        if (i3 != 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(InputPriceView inputPriceView, SomaEditText somaEditText) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(inputPriceView, somaEditText);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ boolean IsEnabledMessage(InputPriceView inputPriceView, TextView textView, int i, KeyEvent keyEvent) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return IsEnabledMessageCompanion(inputPriceView, textView, i, keyEvent);
        }
        IsEnabledMessageCompanion(inputPriceView, textView, i, keyEvent);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(InputPriceView inputPriceView, CharSequence charSequence) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(inputPriceView, charSequence);
        int i4 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        int i4 = IsEnabledMessage + 105;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(InputPriceView inputPriceView, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(inputPriceView, str);
        int i4 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(th);
        }
        ColorUtils(th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

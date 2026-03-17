package br.com.xpinc.stock.widget.input.stepper;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.stock.commons.extensions.ContextExtensionKt;
import br.com.xpinc.stock.commons.extensions.TypedArrayExtensionsKt;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.databinding.InputStepperBinding;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.messaging.Constants;
import com.jakewharton.rxbinding2.widget.RxTextView;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;
import io.ktor.client.request.BuildersJvmKt$receive$$inlined$receive$2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\nJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0015J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0015J\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\r\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0018¢\u0006\u0004\b\u001d\u0010\u001bJ\u0015\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u0010¢\u0006\u0004\b\u001f\u0010\u0015J\u000f\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\bH\u0014¢\u0006\u0004\b#\u0010\nR\u0016\u0010\u000b\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010%R\u0016\u0010\u0013\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010'R$\u0010,\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u00168G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010\u0017R$\u0010/\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u00168G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010*\"\u0004\b.\u0010\u0017R$\u00102\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u00168G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u0010*\"\u0004\b1\u0010\u0017R$\u00105\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u00168G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b3\u0010*\"\u0004\b4\u0010\u0017R.\u00106\u001a\u0004\u0018\u00010\u00182\b\u0010(\u001a\u0004\u0018\u00010\u00188\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010\u001bR$\u0010>\u001a\u00020 2\u0006\u0010(\u001a\u00020 8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b;\u0010\"\"\u0004\b<\u0010=R$\u0010A\u001a\u00020 2\u0006\u0010(\u001a\u00020 8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b?\u0010\"\"\u0004\b@\u0010=R\u0018\u0010\f\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\r\u0010CR\u0018\u0010\r\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010CR\u0014\u0010\u0011\u001a\u00020D8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010ER0\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010F8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010L"}, d2 = {"Lbr/com/xpinc/stock/widget/input/stepper/InputStepperView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "WakelockPlusApiCompanion", "()V", "ColorUtils", "FlutterError", "ColorUtilsCompanion", "ToggleMessageCompanion", "Messages_gKt", "", "IsEnabledMessageCompanion", "()Z", "IsEnabledMessage", "p0", "(Z)V", "", "(D)V", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "setError", "(Ljava/lang/String;)V", "message", "setSuccess", "enable", "setEnable", "", "WakelockPlusApi", "()I", "onDetachedFromWindow", "Lbr/com/xpinc/stock/widget/databinding/InputStepperBinding;", "Lbr/com/xpinc/stock/widget/databinding/InputStepperBinding;", "Lbr/com/xpinc/stock/widget/input/stepper/InputStepperPresenter;", "Lbr/com/xpinc/stock/widget/input/stepper/InputStepperPresenter;", "value", "getCurrentValue", "()D", "setCurrentValue", "currentValue", "getMaximumValue", "setMaximumValue", "maximumValue", "getMinimumValue", "setMinimumValue", "minimumValue", "getStepValue", "setStepValue", "stepValue", "hintText", "Ljava/lang/String;", "getHintText", "()Ljava/lang/String;", "setHintText", "getDecimalPlacesOption", "setDecimalPlacesOption", "(I)V", "decimalPlacesOption", "getRoundOption", "setRoundOption", "roundOption", "Landroid/content/res/ColorStateList;", "Landroid/content/res/ColorStateList;", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "Lkotlin/Function1;", "onUpdateValue", "Lkotlin/jvm/functions/Function1;", "getOnUpdateValue", "()Lkotlin/jvm/functions/Function1;", "setOnUpdateValue", "(Lkotlin/jvm/functions/Function1;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InputStepperView extends ConstraintLayout {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CompositeDisposable IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private ColorStateList FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private InputStepperPresenter IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private ColorStateList ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private InputStepperBinding ColorUtils;
    private String hintText;
    private Function1<? super Double, Unit> onUpdateValue;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i5;
        int i9 = (~(i7 | i8)) | (~(i8 | i2));
        int i10 = ~((~i2) | i4 | i5);
        int i11 = i9 | i10;
        int i12 = (~(i2 | i8 | i4)) | i10;
        int i13 = i4 | i5;
        int i14 = i4 + i5 + i3 + ((-1865910757) * i) + ((-1665280692) * i6);
        int i15 = i14 * i14;
        int i16 = ((i4 * (-906343980)) - 215482368) + ((-906343980) * i5) + (i11 * (-2063747539)) + (2063747539 * i12) + ((-2063747539) * i13) + (1324875776 * i3) + ((-1540882432) * i) + ((-912261120) * i6) + (1566179328 * i15);
        int i17 = (i4 * (-52584228)) + 761582770 + (i5 * (-52584228)) + (i11 * 415) + (i12 * (-415)) + (i13 * 415) + (i3 * (-52583813)) + (i * (-195242759)) + (i6 * 1657508740) + (i15 * (-834797568));
        switch (i16 + (i17 * i17 * 1251344384)) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return ColorUtils(objArr);
            case 3:
                return FlutterError(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return WakelockPlusApiCompanion(objArr);
            case 6:
                return WakelockPlusApi(objArr);
            case 7:
                return ToggleMessage(objArr);
            case 8:
                return Messages_gKt(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputStepperView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessage = new InputStepperPresenter();
        this.IsEnabledMessageCompanion = new CompositeDisposable();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RatingCompat, 0, 0);
            Intrinsics.checkNotNull(typedArrayObtainStyledAttributes);
            setMaximumValue(TypedArrayExtensionsKt.ColorUtils(typedArrayObtainStyledAttributes, R.styleable.IMediaControllerCallback, this.IsEnabledMessage.IsEnabledMessage()));
            setMinimumValue(TypedArrayExtensionsKt.ColorUtils(typedArrayObtainStyledAttributes, R.styleable.IMediaControllerCallbackStub, this.IsEnabledMessage.IsEnabledMessageCompanion()));
            setStepValue(TypedArrayExtensionsKt.ColorUtils(typedArrayObtainStyledAttributes, R.styleable.IMediaSessionDefault, this.IsEnabledMessage.Messages_gKt()));
            this.FlutterError = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.IMediaControllerCallbackDefault);
            this.ColorUtilsCompanion = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.IMediaControllerCallback_Parcel);
            setHintText(typedArrayObtainStyledAttributes.getString(R.styleable.RatingCompatStyle));
            this.IsEnabledMessage.FlutterError(typedArrayObtainStyledAttributes.getInteger(R.styleable.MediaMetadataCompatBuilder, this.IsEnabledMessage.ColorUtils()));
            this.IsEnabledMessage.ColorUtilsCompanion(typedArrayObtainStyledAttributes.getInteger(R.styleable.IMediaControllerCallbackStubProxy, this.IsEnabledMessage.FlutterError()));
            typedArrayObtainStyledAttributes.recycle();
            int i = WakelockPlusApi + 93;
            Messages_gKt = i % 128;
            if (i % 2 != 0) {
                int i2 = 2 % 2;
            }
        }
        WakelockPlusApiCompanion();
        int i3 = WakelockPlusApi + 81;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setCurrentValue(double d) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.FlutterError(d);
            IsEnabledMessageCompanion();
            obj.hashCode();
            throw null;
        }
        this.IsEnabledMessage.FlutterError(d);
        if (IsEnabledMessageCompanion()) {
            IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this, Double.valueOf(d)}, -582753495, 582753499, ErrorTypeConstructor.ColorUtils());
            IsEnabledMessage();
        }
        int i3 = WakelockPlusApi + 95;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final double getCurrentValue() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 51;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        double dColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion();
        int i4 = WakelockPlusApi + 103;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 32 / 0;
        }
        return dColorUtilsCompanion;
    }

    public final void setMaximumValue(double d) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 73;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.ColorUtils(d);
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.IsEnabledMessage.ColorUtils(d);
        if (IsEnabledMessageCompanion()) {
            int i3 = WakelockPlusApi + 31;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            IsEnabledMessage();
        }
        int i5 = WakelockPlusApi + 63;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }

    public final double getMaximumValue() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessage.IsEnabledMessage();
        }
        int i3 = 72 / 0;
        return this.IsEnabledMessage.IsEnabledMessage();
    }

    public final void setMinimumValue(double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 3;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.IsEnabledMessageCompanion(d);
        if (!IsEnabledMessageCompanion()) {
            return;
        }
        int i4 = WakelockPlusApi + 45;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        IsEnabledMessage();
    }

    public final double getMinimumValue() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage.IsEnabledMessageCompanion();
        }
        this.IsEnabledMessage.IsEnabledMessageCompanion();
        throw null;
    }

    public final void setStepValue(double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 17;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.ToggleMessageCompanion(d);
            IsEnabledMessageCompanion();
            obj.hashCode();
            throw null;
        }
        this.IsEnabledMessage.ToggleMessageCompanion(d);
        if (IsEnabledMessageCompanion()) {
            setCurrentValue(getStepValue());
        }
        int i3 = WakelockPlusApi + 5;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public final double getStepValue() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 81;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage.Messages_gKt();
        }
        int i3 = 62 / 0;
        return this.IsEnabledMessage.Messages_gKt();
    }

    public final void setHintText(String str) {
        int i = 2 % 2;
        this.hintText = str;
        if (IsEnabledMessageCompanion()) {
            InputStepperBinding inputStepperBinding = this.ColorUtils;
            if (inputStepperBinding == null) {
                int i2 = Messages_gKt + 39;
                WakelockPlusApi = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                inputStepperBinding = null;
            }
            inputStepperBinding.ColorUtils.setHint(str);
        }
        int i4 = Messages_gKt + 5;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setDecimalPlacesOption(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 19;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            this.IsEnabledMessage.FlutterError(i);
        } else {
            this.IsEnabledMessage.FlutterError(i);
            throw null;
        }
    }

    public final int getDecimalPlacesOption() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 71;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = this.IsEnabledMessage.ColorUtils();
        int i4 = Messages_gKt + 73;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return iColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setRoundOption(int i) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 89;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            this.IsEnabledMessage.ColorUtilsCompanion(i);
        } else {
            this.IsEnabledMessage.ColorUtilsCompanion(i);
            int i4 = 25 / 0;
        }
    }

    public final int getRoundOption() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage.FlutterError();
        }
        int i3 = 11 / 0;
        return this.IsEnabledMessage.FlutterError();
    }

    private void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            this.ColorUtils = InputStepperBinding.ColorUtilsCompanion(ContextExtensionKt.IsEnabledMessageCompanion(context), this);
            FlutterError();
            ColorUtilsCompanion();
            Messages_gKt();
            ToggleMessageCompanion();
            ColorUtils();
            return;
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        this.ColorUtils = InputStepperBinding.ColorUtilsCompanion(ContextExtensionKt.IsEnabledMessageCompanion(context2), this);
        FlutterError();
        ColorUtilsCompanion();
        Messages_gKt();
        ToggleMessageCompanion();
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        Messages_gKt = i2 % 128;
        InputStepperBinding inputStepperBinding = null;
        if (i2 % 2 != 0) {
            setCurrentValue(getStepValue());
            InputStepperBinding inputStepperBinding2 = this.ColorUtils;
            String str = "";
            if (inputStepperBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                inputStepperBinding = inputStepperBinding2;
            }
            SomaInputLayout somaInputLayout = inputStepperBinding.ColorUtils;
            String str2 = this.hintText;
            if (str2 == null) {
                int i3 = Messages_gKt;
                int i4 = i3 + 25;
                WakelockPlusApi = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 36 / 0;
                }
                int i6 = i3 + 13;
                WakelockPlusApi = i6 % 128;
                int i7 = i6 % 2;
            } else {
                str = str2;
            }
            somaInputLayout.setHint(str);
            return;
        }
        setCurrentValue(getStepValue());
        throw null;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        InputStepperBinding inputStepperBinding = this.ColorUtils;
        if (inputStepperBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            inputStepperBinding = null;
        }
        SomaInputLayout somaInputLayout = inputStepperBinding.ColorUtils;
        ColorStateList colorStateList = this.FlutterError;
        if (colorStateList != null) {
            int i2 = Messages_gKt + 27;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            somaInputLayout.setDefaultHintTextColor(colorStateList);
            somaInputLayout.setHintTextColor(colorStateList);
        }
        int i4 = WakelockPlusApi + 43;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final boolean Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 77;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return ((Boolean) function1.invoke(obj)).booleanValue();
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ((Boolean) function1.invoke(obj)).booleanValue();
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        boolean z = false;
        CharSequence charSequence = (CharSequence) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(charSequence, "");
        if (charSequence.length() > 0) {
            int i4 = Messages_gKt;
            int i5 = i4 + 109;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 121;
            WakelockPlusApi = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 3 % 5;
            }
            z = true;
        }
        return Boolean.valueOf(z);
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        String string;
        CharSequence charSequence = (CharSequence) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 51;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(charSequence, "");
            string = charSequence.toString();
            int i3 = 64 / 0;
        } else {
            Intrinsics.checkNotNullParameter(charSequence, "");
            string = charSequence.toString();
        }
        int i4 = Messages_gKt + 119;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 7;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (String) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final boolean IsEnabledMessage(InputStepperView inputStepperView, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(inputStepperView, "");
        Intrinsics.checkNotNullParameter(str, "");
        double currentValue = inputStepperView.getCurrentValue();
        InputStepperPresenter inputStepperPresenter = inputStepperView.IsEnabledMessage;
        boolean z = false;
        if (currentValue == ((Double) InputStepperPresenter.ColorUtils(-2049302500, 2049302501, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{str}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage())).doubleValue()) {
            int i2 = Messages_gKt + 93;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            z = true;
        } else {
            int i4 = WakelockPlusApi + 101;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        }
        return true ^ z;
    }

    private static final boolean WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return ((Boolean) function1.invoke(obj)).booleanValue();
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ((Boolean) function1.invoke(obj)).booleanValue();
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApi + 109;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ColorUtils(InputStepperView inputStepperView, String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(inputStepperView, "");
        InputStepperPresenter inputStepperPresenter = inputStepperView.IsEnabledMessage;
        if (str == null) {
            int i4 = Messages_gKt + 35;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            str = "";
        }
        inputStepperPresenter.IsEnabledMessage(str);
        inputStepperView.setCurrentValue(inputStepperView.IsEnabledMessage.ColorUtilsCompanion());
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 41;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 107;
        Messages_gKt = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 17;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        th.printStackTrace();
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 107;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 40 / 0;
        }
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final boolean ColorUtilsCompanion(br.com.xpinc.stock.widget.input.stepper.InputStepperView r3, android.widget.TextView r4, int r5, android.view.KeyEvent r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            r1 = 3
            if (r5 == r1) goto L42
            int r1 = br.com.xpinc.stock.widget.input.stepper.InputStepperView.Messages_gKt
            int r1 = r1 + 115
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.input.stepper.InputStepperView.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1b
            r1 = 24
            if (r5 == r1) goto L42
            goto L1e
        L1b:
            r1 = 6
            if (r5 == r1) goto L42
        L1e:
            if (r6 == 0) goto L35
            int r2 = r2 + 101
            int r1 = r2 % 128
            br.com.xpinc.stock.widget.input.stepper.InputStepperView.Messages_gKt = r1
            int r2 = r2 % r0
            int r1 = r6.getAction()
            if (r1 != 0) goto L35
            int r1 = r6.getKeyCode()
            r2 = 66
            if (r1 == r2) goto L42
        L35:
            r6 = 5
            if (r5 != r6) goto L60
            int r5 = br.com.xpinc.stock.widget.input.stepper.InputStepperView.WakelockPlusApi
            int r5 = r5 + 59
            int r6 = r5 % 128
            br.com.xpinc.stock.widget.input.stepper.InputStepperView.Messages_gKt = r6
            int r5 = r5 % r0
            goto L4a
        L42:
            if (r6 == 0) goto L4a
            boolean r5 = r6.isShiftPressed()
            if (r5 != 0) goto L60
        L4a:
            br.com.xpinc.stock.widget.input.stepper.InputStepperPresenter r5 = r3.IsEnabledMessage
            java.lang.CharSequence r4 = r4.getText()
            java.lang.String r4 = r4.toString()
            r5.IsEnabledMessage(r4)
            br.com.xpinc.stock.widget.input.stepper.InputStepperPresenter r4 = r3.IsEnabledMessage
            double r4 = r4.ColorUtilsCompanion()
            r3.setCurrentValue(r4)
        L60:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.input.stepper.InputStepperView.ColorUtilsCompanion(br.com.xpinc.stock.widget.input.stepper.InputStepperView, android.widget.TextView, int, android.view.KeyEvent):boolean");
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 11;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        InputStepperBinding inputStepperBinding = this.ColorUtils;
        if (inputStepperBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            inputStepperBinding = null;
        }
        final SomaEditText somaEditText = inputStepperBinding.FlutterError;
        ColorStateList colorStateList = this.ColorUtilsCompanion;
        if (colorStateList != null) {
            int i4 = Messages_gKt + 63;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            somaEditText.setTextColor(colorStateList);
        }
        somaEditText.setInputType(WakelockPlusApi());
        CompositeDisposable compositeDisposable = this.IsEnabledMessageCompanion;
        Observable<CharSequence> observableDebounce = RxTextView.IsEnabledMessageCompanion(somaEditText).debounce(800L, TimeUnit.MILLISECONDS);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.widget.input.stepper.InputStepperView$$ExternalSyntheticLambda7
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 39;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                boolean zColorUtils = InputStepperView.ColorUtils((CharSequence) obj);
                if (i8 == 0) {
                    Boolean.valueOf(zColorUtils);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Boolean boolValueOf = Boolean.valueOf(zColorUtils);
                int i9 = FlutterError + 65;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                return boolValueOf;
            }
        };
        Observable<CharSequence> observableFilter = observableDebounce.filter(new Predicate() { // from class: br.com.xpinc.stock.widget.input.stepper.InputStepperView$$ExternalSyntheticLambda10
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 99;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                Function1 function12 = function1;
                if (i8 != 0) {
                    return InputStepperView.FlutterError(function12, obj);
                }
                InputStepperView.FlutterError(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.widget.input.stepper.InputStepperView$$ExternalSyntheticLambda11
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 11;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                String strIsEnabledMessage = InputStepperView.IsEnabledMessage((CharSequence) obj);
                int i9 = ColorUtils + 51;
                IsEnabledMessage = i9 % 128;
                if (i9 % 2 != 0) {
                    return strIsEnabledMessage;
                }
                throw null;
            }
        };
        Observable<R> map = observableFilter.map(new Function() { // from class: br.com.xpinc.stock.widget.input.stepper.InputStepperView$$ExternalSyntheticLambda12
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 53;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                String strIsEnabledMessageCompanion = InputStepperView.IsEnabledMessageCompanion(function12, obj);
                int i9 = ColorUtilsCompanion + 103;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
                return strIsEnabledMessageCompanion;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.widget.input.stepper.InputStepperView$$ExternalSyntheticLambda13
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Boolean boolValueOf;
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 81;
                FlutterError = i7 % 128;
                if (i7 % 2 == 0) {
                    boolValueOf = Boolean.valueOf(InputStepperView.IsEnabledMessageCompanion(this.ColorUtils, (String) obj));
                    int i8 = 9 / 0;
                } else {
                    boolValueOf = Boolean.valueOf(InputStepperView.IsEnabledMessageCompanion(this.ColorUtils, (String) obj));
                }
                int i9 = FlutterError + 57;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                return boolValueOf;
            }
        };
        Observable observableObserveOn = map.filter(new Predicate() { // from class: br.com.xpinc.stock.widget.input.stepper.InputStepperView$$ExternalSyntheticLambda14
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 101;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                Function1 function14 = function13;
                if (i8 == 0) {
                    return InputStepperView.ColorUtils(function14, obj);
                }
                InputStepperView.ColorUtils(function14, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).subscribeOn(Schedulers.ColorUtilsCompanion()).observeOn(AndroidSchedulers.ColorUtilsCompanion());
        final Function1 function14 = new Function1() { // from class: br.com.xpinc.stock.widget.input.stepper.InputStepperView$$ExternalSyntheticLambda15
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 55;
                ColorUtils = i7 % 128;
                if (i7 % 2 == 0) {
                    InputStepperView.ColorUtilsCompanion(this.IsEnabledMessage, (String) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtilsCompanion = InputStepperView.ColorUtilsCompanion(this.IsEnabledMessage, (String) obj);
                int i8 = IsEnabledMessageCompanion + 3;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                return unitColorUtilsCompanion;
            }
        };
        Consumer consumer = new Consumer() { // from class: br.com.xpinc.stock.widget.input.stepper.InputStepperView$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 113;
                IsEnabledMessageCompanion = i7 % 128;
                Object obj2 = null;
                if (i7 % 2 == 0) {
                    InputStepperView.IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{function14, obj}, 1056905923, -1056905922, ErrorTypeConstructor.ColorUtils());
                    obj2.hashCode();
                    throw null;
                }
                InputStepperView.IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{function14, obj}, 1056905923, -1056905922, ErrorTypeConstructor.ColorUtils());
                int i8 = IsEnabledMessageCompanion + 21;
                ColorUtilsCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    return;
                }
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function15 = new Function1() { // from class: br.com.xpinc.stock.widget.input.stepper.InputStepperView$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 31;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                Unit unitColorUtilsCompanion = InputStepperView.ColorUtilsCompanion((Throwable) obj);
                int i9 = IsEnabledMessage + 81;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
                return unitColorUtilsCompanion;
            }
        };
        compositeDisposable.ColorUtilsCompanion(observableObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.widget.input.stepper.InputStepperView$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i6 = 2 % 2;
                int i7 = FlutterError + 51;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                InputStepperView.IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{function15, obj}, -1005722594, 1005722594, ErrorTypeConstructor.ColorUtils());
                int i9 = FlutterError + 117;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
            }
        }));
        somaEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: br.com.xpinc.stock.widget.input.stepper.InputStepperView$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
                boolean zFlutterError;
                int i7 = 2 % 2;
                int i8 = ColorUtilsCompanion + 33;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    zFlutterError = InputStepperView.FlutterError(this.FlutterError, textView, i6, keyEvent);
                    int i9 = 74 / 0;
                } else {
                    zFlutterError = InputStepperView.FlutterError(this.FlutterError, textView, i6, keyEvent);
                }
                int i10 = IsEnabledMessageCompanion + 25;
                ColorUtilsCompanion = i10 % 128;
                int i11 = i10 % 2;
                return zFlutterError;
            }
        });
        somaEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: br.com.xpinc.stock.widget.input.stepper.InputStepperView$$ExternalSyntheticLambda9
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 7;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                InputStepperView inputStepperView = this.ColorUtils;
                if (i8 != 0) {
                    InputStepperView.IsEnabledMessage(inputStepperView, somaEditText);
                    return;
                }
                InputStepperView.IsEnabledMessage(inputStepperView, somaEditText);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static final void ColorUtils(final InputStepperView inputStepperView, SomaEditText somaEditText) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(inputStepperView, "");
        Intrinsics.checkNotNullParameter(somaEditText, "");
        inputStepperView.IsEnabledMessage.FlutterError(String.valueOf(somaEditText.getText()), new Function1() { // from class: br.com.xpinc.stock.widget.input.stepper.InputStepperView$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 99;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = InputStepperView.IsEnabledMessageCompanion(this.FlutterError, ((Double) obj).doubleValue());
                int i5 = ColorUtils + 9;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        });
        int i2 = WakelockPlusApi + 17;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtilsCompanion(InputStepperView inputStepperView, double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(inputStepperView, "");
            inputStepperView.setCurrentValue(d);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(inputStepperView, "");
        inputStepperView.setCurrentValue(d);
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApi + 117;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        InputStepperBinding inputStepperBinding = this.ColorUtils;
        if (inputStepperBinding == null) {
            int i2 = Messages_gKt + 17;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            inputStepperBinding = null;
        }
        ImageView imageView = inputStepperBinding.IsEnabledMessage;
        imageView.setHapticFeedbackEnabled(true);
        ColorStateList colorStateList = this.ColorUtilsCompanion;
        if (colorStateList != null) {
            imageView.setImageTintList(colorStateList);
            int i4 = WakelockPlusApi + 75;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 / 2;
            }
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.input.stepper.InputStepperView$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 15;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                InputStepperView.FlutterError(this.FlutterError, view);
                if (i8 == 0) {
                    throw null;
                }
            }
        });
    }

    private static final void ColorUtilsCompanion(InputStepperView inputStepperView, View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(inputStepperView, "");
        double dDoubleValue = ((Double) InputStepperPresenter.ColorUtils(1112338822, -1112338820, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{inputStepperView.IsEnabledMessage, Double.valueOf(inputStepperView.getCurrentValue() - inputStepperView.getStepValue())}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage())).doubleValue();
        if (dDoubleValue < inputStepperView.getMinimumValue()) {
            int i2 = Messages_gKt + 95;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 != 0) {
                inputStepperView.getMinimumValue();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            dDoubleValue = inputStepperView.getMinimumValue();
        }
        inputStepperView.setCurrentValue(dDoubleValue);
        inputStepperView.callOnClick();
        view.performHapticFeedback(0);
        int i3 = WakelockPlusApi + 57;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        InputStepperBinding inputStepperBinding = this.ColorUtils;
        if (inputStepperBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            inputStepperBinding = null;
        }
        ImageView imageView = inputStepperBinding.ColorUtilsCompanion;
        imageView.setHapticFeedbackEnabled(true);
        ColorStateList colorStateList = this.ColorUtilsCompanion;
        if (colorStateList != null) {
            int i3 = WakelockPlusApi + 23;
            Messages_gKt = i3 % 128;
            if (i3 % 2 == 0) {
                imageView.setImageTintList(colorStateList);
                obj.hashCode();
                throw null;
            }
            imageView.setImageTintList(colorStateList);
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.input.stepper.InputStepperView$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 51;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                InputStepperView.ColorUtils(this.ColorUtils, view);
                int i7 = FlutterError + 119;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
            }
        });
    }

    private static final void WakelockPlusApiCompanion(InputStepperView inputStepperView, View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(inputStepperView, "");
        double dDoubleValue = ((Double) InputStepperPresenter.ColorUtils(1112338822, -1112338820, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{inputStepperView.IsEnabledMessage, Double.valueOf(inputStepperView.getCurrentValue() + inputStepperView.getStepValue())}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage())).doubleValue();
        if (inputStepperView.IsEnabledMessage.IsEnabledMessage(dDoubleValue)) {
            int i2 = WakelockPlusApi + 101;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            dDoubleValue = inputStepperView.getMaximumValue();
        }
        inputStepperView.setCurrentValue(dDoubleValue);
        inputStepperView.callOnClick();
        view.performHapticFeedback(0);
        int i4 = WakelockPlusApi + 79;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(!this.IsEnabledMessage.IsEnabledMessage(getCurrentValue()));
        IsEnabledMessageCompanion(getCurrentValue() > getMinimumValue());
        int i4 = Messages_gKt + 85;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessage(boolean p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        InputStepperBinding inputStepperBinding = this.ColorUtils;
        if (inputStepperBinding == null) {
            int i5 = i3 + 43;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            inputStepperBinding = null;
        }
        ImageView imageView = inputStepperBinding.ColorUtilsCompanion;
        imageView.setClickable(p0);
        imageView.setEnabled(p0);
    }

    private final void IsEnabledMessageCompanion(boolean p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 123;
        WakelockPlusApi = i2 % 128;
        InputStepperBinding inputStepperBinding = null;
        if (i2 % 2 != 0) {
            inputStepperBinding.hashCode();
            throw null;
        }
        InputStepperBinding inputStepperBinding2 = this.ColorUtils;
        if (inputStepperBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            inputStepperBinding = inputStepperBinding2;
        }
        ImageView imageView = inputStepperBinding.IsEnabledMessage;
        imageView.setClickable(p0);
        imageView.setEnabled(p0);
        int i3 = WakelockPlusApi + 99;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        final InputStepperView inputStepperView = (InputStepperView) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 3;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            InputStepperBinding inputStepperBinding = inputStepperView.ColorUtils;
            obj.hashCode();
            throw null;
        }
        InputStepperBinding inputStepperBinding2 = inputStepperView.ColorUtils;
        if (inputStepperBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            inputStepperBinding2 = null;
        }
        inputStepperBinding2.FlutterError.setText((String) InputStepperPresenter.ColorUtils(-1318203980, 1318203983, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{inputStepperView.IsEnabledMessage, Double.valueOf(dDoubleValue)}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage()));
        Function1<? super Double, Unit> function1 = inputStepperView.onUpdateValue;
        if (function1 != null) {
            int i3 = WakelockPlusApi + 1;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            function1.invoke(Double.valueOf(dDoubleValue));
        }
        InputStepperBinding inputStepperBinding3 = inputStepperView.ColorUtils;
        if (inputStepperBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            inputStepperBinding3 = null;
        }
        inputStepperBinding3.FlutterError.post(new Runnable() { // from class: br.com.xpinc.stock.widget.input.stepper.InputStepperView$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // java.lang.Runnable
            public final void run() {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 87;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    InputStepperView.IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this.IsEnabledMessageCompanion}, -1546212355, 1546212361, ErrorTypeConstructor.ColorUtils());
                    throw null;
                }
                InputStepperView.IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this.IsEnabledMessageCompanion}, -1546212355, 1546212361, ErrorTypeConstructor.ColorUtils());
                int i7 = ColorUtils + 81;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
            }
        });
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object Messages_gKt(java.lang.Object[] r6) {
        /*
            r0 = 0
            r6 = r6[r0]
            br.com.xpinc.stock.widget.input.stepper.InputStepperView r6 = (br.com.xpinc.stock.widget.input.stepper.InputStepperView) r6
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.stock.widget.input.stepper.InputStepperView.WakelockPlusApi
            int r2 = r2 + 103
            int r3 = r2 % 128
            br.com.xpinc.stock.widget.input.stepper.InputStepperView.Messages_gKt = r3
            int r2 = r2 % r1
            r3 = 0
            java.lang.String r4 = ""
            if (r2 != 0) goto L21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
            br.com.xpinc.stock.widget.databinding.InputStepperBinding r2 = r6.ColorUtils
            r5 = 13
            int r5 = r5 / r0
            if (r2 != 0) goto L2c
            goto L28
        L21:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
            br.com.xpinc.stock.widget.databinding.InputStepperBinding r2 = r6.ColorUtils
            if (r2 != 0) goto L2c
        L28:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r2 = r3
        L2c:
            com.xpinc.soma.textfield.SomaEditText r2 = r2.FlutterError
            br.com.xpinc.stock.widget.databinding.InputStepperBinding r6 = r6.ColorUtils
            if (r6 != 0) goto L44
            int r6 = br.com.xpinc.stock.widget.input.stepper.InputStepperView.WakelockPlusApi
            int r6 = r6 + 37
            int r5 = r6 % 128
            br.com.xpinc.stock.widget.input.stepper.InputStepperView.Messages_gKt = r5
            int r6 = r6 % r1
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            if (r6 != 0) goto L43
            r6 = 13
            int r6 = r6 / r0
        L43:
            r6 = r3
        L44:
            com.xpinc.soma.textfield.SomaEditText r6 = r6.FlutterError
            android.text.Editable r6 = r6.getText()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            int r6 = r6.length()
            r2.setSelection(r6)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.input.stepper.InputStepperView.Messages_gKt(java.lang.Object[]):java.lang.Object");
    }

    public final void setError(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        InputStepperBinding inputStepperBinding = this.ColorUtils;
        InputStepperBinding inputStepperBinding2 = null;
        if (inputStepperBinding == null) {
            int i4 = WakelockPlusApi + 99;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                inputStepperBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            inputStepperBinding = null;
        }
        inputStepperBinding.ColorUtils.setError(str);
        InputStepperBinding inputStepperBinding3 = this.ColorUtils;
        if (inputStepperBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i5 = Messages_gKt + 1;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            inputStepperBinding3 = null;
        }
        inputStepperBinding3.FlutterError.requestFocus();
        InputStepperBinding inputStepperBinding4 = this.ColorUtils;
        if (inputStepperBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            inputStepperBinding2 = inputStepperBinding4;
        }
        inputStepperBinding2.FlutterError.setSelection(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setSuccess(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.input.stepper.InputStepperView.WakelockPlusApi
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.input.stepper.InputStepperView.Messages_gKt = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 0
            java.lang.String r4 = ""
            if (r1 != 0) goto L1d
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r4)
            br.com.xpinc.stock.widget.databinding.InputStepperBinding r1 = r6.ColorUtils
            r5 = 20
            int r5 = r5 / r2
            if (r1 != 0) goto L3e
            goto L24
        L1d:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r4)
            br.com.xpinc.stock.widget.databinding.InputStepperBinding r1 = r6.ColorUtils
            if (r1 != 0) goto L3e
        L24:
            int r1 = br.com.xpinc.stock.widget.input.stepper.InputStepperView.Messages_gKt
            int r1 = r1 + 93
            int r5 = r1 % 128
            br.com.xpinc.stock.widget.input.stepper.InputStepperView.WakelockPlusApi = r5
            int r1 = r1 % r0
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            int r1 = br.com.xpinc.stock.widget.input.stepper.InputStepperView.Messages_gKt
            int r1 = r1 + 35
            int r5 = r1 % 128
            br.com.xpinc.stock.widget.input.stepper.InputStepperView.WakelockPlusApi = r5
            int r1 = r1 % r0
            if (r1 == 0) goto L3d
            int r1 = r0 / 4
        L3d:
            r1 = r3
        L3e:
            com.xpinc.soma.textfield.SomaInputLayout r1 = r1.ColorUtils
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            r1.setSuccess(r7)
            br.com.xpinc.stock.widget.databinding.InputStepperBinding r7 = r6.ColorUtils
            if (r7 != 0) goto L5d
            int r7 = br.com.xpinc.stock.widget.input.stepper.InputStepperView.Messages_gKt
            int r7 = r7 + 91
            int r1 = r7 % 128
            br.com.xpinc.stock.widget.input.stepper.InputStepperView.WakelockPlusApi = r1
            int r7 = r7 % r0
            if (r7 != 0) goto L59
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r7 = r3
            goto L5d
        L59:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            throw r3
        L5d:
            com.xpinc.soma.textfield.SomaEditText r7 = r7.FlutterError
            r7.requestFocus()
            br.com.xpinc.stock.widget.databinding.InputStepperBinding r7 = r6.ColorUtils
            if (r7 != 0) goto L6a
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            goto L6b
        L6a:
            r3 = r7
        L6b:
            com.xpinc.soma.textfield.SomaEditText r7 = r3.FlutterError
            r7.setSelection(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.input.stepper.InputStepperView.setSuccess(java.lang.String):void");
    }

    public final void setEnable(boolean enable) {
        int i = 2 % 2;
        setEnabled(enable);
        InputStepperBinding inputStepperBinding = this.ColorUtils;
        InputStepperBinding inputStepperBinding2 = null;
        if (inputStepperBinding == null) {
            int i2 = WakelockPlusApi + 99;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = Messages_gKt + 69;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            inputStepperBinding = null;
        }
        inputStepperBinding.FlutterError.setEnabled(enable);
        InputStepperBinding inputStepperBinding3 = this.ColorUtils;
        if (inputStepperBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            inputStepperBinding2 = inputStepperBinding3;
        }
        inputStepperBinding2.ColorUtils.setEnabled(enable);
        if (!enable) {
            IsEnabledMessageCompanion(false);
            IsEnabledMessage(false);
            int i5 = Messages_gKt + 67;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            return;
        }
        int i7 = WakelockPlusApi + 125;
        Messages_gKt = i7 % 128;
        int i8 = i7 % 2;
        IsEnabledMessage();
        int i9 = WakelockPlusApi + 51;
        Messages_gKt = i9 % 128;
        int i10 = i9 % 2;
    }

    private int WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.ColorUtils();
            throw null;
        }
        if (this.IsEnabledMessage.ColorUtils() == 0) {
            return 2;
        }
        int i3 = Messages_gKt + 13;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 4 % 2;
        }
        return 8194;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        super.onDetachedFromWindow();
        int i4 = Messages_gKt + 117;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 85 / 0;
        }
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        InputStepperView inputStepperView = (InputStepperView) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{inputStepperView}, -1942546477, 1942546485, ErrorTypeConstructor.ColorUtils());
        int i4 = WakelockPlusApi + 71;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        if (i3 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{function1, obj}, 1214971745, -1214971742, ErrorTypeConstructor.ColorUtils());
        int i4 = WakelockPlusApi + 37;
        Messages_gKt = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    public final void setOnUpdateValue(Function1<? super Double, Unit> function1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 1;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        this.onUpdateValue = function1;
        int i5 = i2 + 77;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final Function1<Double, Unit> getOnUpdateValue() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 37;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return this.onUpdateValue;
        }
        throw null;
    }

    public final String getHintText() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        String str = this.hintText;
        int i5 = i3 + 109;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final String ToggleMessage(Function1 function1, Object obj) {
        return (String) IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{function1, obj}, -1044323790, 1044323797, ErrorTypeConstructor.ColorUtils());
    }

    private static final String FlutterError(CharSequence charSequence) {
        return (String) IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{charSequence}, 819634678, -819634676, ErrorTypeConstructor.ColorUtils());
    }

    private static final boolean IsEnabledMessageCompanion(CharSequence charSequence) {
        return ((Boolean) IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{charSequence}, -480465185, 480465190, ErrorTypeConstructor.ColorUtils())).booleanValue();
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{function1, obj}, 1214971745, -1214971742, ErrorTypeConstructor.ColorUtils());
    }

    private static final void IsEnabledMessage(InputStepperView inputStepperView) {
        IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{inputStepperView}, -1942546477, 1942546485, ErrorTypeConstructor.ColorUtils());
    }

    private final void ColorUtilsCompanion(double p0) {
        IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this, Double.valueOf(p0)}, -582753495, 582753499, ErrorTypeConstructor.ColorUtils());
    }

    private final boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 39;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this.ColorUtils == null) {
            return false;
        }
        int i4 = i2 + 93;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i2 + 13;
        Messages_gKt = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void IsEnabledMessage(InputStepperView inputStepperView, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                WakelockPlusApiCompanion(inputStepperView, view);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            WakelockPlusApiCompanion(inputStepperView, view);
            Callback.onClick_exit();
            int i4 = Messages_gKt + 19;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(InputStepperView inputStepperView, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(inputStepperView, view);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 21;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void ColorUtils(InputStepperView inputStepperView, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(inputStepperView, view);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = Messages_gKt + 93;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(InputStepperView inputStepperView, String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(inputStepperView, str);
        }
        ColorUtils(inputStepperView, str);
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(th);
        if (i3 != 0) {
            int i4 = 23 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ void FlutterError(InputStepperView inputStepperView, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(inputStepperView, view);
        if (i3 == 0) {
            int i4 = 18 / 0;
        }
    }

    public static /* synthetic */ boolean ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        Messages_gKt = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            WakelockPlusApiCompanion(function1, obj);
            obj2.hashCode();
            throw null;
        }
        boolean zWakelockPlusApiCompanion = WakelockPlusApiCompanion(function1, obj);
        int i3 = Messages_gKt + 105;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return zWakelockPlusApiCompanion;
        }
        throw null;
    }

    public static /* synthetic */ String IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return (String) IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{function1, obj}, -1044323790, 1044323797, ErrorTypeConstructor.ColorUtils());
        }
        throw null;
    }

    public static /* synthetic */ boolean FlutterError(InputStepperView inputStepperView, TextView textView, int i, KeyEvent keyEvent) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 15;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        boolean zColorUtilsCompanion = ColorUtilsCompanion(inputStepperView, textView, i, keyEvent);
        int i5 = WakelockPlusApi + 103;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 88 / 0;
        }
        return zColorUtilsCompanion;
    }

    public static /* synthetic */ boolean FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        boolean zMessages_gKt = Messages_gKt(function1, obj);
        int i4 = Messages_gKt + 57;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return zMessages_gKt;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(InputStepperView inputStepperView, SomaEditText somaEditText) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(inputStepperView, somaEditText);
        int i4 = WakelockPlusApi + 77;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ boolean ColorUtils(CharSequence charSequence) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        Messages_gKt = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[1];
        if (i2 % 2 == 0) {
            objArr[0] = charSequence;
            ((Boolean) IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), objArr, -480465185, 480465190, ErrorTypeConstructor.ColorUtils())).booleanValue();
            obj.hashCode();
            throw null;
        }
        objArr[0] = charSequence;
        boolean zBooleanValue = ((Boolean) IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), objArr, -480465185, 480465190, ErrorTypeConstructor.ColorUtils())).booleanValue();
        int i3 = WakelockPlusApi + 119;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return zBooleanValue;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ String IsEnabledMessage(CharSequence charSequence) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 51;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[1];
        if (i2 % 2 != 0) {
            objArr[0] = charSequence;
            obj.hashCode();
            throw null;
        }
        objArr[0] = charSequence;
        String str = (String) IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), objArr, 819634678, -819634676, ErrorTypeConstructor.ColorUtils());
        int i3 = WakelockPlusApi + 9;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ boolean IsEnabledMessageCompanion(InputStepperView inputStepperView, String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(inputStepperView, str);
            throw null;
        }
        boolean zIsEnabledMessage = IsEnabledMessage(inputStepperView, str);
        int i3 = Messages_gKt + 91;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return zIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(InputStepperView inputStepperView, double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(inputStepperView, d);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(inputStepperView, d);
        int i3 = WakelockPlusApi + 95;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 93 / 0;
        }
        return unitColorUtilsCompanion;
    }
}

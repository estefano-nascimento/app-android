package br.com.xpinc.stock.widget.xpviewcomponents;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.databinding.BindingAdapter;
import androidx.databinding.InverseBindingListener;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.commons.extensions.TypedArrayExtensionsKt;
import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda41;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.databinding.XpStepperStockuiBinding;
import br.com.xpinc.stock.widget.xpviewcomponents.XPStepper;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.jakewharton.rxbinding2.widget.RxTextView;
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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 )2\u00020\u0001:\u0001)B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\nJ\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\nJ\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\nJ\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0014\u0010\u0018J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\u0017\u0010\u001a\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u001d\u0010\u001bJ\r\u0010\u001e\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\bH\u0014¢\u0006\u0004\b \u0010\nR\u0016\u0010\u0012\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\"R\u0016\u0010\u0016\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010#R\u0016\u0010\f\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010#R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010$R\u0016\u0010\u001e\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010#R\u0016\u0010\u000f\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010#R\u0014\u0010\u0015\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010&R\u0014\u0010\t\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010&R\u0014\u0010\u000e\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010("}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPStepper;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "WakelockPlusApiCompanion", "()V", "ArtificialStackFrames", "IsEnabledMessage", "WakelockPlusApi", "Messages_gKt", "ToggleMessageCompanion", "", "p0", "ColorUtilsCompanion", "(D)V", "FlutterError", "ToggleMessage", "IsEnabledMessageCompanion", "", "(Ljava/lang/String;)V", "value", "setStepValue", "(Ljava/lang/Double;)V", "setMinimumValue", "setCurrentValue", "ColorUtils", "()D", "onDetachedFromWindow", "Lbr/com/xpinc/stock/widget/databinding/XpStepperStockuiBinding;", "Lbr/com/xpinc/stock/widget/databinding/XpStepperStockuiBinding;", "D", "Ljava/lang/Double;", "", "I", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPStepper extends ConstraintLayout {
    private static int ArtificialStackFrames = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int ToggleMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CompositeDisposable Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private double IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private XpStepperStockuiBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private double ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private Double FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private double IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private double ColorUtils;

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~(i7 | i6);
        int i9 = (~(i7 | i5)) | i8 | (~(i6 | i5));
        int i10 = (~((~i6) | i)) | (~(i | i5));
        int i11 = (~((~i5) | i7)) | i8;
        int i12 = i + i6 + i4 + (1821889583 * i3) + ((-349070011) * i2);
        int i13 = i12 * i12;
        int i14 = (575745661 * i) + 325058560 + (1920428227 * i6) + (i9 * 448227522) + ((-448227522) * i10) + (448227522 * i11) + (1472200704 * i4) + (473956352 * i3) + (1723858944 * i2) + ((-1436549120) * i13);
        int i15 = (i * 921699331) + 387174459 + (i6 * 921699517) + (i9 * 62) + (i10 * (-62)) + (i11 * 62) + (i4 * 921699455) + (i3 * 347275089) + (i2 * 1925323067) + (i13 * 94371840);
        switch (i14 + (i15 * i15 * (-174063616))) {
            case 1:
                XPStepper xPStepper = (XPStepper) objArr[0];
                double dDoubleValue = ((Number) objArr[1]).doubleValue();
                int i16 = 2 % 2;
                int i17 = WakelockPlusApi + 99;
                WakelockPlusApiCodec = i17 % 128;
                int i18 = i17 % 2;
                xPStepper.IsEnabledMessageCompanion(dDoubleValue);
                int i19 = WakelockPlusApiCodec + 27;
                WakelockPlusApi = i19 % 128;
                int i20 = i19 % 2;
                return null;
            case 2:
                return IsEnabledMessageCompanion(objArr);
            case 3:
                return IsEnabledMessage(objArr);
            case 4:
                return ColorUtilsCompanion(objArr);
            case 5:
                return ColorUtils(objArr);
            case 6:
                return FlutterError(objArr);
            case 7:
                return WakelockPlusApiCompanion(objArr);
            case 8:
                return Messages_gKt(objArr);
            case 9:
                return ToggleMessage(objArr);
            default:
                CharSequence charSequence = (CharSequence) objArr[0];
                int i21 = 2 % 2;
                int i22 = WakelockPlusApi + 69;
                WakelockPlusApiCodec = i22 % 128;
                int i23 = i22 % 2;
                Intrinsics.checkNotNullParameter(charSequence, "");
                String string = charSequence.toString();
                int i24 = WakelockPlusApiCodec + 31;
                WakelockPlusApi = i24 % 128;
                int i25 = i24 % 2;
                return string;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPStepper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.Messages_gKt = new CompositeDisposable();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ActivityResultContracts, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.IsEnabledMessageCompanion = TypedArrayExtensionsKt.ColorUtils(typedArrayObtainStyledAttributes, R.styleable.ActivityResultContractsGetMultipleContentsCompanion, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        this.FlutterError = Double.valueOf(TypedArrayExtensionsKt.ColorUtils(typedArrayObtainStyledAttributes, R.styleable.ActivityResultContractsGetMultipleContentsCompanion, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
        this.ColorUtils = TypedArrayExtensionsKt.ColorUtils(typedArrayObtainStyledAttributes, R.styleable.ActivityResultContractsGetMultipleContentsCompanion, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        this.ToggleMessageCompanion = TypedArrayExtensionsKt.ColorUtils(typedArrayObtainStyledAttributes, R.styleable.ActivityResultContractsGetMultipleContentsCompanion, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        this.ToggleMessage = typedArrayObtainStyledAttributes.getInteger(R.styleable.ActivityResultContractsGetContent, 0);
        this.WakelockPlusApiCompanion = typedArrayObtainStyledAttributes.getInteger(R.styleable.ActivityResultContractsOpenDocument, -1);
        if (Intrinsics.areEqual(this.FlutterError, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
            this.FlutterError = null;
            int i = WakelockPlusApi + 101;
            WakelockPlusApiCodec = i % 128;
            int i2 = i % 2;
            int i3 = 2 % 2;
        }
        typedArrayObtainStyledAttributes.recycle();
        this.ColorUtilsCompanion = XpStepperStockuiBinding.IsEnabledMessage(ExtentionsKt.ColorUtils(context), this);
        double d = this.IsEnabledMessageCompanion;
        this.IsEnabledMessage = d;
        IsEnabledMessageCompanion(d);
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        ColorUtilsCompanion(new Object[]{this}, 2130900906, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, -2130900900);
        int iIsEnabledMessageCompanion2 = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        ColorUtilsCompanion(new Object[]{this}, -1993524770, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion2, 1993524779);
        this.ColorUtilsCompanion.ColorUtils.setHapticFeedbackEnabled(true);
        this.ColorUtilsCompanion.ColorUtilsCompanion.setHapticFeedbackEnabled(true);
        int i4 = WakelockPlusApi + 7;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static final /* synthetic */ double ColorUtils(XPStepper xPStepper) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 119;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        double d = xPStepper.IsEnabledMessageCompanion;
        int i5 = i2 + 83;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        XPStepper xPStepper = (XPStepper) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        xPStepper.ToggleMessageCompanion = dDoubleValue;
        if (i3 != 0) {
            return null;
        }
        throw null;
    }

    public static final /* synthetic */ void ColorUtils(XPStepper xPStepper, double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 77;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        xPStepper.ColorUtils = d;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void IsEnabledMessage(XPStepper xPStepper, double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        xPStepper.IsEnabledMessageCompanion = d;
        if (i3 == 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(XPStepper xPStepper, Double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 123;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        xPStepper.FlutterError = d;
        int i5 = i3 + 47;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 44 / 0;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        XPStepper xPStepper = (XPStepper) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 71;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        xPStepper.ArtificialStackFrames();
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        ColorUtilsCompanion(new Object[]{xPStepper}, 208157811, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, -208157803);
        xPStepper.WakelockPlusApi();
        xPStepper.IsEnabledMessage();
        int i4 = WakelockPlusApi + 63;
        WakelockPlusApiCodec = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private final void ArtificialStackFrames() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = this.Messages_gKt;
        Observable<CharSequence> observableDebounce = RxTextView.IsEnabledMessageCompanion(this.ColorUtilsCompanion.IsEnabledMessage).debounce(800L, TimeUnit.MILLISECONDS);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPStepper$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 37;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolValueOf = Boolean.valueOf(XPStepper.FlutterError((CharSequence) obj));
                int i5 = IsEnabledMessage + 75;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return boolValueOf;
            }
        };
        Observable<CharSequence> observableFilter = observableDebounce.filter(new Predicate() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPStepper$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 45;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                boolean zFlutterError = XPStepper.FlutterError(function1, obj);
                int i5 = ColorUtils + 75;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return zFlutterError;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPStepper$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 3;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                String strIsEnabledMessage = XPStepper.IsEnabledMessage((CharSequence) obj);
                int i5 = IsEnabledMessage + 75;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 87 / 0;
                }
                return strIsEnabledMessage;
            }
        };
        Observable<R> map = observableFilter.map(new Function() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPStepper$$ExternalSyntheticLambda7
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                String strColorUtils;
                int i2 = 2 % 2;
                int i3 = FlutterError + 35;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    strColorUtils = XPStepper.ColorUtils(function12, obj);
                    int i4 = 92 / 0;
                } else {
                    strColorUtils = XPStepper.ColorUtils(function12, obj);
                }
                int i5 = IsEnabledMessageCompanion + 109;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return strColorUtils;
                }
                throw null;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPStepper$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 63;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolValueOf = Boolean.valueOf(XPStepper.FlutterError(this.IsEnabledMessage, (String) obj));
                int i5 = FlutterError + 17;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return boolValueOf;
            }
        };
        Observable observableObserveOn = map.filter(new Predicate() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPStepper$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 79;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                boolean zColorUtilsCompanion = XPStepper.ColorUtilsCompanion(function13, obj);
                int i5 = ColorUtils + 101;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 87 / 0;
                }
                return zColorUtilsCompanion;
            }
        }).subscribeOn(Schedulers.ColorUtilsCompanion()).observeOn(AndroidSchedulers.ColorUtilsCompanion());
        final Function1 function14 = new Function1() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPStepper$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 125;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = XPStepper.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (String) obj);
                int i5 = ColorUtilsCompanion + 119;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        };
        Consumer consumer = new Consumer() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPStepper$$ExternalSyntheticLambda11
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 3;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    XPStepper.IsEnabledMessageCompanion(function14, obj);
                    obj2.hashCode();
                    throw null;
                }
                XPStepper.IsEnabledMessageCompanion(function14, obj);
                int i4 = ColorUtils + 37;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }
        };
        final Function1 function15 = new Function1() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPStepper$$ExternalSyntheticLambda12
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 109;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = XPStepper.IsEnabledMessage((Throwable) obj);
                int i5 = FlutterError + 75;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(observableObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPStepper$$ExternalSyntheticLambda13
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 63;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    XPStepper.IsEnabledMessage(function15, obj);
                    int i4 = 34 / 0;
                } else {
                    XPStepper.IsEnabledMessage(function15, obj);
                }
                int i5 = IsEnabledMessageCompanion + 75;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 21 / 0;
                }
            }
        }));
        int i2 = WakelockPlusApiCodec + 33;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final boolean ColorUtils(CharSequence charSequence) {
        boolean z;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 69;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(charSequence, "");
        if (charSequence.length() > 0) {
            int i4 = WakelockPlusApiCodec + 55;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            z = true;
        } else {
            z = false;
        }
        int i6 = WakelockPlusApiCodec + 75;
        WakelockPlusApi = i6 % 128;
        if (i6 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final boolean WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = WakelockPlusApiCodec + 47;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return zBooleanValue;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 91;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        String str = (String) function1.invoke(obj);
        int i4 = WakelockPlusApi + 17;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        boolean z = false;
        XPStepper xPStepper = (XPStepper) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 21;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPStepper, "");
        Intrinsics.checkNotNullParameter(str, "");
        if (xPStepper.IsEnabledMessageCompanion == Double.parseDouble(str)) {
            int i4 = WakelockPlusApiCodec + 95;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            z = true;
        } else {
            int i6 = WakelockPlusApi + 103;
            WakelockPlusApiCodec = i6 % 128;
            int i7 = i6 % 2;
        }
        return Boolean.valueOf(!z);
    }

    private static final boolean ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 15;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return ((Boolean) function1.invoke(obj)).booleanValue();
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i3 = 1 / 0;
        return zBooleanValue;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 19;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCodec + 79;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 79 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(XPStepper xPStepper, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 121;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPStepper, "");
        Intrinsics.checkNotNull(str);
        Object[] objArr = {xPStepper, String.valueOf(Double.parseDouble(str))};
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        ColorUtilsCompanion(objArr, -1271780777, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, 1271780784);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 43;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCodec + 83;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ColorUtils(Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 39;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            th.printStackTrace();
            Unit unit = Unit.INSTANCE;
            int i3 = WakelockPlusApiCodec + 29;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 == 0) {
                return unit;
            }
            obj.hashCode();
            throw null;
        }
        th.printStackTrace();
        Unit unit2 = Unit.INSTANCE;
        throw null;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        this.ColorUtilsCompanion.IsEnabledMessage.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPStepper$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                boolean zFlutterError;
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 71;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    zFlutterError = XPStepper.FlutterError(this.FlutterError, textView, i2, keyEvent);
                    int i5 = 22 / 0;
                } else {
                    zFlutterError = XPStepper.FlutterError(this.FlutterError, textView, i2, keyEvent);
                }
                int i6 = IsEnabledMessage + 109;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    return zFlutterError;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = WakelockPlusApi + 43;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final boolean ColorUtils(br.com.xpinc.stock.widget.xpviewcomponents.XPStepper r11, android.widget.TextView r12, int r13, android.view.KeyEvent r14) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApiCodec
            int r1 = r1 + 51
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApi = r2
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r1)
            r1 = 3
            r2 = 1
            r3 = 0
            if (r13 == r1) goto L8a
            r1 = 6
            if (r13 == r1) goto L8a
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApi
            int r1 = r1 + 59
            int r4 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApiCodec = r4
            int r1 = r1 % r0
            if (r1 != 0) goto L2a
            r1 = 48
            int r1 = r1 / r3
            if (r14 == 0) goto L4c
            goto L2c
        L2a:
            if (r14 == 0) goto L4c
        L2c:
            int r4 = r4 + 69
            int r1 = r4 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApi = r1
            int r4 = r4 % r0
            if (r4 != 0) goto L44
            int r1 = r14.getAction()
            if (r1 != 0) goto L4c
            int r1 = r14.getKeyCode()
            r4 = 66
            if (r1 == r4) goto L8a
            goto L4c
        L44:
            r14.getAction()
            r11 = 0
            r11.hashCode()
            throw r11
        L4c:
            r14 = 5
            if (r13 != r14) goto Lc2
            java.lang.CharSequence r12 = r12.getText()
            java.lang.String r12 = r12.toString()
            java.lang.Object[] r4 = new java.lang.Object[r0]
            r4[r3] = r11
            r4[r2] = r12
            int r9 = br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion()
            int r8 = br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion()
            int r7 = br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion()
            int r6 = br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion()
            r5 = -1271780777(0xffffffffb4322a57, float:-1.6592945E-7)
            r10 = 1271780784(0x4bcdd5b0, float:2.6979168E7)
            ColorUtilsCompanion(r4, r5, r6, r7, r8, r9, r10)
            br.com.xpinc.stock.widget.databinding.XpStepperStockuiBinding r12 = r11.ColorUtilsCompanion
            android.widget.EditText r12 = r12.IsEnabledMessage
            br.com.xpinc.stock.widget.databinding.XpStepperStockuiBinding r11 = r11.ColorUtilsCompanion
            android.widget.EditText r11 = r11.IsEnabledMessage
            android.text.Editable r11 = r11.getText()
            int r11 = r11.length()
            r12.setSelection(r11)
            goto Lc2
        L8a:
            if (r14 == 0) goto L92
            boolean r13 = r14.isShiftPressed()
            if (r13 != 0) goto Lc2
        L92:
            java.lang.CharSequence r12 = r12.getText()
            java.lang.String r12 = r12.toString()
            java.lang.Object[] r4 = new java.lang.Object[r0]
            r4[r3] = r11
            r4[r2] = r12
            int r9 = br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion()
            int r8 = br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion()
            int r7 = br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion()
            int r6 = br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion()
            r5 = -1271780777(0xffffffffb4322a57, float:-1.6592945E-7)
            r10 = 1271780784(0x4bcdd5b0, float:2.6979168E7)
            ColorUtilsCompanion(r4, r5, r6, r7, r8, r9, r10)
            int r11 = br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApi
            int r11 = r11 + 65
            int r12 = r11 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApiCodec = r12
            int r11 = r11 % r0
        Lc2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.ColorUtils(br.com.xpinc.stock.widget.xpviewcomponents.XPStepper, android.widget.TextView, int, android.view.KeyEvent):boolean");
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        this.ColorUtilsCompanion.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPStepper$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 3;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                XPStepper.IsEnabledMessageCompanion(this.IsEnabledMessage, view);
                if (i4 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = WakelockPlusApiCodec + 15;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtils(XPStepper xPStepper, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 119;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPStepper, "");
        double d = xPStepper.IsEnabledMessageCompanion;
        double d2 = xPStepper.ToggleMessageCompanion;
        double d3 = xPStepper.ColorUtils;
        double d4 = d - d2;
        if (d4 < d3) {
            xPStepper.IsEnabledMessageCompanion = d3;
            int i4 = WakelockPlusApiCodec + 9;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } else {
            xPStepper.IsEnabledMessageCompanion = d4;
        }
        xPStepper.IsEnabledMessageCompanion(xPStepper.IsEnabledMessageCompanion);
        xPStepper.FlutterError();
        xPStepper.callOnClick();
        view.performHapticFeedback(0);
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        final XPStepper xPStepper = (XPStepper) objArr[0];
        int i = 2 % 2;
        xPStepper.ColorUtilsCompanion.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPStepper$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 57;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                XPStepper.FlutterError(this.ColorUtilsCompanion, view);
                int i5 = FlutterError + 109;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = WakelockPlusApi + 35;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004b A[PHI: r2
      0x004b: PHI (r2v4 double) = (r2v3 double), (r2v5 double) binds: [B:10:0x0049, B:7:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004e A[PHI: r4 r6
      0x004e: PHI (r4v6 double) = (r4v5 double), (r4v8 double) binds: [B:10:0x0049, B:7:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x004e: PHI (r6v1 double) = (r6v0 double), (r6v2 double) binds: [B:10:0x0049, B:7:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtilsCompanion(java.lang.Object[] r10) {
        /*
            r0 = 0
            r1 = r10[r0]
            br.com.xpinc.stock.widget.xpviewcomponents.XPStepper r1 = (br.com.xpinc.stock.widget.xpviewcomponents.XPStepper) r1
            r2 = 1
            r10 = r10[r2]
            android.view.View r10 = (android.view.View) r10
            r2 = 2
            int r3 = r2 % r2
            int r3 = br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApi
            int r3 = r3 + 71
            int r4 = r3 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApiCodec = r4
            int r3 = r3 % r2
            java.lang.String r3 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)
            java.lang.Double r3 = r1.FlutterError
            if (r3 == 0) goto L52
            int r4 = br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApiCodec
            int r4 = r4 + 33
            int r5 = r4 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApi = r5
            int r4 = r4 % r2
            if (r4 == 0) goto L3b
            java.lang.Number r3 = (java.lang.Number) r3
            double r2 = r3.doubleValue()
            double r4 = r1.IsEnabledMessageCompanion
            double r6 = r1.ToggleMessageCompanion
            double r8 = r4 * r6
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 <= 0) goto L4e
            goto L4b
        L3b:
            java.lang.Number r3 = (java.lang.Number) r3
            double r2 = r3.doubleValue()
            double r4 = r1.IsEnabledMessageCompanion
            double r6 = r1.ToggleMessageCompanion
            double r8 = r4 - r6
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 <= 0) goto L4e
        L4b:
            r1.IsEnabledMessageCompanion = r2
            goto L62
        L4e:
            double r4 = r4 + r6
            r1.IsEnabledMessageCompanion = r4
            goto L62
        L52:
            double r3 = r1.IsEnabledMessageCompanion
            double r5 = r1.ToggleMessageCompanion
            double r3 = r3 + r5
            r1.IsEnabledMessageCompanion = r3
            int r3 = br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApi
            int r3 = r3 + 11
            int r4 = r3 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApiCodec = r4
            int r3 = r3 % r2
        L62:
            double r2 = r1.IsEnabledMessageCompanion
            r1.IsEnabledMessageCompanion(r2)
            r1.ToggleMessage()
            r1.callOnClick()
            r10.performHapticFeedback(r0)
            r10 = 0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.ColorUtilsCompanion(java.lang.Object[]):java.lang.Object");
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        XPStepper xPStepper = (XPStepper) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        int i5 = xPStepper.WakelockPlusApiCompanion;
        Object obj = null;
        if (i5 == -3) {
            xPStepper.ColorUtilsCompanion.IsEnabledMessage.setInputType(8194);
            return null;
        }
        int i6 = i3 + 35;
        int i7 = i6 % 128;
        WakelockPlusApi = i7;
        if (i6 % 2 == 0 ? i5 == -2 : i5 == 121) {
            xPStepper.ColorUtilsCompanion.IsEnabledMessage.setInputType(2);
            return null;
        }
        int i8 = i7 + 99;
        WakelockPlusApiCodec = i8 % 128;
        int i9 = i8 % 2;
        xPStepper.ColorUtilsCompanion.IsEnabledMessage.setInputType(0);
        int i10 = WakelockPlusApiCodec + 97;
        WakelockPlusApi = i10 % 128;
        if (i10 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002f, code lost:
    
        if (r6 >= r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        if (r6 >= r1.doubleValue()) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
    
        IsEnabledMessageCompanion();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion(double r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApiCodec
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApi = r2
            int r1 = r1 % r0
            double r3 = r5.ColorUtils
            int r1 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r1 > 0) goto L16
            r5.ColorUtilsCompanion()
            return
        L16:
            java.lang.Double r1 = r5.FlutterError
            if (r1 == 0) goto L40
            int r2 = r2 + 99
            int r3 = r2 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApiCodec = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L32
            java.lang.Number r1 = (java.lang.Number) r1
            double r0 = r1.doubleValue()
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            r1 = 43
            int r1 = r1 / 0
            if (r0 < 0) goto L40
            goto L3c
        L32:
            java.lang.Number r1 = (java.lang.Number) r1
            double r0 = r1.doubleValue()
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 < 0) goto L40
        L3c:
            r5.IsEnabledMessageCompanion()
            return
        L40:
            r5.IsEnabledMessageCompanion = r6
            r5.IsEnabledMessageCompanion(r6)
            r5.FlutterError()
            r5.ToggleMessage()
            r5.callOnClick()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.ColorUtilsCompanion(double):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0069, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        r8.ColorUtilsCompanion.ColorUtils.setClickable(true);
        r8.ColorUtilsCompanion.ColorUtils.setImageDrawable(androidx.core.content.ContextCompat.getDrawable(getContext(), br.com.xpinc.stock.widget.R.drawable.ToggleMessage));
        r1 = br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApiCodec + 77;
        br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApi = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x008b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x002e, code lost:
    
        if (r8.IsEnabledMessageCompanion <= r8.ColorUtils) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x004f, code lost:
    
        if (r8.IsEnabledMessageCompanion <= r8.ColorUtils) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0051, code lost:
    
        r8.ColorUtilsCompanion.ColorUtils.setClickable(false);
        r8.ColorUtilsCompanion.ColorUtils.setImageDrawable(androidx.core.content.ContextCompat.getDrawable(getContext(), br.com.xpinc.stock.widget.R.drawable.WakelockPlusApi));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void FlutterError() {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApi
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApiCodec = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L31
            br.com.xpinc.stock.widget.databinding.XpStepperStockuiBinding r1 = r8.ColorUtilsCompanion
            android.widget.ImageView r1 = r1.ColorUtilsCompanion
            r1.setClickable(r3)
            br.com.xpinc.stock.widget.databinding.XpStepperStockuiBinding r1 = r8.ColorUtilsCompanion
            android.widget.ImageView r1 = r1.ColorUtilsCompanion
            android.content.Context r4 = r8.getContext()
            int r5 = br.com.xpinc.stock.widget.R.drawable.ArtificialStackFrames
            android.graphics.drawable.Drawable r4 = androidx.core.content.ContextCompat.getDrawable(r4, r5)
            r1.setImageDrawable(r4)
            double r4 = r8.IsEnabledMessageCompanion
            double r6 = r8.ColorUtils
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 > 0) goto L6a
            goto L51
        L31:
            br.com.xpinc.stock.widget.databinding.XpStepperStockuiBinding r1 = r8.ColorUtilsCompanion
            android.widget.ImageView r1 = r1.ColorUtilsCompanion
            r1.setClickable(r2)
            br.com.xpinc.stock.widget.databinding.XpStepperStockuiBinding r1 = r8.ColorUtilsCompanion
            android.widget.ImageView r1 = r1.ColorUtilsCompanion
            android.content.Context r4 = r8.getContext()
            int r5 = br.com.xpinc.stock.widget.R.drawable.ArtificialStackFrames
            android.graphics.drawable.Drawable r4 = androidx.core.content.ContextCompat.getDrawable(r4, r5)
            r1.setImageDrawable(r4)
            double r4 = r8.IsEnabledMessageCompanion
            double r6 = r8.ColorUtils
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 > 0) goto L6a
        L51:
            br.com.xpinc.stock.widget.databinding.XpStepperStockuiBinding r0 = r8.ColorUtilsCompanion
            android.widget.ImageView r0 = r0.ColorUtils
            r0.setClickable(r3)
            br.com.xpinc.stock.widget.databinding.XpStepperStockuiBinding r0 = r8.ColorUtilsCompanion
            android.widget.ImageView r0 = r0.ColorUtils
            android.content.Context r1 = r8.getContext()
            int r2 = br.com.xpinc.stock.widget.R.drawable.WakelockPlusApi
            android.graphics.drawable.Drawable r1 = androidx.core.content.ContextCompat.getDrawable(r1, r2)
            r0.setImageDrawable(r1)
            return
        L6a:
            br.com.xpinc.stock.widget.databinding.XpStepperStockuiBinding r1 = r8.ColorUtilsCompanion
            android.widget.ImageView r1 = r1.ColorUtils
            r1.setClickable(r2)
            br.com.xpinc.stock.widget.databinding.XpStepperStockuiBinding r1 = r8.ColorUtilsCompanion
            android.widget.ImageView r1 = r1.ColorUtils
            android.content.Context r2 = r8.getContext()
            int r3 = br.com.xpinc.stock.widget.R.drawable.ToggleMessage
            android.graphics.drawable.Drawable r2 = androidx.core.content.ContextCompat.getDrawable(r2, r3)
            r1.setImageDrawable(r2)
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApiCodec
            int r1 = r1 + 77
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApi = r2
            int r1 = r1 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.FlutterError():void");
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        this.ColorUtilsCompanion.ColorUtils.setClickable(true);
        this.ColorUtilsCompanion.ColorUtils.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.ToggleMessage));
        Double d = this.FlutterError;
        if (d != null) {
            int i2 = WakelockPlusApi + 103;
            WakelockPlusApiCodec = i2 % 128;
            if (i2 % 2 == 0) {
                d.doubleValue();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (this.IsEnabledMessageCompanion < d.doubleValue()) {
                this.ColorUtilsCompanion.ColorUtilsCompanion.setClickable(true);
                this.ColorUtilsCompanion.ColorUtilsCompanion.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.ArtificialStackFrames));
                return;
            }
            int i3 = WakelockPlusApiCodec + 101;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            this.ColorUtilsCompanion.ColorUtilsCompanion.setClickable(false);
            this.ColorUtilsCompanion.ColorUtilsCompanion.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.ToggleMessageCompanion));
        }
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 105;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        double d = this.ColorUtils;
        this.IsEnabledMessageCompanion = d;
        IsEnabledMessageCompanion(d);
        FlutterError();
        callOnClick();
        int i4 = WakelockPlusApiCodec + 97;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 37;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.FlutterError;
        if (d != null) {
            this.IsEnabledMessageCompanion = d.doubleValue();
            Double d2 = this.FlutterError;
            Intrinsics.checkNotNull(d2);
            IsEnabledMessageCompanion(d2.doubleValue());
            ToggleMessage();
            callOnClick();
            int i4 = WakelockPlusApi + 119;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object WakelockPlusApiCompanion(java.lang.Object[] r8) {
        /*
            r0 = 0
            r0 = r8[r0]
            br.com.xpinc.stock.widget.xpviewcomponents.XPStepper r0 = (br.com.xpinc.stock.widget.xpviewcomponents.XPStepper) r0
            r1 = 1
            r8 = r8[r1]
            java.lang.String r8 = (java.lang.String) r8
            r1 = 2
            int r2 = r1 % r1
            r2 = r8
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            int r2 = r2.length()
            r3 = 0
            if (r2 != 0) goto L32
            int r8 = br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApiCodec
            int r8 = r8 + 27
            int r2 = r8 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApi = r2
            int r8 = r8 % r1
            if (r8 != 0) goto L2c
            double r4 = r0.ColorUtils
            int r2 = r2 + 21
            int r8 = r2 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApiCodec = r8
            int r2 = r2 % r1
            goto L3f
        L2c:
            double r0 = r0.ColorUtils
            r3.hashCode()
            throw r3
        L32:
            double r4 = java.lang.Double.parseDouble(r8)
            int r8 = br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApiCodec
            int r8 = r8 + 75
            int r2 = r8 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApi = r2
            int r8 = r8 % r1
        L3f:
            double r6 = r0.ColorUtils
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 >= 0) goto L55
            int r8 = br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApiCodec
            int r8 = r8 + 55
            int r2 = r8 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApi = r2
            int r8 = r8 % r1
            if (r8 != 0) goto L51
            goto L92
        L51:
            r3.hashCode()
            throw r3
        L55:
            java.lang.Double r8 = r0.FlutterError
            if (r8 == 0) goto L8b
            int r2 = br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApiCodec
            int r2 = r2 + 45
            int r6 = r2 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApi = r6
            int r2 = r2 % r1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            double r6 = r8.doubleValue()
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 <= 0) goto L8b
            int r8 = br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApiCodec
            int r8 = r8 + 51
            int r2 = r8 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApi = r2
            int r8 = r8 % r1
            if (r8 != 0) goto L82
            java.lang.Double r8 = r0.FlutterError
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            double r6 = r8.doubleValue()
            goto L92
        L82:
            java.lang.Double r8 = r0.FlutterError
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            r8.doubleValue()
            throw r3
        L8b:
            double r1 = r0.ToggleMessageCompanion
            double r4 = r4 / r1
            int r8 = (int) r4
            double r4 = (double) r8
            double r6 = r1 * r4
        L92:
            r0.ColorUtilsCompanion(r6)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.XPStepper.WakelockPlusApiCompanion(java.lang.Object[]):java.lang.Object");
    }

    private final void IsEnabledMessageCompanion(double p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        double dColorUtilsCompanion = KotlinExtensionsKt.ColorUtilsCompanion(p0, 1);
        if (this.ToggleMessage == 0) {
            int i4 = WakelockPlusApi + 41;
            WakelockPlusApiCodec = i4 % 128;
            if (i4 % 2 == 0) {
                this.ColorUtilsCompanion.IsEnabledMessage.setText(String.valueOf((int) dColorUtilsCompanion));
                throw null;
            }
            this.ColorUtilsCompanion.IsEnabledMessage.setText(String.valueOf((int) dColorUtilsCompanion));
        } else {
            this.ColorUtilsCompanion.IsEnabledMessage.setText(String.valueOf(dColorUtilsCompanion));
            int i5 = WakelockPlusApi + 7;
            WakelockPlusApiCodec = i5 % 128;
            int i6 = i5 % 2;
        }
        this.ColorUtilsCompanion.IsEnabledMessage.post(new Runnable() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPStepper$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // java.lang.Runnable
            public final void run() {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessage + 39;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                XPStepper.IsEnabledMessage(this.ColorUtilsCompanion);
                int i10 = ColorUtils + 9;
                IsEnabledMessage = i10 % 128;
                if (i10 % 2 != 0) {
                    int i11 = 89 / 0;
                }
            }
        });
    }

    private static final void FlutterError(XPStepper xPStepper) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPStepper, "");
        xPStepper.ColorUtilsCompanion.IsEnabledMessage.setSelection(xPStepper.ColorUtilsCompanion.IsEnabledMessage.getText().length());
        int i4 = WakelockPlusApiCodec + 109;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setStepValue(Double value) {
        int i = 2 % 2;
        if (value != null) {
            this.ToggleMessageCompanion = value.doubleValue();
            int i2 = WakelockPlusApi + 17;
            WakelockPlusApiCodec = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 3 / 5;
            }
        }
        int i4 = WakelockPlusApi + 45;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setMinimumValue(Double value) {
        int i = 2 % 2;
        if (value != null) {
            int i2 = WakelockPlusApi + 19;
            WakelockPlusApiCodec = i2 % 128;
            int i3 = i2 % 2;
            this.ColorUtils = value.doubleValue();
            int i4 = WakelockPlusApi + 103;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = WakelockPlusApiCodec + 101;
        WakelockPlusApi = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setCurrentValue(Double value) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (value != null) {
            double dDoubleValue = value.doubleValue();
            this.IsEnabledMessageCompanion = dDoubleValue;
            IsEnabledMessageCompanion(dDoubleValue);
        }
        int i3 = WakelockPlusApiCodec + 5;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        this.Messages_gKt.ColorUtilsCompanion();
        super.onDetachedFromWindow();
        int i4 = WakelockPlusApi + 115;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ!\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\f\u0010\nJ!\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\r\u0010\nJ!\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u000b\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPStepper$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XPStepper;", "p0", "", "p1", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/XPStepper;Ljava/lang/Double;)V", "FlutterError", "IsEnabledMessage", "ColorUtilsCompanion", "Landroidx/databinding/InverseBindingListener;", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/XPStepper;Landroidx/databinding/InverseBindingListener;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @BindingAdapter({"stepValue"})
        @JvmStatic
        public static void IsEnabledMessageCompanion(XPStepper p0, Double p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int i2 = ColorUtils + 87;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Object[] objArr = {p0, Double.valueOf(p1.doubleValue())};
                int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
                XPStepper.ColorUtilsCompanion(objArr, 1544491174, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, -1544491169);
                int i4 = IsEnabledMessage + 125;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        }

        @BindingAdapter({"maximumValue"})
        @JvmStatic
        public static void FlutterError(XPStepper p0, Double p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 71;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                XPStepper.IsEnabledMessageCompanion(p0, p1);
                int i3 = IsEnabledMessage + 71;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
            }
        }

        @BindingAdapter({"minimumValue"})
        @JvmStatic
        public static void IsEnabledMessage(XPStepper p0, Double p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                XPStepper.ColorUtils(p0, p1.doubleValue());
                int i2 = ColorUtils + 3;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
            }
            int i4 = ColorUtils + 5;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }

        @BindingAdapter({"currentValue"})
        @JvmStatic
        public static void ColorUtilsCompanion(XPStepper p0, Double p1) {
            int i = 2 % 2;
            int i2 = ColorUtils + 115;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int i4 = IsEnabledMessage + 49;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                XPStepper.IsEnabledMessage(p0, p1.doubleValue());
                Object[] objArr = {p0, Double.valueOf(XPStepper.ColorUtils(p0))};
                int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
                XPStepper.ColorUtilsCompanion(objArr, -998721835, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, 998721836);
                int i6 = IsEnabledMessage + 19;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }
        }

        @BindingAdapter({"currentValueAttrChanged"})
        @JvmStatic
        public static void FlutterError(XPStepper p0, final InverseBindingListener p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 121;
            ColorUtils = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 == null) {
                return;
            }
            p0.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPStepper$Companion$$ExternalSyntheticLambda0
                private static int FlutterError = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessageCompanion + 125;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    XPStepper.Companion.FlutterError(p1, view);
                    if (i5 == 0) {
                        return;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
            int i3 = ColorUtils + 67;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }

        private static final void IsEnabledMessageCompanion(InverseBindingListener inverseBindingListener) {
            int i = 2 % 2;
            int i2 = ColorUtils + 63;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            inverseBindingListener.onChange();
            int i4 = IsEnabledMessage + 45;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }

        private static /* synthetic */ void ColorUtilsCompanion(InverseBindingListener inverseBindingListener, View view) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 77;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                IsEnabledMessageCompanion(inverseBindingListener);
                Callback.onClick_exit();
                int i4 = IsEnabledMessage + 67;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void FlutterError(InverseBindingListener inverseBindingListener, View view) {
            int i = 2 % 2;
            int i2 = ColorUtils + 91;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            ColorUtilsCompanion(inverseBindingListener, view);
            if (i3 == 0) {
                throw null;
            }
            int i4 = IsEnabledMessage + 61;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 28 / 0;
            }
        }
    }

    public final double ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 107;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        double d = this.IsEnabledMessageCompanion;
        int i5 = i2 + 23;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    private final void FlutterError(String p0) {
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        ColorUtilsCompanion(new Object[]{this, p0}, -1271780777, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, 1271780784);
    }

    private static final boolean IsEnabledMessage(XPStepper xPStepper, String str) {
        Object[] objArr = {xPStepper, str};
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        return ((Boolean) ColorUtilsCompanion(objArr, 884065285, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, -884065283)).booleanValue();
    }

    private static final String WakelockPlusApiCompanion(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        return (String) ColorUtilsCompanion(objArr, -1211508247, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, 1211508250);
    }

    private static final String ColorUtilsCompanion(CharSequence charSequence) {
        Object[] objArr = {charSequence};
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        return (String) ColorUtilsCompanion(objArr, 94972567, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, -94972567);
    }

    private final void WakelockPlusApiCompanion() {
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        ColorUtilsCompanion(new Object[]{this}, 2130900906, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, -2130900900);
    }

    private final void ToggleMessageCompanion() {
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        ColorUtilsCompanion(new Object[]{this}, -1993524770, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, 1993524779);
    }

    @BindingAdapter({"stepValue"})
    @JvmStatic
    public static final void setStepValue(XPStepper xPStepper, Double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 39;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessageCompanion(xPStepper, d);
        int i4 = WakelockPlusApi + 71;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    @BindingAdapter({"minimumValue"})
    @JvmStatic
    public static final void setMinimumValue(XPStepper xPStepper, Double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 121;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessage(xPStepper, d);
        int i4 = WakelockPlusApi + 51;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    @BindingAdapter({"maximumValue"})
    @JvmStatic
    public static final void setMaximumValue(XPStepper xPStepper, Double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 69;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Companion.FlutterError(xPStepper, d);
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCodec + 105;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @BindingAdapter({"currentValueAttrChanged"})
    @JvmStatic
    public static final void setListeners(XPStepper xPStepper, InverseBindingListener inverseBindingListener) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 123;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Companion.FlutterError(xPStepper, inverseBindingListener);
        int i4 = WakelockPlusApiCodec + 97;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @BindingAdapter({"currentValue"})
    @JvmStatic
    public static final void setCurrentValue(XPStepper xPStepper, Double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtilsCompanion(xPStepper, d);
        int i4 = WakelockPlusApi + 33;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void Messages_gKt(XPStepper xPStepper, View view) {
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        ColorUtilsCompanion(new Object[]{xPStepper, view}, -578952886, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, 578952890);
    }

    private final void Messages_gKt() {
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        ColorUtilsCompanion(new Object[]{this}, 208157811, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, -208157803);
    }

    private static /* synthetic */ void IsEnabledMessage(XPStepper xPStepper, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 125;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
                ColorUtilsCompanion(new Object[]{xPStepper, view}, -578952886, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, 578952890);
                Callback.onClick_exit();
                int i4 = 24 / 0;
            } else {
                int iIsEnabledMessageCompanion2 = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
                ColorUtilsCompanion(new Object[]{xPStepper, view}, -578952886, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion2, 578952890);
                Callback.onClick_exit();
            }
            int i5 = WakelockPlusApi + 19;
            WakelockPlusApiCodec = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(XPStepper xPStepper, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(xPStepper, view);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCodec + 41;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(XPStepper xPStepper, double d) {
        Object[] objArr = {xPStepper, Double.valueOf(d)};
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        ColorUtilsCompanion(objArr, -998721835, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, 998721836);
    }

    public static final /* synthetic */ void FlutterError(XPStepper xPStepper, double d) {
        Object[] objArr = {xPStepper, Double.valueOf(d)};
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        ColorUtilsCompanion(objArr, 1544491174, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, -1544491169);
    }

    static {
        int i = ArtificialStackFrames + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 33;
        WakelockPlusApi = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            ToggleMessage(function1, obj);
            throw null;
        }
        boolean zToggleMessage = ToggleMessage(function1, obj);
        int i3 = WakelockPlusApiCodec + 97;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return zToggleMessage;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ boolean FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        boolean zWakelockPlusApi = WakelockPlusApi(function1, obj);
        if (i3 == 0) {
            int i4 = 70 / 0;
        }
        int i5 = WakelockPlusApi + 37;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 != 0) {
            return zWakelockPlusApi;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ String ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        String str = (String) ColorUtilsCompanion(new Object[]{function1, obj}, -1211508247, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, 1211508250);
        int i4 = WakelockPlusApi + 67;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ void FlutterError(XPStepper xPStepper, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 75;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(xPStepper, view);
        int i4 = WakelockPlusApi + 31;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ boolean FlutterError(CharSequence charSequence) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 67;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtils = ColorUtils(charSequence);
        if (i3 == 0) {
            int i4 = 45 / 0;
        }
        int i5 = WakelockPlusApi + 43;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 9 / 0;
        }
        return zColorUtils;
    }

    public static /* synthetic */ boolean FlutterError(XPStepper xPStepper, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        boolean zBooleanValue = ((Boolean) ColorUtilsCompanion(new Object[]{xPStepper, str}, 884065285, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, -884065283)).booleanValue();
        int i4 = WakelockPlusApiCodec + 73;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(XPStepper xPStepper, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 51;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(xPStepper, str);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(xPStepper, str);
        int i3 = WakelockPlusApiCodec + 107;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(XPStepper xPStepper, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 11;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(xPStepper, view);
        int i4 = WakelockPlusApi + 25;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessage(XPStepper xPStepper) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 7;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(xPStepper);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 49;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(th);
        if (i3 != 0) {
            int i4 = 45 / 0;
        }
        int i5 = WakelockPlusApiCodec + 107;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 41;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        int i4 = WakelockPlusApi + 93;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ String IsEnabledMessage(CharSequence charSequence) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 49;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        String str = (String) ColorUtilsCompanion(new Object[]{charSequence}, 94972567, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, -94972567);
        int i4 = WakelockPlusApiCodec + 11;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 22 / 0;
        }
        return str;
    }

    public static /* synthetic */ boolean FlutterError(XPStepper xPStepper, TextView textView, int i, KeyEvent keyEvent) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCodec + 113;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        boolean zColorUtils = ColorUtils(xPStepper, textView, i, keyEvent);
        int i5 = WakelockPlusApi + 55;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 != 0) {
            return zColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        if (i3 == 0) {
            throw null;
        }
    }
}

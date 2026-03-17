package br.com.xpinc.stock.widget.xpviewcomponents.textview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.databinding.BindingAdapter;
import androidx.databinding.InverseBindingListener;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.databinding.ComponentTwoLineItemWithBoxBinding;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.jakewharton.rxbinding2.InitialValueObservable;
import com.jakewharton.rxbinding2.widget.RxTextView;
import com.jakewharton.rxbinding2.widget.TextViewTextChangeEvent;
import com.qualtrics.digital.AbstractC0374c;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.math.BigDecimal;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 *2\u00020\u0001:\u0002+*B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0011\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0016\u0010\u0014J\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\r\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001aR$\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\u001b8\u0002@CX\u0082\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u001c\"\u0004\b\u0015\u0010\u001dR\u0016\u0010\u0015\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010!R$\u0010$\u001a\u0004\u0018\u00010#8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/textview/XPTwoLineItemWithBoxView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "p0", "", "ColorUtilsCompanion", "(Z)V", "", "value", "setTitle", "(Ljava/lang/String;)V", "resId", "(Ljava/lang/Integer;)V", "ColorUtils", "setDescription", "IsEnabledMessage", "(Ljava/lang/Integer;)Ljava/lang/String;", "Lbr/com/xpinc/stock/widget/databinding/ComponentTwoLineItemWithBoxBinding;", "Lbr/com/xpinc/stock/widget/databinding/ComponentTwoLineItemWithBoxBinding;", "", "D", "(D)V", "FlutterError", "Z", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/widget/xpviewcomponents/textview/XPTwoLineItemWithBoxView$ValueChangeListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lbr/com/xpinc/stock/widget/xpviewcomponents/textview/XPTwoLineItemWithBoxView$ValueChangeListener;", "getListener", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/textview/XPTwoLineItemWithBoxView$ValueChangeListener;", "setListener", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/textview/XPTwoLineItemWithBoxView$ValueChangeListener;)V", "Companion", "ValueChangeListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPTwoLineItemWithBoxView extends FrameLayout {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private double FlutterError;
    private ComponentTwoLineItemWithBoxBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CompositeDisposable IsEnabledMessageCompanion;
    private ValueChangeListener listener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/textview/XPTwoLineItemWithBoxView$ValueChangeListener;", "", "", "p0", "", "IsEnabledMessage", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface ValueChangeListener {
        void IsEnabledMessage();
    }

    public static /* synthetic */ Object IsEnabledMessage(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i;
        int i9 = (~(i8 | i6)) | i7;
        int i10 = (~(i7 | (~i6) | i)) | (~(i8 | i7 | i6));
        int i11 = (~(i6 | i)) | (~(i4 | i));
        int i12 = i4 + i + i3 + ((-1520811122) * i2) + (1880343047 * i5);
        int i13 = i12 * i12;
        int i14 = (((-88056299) * i4) - 1254686720) + (875799021 * i) + ((-481927660) * i9) + (i10 * 481927660) + (481927660 * i11) + (393871360 * i3) + ((-206831616) * i2) + (408289280 * i5) + ((-683737088) * i13);
        int i15 = ((i4 * (-660833811)) - 1995073173) + (i * (-660833531)) + (i9 * (-140)) + (i10 * 140) + (i11 * 140) + (i3 * (-660833671)) + (i2 * 644061726) + (i5 * (-2012083377)) + (i13 * (-1027145728));
        int i16 = i14 + (i15 * i15 * 814809088);
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? i16 != 5 ? ColorUtils(objArr) : ToggleMessage(objArr) : FlutterError(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPTwoLineItemWithBoxView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ToggleMessage + 107;
            IsEnabledMessageCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i4 = ToggleMessage;
            int i5 = i4 + 93;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 51;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            i = 0;
        }
        this(context, attributeSet, i);
    }

    public static final /* synthetic */ void FlutterError(XPTwoLineItemWithBoxView xPTwoLineItemWithBoxView, double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Double dValueOf = Double.valueOf(d);
        Object[] objArr = new Object[2];
        if (i3 == 0) {
            objArr[0] = xPTwoLineItemWithBoxView;
            objArr[1] = dValueOf;
            int iIsEnabledMessage = AbstractC0374c.IsEnabledMessage();
            IsEnabledMessage(objArr, -1169668312, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1169668314, AbstractC0374c.IsEnabledMessage(), iIsEnabledMessage);
            obj.hashCode();
            throw null;
        }
        objArr[0] = xPTwoLineItemWithBoxView;
        objArr[1] = dValueOf;
        int iIsEnabledMessage2 = AbstractC0374c.IsEnabledMessage();
        IsEnabledMessage(objArr, -1169668312, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1169668314, AbstractC0374c.IsEnabledMessage(), iIsEnabledMessage2);
        int i4 = IsEnabledMessageCompanion + 123;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(XPTwoLineItemWithBoxView xPTwoLineItemWithBoxView, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        xPTwoLineItemWithBoxView.ColorUtils(str);
        int i4 = IsEnabledMessageCompanion + 101;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPTwoLineItemWithBoxView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ComponentTwoLineItemWithBoxBinding componentTwoLineItemWithBoxBindingColorUtilsCompanion = ComponentTwoLineItemWithBoxBinding.ColorUtilsCompanion(ExtentionsKt.ColorUtils(context), this);
        Intrinsics.checkNotNullExpressionValue(componentTwoLineItemWithBoxBindingColorUtilsCompanion, "");
        this.ColorUtilsCompanion = componentTwoLineItemWithBoxBindingColorUtilsCompanion;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.IsEnabledMessageCompanion = compositeDisposable;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ActivityResultContractsOpenDocumentTree, i, i);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        try {
            setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.ActivityResultContractsOpenMultipleDocuments));
            ColorUtils(typedArrayObtainStyledAttributes.getString(R.styleable.ActivityResultContractsPickContact));
            ColorUtilsCompanion(typedArrayObtainStyledAttributes.getBoolean(R.styleable.ActivityResultContractsPickMultipleVisualMedia, true));
            typedArrayObtainStyledAttributes.recycle();
            InitialValueObservable<TextViewTextChangeEvent> initialValueObservableColorUtils = RxTextView.ColorUtils(this.ColorUtilsCompanion.ColorUtilsCompanion);
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.textview.XPTwoLineItemWithBoxView$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 123;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    Boolean boolValueOf = Boolean.valueOf(XPTwoLineItemWithBoxView.ColorUtilsCompanion(this.IsEnabledMessage, (TextViewTextChangeEvent) obj));
                    int i5 = ColorUtils + 63;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return boolValueOf;
                }
            };
            Observable<TextViewTextChangeEvent> observableFilter = initialValueObservableColorUtils.filter(new Predicate() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.textview.XPTwoLineItemWithBoxView$$ExternalSyntheticLambda5
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessageCompanion;

                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 1;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    Function1 function12 = function1;
                    if (i4 == 0) {
                        return XPTwoLineItemWithBoxView.FlutterError(function12, obj);
                    }
                    XPTwoLineItemWithBoxView.FlutterError(function12, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
            final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.textview.XPTwoLineItemWithBoxView$$ExternalSyntheticLambda6
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 93;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    boolean zIsEnabledMessage = XPTwoLineItemWithBoxView.IsEnabledMessage((TextViewTextChangeEvent) obj);
                    if (i4 != 0) {
                        Boolean.valueOf(zIsEnabledMessage);
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                    Boolean boolValueOf = Boolean.valueOf(zIsEnabledMessage);
                    int i5 = IsEnabledMessage + 21;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return boolValueOf;
                }
            };
            Observable<TextViewTextChangeEvent> observableFilter2 = observableFilter.filter(new Predicate() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.textview.XPTwoLineItemWithBoxView$$ExternalSyntheticLambda7
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 105;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    boolean zBooleanValue = ((Boolean) XPTwoLineItemWithBoxView.IsEnabledMessage(new Object[]{function12, obj}, -377859668, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 377859671, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage())).booleanValue();
                    int i5 = FlutterError + 23;
                    ColorUtils = i5 % 128;
                    if (i5 % 2 != 0) {
                        return zBooleanValue;
                    }
                    throw null;
                }
            });
            final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.textview.XPTwoLineItemWithBoxView$$ExternalSyntheticLambda8
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 81;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    String str = (String) XPTwoLineItemWithBoxView.IsEnabledMessage(new Object[]{(TextViewTextChangeEvent) obj}, -1605324101, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1605324101, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage());
                    int i5 = ColorUtilsCompanion + 19;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    return str;
                }
            };
            Observable<R> map = observableFilter2.map(new Function() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.textview.XPTwoLineItemWithBoxView$$ExternalSyntheticLambda9
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 15;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    String strColorUtils = XPTwoLineItemWithBoxView.ColorUtils(function13, obj);
                    int i5 = ColorUtils + 43;
                    IsEnabledMessage = i5 % 128;
                    if (i5 % 2 == 0) {
                        return strColorUtils;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
            final Function1 function14 = new Function1() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.textview.XPTwoLineItemWithBoxView$$ExternalSyntheticLambda10
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 89;
                    FlutterError = i3 % 128;
                    String str = (String) obj;
                    if (i3 % 2 == 0) {
                        XPTwoLineItemWithBoxView.ColorUtilsCompanion(str);
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                    Double dColorUtilsCompanion = XPTwoLineItemWithBoxView.ColorUtilsCompanion(str);
                    int i4 = ColorUtilsCompanion + 3;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    return dColorUtilsCompanion;
                }
            };
            Observable map2 = map.map(new Function() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.textview.XPTwoLineItemWithBoxView$$ExternalSyntheticLambda11
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    Double dIsEnabledMessageCompanion;
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 9;
                    IsEnabledMessage = i3 % 128;
                    if (i3 % 2 != 0) {
                        dIsEnabledMessageCompanion = XPTwoLineItemWithBoxView.IsEnabledMessageCompanion(function14, obj);
                        int i4 = 75 / 0;
                    } else {
                        dIsEnabledMessageCompanion = XPTwoLineItemWithBoxView.IsEnabledMessageCompanion(function14, obj);
                    }
                    int i5 = IsEnabledMessage + 101;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        return dIsEnabledMessageCompanion;
                    }
                    throw null;
                }
            });
            final Function1 function15 = new Function1() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.textview.XPTwoLineItemWithBoxView$$ExternalSyntheticLambda1
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 7;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unitIsEnabledMessageCompanion = XPTwoLineItemWithBoxView.IsEnabledMessageCompanion(this.ColorUtils, (Double) obj);
                    int i5 = IsEnabledMessage + 17;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return unitIsEnabledMessageCompanion;
                }
            };
            Consumer consumer = new Consumer() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.textview.XPTwoLineItemWithBoxView$$ExternalSyntheticLambda2
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 41;
                    ColorUtilsCompanion = i3 % 128;
                    if (i3 % 2 == 0) {
                        XPTwoLineItemWithBoxView.IsEnabledMessage(new Object[]{function15, obj}, 250119746, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), -250119745, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage());
                        int i4 = 53 / 0;
                    } else {
                        XPTwoLineItemWithBoxView.IsEnabledMessage(new Object[]{function15, obj}, 250119746, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), -250119745, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage());
                    }
                    int i5 = IsEnabledMessage + 23;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                }
            };
            final Function1 function16 = new Function1() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.textview.XPTwoLineItemWithBoxView$$ExternalSyntheticLambda3
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 115;
                    IsEnabledMessageCompanion = i3 % 128;
                    Throwable th = (Throwable) obj;
                    if (i3 % 2 != 0) {
                        XPTwoLineItemWithBoxView.ColorUtils(th);
                        throw null;
                    }
                    Unit unitColorUtils = XPTwoLineItemWithBoxView.ColorUtils(th);
                    int i4 = IsEnabledMessageCompanion + 63;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    return unitColorUtils;
                }
            };
            compositeDisposable.ColorUtilsCompanion(map2.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.textview.XPTwoLineItemWithBoxView$$ExternalSyntheticLambda4
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 33;
                    ColorUtilsCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        XPTwoLineItemWithBoxView.IsEnabledMessage(function16, obj);
                        int i4 = 24 / 0;
                    } else {
                        XPTwoLineItemWithBoxView.IsEnabledMessage(function16, obj);
                    }
                    int i5 = ColorUtilsCompanion + 27;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                }
            }));
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        XPTwoLineItemWithBoxView xPTwoLineItemWithBoxView = (XPTwoLineItemWithBoxView) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            xPTwoLineItemWithBoxView.FlutterError = dDoubleValue;
            Object[] objArr2 = {Double.valueOf(dDoubleValue)};
            xPTwoLineItemWithBoxView.ColorUtils((String) KotlinExtensionsKt.ColorUtils(-318092115, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 318092121, objArr2, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion()));
            return null;
        }
        xPTwoLineItemWithBoxView.FlutterError = dDoubleValue;
        Object[] objArr3 = {Double.valueOf(dDoubleValue)};
        xPTwoLineItemWithBoxView.ColorUtils((String) KotlinExtensionsKt.ColorUtils(-318092115, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 318092121, objArr3, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion()));
        throw null;
    }

    private static final boolean IsEnabledMessage(XPTwoLineItemWithBoxView xPTwoLineItemWithBoxView, TextViewTextChangeEvent textViewTextChangeEvent) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xPTwoLineItemWithBoxView, "");
            Intrinsics.checkNotNullParameter(textViewTextChangeEvent, "");
        } else {
            Intrinsics.checkNotNullParameter(xPTwoLineItemWithBoxView, "");
            Intrinsics.checkNotNullParameter(textViewTextChangeEvent, "");
        }
        return !xPTwoLineItemWithBoxView.ColorUtils;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        boolean zBooleanValue;
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
            int i3 = 85 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        }
        int i4 = ToggleMessage + 117;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return Boolean.valueOf(zBooleanValue);
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final boolean ColorUtils(TextViewTextChangeEvent textViewTextChangeEvent) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(textViewTextChangeEvent, "");
            CharSequence charSequenceIsEnabledMessageCompanion = textViewTextChangeEvent.IsEnabledMessageCompanion();
            Intrinsics.checkNotNullExpressionValue(charSequenceIsEnabledMessageCompanion, "");
            return StringsKt.isBlank(charSequenceIsEnabledMessageCompanion);
        }
        Intrinsics.checkNotNullParameter(textViewTextChangeEvent, "");
        Intrinsics.checkNotNullExpressionValue(textViewTextChangeEvent.IsEnabledMessageCompanion(), "");
        return !StringsKt.isBlank(r3);
    }

    private static final boolean Messages_gKt(Function1 function1, Object obj) {
        boolean zBooleanValue;
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
            int i3 = 88 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        }
        int i4 = IsEnabledMessageCompanion + 107;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static final String WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (String) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    private static final String IsEnabledMessageCompanion(TextViewTextChangeEvent textViewTextChangeEvent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(textViewTextChangeEvent, "");
        Regex regex = new Regex("\\d");
        CharSequence charSequenceIsEnabledMessageCompanion = textViewTextChangeEvent.IsEnabledMessageCompanion();
        Intrinsics.checkNotNullExpressionValue(charSequenceIsEnabledMessageCompanion, "");
        Sequence sequenceFindAll$default = Regex.findAll$default(regex, charSequenceIsEnabledMessageCompanion, 0, 2, null);
        StringBuilder sb = new StringBuilder();
        Iterator it = sequenceFindAll$default.iterator();
        int i2 = ToggleMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = ToggleMessage + 15;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            sb.append(((MatchResult) it.next()).getValue());
        }
        return sb.toString();
    }

    private static final Double WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Double) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Double FlutterError(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        BigDecimal scale = new BigDecimal(str).setScale(2);
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(100L);
        Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf, "");
        Double dValueOf = Double.valueOf(scale.divide(bigDecimalValueOf).doubleValue());
        int i2 = ToggleMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return dValueOf;
    }

    private static final void WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = IsEnabledMessageCompanion + 19;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 22 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(XPTwoLineItemWithBoxView xPTwoLineItemWithBoxView, Double d) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPTwoLineItemWithBoxView, "");
        IsEnabledMessage(new Object[]{xPTwoLineItemWithBoxView, Double.valueOf(d.doubleValue())}, -1169668312, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1169668314, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage());
        ValueChangeListener valueChangeListener = xPTwoLineItemWithBoxView.listener;
        if (valueChangeListener != null) {
            int i4 = ToggleMessage + 39;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            double d2 = xPTwoLineItemWithBoxView.FlutterError;
            valueChangeListener.IsEnabledMessage();
        }
        Unit unit = Unit.INSTANCE;
        int i6 = IsEnabledMessageCompanion + 15;
        ToggleMessage = i6 % 128;
        int i7 = i6 % 2;
        return unit;
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 65 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = IsEnabledMessageCompanion + 5;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessage(Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            th.printStackTrace();
            Unit unit = Unit.INSTANCE;
            int i3 = IsEnabledMessageCompanion + 21;
            ToggleMessage = i3 % 128;
            if (i3 % 2 != 0) {
                return unit;
            }
            obj.hashCode();
            throw null;
        }
        th.printStackTrace();
        Unit unit2 = Unit.INSTANCE;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(boolean p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.ColorUtilsCompanion.setEnabled(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.ColorUtilsCompanion.ColorUtilsCompanion.setEnabled(p0);
        int i3 = ToggleMessage + 73;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setTitle(String value) {
        int i = 2 % 2;
        Object[] objArr = {value};
        if (((Boolean) KotlinExtensionsKt.ColorUtils(-391017433, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 391017434, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())).booleanValue()) {
            int i2 = ToggleMessage + 73;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                this.ColorUtilsCompanion.ColorUtils.setText(value);
                int i3 = 6 / 0;
            } else {
                this.ColorUtilsCompanion.ColorUtils.setText(value);
            }
            int i4 = IsEnabledMessageCompanion + 77;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void setTitle(Integer resId) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        setTitle((String) IsEnabledMessage(new Object[]{this, resId}, -1591579373, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1591579377, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage()));
        int i4 = IsEnabledMessageCompanion + 3;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils = true;
        this.ColorUtilsCompanion.ColorUtilsCompanion.setText(p0, TextView.BufferType.EDITABLE);
        EditText editText = this.ColorUtilsCompanion.ColorUtilsCompanion;
        if (editText != null) {
            int i4 = ToggleMessage + 123;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            editText.setSelection(p0 != null ? p0.length() : 0);
        }
        this.ColorUtils = false;
        int i5 = IsEnabledMessageCompanion + 61;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 50 / 0;
        }
    }

    public final void setDescription(Integer resId) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils((String) IsEnabledMessage(new Object[]{this, resId}, -1591579373, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1591579377, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage()));
        int i4 = ToggleMessage + 57;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 16 / 0;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        XPTwoLineItemWithBoxView xPTwoLineItemWithBoxView = (XPTwoLineItemWithBoxView) objArr[0];
        Integer num = (Integer) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (!KotlinExtensionsKt.ColorUtilsCompanion(num)) {
            Context context = xPTwoLineItemWithBoxView.getContext();
            Intrinsics.checkNotNull(num);
            return context.getString(num.intValue());
        }
        int i4 = ToggleMessage + 53;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\t\u0010\fJ!\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/textview/XPTwoLineItemWithBoxView$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/textview/XPTwoLineItemWithBoxView;", "p0", "", "p1", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/textview/XPTwoLineItemWithBoxView;Ljava/lang/Double;)V", "Landroidx/databinding/InverseBindingListener;", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/textview/XPTwoLineItemWithBoxView;Landroidx/databinding/InverseBindingListener;)V", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/textview/XPTwoLineItemWithBoxView;Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @BindingAdapter({"currentValue"})
        @JvmStatic
        public static void IsEnabledMessageCompanion(XPTwoLineItemWithBoxView p0, Double p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 49;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int i4 = IsEnabledMessageCompanion + 119;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                XPTwoLineItemWithBoxView.FlutterError(p0, p1.doubleValue());
                int i6 = IsEnabledMessageCompanion + 119;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
            }
        }

        @BindingAdapter({"currentValueAttrChanged"})
        @JvmStatic
        public static void IsEnabledMessageCompanion(XPTwoLineItemWithBoxView p0, final InverseBindingListener p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 59;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                p0.setListener(new ValueChangeListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.textview.XPTwoLineItemWithBoxView$Companion$setListeners$1$1
                    private static int ColorUtilsCompanion = 1;
                    private static int IsEnabledMessageCompanion;

                    @Override // br.com.xpinc.stock.widget.xpviewcomponents.textview.XPTwoLineItemWithBoxView.ValueChangeListener
                    public final void IsEnabledMessage() {
                        int i4 = 2 % 2;
                        int i5 = IsEnabledMessageCompanion + 67;
                        ColorUtilsCompanion = i5 % 128;
                        int i6 = i5 % 2;
                        p1.onChange();
                        int i7 = IsEnabledMessageCompanion + 101;
                        ColorUtilsCompanion = i7 % 128;
                        if (i7 % 2 == 0) {
                            int i8 = 59 / 0;
                        }
                    }
                });
            }
            int i4 = IsEnabledMessageCompanion + 111;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }

        @BindingAdapter({"descriptionString"})
        @JvmStatic
        public static void ColorUtilsCompanion(XPTwoLineItemWithBoxView p0, String p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                XPTwoLineItemWithBoxView.IsEnabledMessageCompanion(p0, p1);
                int i2 = FlutterError + 67;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
            }
            int i4 = IsEnabledMessageCompanion + 101;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Messages_gKt(function1, obj);
            throw null;
        }
        boolean zMessages_gKt = Messages_gKt(function1, obj);
        int i3 = ToggleMessage + 9;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return Boolean.valueOf(zMessages_gKt);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCodec(function1, obj);
        int i4 = ToggleMessage + 39;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        TextViewTextChangeEvent textViewTextChangeEvent = (TextViewTextChangeEvent) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(textViewTextChangeEvent);
        int i4 = IsEnabledMessageCompanion + 83;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return strIsEnabledMessageCompanion;
        }
        throw null;
    }

    public final void setListener(ValueChangeListener valueChangeListener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        this.listener = valueChangeListener;
        int i5 = i3 + 47;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final ValueChangeListener getListener() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 123;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        ValueChangeListener valueChangeListener = this.listener;
        int i4 = i2 + 11;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return valueChangeListener;
        }
        throw null;
    }

    @BindingAdapter({"currentValueAttrChanged"})
    @JvmStatic
    public static final void setListeners(XPTwoLineItemWithBoxView xPTwoLineItemWithBoxView, InverseBindingListener inverseBindingListener) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessageCompanion(xPTwoLineItemWithBoxView, inverseBindingListener);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @BindingAdapter({"descriptionString"})
    @JvmStatic
    public static final void setCurrentValue(XPTwoLineItemWithBoxView xPTwoLineItemWithBoxView, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtilsCompanion(xPTwoLineItemWithBoxView, str);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @BindingAdapter({"currentValue"})
    @JvmStatic
    public static final void setCurrentValue(XPTwoLineItemWithBoxView xPTwoLineItemWithBoxView, Double d) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessageCompanion(xPTwoLineItemWithBoxView, d);
        if (i3 != 0) {
            throw null;
        }
    }

    private final void ColorUtils(double d) {
        IsEnabledMessage(new Object[]{this, Double.valueOf(d)}, -1169668312, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1169668314, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage());
    }

    private final String IsEnabledMessage(Integer p0) {
        return (String) IsEnabledMessage(new Object[]{this, p0}, -1591579373, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1591579377, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage());
    }

    private static final boolean ToggleMessageCompanion(Function1 function1, Object obj) {
        return ((Boolean) IsEnabledMessage(new Object[]{function1, obj}, 1723434389, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), -1723434384, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage())).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public XPTwoLineItemWithBoxView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public XPTwoLineItemWithBoxView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = ToggleMessageCompanion + 123;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ String ColorUtilsCompanion(TextViewTextChangeEvent textViewTextChangeEvent) {
        return (String) IsEnabledMessage(new Object[]{textViewTextChangeEvent}, -1605324101, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1605324101, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage());
    }

    public static /* synthetic */ Unit ColorUtils(Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(th);
        if (i3 != 0) {
            int i4 = 98 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(XPTwoLineItemWithBoxView xPTwoLineItemWithBoxView, TextViewTextChangeEvent textViewTextChangeEvent) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessage = IsEnabledMessage(xPTwoLineItemWithBoxView, textViewTextChangeEvent);
        int i4 = IsEnabledMessageCompanion + 125;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return zIsEnabledMessage;
    }

    public static /* synthetic */ Double ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Double dFlutterError = FlutterError(str);
        if (i3 == 0) {
            int i4 = 70 / 0;
        }
        return dFlutterError;
    }

    public static /* synthetic */ boolean IsEnabledMessage(TextViewTextChangeEvent textViewTextChangeEvent) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtils = ColorUtils(textViewTextChangeEvent);
        int i4 = ToggleMessage + 53;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zColorUtils;
    }

    public static /* synthetic */ boolean FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zBooleanValue = ((Boolean) IsEnabledMessage(new Object[]{function1, obj}, 1723434389, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), -1723434384, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage())).booleanValue();
        int i4 = IsEnabledMessageCompanion + 9;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    public static /* synthetic */ String ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        String strWakelockPlusApiCompanion = WakelockPlusApiCompanion(function1, obj);
        int i4 = IsEnabledMessageCompanion + 97;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return strWakelockPlusApiCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(function1, obj);
        if (i3 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Double IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double dWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
        int i4 = IsEnabledMessageCompanion + 97;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return dWakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(XPTwoLineItemWithBoxView xPTwoLineItemWithBoxView, Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(xPTwoLineItemWithBoxView, d);
        int i4 = ToggleMessage + 83;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

package br.com.xp.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xp.xpviewcomponents.R;
import com.appsamurai.storyly.storylypresenter.cart.sheet.d;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.schedulers.Schedulers;
import java.math.BigDecimal;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\nJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\nJ\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\nJ\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u0016J\u0015\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0014¢\u0006\u0004\b\u001e\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0014¢\u0006\u0004\b\u001f\u0010\u001dJ\u0015\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u0014¢\u0006\u0004\b!\u0010\u001dJ\u0015\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u0014¢\u0006\u0004\b#\u0010\u001dJ\u0015\u0010$\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0014¢\u0006\u0004\b$\u0010\u001dJ\u0015\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0015\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010*R\u0014\u0010\u001a\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010,R\u0014\u0010\u0018\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010.R\u0014\u0010\f\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010.R\u0014\u0010\r\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010,R\"\u0010/\u001a\u00020\u00148\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u0010\u0016\"\u0004\b2\u0010\u001dR\"\u00103\u001a\u00020\u00148\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u00100\u001a\u0004\b4\u0010\u0016\"\u0004\b5\u0010\u001dR\"\u00106\u001a\u00020\u00148\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b6\u00100\u001a\u0004\b7\u0010\u0016\"\u0004\b8\u0010\u001dR\"\u00109\u001a\u00020\u00148\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u00100\u001a\u0004\b:\u0010\u0016\"\u0004\b;\u0010\u001dR\u0016\u0010\u0013\u001a\u00020%8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u0010<R\"\u0010=\u001a\u00020\u00148\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b=\u00100\u001a\u0004\b>\u0010\u0016\"\u0004\b?\u0010\u001dR\u0018\u0010A\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\t\u0010@R\u0014\u0010\u000b\u001a\u00020B8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010C"}, d2 = {"Lbr/com/xp/components/XPAmountView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "ToggleMessage", "()V", "WakelockPlusApiCompanion", "ColorUtils", "IsEnabledMessageCompanion", "Lbr/com/xp/components/SetOnCalculateListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnCalculateListener", "(Lbr/com/xp/components/SetOnCalculateListener;)V", "setValuesOnView", "WakelockPlusApi", "", "IsEnabledMessage", "()D", "", "FlutterError", "()Ljava/lang/Number;", "ColorUtilsCompanion", "value", "setPU", "(D)V", "setMin", "setMax", "selectedQuantity", "setSelectedQuantity", "currentValue", "setValueWithoutCalculate", "setMaximumWithoutCalculate", "", "factor", "setFactor", "(I)V", "Landroid/content/res/TypedArray;", "Landroid/content/res/TypedArray;", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "unitPrice", "D", "getUnitPrice", "setUnitPrice", "minimunValue", "getMinimunValue", "setMinimunValue", "maximunValue", "getMaximunValue", "setMaximunValue", "moneyValue", "getMoneyValue", "setMoneyValue", "I", FirebaseAnalytics.Param.QUANTITY, "getQuantity", "setQuantity", "Lbr/com/xp/components/SetOnCalculateListener;", "Messages_gKt", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPAmountView extends LinearLayout {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final TypedArray IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CompositeDisposable WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ImageView FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ImageView ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private SetOnCalculateListener Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final TextView IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final TextView ColorUtilsCompanion;
    private double maximunValue;
    private double minimunValue;
    private double moneyValue;
    private double quantity;
    private double unitPrice;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~((~i5) | i2);
        int i8 = ~((~i2) | i);
        int i9 = i8 | i7;
        int i10 = i8 | (~((~i) | i2));
        int i11 = i2 + i + i6 + (762724209 * i4) + (1201824936 * i3);
        int i12 = i11 * i11;
        int i13 = ((-126223985) * i2) + 43253760 + (1339426419 * i) + ((-1465650404) * i7) + (1465650404 * i9) + (1414658446 * i10) + ((-1540882432) * i6) + (1302855680 * i4) + (1514143744 * i3) + (1905524736 * i12);
        int i14 = ((i2 * 162561953) - 555857873) + (i * 162559997) + (i7 * 1956) + (i9 * (-1956)) + (i10 * 978) + (i6 * 162560975) + (i4 * 701011807) + (i3 * 237771736) + (i12 * (-223608832));
        return i13 + ((i14 * i14) * 703332352) != 1 ? IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPAmountView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.OnBackPressedDispatcher4, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.IsEnabledMessage = typedArrayObtainStyledAttributes;
        this.WakelockPlusApi = 1;
        this.unitPrice = typedArrayObtainStyledAttributes.getFloat(R.styleable.OnBackPressedDispatcherApi34ImplcreateOnBackAnimationCallback1, 0.0f);
        this.maximunValue = typedArrayObtainStyledAttributes.getInt(R.styleable.OnBackPressedDispatcherApi34Impl, 0);
        this.moneyValue = typedArrayObtainStyledAttributes.getFloat(R.styleable.OnBackPressedDispatcherLifecycleOnBackPressedCancellable, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ((LayoutInflater) systemService).inflate(R.layout.ToggleMessage, (ViewGroup) this, true);
        TextView textView = (TextView) findViewById(R.id.AudioAttributesCompatParcelizer);
        this.ColorUtilsCompanion = textView;
        ImageView imageView = (ImageView) findViewById(R.id.ColorUtilsCompanion);
        this.FlutterError = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.WakelockPlusApi);
        this.ColorUtils = imageView2;
        this.IsEnabledMessageCompanion = (TextView) findViewById(R.id.MediaBrowserCompatApi21Impl);
        textView.setText(StringsKt.replace$default(String.valueOf(this.minimunValue), ".", ",", false, 4, (Object) null));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.XPAmountView$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 85;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                XPAmountView.$r8$lambda$OgxuUISWLRidWvEcJe0LFAAO8Yg(this.ColorUtilsCompanion, view);
                int i4 = IsEnabledMessageCompanion + 85;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.XPAmountView$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 117;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                XPAmountView.$r8$lambda$Ma6ONXd3vcW3SfOaGHntcSR6ftI(this.FlutterError, view);
                int i4 = ColorUtilsCompanion + 59;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        imageView2.setOnTouchListener(new View.OnTouchListener() { // from class: br.com.xp.components.XPAmountView$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int i = 2 % 2;
                int i2 = ColorUtils + 23;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                boolean z$r8$lambda$jvU81oCvsXSyxv8ANrQqVWjDzKg = XPAmountView.$r8$lambda$jvU81oCvsXSyxv8ANrQqVWjDzKg(this.IsEnabledMessage, view, motionEvent);
                int i4 = ColorUtils + 39;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return z$r8$lambda$jvU81oCvsXSyxv8ANrQqVWjDzKg;
                }
                throw null;
            }
        });
        imageView.setOnTouchListener(new View.OnTouchListener() { // from class: br.com.xp.components.XPAmountView$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean zM105$r8$lambda$J77dgKvvt6y0xJIqaWYbxO3pw;
                int i = 2 % 2;
                int i2 = FlutterError + 39;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    zM105$r8$lambda$J77dgKvvt6y0xJIqaWYbxO3pw = XPAmountView.m105$r8$lambda$J77dgKvvt6y0xJIqaWYbxO3pw(this.ColorUtils, view, motionEvent);
                    int i3 = 81 / 0;
                } else {
                    zM105$r8$lambda$J77dgKvvt6y0xJIqaWYbxO3pw = XPAmountView.m105$r8$lambda$J77dgKvvt6y0xJIqaWYbxO3pw(this.ColorUtils, view, motionEvent);
                }
                int i4 = IsEnabledMessage + 11;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return zM105$r8$lambda$J77dgKvvt6y0xJIqaWYbxO3pw;
            }
        });
        textView.clearFocus();
        this.WakelockPlusApiCompanion = new CompositeDisposable();
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        XPAmountView xPAmountView = (XPAmountView) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xPAmountView, "");
            xPAmountView.IsEnabledMessageCompanion();
            return null;
        }
        Intrinsics.checkNotNullParameter(xPAmountView, "");
        xPAmountView.IsEnabledMessageCompanion();
        int i3 = 97 / 0;
        return null;
    }

    private static final void ColorUtils(XPAmountView xPAmountView) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xPAmountView, "");
            xPAmountView.ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(xPAmountView, "");
        xPAmountView.ColorUtils();
        int i3 = Messages_gKt + 65;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final boolean IsEnabledMessageCompanion(XPAmountView xPAmountView, MotionEvent motionEvent) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPAmountView, "");
        if (motionEvent.getAction() == 0) {
            int i4 = Messages_gKt + 37;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            xPAmountView.ToggleMessage();
        } else if (motionEvent.getAction() == 1) {
            int i6 = ToggleMessageCompanion + 85;
            Messages_gKt = i6 % 128;
            int i7 = i6 % 2;
            xPAmountView.WakelockPlusApiCompanion.ColorUtilsCompanion();
            int i8 = ToggleMessageCompanion + 25;
            Messages_gKt = i8 % 128;
            int i9 = i8 % 2;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final boolean IsEnabledMessage(br.com.xp.components.XPAmountView r4, android.view.MotionEvent r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.components.XPAmountView.ToggleMessageCompanion
            int r1 = r1 + 107
            int r2 = r1 % 128
            br.com.xp.components.XPAmountView.Messages_gKt = r2
            int r1 = r1 % r0
            r2 = 1
            java.lang.String r3 = ""
            if (r1 != 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            int r1 = r5.getAction()
            r3 = 72
            int r3 = r3 / 0
            if (r1 != 0) goto L35
            goto L28
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            int r1 = r5.getAction()
            if (r1 != 0) goto L35
        L28:
            r4.WakelockPlusApiCompanion()
            int r4 = br.com.xp.components.XPAmountView.Messages_gKt
            int r4 = r4 + 121
            int r5 = r4 % 128
            br.com.xp.components.XPAmountView.ToggleMessageCompanion = r5
            int r4 = r4 % r0
            goto L40
        L35:
            int r5 = r5.getAction()
            if (r5 != r2) goto L40
            io.reactivex.disposables.CompositeDisposable r4 = r4.WakelockPlusApiCompanion
            r4.ColorUtilsCompanion()
        L40:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.XPAmountView.IsEnabledMessage(br.com.xp.components.XPAmountView, android.view.MotionEvent):boolean");
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        this.WakelockPlusApiCompanion.ColorUtilsCompanion((Disposable) Observable.interval(0L, 100L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.ColorUtilsCompanion()).observeOn(AndroidSchedulers.ColorUtilsCompanion()).subscribeWith(new DisposableObserver<Long>() { // from class: br.com.xp.components.XPAmountView$startIncrementingValue$1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.Observer
            public final /* synthetic */ void onNext(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 109;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                IsEnabledMessageCompanion();
                if (i4 == 0) {
                    throw null;
                }
            }

            private void IsEnabledMessageCompanion() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 19;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    this.ColorUtilsCompanion.ColorUtils();
                    return;
                }
                this.ColorUtilsCompanion.ColorUtils();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable p0) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 5;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                int i5 = IsEnabledMessage + 105;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // io.reactivex.Observer
            public final void onComplete() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 53;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
            }
        }));
        int i2 = ToggleMessageCompanion + 27;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        this.WakelockPlusApiCompanion.ColorUtilsCompanion((Disposable) Observable.interval(0L, 100L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.ColorUtilsCompanion()).observeOn(AndroidSchedulers.ColorUtilsCompanion()).subscribeWith(new DisposableObserver<Long>() { // from class: br.com.xp.components.XPAmountView$startDecrementingValue$1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.Observer
            public final /* synthetic */ void onNext(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 19;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ColorUtilsCompanion();
                int i5 = ColorUtils + 17;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }

            private void ColorUtilsCompanion() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 41;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                int i5 = FlutterError + 93;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable p0) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 25;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                if (i4 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // io.reactivex.Observer
            public final void onComplete() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 63;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
            }
        }));
        int i2 = ToggleMessageCompanion + 23;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        double d = this.quantity;
        double d2 = this.WakelockPlusApi;
        this.quantity = KotlinExtensionsKt.ColorUtils(((d * d2) + 1.0d) / d2, 2);
        this.moneyValue = IsEnabledMessage();
        setValuesOnView();
        SetOnCalculateListener setOnCalculateListener = this.Messages_gKt;
        if (setOnCalculateListener != null) {
            setOnCalculateListener.IsEnabledMessageCompanion(new Pair<>(Double.valueOf(this.quantity), Double.valueOf(this.moneyValue)));
            int i4 = ToggleMessageCompanion + 79;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        double d = this.quantity;
        double d2 = this.WakelockPlusApi;
        this.quantity = KotlinExtensionsKt.FlutterError(((d * d2) - 1.0d) / d2);
        this.moneyValue = IsEnabledMessage();
        setValuesOnView();
        SetOnCalculateListener setOnCalculateListener = this.Messages_gKt;
        if (setOnCalculateListener != null) {
            setOnCalculateListener.IsEnabledMessageCompanion(new Pair<>(Double.valueOf(this.quantity), Double.valueOf(this.moneyValue)));
            int i4 = Messages_gKt + 67;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = Messages_gKt + 61;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setValuesOnView() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 11;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.setText(StringsKt.replace$default(String.valueOf(this.quantity), ".", ",", false, 4, (Object) null));
        this.ColorUtilsCompanion.setText(KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(KotlinExtensionsKt.FlutterError(this.moneyValue))));
        int i4 = ToggleMessageCompanion + 47;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.moneyValue = IsEnabledMessage();
            setValuesOnView();
        } else {
            this.moneyValue = IsEnabledMessage();
            setValuesOnView();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private final double IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        if (KotlinExtensionsKt.ColorUtils(this.quantity) || !(!KotlinExtensionsKt.ColorUtilsCompanion(this.quantity, this.minimunValue))) {
            this.quantity = KotlinExtensionsKt.ColorUtils(this.minimunValue, 2);
        }
        if (KotlinExtensionsKt.IsEnabledMessageCompanion(this.quantity, this.maximunValue) && KotlinExtensionsKt.IsEnabledMessageCompanion(this.maximunValue, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
            int i4 = Messages_gKt + 63;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            this.quantity = KotlinExtensionsKt.ColorUtils(this.maximunValue, 2);
        }
        BigDecimal bigDecimalMultiply = new BigDecimal(String.valueOf(this.quantity)).multiply(new BigDecimal(String.valueOf(this.unitPrice)));
        Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "");
        return bigDecimalMultiply.doubleValue();
    }

    public final Number FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 121;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double dValueOf = Double.valueOf(this.quantity);
        int i4 = ToggleMessageCompanion + 121;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 26 / 0;
        }
        return dValueOf;
    }

    public final void setPU(double value) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            this.unitPrice = value;
            WakelockPlusApi();
            int i3 = 77 / 0;
        } else {
            this.unitPrice = value;
            WakelockPlusApi();
        }
        int i4 = ToggleMessageCompanion + 69;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 27 / 0;
        }
    }

    public final void setMin(double value) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.minimunValue = KotlinExtensionsKt.ColorUtils(value, 2);
        WakelockPlusApi();
        int i4 = ToggleMessageCompanion + 97;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setMax(double value) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.maximunValue = KotlinExtensionsKt.FlutterError(value);
            WakelockPlusApi();
            int i3 = 7 / 0;
        } else {
            this.maximunValue = KotlinExtensionsKt.FlutterError(value);
            WakelockPlusApi();
        }
        int i4 = ToggleMessageCompanion + 89;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setSelectedQuantity(double selectedQuantity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 25;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            this.quantity = selectedQuantity;
            WakelockPlusApi();
            int i3 = 52 / 0;
        } else {
            this.quantity = selectedQuantity;
            WakelockPlusApi();
        }
        int i4 = Messages_gKt + 101;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setFactor(int factor) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 41;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApi = factor;
        WakelockPlusApi();
        int i4 = Messages_gKt + 33;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        XPAmountView xPAmountView = (XPAmountView) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 87;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(xPAmountView);
            Callback.onClick_exit();
            int i4 = Messages_gKt + 57;
            ToggleMessageCompanion = i4 % 128;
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

    public final void setValueWithoutCalculate(double currentValue) {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 73;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.moneyValue = currentValue;
        int i5 = i2 + 79;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setUnitPrice(double d) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 27;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        this.unitPrice = d;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 17;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 21 / 0;
        }
    }

    public final void setQuantity(double d) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 73;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        this.quantity = d;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 19;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setOnCalculateListener(SetOnCalculateListener listener) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(listener, "");
        this.Messages_gKt = listener;
        int i4 = Messages_gKt + 105;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setMoneyValue(double d) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 109;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        this.moneyValue = d;
        int i5 = i3 + 83;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setMinimunValue(double d) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        this.minimunValue = d;
        int i5 = i3 + 123;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setMaximunValue(double d) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        this.maximunValue = d;
        if (i4 != 0) {
            int i5 = 17 / 0;
        }
        int i6 = i3 + 23;
        Messages_gKt = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setMaximumWithoutCalculate(double value) {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 33;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.maximunValue = value;
        int i5 = i2 + 55;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final double ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 43;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        double d = this.moneyValue;
        int i5 = i3 + 73;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getUnitPrice() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        double d = this.unitPrice;
        if (i4 == 0) {
            int i5 = 80 / 0;
        }
        int i6 = i3 + 13;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getQuantity() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        double d = this.quantity;
        if (i4 == 0) {
            int i5 = 51 / 0;
        }
        int i6 = i3 + 17;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final double getMoneyValue() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.moneyValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getMinimunValue() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 83;
        Messages_gKt = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        double d = this.minimunValue;
        int i4 = i2 + 101;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final double getMaximunValue() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 103;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.maximunValue;
        int i5 = i2 + 17;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    private static /* synthetic */ void ColorUtilsCompanion(XPAmountView xPAmountView, View view) {
        int iColorUtils = d.g.ColorUtils();
        int iColorUtils2 = d.g.ColorUtils();
        ColorUtilsCompanion(-1215985165, 1215985165, d.g.ColorUtils(), d.g.ColorUtils(), iColorUtils, iColorUtils2, new Object[]{xPAmountView, view});
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ColorUtils(XPAmountView xPAmountView, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 3;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                int iColorUtils = d.g.ColorUtils();
                int iColorUtils2 = d.g.ColorUtils();
                ColorUtilsCompanion(-619622241, 619622242, d.g.ColorUtils(), d.g.ColorUtils(), iColorUtils, iColorUtils2, new Object[]{xPAmountView});
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iColorUtils3 = d.g.ColorUtils();
            int iColorUtils4 = d.g.ColorUtils();
            ColorUtilsCompanion(-619622241, 619622242, d.g.ColorUtils(), d.g.ColorUtils(), iColorUtils3, iColorUtils4, new Object[]{xPAmountView});
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 21;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static final void IsEnabledMessageCompanion(XPAmountView xPAmountView) {
        int iColorUtils = d.g.ColorUtils();
        int iColorUtils2 = d.g.ColorUtils();
        ColorUtilsCompanion(-619622241, 619622242, d.g.ColorUtils(), d.g.ColorUtils(), iColorUtils, iColorUtils2, new Object[]{xPAmountView});
    }

    public static /* synthetic */ boolean $r8$lambda$jvU81oCvsXSyxv8ANrQqVWjDzKg(XPAmountView xPAmountView, View view, MotionEvent motionEvent) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(xPAmountView, motionEvent);
        if (i3 == 0) {
            int i4 = 79 / 0;
        }
        int i5 = ToggleMessageCompanion + 103;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return zIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$OgxuUISWLRidWvEcJe0LFAAO8Yg(XPAmountView xPAmountView, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 87;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(xPAmountView, view);
        int i4 = ToggleMessageCompanion + 95;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$Ma6ONXd3vcW3SfOaGHntcSR6ftI(XPAmountView xPAmountView, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 73;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int iColorUtils = d.g.ColorUtils();
            int iColorUtils2 = d.g.ColorUtils();
            ColorUtilsCompanion(-1215985165, 1215985165, d.g.ColorUtils(), d.g.ColorUtils(), iColorUtils, iColorUtils2, new Object[]{xPAmountView, view});
            return;
        }
        int iColorUtils3 = d.g.ColorUtils();
        int iColorUtils4 = d.g.ColorUtils();
        ColorUtilsCompanion(-1215985165, 1215985165, d.g.ColorUtils(), d.g.ColorUtils(), iColorUtils3, iColorUtils4, new Object[]{xPAmountView, view});
        int i3 = 36 / 0;
    }

    /* JADX INFO: renamed from: $r8$lambda$J77dgKvvt6y-0xJ-IqaWYbxO3pw, reason: not valid java name */
    public static /* synthetic */ boolean m105$r8$lambda$J77dgKvvt6y0xJIqaWYbxO3pw(XPAmountView xPAmountView, View view, MotionEvent motionEvent) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessage = IsEnabledMessage(xPAmountView, motionEvent);
        int i4 = Messages_gKt + 25;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return zIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

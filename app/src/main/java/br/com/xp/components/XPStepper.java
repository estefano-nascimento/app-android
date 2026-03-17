package br.com.xp.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.databinding.BindingAdapter;
import androidx.databinding.InverseBindingListener;
import br.com.topaz.g0.f;
import br.com.xp.components.XPStepper;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xp.shared.extensions.TypedArrayExtensionsKt;
import br.com.xp.xpviewcomponents.R;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.jakewharton.rxbinding2.widget.RxTextView;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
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

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 %2\u00020\u0001:\u0001%B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\nJ\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\nJ\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\nJ\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0014\u0010\u0018J\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\f\u0010\u0013J\u000f\u0010\u0019\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0019\u0010\nR\u0016\u0010\f\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u0016\u0010\u0014\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR\u0016\u0010\u0016\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001aR\u0016\u0010\r\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010\t\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001eR\u0014\u0010\u0015\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001eR\u0014\u0010\u000f\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010 R\u0014\u0010\u000b\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\"R\u0014\u0010\u000e\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\"R\u0014\u0010\u001c\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010$"}, d2 = {"Lbr/com/xp/components/XPStepper;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "WakelockPlusApi", "()V", "ToggleMessage", "IsEnabledMessage", "IsEnabledMessageCompanion", "WakelockPlusApiCompanion", "Messages_gKt", "", "p0", "ColorUtils", "(D)V", "FlutterError", "ToggleMessageCompanion", "ColorUtilsCompanion", "", "(Ljava/lang/String;)V", "onDetachedFromWindow", "D", "Ljava/lang/Double;", "WakelockPlusApiCodec", "", "I", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "Landroid/widget/EditText;", "Landroid/widget/EditText;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPStepper extends ConstraintLayout {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private double IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CompositeDisposable Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final EditText WakelockPlusApiCodec;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private double FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private Double ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private double ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final ImageView WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private double IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final ImageView ToggleMessage;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = i | i4;
        int i8 = ~i6;
        int i9 = i7 | i8;
        int i10 = ~(i8 | i);
        int i11 = (~i7) | i10;
        int i12 = i10 | (~((~i) | (~i4)));
        int i13 = i + i4 + i5 + (1699743442 * i2) + (2071835342 * i3);
        int i14 = i13 * i13;
        int i15 = ((i * (-557635572)) - 1375207424) + ((-557635572) * i4) + (i9 * (-2106796043)) + (2106796043 * i11) + ((-2106796043) * i12) + (1630535680 * i5) + ((-648019968) * i2) + ((-1801453568) * i3) + (1296564224 * i14);
        int i16 = ((i * (-355764420)) - 259725689) + (i4 * (-355764420)) + (i9 * 521) + (i11 * AppToAppConstants.ERROR_CARD_IDV_NOT_SUPPORTED) + (i12 * 521) + (i5 * (-355763899)) + (i2 * 2119243930) + (i3 * (-943812730)) + (i14 * (-597164032));
        int i17 = i15 + (i16 * i16 * 58195968);
        return i17 != 1 ? i17 != 2 ? i17 != 3 ? i17 != 4 ? i17 != 5 ? FlutterError(objArr) : WakelockPlusApiCompanion(objArr) : ColorUtils(objArr) : IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr);
    }

    public static final /* synthetic */ double access$getCurrentValue$p(XPStepper xPStepper) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 67;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        double d = xPStepper.IsEnabledMessage;
        int i5 = i3 + 77;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public static final /* synthetic */ void access$setCurrentValue$p(XPStepper xPStepper, double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 47;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        xPStepper.IsEnabledMessage = d;
        int i5 = i3 + 35;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
    }

    public static final /* synthetic */ void access$setMaximumValue$p(XPStepper xPStepper, Double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 89;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        xPStepper.ColorUtils = d;
        int i5 = i2 + 121;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void access$setMinimumValue$p(XPStepper xPStepper, double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        xPStepper.ColorUtilsCompanion = d;
        if (i3 == 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void access$setStepValue$p(XPStepper xPStepper, double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        xPStepper.IsEnabledMessageCompanion = d;
        int i5 = i2 + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
    }

    public static final /* synthetic */ void access$setText(XPStepper xPStepper, double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        xPStepper.IsEnabledMessage(d);
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPStepper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.Messages_gKt = new CompositeDisposable();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.getResultCode, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.IsEnabledMessage = TypedArrayExtensionsKt.ColorUtils(typedArrayObtainStyledAttributes, R.styleable.ActivityResultCompanionCREATOR1, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        this.ColorUtils = Double.valueOf(TypedArrayExtensionsKt.ColorUtils(typedArrayObtainStyledAttributes, R.styleable.ActivityResultCompanionCREATOR1, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
        this.ColorUtilsCompanion = TypedArrayExtensionsKt.ColorUtils(typedArrayObtainStyledAttributes, R.styleable.ActivityResultCompanionCREATOR1, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        this.IsEnabledMessageCompanion = TypedArrayExtensionsKt.ColorUtils(typedArrayObtainStyledAttributes, R.styleable.ActivityResultCompanionCREATOR1, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        this.WakelockPlusApi = typedArrayObtainStyledAttributes.getInteger(R.styleable.ActivityResultCallback, 0);
        this.ToggleMessageCompanion = typedArrayObtainStyledAttributes.getInteger(R.styleable.ActivityResultCallerKtExternalSyntheticLambda1, -1);
        if (Intrinsics.areEqual(this.ColorUtils, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
            this.ColorUtils = null;
            int i = WakelockPlusApiCompanioncodec2 + 67;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
            int i2 = i % 2;
            int i3 = 2 % 2;
        }
        typedArrayObtainStyledAttributes.recycle();
        ContextExtensionKt.FlutterError(context, R.layout.IEngagementSignalsCallbackStubProxy, this, true);
        ImageView imageView = (ImageView) findViewById(R.id.ICustomTabsServiceStubProxy);
        this.ToggleMessage = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.ICustomTabsService_Parcel);
        this.WakelockPlusApiCompanion = imageView2;
        this.WakelockPlusApiCodec = (EditText) findViewById(R.id.CoroutineDebuggingKt);
        double d = this.IsEnabledMessage;
        this.FlutterError = d;
        IsEnabledMessage(d);
        ColorUtilsCompanion(89403875, f.ColorUtils(), new Object[]{this}, f.ColorUtils(), -89403874, f.ColorUtils(), f.ColorUtils());
        ColorUtilsCompanion(-2035267159, f.ColorUtils(), new Object[]{this}, f.ColorUtils(), 2035267163, f.ColorUtils(), f.ColorUtils());
        imageView.setHapticFeedbackEnabled(true);
        imageView2.setHapticFeedbackEnabled(true);
        int i4 = WakelockPlusApiCompanioncodec2 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        XPStepper xPStepper = (XPStepper) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 3;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        xPStepper.ToggleMessage();
        xPStepper.WakelockPlusApiCompanion();
        xPStepper.IsEnabledMessageCompanion();
        xPStepper.IsEnabledMessage();
        int i4 = WakelockPlusApiCompanioncodec2 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = this.Messages_gKt;
        Observable<CharSequence> observableDebounce = RxTextView.IsEnabledMessageCompanion(this.WakelockPlusApiCodec).debounce(800L, TimeUnit.MILLISECONDS);
        final Function1 function1 = new Function1() { // from class: br.com.xp.components.XPStepper$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 5;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                boolean zM120$r8$lambda$dBGUexykM2z5zWZeJYNcEDn3qc = XPStepper.m120$r8$lambda$dBGUexykM2z5zWZeJYNcEDn3qc((CharSequence) obj);
                if (i4 != 0) {
                    return Boolean.valueOf(zM120$r8$lambda$dBGUexykM2z5zWZeJYNcEDn3qc);
                }
                Boolean.valueOf(zM120$r8$lambda$dBGUexykM2z5zWZeJYNcEDn3qc);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Observable<CharSequence> observableFilter = observableDebounce.filter(new Predicate() { // from class: br.com.xp.components.XPStepper$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 117;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                boolean zM115$r8$lambda$1knaiS9PhLri9uSMCPxAYmP08 = XPStepper.m115$r8$lambda$1knaiS9PhLri9uSMCPxAYmP08(function1, obj);
                int i5 = IsEnabledMessageCompanion + 27;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return zM115$r8$lambda$1knaiS9PhLri9uSMCPxAYmP08;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.components.XPStepper$$ExternalSyntheticLambda10
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 23;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                String strM116$r8$lambda$4GRYRqZdPNBe0E8XfRRZ287WLY = XPStepper.m116$r8$lambda$4GRYRqZdPNBe0E8XfRRZ287WLY((CharSequence) obj);
                int i5 = IsEnabledMessageCompanion + 39;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return strM116$r8$lambda$4GRYRqZdPNBe0E8XfRRZ287WLY;
            }
        };
        Observable<R> map = observableFilter.map(new Function() { // from class: br.com.xp.components.XPStepper$$ExternalSyntheticLambda11
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 93;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                String str$r8$lambda$WyA66AiCd7yCWgedL9m8fv6Wgag = XPStepper.$r8$lambda$WyA66AiCd7yCWgedL9m8fv6Wgag(function12, obj);
                int i5 = IsEnabledMessage + 73;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return str$r8$lambda$WyA66AiCd7yCWgedL9m8fv6Wgag;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xp.components.XPStepper$$ExternalSyntheticLambda12
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 33;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolValueOf = Boolean.valueOf(XPStepper.m117$r8$lambda$5Nf8b8jJMxfnSACC4k042HGorY(this.FlutterError, (String) obj));
                int i5 = ColorUtilsCompanion + 65;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return boolValueOf;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Observable observableObserveOn = map.filter(new Predicate() { // from class: br.com.xp.components.XPStepper$$ExternalSyntheticLambda13
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 33;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                boolean z$r8$lambda$X2Mi5us4NB8gA6cm2PuBVrGsHes = XPStepper.$r8$lambda$X2Mi5us4NB8gA6cm2PuBVrGsHes(function13, obj);
                int i5 = IsEnabledMessage + 39;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return z$r8$lambda$X2Mi5us4NB8gA6cm2PuBVrGsHes;
            }
        }).subscribeOn(Schedulers.ColorUtilsCompanion()).observeOn(AndroidSchedulers.ColorUtilsCompanion());
        final Function1 function14 = new Function1() { // from class: br.com.xp.components.XPStepper$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 107;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$AC4wmaSfJZYebfc_HcO84ysJ0B4 = XPStepper.$r8$lambda$AC4wmaSfJZYebfc_HcO84ysJ0B4(this.IsEnabledMessage, (String) obj);
                int i5 = ColorUtils + 57;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit$r8$lambda$AC4wmaSfJZYebfc_HcO84ysJ0B4;
                }
                throw null;
            }
        };
        Consumer consumer = new Consumer() { // from class: br.com.xp.components.XPStepper$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 19;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                XPStepper.m119$r8$lambda$aWYDULHYHjwg4UCVV7eipTS3ts(function14, obj);
                int i5 = IsEnabledMessage + 23;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function15 = new Function1() { // from class: br.com.xp.components.XPStepper$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 37;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$Gi2nrr834VLXLhUqb2mDSfIJFrw = XPStepper.$r8$lambda$Gi2nrr834VLXLhUqb2mDSfIJFrw((Throwable) obj);
                if (i4 == 0) {
                    int i5 = 95 / 0;
                }
                int i6 = ColorUtils + 93;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return unit$r8$lambda$Gi2nrr834VLXLhUqb2mDSfIJFrw;
            }
        };
        compositeDisposable.ColorUtilsCompanion(observableObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xp.components.XPStepper$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 1;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                XPStepper.$r8$lambda$jK6APlSzMwgafpXK2vl64AkUi_M(function15, obj);
                if (i4 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final boolean FlutterError(CharSequence charSequence) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(charSequence, "");
        if (charSequence.length() <= 0) {
            return false;
        }
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 89;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 75;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    private static final boolean IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 107;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 69;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 33 / 0;
        }
        return zBooleanValue;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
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

    private static final String IsEnabledMessage(CharSequence charSequence) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 55;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(charSequence, "");
        String string = charSequence.toString();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 47;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    private static final boolean ColorUtils(XPStepper xPStepper, String str) {
        boolean z;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPStepper, "");
        Intrinsics.checkNotNullParameter(str, "");
        if (xPStepper.IsEnabledMessage == Double.parseDouble(str)) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        int i4 = WakelockPlusApiCompanioncodec2 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return z2;
    }

    private static final boolean FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanioncodec2 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(XPStepper xPStepper, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPStepper, "");
        Intrinsics.checkNotNull(str);
        xPStepper.FlutterError(String.valueOf(Double.parseDouble(str)));
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 29;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit IsEnabledMessage(Throwable th) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 83;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            th.printStackTrace();
            unit = Unit.INSTANCE;
            int i3 = 29 / 0;
        } else {
            th.printStackTrace();
            unit = Unit.INSTANCE;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        this.WakelockPlusApiCodec.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: br.com.xp.components.XPStepper$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 121;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    XPStepper.m118$r8$lambda$MlFi8kT8hLubZytIWDGQ3rR5J8(this.ColorUtilsCompanion, textView, i2, keyEvent);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                boolean zM118$r8$lambda$MlFi8kT8hLubZytIWDGQ3rR5J8 = XPStepper.m118$r8$lambda$MlFi8kT8hLubZytIWDGQ3rR5J8(this.ColorUtilsCompanion, textView, i2, keyEvent);
                int i5 = IsEnabledMessageCompanion + 31;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return zM118$r8$lambda$MlFi8kT8hLubZytIWDGQ3rR5J8;
            }
        });
        int i2 = WakelockPlusApiCompanioncodec2 + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final boolean ColorUtilsCompanion(br.com.xp.components.XPStepper r4, android.widget.TextView r5, int r6, android.view.KeyEvent r7) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            r1 = 3
            r2 = 0
            if (r6 == r1) goto L74
            r1 = 6
            if (r6 == r1) goto L74
            if (r7 == 0) goto L33
            int r1 = r7.getAction()
            if (r1 != 0) goto L33
            int r1 = br.com.xp.components.XPStepper.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 107
            int r3 = r1 % 128
            br.com.xp.components.XPStepper.WakelockPlusApiCompanionExternalSyntheticLambda1 = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L2b
            int r1 = r7.getKeyCode()
            r3 = 33
            if (r1 == r3) goto L74
            goto L33
        L2b:
            int r1 = r7.getKeyCode()
            r3 = 66
            if (r1 == r3) goto L74
        L33:
            r7 = 5
            if (r6 != r7) goto Laa
            int r6 = br.com.xp.components.XPStepper.WakelockPlusApiCompanioncodec2
            int r6 = r6 + 41
            int r7 = r6 % 128
            br.com.xp.components.XPStepper.WakelockPlusApiCompanionExternalSyntheticLambda1 = r7
            int r6 = r6 % r0
            if (r6 == 0) goto L5a
            java.lang.CharSequence r5 = r5.getText()
            java.lang.String r5 = r5.toString()
            r4.FlutterError(r5)
            android.widget.EditText r4 = r4.WakelockPlusApiCodec
            android.text.Editable r5 = r4.getText()
            int r5 = r5.length()
            r4.setSelection(r5)
            goto Laa
        L5a:
            java.lang.CharSequence r5 = r5.getText()
            java.lang.String r5 = r5.toString()
            r4.FlutterError(r5)
            android.widget.EditText r4 = r4.WakelockPlusApiCodec
            android.text.Editable r5 = r4.getText()
            int r5 = r5.length()
            r4.setSelection(r5)
            r4 = 0
            throw r4
        L74:
            if (r7 == 0) goto L92
            int r6 = br.com.xp.components.XPStepper.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r6 = r6 + 73
            int r1 = r6 % 128
            br.com.xp.components.XPStepper.WakelockPlusApiCompanioncodec2 = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L8b
            boolean r6 = r7.isShiftPressed()
            r7 = 15
            int r7 = r7 / r2
            if (r6 != 0) goto Laa
            goto L92
        L8b:
            boolean r6 = r7.isShiftPressed()
            r7 = 1
            if (r6 == r7) goto Laa
        L92:
            java.lang.CharSequence r5 = r5.getText()
            java.lang.String r5 = r5.toString()
            r4.FlutterError(r5)
            int r4 = br.com.xp.components.XPStepper.WakelockPlusApiCompanioncodec2
            int r4 = r4 + 63
            int r5 = r4 % 128
            br.com.xp.components.XPStepper.WakelockPlusApiCompanionExternalSyntheticLambda1 = r5
            int r4 = r4 % r0
            if (r4 != 0) goto Laa
            r4 = 4
            int r4 = r4 % r0
        Laa:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.XPStepper.ColorUtilsCompanion(br.com.xp.components.XPStepper, android.widget.TextView, int, android.view.KeyEvent):boolean");
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        this.ToggleMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.XPStepper$$ExternalSyntheticLambda6
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 43;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    XPStepper.$r8$lambda$_SgoX5Tg1xxHR8y1sTF_SiOQZu4(this.ColorUtils, view);
                    throw null;
                }
                XPStepper.$r8$lambda$_SgoX5Tg1xxHR8y1sTF_SiOQZu4(this.ColorUtils, view);
                int i4 = FlutterError + 15;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
            }
        });
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 25;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void FlutterError(XPStepper xPStepper, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPStepper, "");
        double d = xPStepper.IsEnabledMessage;
        double d2 = xPStepper.IsEnabledMessageCompanion;
        double d3 = xPStepper.ColorUtilsCompanion;
        double d4 = d - d2;
        if (d4 < d3) {
            xPStepper.IsEnabledMessage = d3;
            int i4 = WakelockPlusApiCompanioncodec2 + 45;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
        } else {
            xPStepper.IsEnabledMessage = d4;
        }
        xPStepper.IsEnabledMessage(xPStepper.IsEnabledMessage);
        xPStepper.FlutterError();
        xPStepper.callOnClick();
        view.performHapticFeedback(0);
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        this.WakelockPlusApiCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.XPStepper$$ExternalSyntheticLambda7
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 121;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                XPStepper.$r8$lambda$VyTbmzvpaHnbpGJOLnuSWlFJJXY(this.IsEnabledMessageCompanion, view);
                if (i4 != 0) {
                    int i5 = 97 / 0;
                }
            }
        });
        int i2 = WakelockPlusApiCompanioncodec2 + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023 A[PHI: r1
      0x0023: PHI (r1v5 java.lang.Double) = (r1v4 java.lang.Double), (r1v11 java.lang.Double) binds: [B:8:0x0021, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessage(br.com.xp.components.XPStepper r11, android.view.View r12) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.components.XPStepper.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xp.components.XPStepper.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            java.lang.Double r1 = r11.ColorUtils
            r3 = 29
            int r3 = r3 / r2
            if (r1 == 0) goto L55
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            java.lang.Double r1 = r11.ColorUtils
            if (r1 == 0) goto L55
        L23:
            int r3 = br.com.xp.components.XPStepper.WakelockPlusApiCompanioncodec2
            int r3 = r3 + 111
            int r4 = r3 % 128
            br.com.xp.components.XPStepper.WakelockPlusApiCompanionExternalSyntheticLambda1 = r4
            int r3 = r3 % r0
            java.lang.Number r1 = (java.lang.Number) r1
            double r3 = r1.doubleValue()
            double r5 = r11.IsEnabledMessage
            double r7 = r11.IsEnabledMessageCompanion
            double r9 = r5 - r7
            int r1 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r1 <= 0) goto L51
            int r1 = br.com.xp.components.XPStepper.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + 119
            int r5 = r1 % 128
            br.com.xp.components.XPStepper.WakelockPlusApiCompanioncodec2 = r5
            int r1 = r1 % r0
            if (r1 != 0) goto L4a
            r11.IsEnabledMessage = r3
            goto L5c
        L4a:
            r11.IsEnabledMessage = r3
            r11 = 0
            r11.hashCode()
            throw r11
        L51:
            double r5 = r5 + r7
            r11.IsEnabledMessage = r5
            goto L5c
        L55:
            double r0 = r11.IsEnabledMessage
            double r3 = r11.IsEnabledMessageCompanion
            double r0 = r0 + r3
            r11.IsEnabledMessage = r0
        L5c:
            double r0 = r11.IsEnabledMessage
            r11.IsEnabledMessage(r0)
            r11.ToggleMessageCompanion()
            r11.callOnClick()
            r12.performHapticFeedback(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.XPStepper.IsEnabledMessage(br.com.xp.components.XPStepper, android.view.View):void");
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        int i;
        XPStepper xPStepper = (XPStepper) objArr[0];
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanioncodec2;
        int i4 = i3 + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0 ? (i = xPStepper.ToggleMessageCompanion) == -3 : (i = xPStepper.ToggleMessageCompanion) == 58) {
            xPStepper.WakelockPlusApiCodec.setInputType(8194);
            return null;
        }
        int i5 = i3 + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 != 0 ? i == -2 : i == 81) {
            xPStepper.WakelockPlusApiCodec.setInputType(2);
            return null;
        }
        xPStepper.WakelockPlusApiCodec.setInputType(0);
        return null;
    }

    private final void ColorUtils(double p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (p0 <= this.ColorUtilsCompanion) {
            ColorUtilsCompanion(-1006174644, f.ColorUtils(), new Object[]{this}, f.ColorUtils(), 1006174644, f.ColorUtils(), f.ColorUtils());
            return;
        }
        Double d = this.ColorUtils;
        if (d != null) {
            int i4 = i2 + 51;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            if (i4 % 2 == 0) {
                d.doubleValue();
                obj.hashCode();
                throw null;
            }
            if (p0 >= d.doubleValue()) {
                int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 65;
                WakelockPlusApiCompanioncodec2 = i5 % 128;
                if (i5 % 2 == 0) {
                    ColorUtilsCompanion();
                    return;
                } else {
                    ColorUtilsCompanion();
                    throw null;
                }
            }
        }
        this.IsEnabledMessage = p0;
        IsEnabledMessage(p0);
        FlutterError();
        ToggleMessageCompanion();
        callOnClick();
    }

    private final void FlutterError() {
        int i = 2 % 2;
        this.WakelockPlusApiCompanion.setClickable(true);
        this.WakelockPlusApiCompanion.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable._BOUNDARY));
        if (this.IsEnabledMessage <= this.ColorUtilsCompanion) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 113;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            (i2 % 2 != 0 ? this.ToggleMessage : this.ToggleMessage).setClickable(false);
            this.ToggleMessage.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.ICustomTabsCallback));
            return;
        }
        this.ToggleMessage.setClickable(true);
        this.ToggleMessage.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable._CREATION));
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 61;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        this.ToggleMessage.setClickable(true);
        this.ToggleMessage.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable._CREATION));
        Double d = this.ColorUtils;
        if (d != null) {
            if (this.IsEnabledMessage >= d.doubleValue()) {
                int i2 = WakelockPlusApiCompanioncodec2 + 1;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
                int i3 = i2 % 2;
                this.WakelockPlusApiCompanion.setClickable(false);
                this.WakelockPlusApiCompanion.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.ICustomTabsCallbackDefault));
                return;
            }
            this.WakelockPlusApiCompanion.setClickable(true);
            this.WakelockPlusApiCompanion.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable._BOUNDARY));
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 61;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        XPStepper xPStepper = (XPStepper) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 79;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        double d = xPStepper.ColorUtilsCompanion;
        xPStepper.IsEnabledMessage = d;
        xPStepper.IsEnabledMessage(d);
        xPStepper.FlutterError();
        xPStepper.callOnClick();
        int i4 = WakelockPlusApiCompanioncodec2 + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.ColorUtils;
        if (d != null) {
            this.IsEnabledMessage = d.doubleValue();
            Double d2 = this.ColorUtils;
            Intrinsics.checkNotNull(d2);
            IsEnabledMessage(d2.doubleValue());
            ToggleMessageCompanion();
            callOnClick();
        }
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 89;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void FlutterError(java.lang.String r8) {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.components.XPStepper.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + 67
            int r2 = r1 % 128
            br.com.xp.components.XPStepper.WakelockPlusApiCompanioncodec2 = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L59
            r1 = r8
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 != 0) goto L1b
            double r3 = r7.ColorUtilsCompanion
            goto L1f
        L1b:
            double r3 = java.lang.Double.parseDouble(r8)
        L1f:
            double r5 = r7.ColorUtilsCompanion
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 >= 0) goto L35
            int r8 = br.com.xp.components.XPStepper.WakelockPlusApiCompanioncodec2
            int r8 = r8 + 37
            int r1 = r8 % 128
            br.com.xp.components.XPStepper.WakelockPlusApiCompanionExternalSyntheticLambda1 = r1
            int r8 = r8 % r0
            if (r8 == 0) goto L31
            goto L55
        L31:
            r2.hashCode()
            throw r2
        L35:
            java.lang.Double r8 = r7.ColorUtils
            if (r8 == 0) goto L4e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            double r0 = r8.doubleValue()
            int r8 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r8 <= 0) goto L4e
            java.lang.Double r8 = r7.ColorUtils
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            double r5 = r8.doubleValue()
            goto L55
        L4e:
            double r0 = r7.IsEnabledMessageCompanion
            double r3 = r3 / r0
            int r8 = (int) r3
            double r2 = (double) r8
            double r5 = r0 * r2
        L55:
            r7.ColorUtils(r5)
            return
        L59:
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            r8.length()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.XPStepper.FlutterError(java.lang.String):void");
    }

    private final void IsEnabledMessage(double p0) {
        int i = 2 % 2;
        double dColorUtils = KotlinExtensionsKt.ColorUtils(p0, 1);
        if (this.WakelockPlusApi == 0) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 93;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            if (i2 % 2 != 0) {
                this.WakelockPlusApiCodec.setText(String.valueOf((int) dColorUtils));
                throw null;
            }
            this.WakelockPlusApiCodec.setText(String.valueOf((int) dColorUtils));
        } else {
            this.WakelockPlusApiCodec.setText(String.valueOf(dColorUtils));
            int i3 = WakelockPlusApiCompanioncodec2 + 99;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
            int i4 = i3 % 2;
        }
        this.WakelockPlusApiCodec.post(new Runnable() { // from class: br.com.xp.components.XPStepper$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // java.lang.Runnable
            public final void run() {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 59;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                XPStepper.m121$r8$lambda$mCKKxgKB3QChAoFu5ojgBUUaIs(this.IsEnabledMessageCompanion);
                int i8 = ColorUtilsCompanion + 5;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
            }
        });
    }

    private static final void IsEnabledMessage(XPStepper xPStepper) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 101;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPStepper, "");
        EditText editText = xPStepper.WakelockPlusApiCodec;
        editText.setSelection(editText.getText().length());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 117;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 60 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        XPStepper xPStepper = (XPStepper) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 95;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        xPStepper.Messages_gKt.ColorUtilsCompanion();
        super.onDetachedFromWindow();
        int i4 = WakelockPlusApiCompanioncodec2 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ!\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\f\u0010\nJ!\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\r\u0010\nJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xp/components/XPStepper$Companion;", "", "<init>", "()V", "Lbr/com/xp/components/XPStepper;", "p0", "", "p1", "", "IsEnabledMessage", "(Lbr/com/xp/components/XPStepper;Ljava/lang/Double;)V", "ColorUtilsCompanion", "FlutterError", "IsEnabledMessageCompanion", "Landroidx/databinding/InverseBindingListener;", "ColorUtils", "(Lbr/com/xp/components/XPStepper;Landroidx/databinding/InverseBindingListener;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @BindingAdapter({"stepValue"})
        @JvmStatic
        public static void IsEnabledMessage(XPStepper p0, Double p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 65;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int i4 = FlutterError + 37;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    XPStepper.access$setStepValue$p(p0, p1.doubleValue());
                } else {
                    XPStepper.access$setStepValue$p(p0, p1.doubleValue());
                    int i5 = 48 / 0;
                }
            }
        }

        @BindingAdapter({"maximumValue"})
        @JvmStatic
        public static void ColorUtilsCompanion(XPStepper p0, Double p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int i2 = IsEnabledMessageCompanion + 51;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                XPStepper.access$setMaximumValue$p(p0, p1);
                int i4 = FlutterError + 73;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        }

        @BindingAdapter({"minimumValue"})
        @JvmStatic
        public static void FlutterError(XPStepper p0, Double p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 45;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                XPStepper.access$setMinimumValue$p(p0, p1.doubleValue());
                int i3 = IsEnabledMessageCompanion + 85;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
            }
        }

        @BindingAdapter({"currentValue"})
        @JvmStatic
        public static void IsEnabledMessageCompanion(XPStepper p0, Double p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 15;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                XPStepper.access$setCurrentValue$p(p0, p1.doubleValue());
                XPStepper.access$setText(p0, XPStepper.access$getCurrentValue$p(p0));
            }
            int i4 = FlutterError + 7;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        @BindingAdapter({"currentValueAttrChanged"})
        @JvmStatic
        public static void ColorUtils(XPStepper p0, final InverseBindingListener p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 67;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 == null) {
                return;
            }
            p0.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.XPStepper$Companion$$ExternalSyntheticLambda0
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 35;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    XPStepper.Companion.m122$r8$lambda$6MyJ7Iqnn00wi2wq4xWeSRaT3I(p1, view);
                    int i7 = IsEnabledMessage + 23;
                    IsEnabledMessageCompanion = i7 % 128;
                    if (i7 % 2 == 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
            int i4 = IsEnabledMessageCompanion + 69;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }

        private static final void ColorUtils(InverseBindingListener inverseBindingListener) {
            int i = 2 % 2;
            int i2 = FlutterError + 125;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            inverseBindingListener.onChange();
            int i4 = IsEnabledMessageCompanion + 17;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 78 / 0;
            }
        }

        private static /* synthetic */ void ColorUtils(InverseBindingListener inverseBindingListener, View view) {
            int i = 2 % 2;
            int i2 = FlutterError + 69;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                ColorUtils(inverseBindingListener);
                Callback.onClick_exit();
                int i4 = FlutterError + 1;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: $r8$lambda$6MyJ7Iqnn0-0wi2wq4xWeSRaT3I, reason: not valid java name */
        public static /* synthetic */ void m122$r8$lambda$6MyJ7Iqnn00wi2wq4xWeSRaT3I(InverseBindingListener inverseBindingListener, View view) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 7;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            ColorUtils(inverseBindingListener, view);
            int i4 = IsEnabledMessageCompanion + 93;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        XPStepper xPStepper = (XPStepper) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 41;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessage(xPStepper, view);
                throw null;
            }
            IsEnabledMessage(xPStepper, view);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanioncodec2 + 33;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } finally {
            Callback.onClick_exit();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        ColorUtilsCompanion(964711048, f.ColorUtils(), new Object[]{this}, f.ColorUtils(), -964711046, f.ColorUtils(), f.ColorUtils());
    }

    private static final String ColorUtilsCompanion(Function1 function1, Object obj) {
        return (String) ColorUtilsCompanion(2110868187, f.ColorUtils(), new Object[]{function1, obj}, f.ColorUtils(), -2110868182, f.ColorUtils(), f.ColorUtils());
    }

    private final void WakelockPlusApi() {
        ColorUtilsCompanion(89403875, f.ColorUtils(), new Object[]{this}, f.ColorUtils(), -89403874, f.ColorUtils(), f.ColorUtils());
    }

    private final void Messages_gKt() {
        ColorUtilsCompanion(-2035267159, f.ColorUtils(), new Object[]{this}, f.ColorUtils(), 2035267163, f.ColorUtils(), f.ColorUtils());
    }

    @BindingAdapter({"stepValue"})
    @JvmStatic
    public static final void setStepValue(XPStepper xPStepper, Double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessage(xPStepper, d);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @BindingAdapter({"minimumValue"})
    @JvmStatic
    public static final void setMinimumValue(XPStepper xPStepper, Double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Companion.FlutterError(xPStepper, d);
        int i4 = WakelockPlusApiCompanioncodec2 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    @BindingAdapter({"maximumValue"})
    @JvmStatic
    public static final void setMaximumValue(XPStepper xPStepper, Double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 59;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtilsCompanion(xPStepper, d);
        if (i3 != 0) {
            int i4 = 37 / 0;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
    }

    @BindingAdapter({"currentValueAttrChanged"})
    @JvmStatic
    public static final void setListeners(XPStepper xPStepper, InverseBindingListener inverseBindingListener) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 31;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtils(xPStepper, inverseBindingListener);
        int i4 = WakelockPlusApiCompanioncodec2 + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @BindingAdapter({"currentValue"})
    @JvmStatic
    public static final void setCurrentValue(XPStepper xPStepper, Double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessageCompanion(xPStepper, d);
        int i4 = WakelockPlusApiCompanioncodec2 + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils() {
        ColorUtilsCompanion(-1006174644, f.ColorUtils(), new Object[]{this}, f.ColorUtils(), 1006174644, f.ColorUtils(), f.ColorUtils());
    }

    private static /* synthetic */ void ColorUtils(XPStepper xPStepper, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 35;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                FlutterError(xPStepper, view);
                Callback.onClick_exit();
            } else {
                FlutterError(xPStepper, view);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        ArtificialStackFrames = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$mCKKx-gKB3QChAoFu5ojgBUUaIs, reason: not valid java name */
    public static /* synthetic */ void m121$r8$lambda$mCKKxgKB3QChAoFu5ojgBUUaIs(XPStepper xPStepper) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(xPStepper);
        int i4 = WakelockPlusApiCompanioncodec2 + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$jK6APlSzMwgafpXK2vl64AkUi_M(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 15;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$dBGUexykM2z5zWZeJYNc-EDn3qc, reason: not valid java name */
    public static /* synthetic */ boolean m120$r8$lambda$dBGUexykM2z5zWZeJYNcEDn3qc(CharSequence charSequence) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 69;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FlutterError(charSequence);
            obj.hashCode();
            throw null;
        }
        boolean zFlutterError = FlutterError(charSequence);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            return zFlutterError;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$aWYDULHYHjw-g4UCVV7eipTS3ts, reason: not valid java name */
    public static /* synthetic */ void m119$r8$lambda$aWYDULHYHjwg4UCVV7eipTS3ts(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void $r8$lambda$_SgoX5Tg1xxHR8y1sTF_SiOQZu4(XPStepper xPStepper, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(xPStepper, view);
        if (i3 != 0) {
            int i4 = 72 / 0;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ boolean $r8$lambda$X2Mi5us4NB8gA6cm2PuBVrGsHes(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(function1, obj);
        }
        FlutterError(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ String $r8$lambda$WyA66AiCd7yCWgedL9m8fv6Wgag(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return (String) ColorUtilsCompanion(2110868187, f.ColorUtils(), new Object[]{function1, obj}, f.ColorUtils(), -2110868182, f.ColorUtils(), f.ColorUtils());
        }
        Object[] objArr = {function1, obj};
        int i3 = 77 / 0;
        return (String) ColorUtilsCompanion(2110868187, f.ColorUtils(), objArr, f.ColorUtils(), -2110868182, f.ColorUtils(), f.ColorUtils());
    }

    public static /* synthetic */ void $r8$lambda$VyTbmzvpaHnbpGJOLnuSWlFJJXY(XPStepper xPStepper, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(-1941001965, f.ColorUtils(), new Object[]{xPStepper, view}, f.ColorUtils(), 1941001968, f.ColorUtils(), f.ColorUtils());
        int i4 = WakelockPlusApiCompanioncodec2 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$MlFi8kT8hLubZy-tIWDGQ3rR5J8, reason: not valid java name */
    public static /* synthetic */ boolean m118$r8$lambda$MlFi8kT8hLubZytIWDGQ3rR5J8(XPStepper xPStepper, TextView textView, int i, KeyEvent keyEvent) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        boolean zColorUtilsCompanion = ColorUtilsCompanion(xPStepper, textView, i, keyEvent);
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 74 / 0;
        }
        return zColorUtilsCompanion;
    }

    public static /* synthetic */ Unit $r8$lambda$Gi2nrr834VLXLhUqb2mDSfIJFrw(Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(th);
        int i4 = WakelockPlusApiCompanioncodec2 + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit $r8$lambda$AC4wmaSfJZYebfc_HcO84ysJ0B4(XPStepper xPStepper, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(xPStepper, str);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(xPStepper, str);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 76 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$5Nf8b8jJMxfnSACC4k-042HGorY, reason: not valid java name */
    public static /* synthetic */ boolean m117$r8$lambda$5Nf8b8jJMxfnSACC4k042HGorY(XPStepper xPStepper, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtils = ColorUtils(xPStepper, str);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 101;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return zColorUtils;
    }

    /* JADX INFO: renamed from: $r8$lambda$4GRYRqZdPNBe0-E8XfRRZ287WLY, reason: not valid java name */
    public static /* synthetic */ String m116$r8$lambda$4GRYRqZdPNBe0E8XfRRZ287WLY(CharSequence charSequence) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage(charSequence);
        int i4 = WakelockPlusApiCompanioncodec2 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return strIsEnabledMessage;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$1knaiS9P-hLri9uSMC-PxAYmP08, reason: not valid java name */
    public static /* synthetic */ boolean m115$r8$lambda$1knaiS9PhLri9uSMCPxAYmP08(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return zIsEnabledMessage;
    }
}

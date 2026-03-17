package br.com.xp.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Process;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xp.xpviewcomponents.R;
import com.adobe.marketing.mobile.services.ui.alert.views.AlertTestTags;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.maps.android.BuildConfig;
import io.reactivex.internal.operators.observable.ObservableMap;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\nJ\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0015¢\u0006\u0004\b\u0013\u0010\u0018J\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001f\u0010\u0018J\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\nJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010\u0013\u001a\u00020!2\u0006\u0010\u0011\u001a\u00020!H\u0002¢\u0006\u0004\b\u0013\u0010\"J\r\u0010\u0013\u001a\u00020\u0015¢\u0006\u0004\b\u0013\u0010#J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020$¢\u0006\u0004\b\u0013\u0010%J-\u0010*\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010\u00152\b\u0010'\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b*\u0010+J\u001b\u0010 \u001a\u00020\u0015*\u00020,2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002¢\u0006\u0004\b \u0010-J\u0017\u0010.\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010(¢\u0006\u0004\b.\u0010/J!\u0010.\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00152\b\u00100\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b.\u00101R\u0017\u0010\u0013\u001a\u0002028\u0007¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b\u001f\u00105R\u001a\u0010.\u001a\u0002068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b7\u00109R\u0014\u0010 \u001a\u0002068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b:\u00108R\u0014\u00107\u001a\u0002068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b;\u00108R\u0014\u0010\u001f\u001a\u0002068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b<\u00108R\u0014\u0010\t\u001a\u0002068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b=\u00108R\u0014\u00103\u001a\u0002068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b>\u00108R\u0014\u0010@\u001a\u0002068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b?\u00108R\u0014\u0010B\u001a\u0002068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bA\u00108R\u0016\u0010A\u001a\u00020\u00158\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010CR\u0018\u0010=\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bB\u0010DR\u0016\u0010?\u001a\u00020\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001c\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00150G8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\t\u0010HR\u0016\u0010:\u001a\u00020(8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b@\u0010IR\u0014\u0010;\u001a\u00020J8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b.\u0010K"}, d2 = {"Lbr/com/xp/components/XPValueSelectorView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "WakelockPlusApiCompanion", "()V", "", "string", "", "isBlockingError", "setError", "(Ljava/lang/String;Z)V", "p0", "", "IsEnabledMessage", "(Z)I", "", "value", "setTotalValue", "(D)V", "showTotalLabel", "setupTotalValueLabel", "(ZD)V", AlertTestTags.TITLE_TEXT, "setTitleText", "(Ljava/lang/String;)V", "IsEnabledMessageCompanion", "ColorUtils", "", "(F)F", "()D", "Lbr/com/xp/components/OnValueChangeListener;", "(Lbr/com/xp/components/OnValueChangeListener;)V", FirebaseAnalytics.Param.PRICE, FirebaseAnalytics.Param.QUANTITY, "", "multiplierParamList", "setSumValues", "(Ljava/lang/Double;Ljava/lang/Double;[F)V", "Ljava/math/BigDecimal;", "(Ljava/math/BigDecimal;I)D", "FlutterError", "([F)V", "p1", "(Ljava/lang/Double;Ljava/lang/Integer;)V", "Landroid/widget/EditText;", "Messages_gKt", "Landroid/widget/EditText;", "()Landroid/widget/EditText;", "Landroid/widget/TextView;", "ColorUtilsCompanion", "Landroid/widget/TextView;", "()Landroid/widget/TextView;", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ArtificialStackFrames", "WakelockPlusApiCodec", "_CREATION", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ToggleMessageCompanion", "WakelockPlusApi", "ToggleMessage", "D", "Lbr/com/xp/components/OnValueChangeListener;", "_BOUNDARY", "Ljava/lang/String;", "", "Ljava/util/List;", "[F", "Lkotlin/ranges/IntRange;", "Lkotlin/ranges/IntRange;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPValueSelectorView extends ConstraintLayout {
    public static int ColorUtils = 0;
    private static int CoroutineDebuggingKt = 0;
    private static int ICustomTabsCallbackDefault = 1;
    public static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final TextView IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final TextView FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IntRange WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private double WakelockPlusApi;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final EditText IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private OnValueChangeListener WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private float[] WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final TextView ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final TextView WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private List<Double> ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final TextView ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final TextView ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final TextView ColorUtils;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private String WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final TextView Messages_gKt;

    public static /* synthetic */ Object ColorUtils(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = ~(i6 | i);
        int i11 = i9 | i10 | (~(i6 | i4));
        int i12 = i8 | i6;
        int i13 = (~((~i4) | i6)) | i10;
        int i14 = i6 + i + i2 + (111814883 * i5) + (1975835455 * i3);
        int i15 = i14 * i14;
        int i16 = (((-1960851331) * i6) - 1583611904) + (47848387 * i) + (i11 * (-2101222338)) + ((-92522620) * i12) + ((-2101222338) * i13) + ((-2053373952) * i2) + ((-648806400) * i5) + (1432616960 * i3) + (442957824 * i15);
        int i17 = ((i6 * 961080817) - 60187382) + (i * 961079119) + (i11 * 566) + (i12 * (-1132)) + (i13 * 566) + (i2 * 961079685) + (i5 * 1618335983) + (i3 * 193609403) + (i15 * 1988296704);
        int i18 = i16 + (i17 * i17 * 176226304);
        return i18 != 1 ? i18 != 2 ? i18 != 3 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr) : FlutterError(objArr);
    }

    public static final /* synthetic */ float access$autoSizeText(XPValueSelectorView xPValueSelectorView, float f) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 121;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        float fIsEnabledMessage = xPValueSelectorView.IsEnabledMessage(f);
        int i4 = CoroutineDebuggingKt + 43;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return fIsEnabledMessage;
    }

    public static final /* synthetic */ double access$getLastValue$p(XPValueSelectorView xPValueSelectorView) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 105;
        int i3 = i2 % 128;
        CoroutineDebuggingKt = i3;
        int i4 = i2 % 2;
        double d = xPValueSelectorView.WakelockPlusApi;
        int i5 = i3 + 67;
        ICustomTabsCallbackDefault = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public static final /* synthetic */ OnValueChangeListener access$getListener$p(XPValueSelectorView xPValueSelectorView) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt;
        int i3 = i2 + 33;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        OnValueChangeListener onValueChangeListener = xPValueSelectorView.WakelockPlusApiCodec;
        int i5 = i2 + 1;
        ICustomTabsCallbackDefault = i5 % 128;
        int i6 = i5 % 2;
        return onValueChangeListener;
    }

    public static final /* synthetic */ void access$setLastValue$p(XPValueSelectorView xPValueSelectorView, double d) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 1;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        xPValueSelectorView.WakelockPlusApi = d;
        if (i3 != 0) {
            int i4 = 89 / 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPValueSelectorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = BuildConfig.VERSION_NAME;
        this.ArtificialStackFrames = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(500.0d), Double.valueOf(1000.0d), Double.valueOf(5000.0d), Double.valueOf(10000.0d)});
        this.WakelockPlusApiCompanioncodec2 = new float[]{1.0f, 2.0f, 3.0f, 4.0f};
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new IntRange(0, 3);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ActivityResultRegistryregister2, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ActivityResultRegistryOwner);
        typedArrayObtainStyledAttributes.recycle();
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.IEngagementSignalsCallbackDefault, (ViewGroup) this, true);
        this.IsEnabledMessage = (EditText) viewInflate.findViewById(R.id.ITrustedWebActivityServiceDefault);
        this.FlutterError = (TextView) viewInflate.findViewById(R.id.IEngagementSignalsCallbackDefault);
        TextView textView = (TextView) viewInflate.findViewById(R.id.MediaBrowserCompat);
        this.ColorUtils = textView;
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
        this.ColorUtilsCompanion = textView2;
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21);
        this.IsEnabledMessageCompanion = textView3;
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.MediaBrowserCompatConnectionCallback);
        this.WakelockPlusApiCompanion = textView4;
        TextView textView5 = (TextView) viewInflate.findViewById(R.id.MediaBrowserCompatCustomActionCallback);
        this.Messages_gKt = textView5;
        this.ToggleMessageCompanion = (TextView) viewInflate.findViewById(R.id.AudioAttributesImplBaseParcelizer);
        this.ToggleMessage = (TextView) viewInflate.findViewById(R.id.AudioAttributesImplApi21Parcelizer);
        setTitleText(string);
        ColorUtils();
        WakelockPlusApiCompanion();
        textView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.XPValueSelectorView$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = FlutterError + 109;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    XPValueSelectorView.m126$r8$lambda$ZiaVIfQ9gbj_DRuoxWkjt2ajng(this.IsEnabledMessageCompanion, view);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                XPValueSelectorView.m126$r8$lambda$ZiaVIfQ9gbj_DRuoxWkjt2ajng(this.IsEnabledMessageCompanion, view);
                int i3 = IsEnabledMessage + 99;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.XPValueSelectorView$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = FlutterError + 125;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                XPValueSelectorView.m127$r8$lambda$qE7gSeWiSfRSJ_K36rTcnKqzW8(this.ColorUtilsCompanion, view);
                if (i3 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        textView3.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.XPValueSelectorView$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = ColorUtils + 95;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                XPValueSelectorView.$r8$lambda$603SZHoLRvLNx0m0sOutpT7CBLk(this.ColorUtilsCompanion, view);
                int i4 = IsEnabledMessageCompanion + 15;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        textView4.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.XPValueSelectorView$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = ColorUtils + 27;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                XPValueSelectorView.$r8$lambda$PLNF7mgZ_9bn6Zg5A3HsxWsZP6E(this.ColorUtilsCompanion, view);
                int i4 = IsEnabledMessageCompanion + 59;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }
        });
        textView5.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.XPValueSelectorView$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 25;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                XPValueSelectorView.m125$r8$lambda$MZ5SGxQPX0DBtPvUm2U9gGTelo(this.FlutterError, view);
                if (i3 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Double d;
        XPValueSelectorView xPValueSelectorView = (XPValueSelectorView) objArr[0];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 9;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xPValueSelectorView, "");
            d = xPValueSelectorView.ArtificialStackFrames.get(1);
        } else {
            Intrinsics.checkNotNullParameter(xPValueSelectorView, "");
            d = xPValueSelectorView.ArtificialStackFrames.get(0);
        }
        xPValueSelectorView.IsEnabledMessage(d.doubleValue());
        int i3 = ICustomTabsCallbackDefault + 21;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static final void IsEnabledMessage(XPValueSelectorView xPValueSelectorView) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 79;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xPValueSelectorView, "");
        } else {
            Intrinsics.checkNotNullParameter(xPValueSelectorView, "");
        }
        xPValueSelectorView.IsEnabledMessage(xPValueSelectorView.ArtificialStackFrames.get(1).doubleValue());
        int i3 = CoroutineDebuggingKt + 67;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void FlutterError(XPValueSelectorView xPValueSelectorView) {
        Double d;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 77;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xPValueSelectorView, "");
            d = xPValueSelectorView.ArtificialStackFrames.get(2);
        } else {
            Intrinsics.checkNotNullParameter(xPValueSelectorView, "");
            d = xPValueSelectorView.ArtificialStackFrames.get(2);
        }
        xPValueSelectorView.IsEnabledMessage(d.doubleValue());
        int i3 = CoroutineDebuggingKt + 27;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void ColorUtilsCompanion(XPValueSelectorView xPValueSelectorView) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 91;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPValueSelectorView, "");
        xPValueSelectorView.IsEnabledMessage(xPValueSelectorView.ArtificialStackFrames.get(3).doubleValue());
        int i4 = ICustomTabsCallbackDefault + 1;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        XPValueSelectorView xPValueSelectorView = (XPValueSelectorView) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 43;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPValueSelectorView, "");
        xPValueSelectorView.WakelockPlusApi = Double.parseDouble(xPValueSelectorView.WakelockPlusApiCompanionExternalSyntheticLambda0);
        ColorUtils(new Object[]{xPValueSelectorView, xPValueSelectorView.WakelockPlusApiCompanionExternalSyntheticLambda0}, 1032483136, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -1032483134);
        int i4 = CoroutineDebuggingKt + 85;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 59;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.setText(String.valueOf(KotlinExtensionsKt.ColorUtilsCompanion(this.ArtificialStackFrames.get(0).doubleValue())));
        this.ColorUtilsCompanion.setText(String.valueOf(KotlinExtensionsKt.ColorUtilsCompanion(this.ArtificialStackFrames.get(1).doubleValue())));
        this.IsEnabledMessageCompanion.setText(String.valueOf(KotlinExtensionsKt.ColorUtilsCompanion(this.ArtificialStackFrames.get(2).doubleValue())));
        this.WakelockPlusApiCompanion.setText(String.valueOf(KotlinExtensionsKt.ColorUtilsCompanion(this.ArtificialStackFrames.get(3).doubleValue())));
        int i4 = CoroutineDebuggingKt + 109;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void setError$default(XPValueSelectorView xPValueSelectorView, String str, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = CoroutineDebuggingKt;
        int i4 = i3 + 91;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 2) != 0) {
            int i6 = i3 + 37;
            ICustomTabsCallbackDefault = i6 % 128;
            int i7 = i6 % 2;
            z = false;
        }
        xPValueSelectorView.setError(str, z);
    }

    public final void setError(String string, boolean isBlockingError) {
        TextView textView;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 53;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(string, "");
            textView = this.ToggleMessage;
        } else {
            Intrinsics.checkNotNullParameter(string, "");
            textView = this.ToggleMessage;
        }
        textView.setTextColor(IsEnabledMessage(isBlockingError));
        this.ToggleMessage.setVisibility(0);
        this.ToggleMessage.setText(string);
        int i3 = ICustomTabsCallbackDefault + 19;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
    }

    private final int IsEnabledMessage(boolean p0) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 121;
        int i3 = i2 % 128;
        ICustomTabsCallbackDefault = i3;
        int i4 = i2 % 2;
        if (!p0) {
            return ContextCompat.getColor(getContext(), R.color.CoroutineDebuggingKt);
        }
        int i5 = i3 + 75;
        CoroutineDebuggingKt = i5 % 128;
        if (i5 % 2 == 0) {
            return ContextCompat.getColor(getContext(), R.color.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
        ContextCompat.getColor(getContext(), R.color.WakelockPlusApiCompanionExternalSyntheticLambda1);
        throw null;
    }

    public final void setError() {
        TextView textView;
        int i;
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallbackDefault + 93;
        CoroutineDebuggingKt = i3 % 128;
        if (i3 % 2 != 0) {
            textView = this.ToggleMessage;
            i = 70;
        } else {
            textView = this.ToggleMessage;
            i = 8;
        }
        textView.setVisibility(i);
        this.ToggleMessage.setText("");
        int i4 = CoroutineDebuggingKt + 67;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setTotalValue(double value) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 23;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = String.valueOf(value);
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setupTotalValueLabel(boolean showTotalLabel, double value) {
        int i = 2 % 2;
        setTotalValue(value);
        if (showTotalLabel) {
            int i2 = ICustomTabsCallbackDefault + 13;
            CoroutineDebuggingKt = i2 % 128;
            int i3 = i2 % 2;
            this.WakelockPlusApiCompanion.setVisibility(8);
            this.Messages_gKt.setVisibility(0);
            int i4 = CoroutineDebuggingKt + 113;
            ICustomTabsCallbackDefault = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 68 / 0;
                return;
            }
            return;
        }
        this.WakelockPlusApiCompanion.setVisibility(0);
        this.Messages_gKt.setVisibility(8);
        int i6 = CoroutineDebuggingKt + 79;
        ICustomTabsCallbackDefault = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setTitleText(String titleText) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 37;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        if (titleText != null) {
            this.ToggleMessageCompanion.setText(titleText);
        }
        int i4 = CoroutineDebuggingKt + 103;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 88 / 0;
        }
    }

    public final void IsEnabledMessage(double p0) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 67;
        int i3 = i2 % 128;
        ICustomTabsCallbackDefault = i3;
        int i4 = i2 % 2;
        double d = this.WakelockPlusApi + p0;
        if (d < 9.0E12d) {
            int i5 = i3 + 5;
            CoroutineDebuggingKt = i5 % 128;
            if (i5 % 2 != 0) {
                this.WakelockPlusApi = d;
                throw null;
            }
            this.WakelockPlusApi = d;
        }
        IsEnabledMessageCompanion(this.WakelockPlusApi);
        int i6 = CoroutineDebuggingKt + 23;
        ICustomTabsCallbackDefault = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 58 / 0;
        }
    }

    private final void IsEnabledMessageCompanion(double p0) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 39;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(new Object[]{this, String.valueOf(p0)}, 1032483136, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -1032483134);
        int i4 = ICustomTabsCallbackDefault + 49;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        this.IsEnabledMessage.addTextChangedListener(new TextWatcher() { // from class: br.com.xp.components.XPValueSelectorView$setupAutoResize$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable p0) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 67;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    EditText editTextIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion();
                    XPValueSelectorView xPValueSelectorView = this.FlutterError;
                    editTextIsEnabledMessageCompanion.setTextSize(XPValueSelectorView.access$autoSizeText(xPValueSelectorView, xPValueSelectorView.ColorUtilsCompanion().getTextSize()));
                } else {
                    EditText editTextIsEnabledMessageCompanion2 = this.FlutterError.IsEnabledMessageCompanion();
                    XPValueSelectorView xPValueSelectorView2 = this.FlutterError;
                    editTextIsEnabledMessageCompanion2.setTextSize(XPValueSelectorView.access$autoSizeText(xPValueSelectorView2, xPValueSelectorView2.ColorUtilsCompanion().getTextSize()));
                    int i4 = 84 / 0;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
            @Override // android.text.TextWatcher
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void onTextChanged(java.lang.CharSequence r6, int r7, int r8, int r9) {
                /*
                    Method dump skipped, instruction units count: 207
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.XPValueSelectorView$setupAutoResize$1.onTextChanged(java.lang.CharSequence, int, int, int):void");
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 29;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
            }
        });
        int i2 = CoroutineDebuggingKt + 79;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        XPValueSelectorView xPValueSelectorView = (XPValueSelectorView) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 27;
        CoroutineDebuggingKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            xPValueSelectorView.IsEnabledMessage.setText(str);
            return null;
        }
        xPValueSelectorView.IsEnabledMessage.setText(str);
        obj.hashCode();
        throw null;
    }

    private final float IsEnabledMessage(float p0) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 61;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        float f = p0 / (getResources().getDisplayMetrics().density + 0.2f);
        int i4 = ICustomTabsCallbackDefault + 109;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 83 / 0;
        }
        return f;
    }

    public final double IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 71;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        double dColorUtilsCompanion = KotlinExtensionsKt.ColorUtilsCompanion(this.WakelockPlusApi);
        int i4 = ICustomTabsCallbackDefault + 59;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return dColorUtilsCompanion;
    }

    public static /* synthetic */ void setSumValues$default(XPValueSelectorView xPValueSelectorView, Double d, Double d2, float[] fArr, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallbackDefault + 83;
        int i4 = i3 % 128;
        CoroutineDebuggingKt = i4;
        if (i3 % 2 == 0 ? (i & 4) != 0 : (i & 5) != 0) {
            fArr = xPValueSelectorView.WakelockPlusApiCompanioncodec2;
            int i5 = i4 + 63;
            ICustomTabsCallbackDefault = i5 % 128;
            int i6 = i5 % 2;
        }
        xPValueSelectorView.setSumValues(d, d2, fArr);
    }

    public final void setSumValues(Double price, Double quantity, float[] multiplierParamList) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 67;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(multiplierParamList);
        if (price != null) {
            BigDecimal bigDecimal = new BigDecimal(String.valueOf(price.doubleValue()));
            BigDecimal bigDecimal2 = quantity != null ? new BigDecimal(String.valueOf(quantity.doubleValue())) : BigDecimal.ONE;
            Intrinsics.checkNotNull(bigDecimal2);
            BigDecimal bigDecimalMultiply = bigDecimal.multiply(bigDecimal2);
            Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "");
            if (bigDecimalMultiply != null) {
                IntRange intRange = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
                Iterator<Integer> it = intRange.iterator();
                while (it.hasNext()) {
                    int i4 = CoroutineDebuggingKt + 123;
                    ICustomTabsCallbackDefault = i4 % 128;
                    int i5 = i4 % 2;
                    arrayList.add(Double.valueOf(ColorUtils(bigDecimalMultiply, ((IntIterator) it).nextInt())));
                }
                this.ArtificialStackFrames = arrayList;
            }
        }
        WakelockPlusApiCompanion();
    }

    private final double ColorUtils(BigDecimal bigDecimal, int i) {
        int i2 = 2 % 2;
        BigDecimal bigDecimalMultiply = bigDecimal.multiply(new BigDecimal(String.valueOf(this.WakelockPlusApiCompanioncodec2[i])));
        Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "");
        double dDoubleValue = bigDecimalMultiply.doubleValue();
        int i3 = CoroutineDebuggingKt + 53;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        return dDoubleValue;
    }

    private void FlutterError(float[] p0) {
        boolean z;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 75;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        if (p0 != null) {
            int length = p0.length;
            boolean z2 = false;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    break;
                }
                if (p0[i4] == 0.0f) {
                    int i5 = CoroutineDebuggingKt + 5;
                    ICustomTabsCallbackDefault = i5 % 128;
                    if (i5 % 2 == 0) {
                        break;
                    } else {
                        z = true;
                    }
                } else {
                    i4++;
                }
            }
            z = false;
            if (p0.length >= 4) {
                int i6 = CoroutineDebuggingKt + 15;
                ICustomTabsCallbackDefault = i6 % 128;
                int i7 = i6 % 2;
                z2 = true;
            }
            if (!(z | z2)) {
                this.WakelockPlusApiCompanioncodec2 = p0;
            }
        }
        int i8 = CoroutineDebuggingKt + 105;
        ICustomTabsCallbackDefault = i8 % 128;
        int i9 = i8 % 2;
    }

    public final void FlutterError(Double p0, Integer p1) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 83;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 84 / 0;
            if (p0 == null) {
                return;
            }
        } else if (p0 == null) {
            return;
        }
        if (p1 != null) {
            double dDoubleValue = p0.doubleValue() * ((double) p1.intValue());
            this.WakelockPlusApi = dDoubleValue;
            this.FlutterError.setText(String.valueOf(KotlinExtensionsKt.ColorUtilsCompanion(dDoubleValue)), TextView.BufferType.EDITABLE);
            this.IsEnabledMessage.setText(this.FlutterError.getText().toString());
            String string = getContext().getString(R.string.IsEnabledMessageCompanion);
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append(" ");
            sb.append(p1);
            setError$default(this, sb.toString(), false, 2, null);
            int i4 = ICustomTabsCallbackDefault + 99;
            CoroutineDebuggingKt = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public static int FlutterError() {
        int i = ColorUtils;
        int i2 = i % 5135762;
        ColorUtils = i + 1;
        if (i2 != 0) {
            return IsEnabledMessageCompanion;
        }
        int iMyUid = Process.myUid();
        IsEnabledMessageCompanion = iMyUid;
        return iMyUid;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        XPValueSelectorView xPValueSelectorView = (XPValueSelectorView) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 89;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtils(new Object[]{xPValueSelectorView}, -1905448680, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), 1905448683);
                Callback.onClick_exit();
                return null;
            }
            ColorUtils(new Object[]{xPValueSelectorView}, -1905448680, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), 1905448683);
            Callback.onClick_exit();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public final void IsEnabledMessage(OnValueChangeListener p0) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 31;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.WakelockPlusApiCodec = p0;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final EditText IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 85;
        int i3 = i2 % 128;
        CoroutineDebuggingKt = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        EditText editText = this.IsEnabledMessage;
        int i4 = i3 + 51;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return editText;
    }

    public final TextView ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 89;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        TextView textView = this.FlutterError;
        if (i3 == 0) {
            int i4 = 41 / 0;
        }
        return textView;
    }

    private final void IsEnabledMessageCompanion(String p0) {
        ColorUtils(new Object[]{this, p0}, 1032483136, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -1032483134);
    }

    private static /* synthetic */ void IsEnabledMessage(XPValueSelectorView xPValueSelectorView, View view) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 73;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtilsCompanion(xPValueSelectorView);
                Callback.onClick_exit();
                int i4 = 68 / 0;
            } else {
                ColorUtilsCompanion(xPValueSelectorView);
                Callback.onClick_exit();
            }
            int i5 = ICustomTabsCallbackDefault + 37;
            CoroutineDebuggingKt = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(XPValueSelectorView xPValueSelectorView, View view) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 101;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                FlutterError(xPValueSelectorView);
                Callback.onClick_exit();
                int i4 = 78 / 0;
            } else {
                FlutterError(xPValueSelectorView);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtils(XPValueSelectorView xPValueSelectorView, View view) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 81;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(xPValueSelectorView);
            Callback.onClick_exit();
            int i4 = ICustomTabsCallbackDefault + 113;
            CoroutineDebuggingKt = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void FlutterError(XPValueSelectorView xPValueSelectorView, View view) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 1;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                ColorUtils(new Object[]{xPValueSelectorView}, 2008887281, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -2008887281);
                return;
            }
            ColorUtils(new Object[]{xPValueSelectorView}, 2008887281, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -2008887281);
            Callback.onClick_exit();
            Object obj = null;
            obj.hashCode();
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    private static final void ColorUtils(XPValueSelectorView xPValueSelectorView) {
        ColorUtils(new Object[]{xPValueSelectorView}, -1905448680, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), 1905448683);
    }

    private static final void IsEnabledMessageCompanion(XPValueSelectorView xPValueSelectorView) {
        ColorUtils(new Object[]{xPValueSelectorView}, 2008887281, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), -2008887281);
    }

    /* JADX INFO: renamed from: $r8$lambda$qE7gSeWiSfRSJ_K-36rTcnKqzW8, reason: not valid java name */
    public static /* synthetic */ void m127$r8$lambda$qE7gSeWiSfRSJ_K36rTcnKqzW8(XPValueSelectorView xPValueSelectorView, View view) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 121;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(xPValueSelectorView, view);
        int i4 = ICustomTabsCallbackDefault + 43;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$ZiaVIfQ9gb-j_DRuoxWkjt2ajng, reason: not valid java name */
    public static /* synthetic */ void m126$r8$lambda$ZiaVIfQ9gbj_DRuoxWkjt2ajng(XPValueSelectorView xPValueSelectorView, View view) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 85;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(xPValueSelectorView, view);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ICustomTabsCallbackDefault + 31;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$PLNF7mgZ_9bn6Zg5A3HsxWsZP6E(XPValueSelectorView xPValueSelectorView, View view) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 75;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(xPValueSelectorView, view);
        if (i3 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$MZ5SGx-QPX0DBtPvUm2U9gGTelo, reason: not valid java name */
    public static /* synthetic */ void m125$r8$lambda$MZ5SGxQPX0DBtPvUm2U9gGTelo(XPValueSelectorView xPValueSelectorView, View view) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 3;
        ICustomTabsCallbackDefault = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 == 0) {
            objArr[0] = xPValueSelectorView;
            objArr[1] = view;
            int iColorUtils = ObservableMap.ColorUtils();
            ColorUtils(objArr, 64934366, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), iColorUtils, ObservableMap.ColorUtils(), -64934365);
            obj.hashCode();
            throw null;
        }
        objArr[0] = xPValueSelectorView;
        objArr[1] = view;
        int iColorUtils2 = ObservableMap.ColorUtils();
        ColorUtils(objArr, 64934366, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), iColorUtils2, ObservableMap.ColorUtils(), -64934365);
        int i3 = CoroutineDebuggingKt + 69;
        ICustomTabsCallbackDefault = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$603SZHoLRvLNx0m0sOutpT7CBLk(XPValueSelectorView xPValueSelectorView, View view) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 5;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(xPValueSelectorView, view);
        if (i3 == 0) {
            throw null;
        }
    }
}

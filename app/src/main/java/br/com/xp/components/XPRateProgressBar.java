package br.com.xp.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.util.ConvertUnit;
import br.com.xp.xpviewcomponents.R;
import com.adobe.marketing.mobile.services.ui.alert.views.AlertTestTags;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ#\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0013\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u000f\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010 R\u0014\u0010\r\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010#\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010 R\"\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010$R\u0016\u0010\"\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010%R\u0016\u0010\u0019\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010%R\u0014\u0010\u001b\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010'"}, d2 = {"Lbr/com/xp/components/XPRateProgressBar;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "risk", "", "setRisk", "(I)V", "IsEnabledMessage", "()V", "ColorUtilsCompanion", "p0", "Lkotlin/Pair;", "", "ColorUtils", "(I)Lkotlin/Pair;", AlertTestTags.TITLE_TEXT, "setTitle", "(Ljava/lang/String;)V", "Landroid/widget/TextView;", "ToggleMessage", "Landroid/widget/TextView;", "WakelockPlusApiCompanion", "IsEnabledMessageCompanion", "FlutterError", "Landroid/widget/LinearLayout;", "Landroid/view/View;", "Landroid/view/View;", "WakelockPlusApi", "Messages_gKt", "ToggleMessageCompanion", "Lkotlin/Pair;", "I", "Landroid/content/res/TypedArray;", "Landroid/content/res/TypedArray;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPRateProgressBar extends LinearLayout {
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final TypedArray WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int Messages_gKt;
    private final LinearLayout FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final View ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Pair<Integer, String> WakelockPlusApi;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final View ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final TextView ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private int ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final View IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final TextView IsEnabledMessageCompanion;

    public static final /* synthetic */ LinearLayout access$getLayoutIndicator$p(XPRateProgressBar xPRateProgressBar) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayout = xPRateProgressBar.FlutterError;
        if (i3 != 0) {
            return linearLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ int access$getMoveFactor$p(XPRateProgressBar xPRateProgressBar) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 83;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        int i5 = xPRateProgressBar.Messages_gKt;
        int i6 = i3 + 109;
        WakelockPlusApiCodec = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public static final /* synthetic */ int access$getRisk$p(XPRateProgressBar xPRateProgressBar) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        int i5 = xPRateProgressBar.ToggleMessage;
        int i6 = i3 + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ TextView access$getTextViewTitle$p(XPRateProgressBar xPRateProgressBar) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 29;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        TextView textView = xPRateProgressBar.ColorUtils;
        int i5 = i3 + 59;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return textView;
    }

    public static final /* synthetic */ void access$setMoveFactor$p(XPRateProgressBar xPRateProgressBar, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCodec + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        xPRateProgressBar.Messages_gKt = i;
        if (i4 == 0) {
            int i5 = 27 / 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPRateProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ContextAwareKtwithContextAvailable2listener1, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.WakelockPlusApiCompanion = typedArrayObtainStyledAttributes;
        this.ToggleMessage = typedArrayObtainStyledAttributes.getInt(R.styleable.OnContextAvailableListener, 1);
        typedArrayObtainStyledAttributes.recycle();
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ((LayoutInflater) systemService).inflate(R.layout.WakelockPlusApiCompanion, (ViewGroup) this, true);
        setOrientation(0);
        setGravity(17);
        this.ColorUtils = (TextView) getChildAt(0).findViewById(R.id.AudioAttributesImplBaseParcelizer);
        View childAt = getChildAt(0);
        Intrinsics.checkNotNull(childAt, "");
        View childAt2 = ((ViewGroup) childAt).getChildAt(0);
        Intrinsics.checkNotNull(childAt2, "");
        this.IsEnabledMessageCompanion = (TextView) ((ViewGroup) childAt2).getChildAt(1).findViewById(R.id.ITrustedWebActivityCallback);
        View childAt3 = getChildAt(0);
        Intrinsics.checkNotNull(childAt3, "");
        View childAt4 = ((ViewGroup) childAt3).getChildAt(0);
        Intrinsics.checkNotNull(childAt4, "");
        this.IsEnabledMessage = ((ViewGroup) childAt4).getChildAt(0).findViewById(R.id.MediaBrowserCompatMediaBrowserImpl);
        View childAt5 = getChildAt(0);
        Intrinsics.checkNotNull(childAt5, "");
        View childAt6 = ((ViewGroup) childAt5).getChildAt(0);
        Intrinsics.checkNotNull(childAt6, "");
        this.ToggleMessageCompanion = ((ViewGroup) childAt6).getChildAt(0).findViewById(R.id.MediaBrowserCompatMediaBrowserImplApi21);
        View childAt7 = getChildAt(0);
        Intrinsics.checkNotNull(childAt7, "");
        View childAt8 = ((ViewGroup) childAt7).getChildAt(0);
        Intrinsics.checkNotNull(childAt8, "");
        this.ColorUtilsCompanion = ((ViewGroup) childAt8).getChildAt(1).findViewById(R.id.IPostMessageServiceStubProxy);
        View childAt9 = getChildAt(0);
        Intrinsics.checkNotNull(childAt9, "");
        this.FlutterError = (LinearLayout) ((ViewGroup) childAt9).getChildAt(0).findViewById(R.id.IPostMessageServiceStub);
        IsEnabledMessage();
    }

    public final void setRisk(int risk) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        this.ToggleMessage = risk;
        IsEnabledMessage();
        int i4 = WakelockPlusApiCodec + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 41 / 0;
        }
    }

    private void IsEnabledMessage() {
        int i = 2 % 2;
        this.IsEnabledMessage.setBackgroundResource(R.drawable.WakelockPlusApiCompanion);
        this.ToggleMessageCompanion.setBackgroundResource(R.drawable.FlutterError);
        this.ColorUtils.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: br.com.xp.components.XPRateProgressBar$rendererRisk$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                int i2 = 2 % 2;
                XPRateProgressBar.access$getTextViewTitle$p(this.FlutterError).getViewTreeObserver().removeGlobalOnLayoutListener(this);
                XPRateProgressBar.access$setMoveFactor$p(this.FlutterError, XPRateProgressBar.access$getTextViewTitle$p(this.FlutterError).getMeasuredWidth() / 5);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(XPRateProgressBar.access$getLayoutIndicator$p(this.FlutterError).getWidth(), -2);
                int iAccess$getMoveFactor$p = XPRateProgressBar.access$getMoveFactor$p(this.FlutterError) * XPRateProgressBar.access$getRisk$p(this.FlutterError);
                if (XPRateProgressBar.access$getRisk$p(this.FlutterError) == 0) {
                    int i3 = ColorUtils + 31;
                    IsEnabledMessage = i3 % 128;
                    iAccess$getMoveFactor$p = i3 % 2 != 0 ? XPRateProgressBar.access$getMoveFactor$p(this.FlutterError) + 2 : XPRateProgressBar.access$getMoveFactor$p(this.FlutterError) * 3;
                }
                ConvertUnit.Companion companion = ConvertUnit.INSTANCE;
                layoutParams.setMargins(iAccess$getMoveFactor$p - ConvertUnit.Companion.FlutterError(60), 0, 0, 0);
                XPRateProgressBar.access$getLayoutIndicator$p(this.FlutterError).setLayoutParams(layoutParams);
            }
        });
        this.WakelockPlusApi = ColorUtils(this.ToggleMessage);
        invalidate();
        TextView textView = this.IsEnabledMessageCompanion;
        Pair<Integer, String> pair = this.WakelockPlusApi;
        Pair<Integer, String> pair2 = null;
        if (pair == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            pair = null;
        }
        textView.setTextColor(pair.getFirst().intValue());
        View view = this.ColorUtilsCompanion;
        Pair<Integer, String> pair3 = this.WakelockPlusApi;
        if (pair3 == null) {
            int i2 = WakelockPlusApiCodec + 69;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 18 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            pair3 = null;
        }
        view.setBackgroundColor(pair3.getFirst().intValue());
        if (this.ToggleMessage == 0) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
            WakelockPlusApiCodec = i4 % 128;
            if (i4 % 2 != 0) {
                ColorUtilsCompanion();
                pair2.hashCode();
                throw null;
            }
            ColorUtilsCompanion();
        }
        TextView textView2 = this.ColorUtils;
        Pair<Integer, String> pair4 = this.WakelockPlusApi;
        if (pair4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            pair2 = pair4;
        }
        String second = pair2.getSecond();
        StringBuilder sb = new StringBuilder("Risco ");
        sb.append((Object) second);
        textView2.setText(sb.toString());
        invalidate();
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion.setTextColor(Color.parseColor("#999999"));
            this.ColorUtilsCompanion.setBackgroundColor(Color.parseColor("#999999"));
            this.IsEnabledMessage.setBackgroundResource(R.drawable.ColorUtilsCompanion);
            this.ToggleMessageCompanion.setBackgroundResource(R.drawable.ColorUtilsCompanion);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.IsEnabledMessageCompanion.setTextColor(Color.parseColor("#999999"));
        this.ColorUtilsCompanion.setBackgroundColor(Color.parseColor("#999999"));
        this.IsEnabledMessage.setBackgroundResource(R.drawable.ColorUtilsCompanion);
        this.ToggleMessageCompanion.setBackgroundResource(R.drawable.ColorUtilsCompanion);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
    }

    private final Pair<Integer, String> ColorUtils(int p0) {
        int i = 2 % 2;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        Pair<Integer, String> pair = new Pair<>(Integer.valueOf(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(br.com.xp.shared.R.color.IsEnabledMessageCompanion)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue()), getResources().getString(R.string.WakelockPlusApi));
        if (p0 == 0) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            return new Pair<>(Integer.valueOf(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context2, Integer.valueOf(br.com.xp.shared.R.color.IsEnabledMessage)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue()), getResources().getString(R.string.ToggleMessage));
        }
        if (p0 == 1) {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "");
            return new Pair<>(Integer.valueOf(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context3, Integer.valueOf(br.com.xp.shared.R.color.IsEnabledMessageCompanion)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue()), getResources().getString(R.string.WakelockPlusApi));
        }
        if (p0 == 2) {
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "");
            return new Pair<>(Integer.valueOf(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context4, Integer.valueOf(br.com.xp.shared.R.color.ColorUtilsCompanion)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue()), getResources().getString(R.string.Messages_gKt));
        }
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0 ? p0 == 3 : p0 == 2) {
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "");
            return new Pair<>(Integer.valueOf(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context5, Integer.valueOf(br.com.xp.shared.R.color.ToggleMessage)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue()), getResources().getString(R.string.IsEnabledMessage));
        }
        if (p0 != 4) {
            if (p0 != 5) {
                return pair;
            }
            Context context6 = getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "");
            return new Pair<>(Integer.valueOf(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context6, Integer.valueOf(br.com.xp.shared.R.color.ColorUtils)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue()), getResources().getString(R.string.WakelockPlusApiCompanion));
        }
        Context context7 = getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "");
        Pair<Integer, String> pair2 = new Pair<>(Integer.valueOf(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context7, Integer.valueOf(br.com.xp.shared.R.color.FlutterError)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue()), getResources().getString(R.string.ToggleMessageCompanion));
        int i3 = WakelockPlusApiCodec + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return pair2;
    }

    public final void setTitle(String titleText) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 55;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        if (titleText != null) {
            int i5 = i3 + 49;
            WakelockPlusApiCodec = i5 % 128;
            if (i5 % 2 == 0) {
                this.ColorUtils.setText(titleText);
            } else {
                this.ColorUtils.setText(titleText);
                int i6 = 17 / 0;
            }
        }
    }
}

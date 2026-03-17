package br.com.xpinc.mobile.soma.subtitlebullet;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.xpComponents.R;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpSubtitleBulletBinding;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u001d\u001a\u00020\u001eH\u0016J\"\u0010-\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020\b2\u0010\b\u0002\u0010/\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u000100H\u0002J\b\u00101\u001a\u00020\u001eH\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0017@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010 \u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u001f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R&\u0010%\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b8\u0006@FX\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R&\u0010*\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b8\u0006@FX\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)¨\u00062"}, d2 = {"Lbr/com/xpinc/mobile/soma/subtitlebullet/SomaXpSubtitleBulletView;", "Landroid/widget/LinearLayout;", "Lcom/xpinc/soma/view/StateComponent;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "binding", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpSubtitleBulletBinding;", "normalLayout", "skeletonLayout", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "value", "Lcom/xpinc/soma/view/StateComponent$State;", "currentState", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "changeViewState", "", "", "subtitleText", "getSubtitleText", "()Ljava/lang/String;", "setSubtitleText", "(Ljava/lang/String;)V", "subtitleTextColor", "getSubtitleTextColor", "()I", "setSubtitleTextColor", "(I)V", "bulletColor", "getBulletColor", "setBulletColor", "setLayout", TtmlNode.TAG_LAYOUT, "action", "Lkotlin/Function0;", "setData", "xpcomponents_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpSubtitleBulletView extends LinearLayout implements StateComponent {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private ViewSomaXpSubtitleBulletBinding ColorUtils;
    private final int ColorUtilsCompanion;
    private final int IsEnabledMessageCompanion;
    private int bulletColor;
    private StateComponent.State currentState;
    private View currentView;
    private String subtitleText;
    private int subtitleTextColor;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpSubtitleBulletView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = FlutterError + 19;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i5 = IsEnabledMessage + 23;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            i = R.attr.ArtificialStackFrames;
            int i7 = FlutterError + 103;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
        }
        this(context, attributeSet, i, (i3 & 8) != 0 ? R.style.ArtificialStackFrames : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpSubtitleBulletView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewSomaXpSubtitleBulletBinding viewSomaXpSubtitleBulletBindingColorUtils = ViewSomaXpSubtitleBulletBinding.ColorUtils(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpSubtitleBulletBindingColorUtils, "");
        this.ColorUtils = viewSomaXpSubtitleBulletBindingColorUtils;
        this.ColorUtilsCompanion = R.layout.IPostMessageServiceStubProxy;
        this.IsEnabledMessageCompanion = R.layout.ITrustedWebActivityCallbackStub;
        LinearLayout linearLayoutFlutterError = this.ColorUtils.FlutterError();
        Intrinsics.checkNotNullExpressionValue(linearLayoutFlutterError, "");
        this.currentView = linearLayoutFlutterError;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        this.subtitleText = ExtentionsKt.FlutterError(context);
        this.subtitleTextColor = -1;
        this.bulletColor = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.WakelockPlusApiCompanioncodec2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.r8lambdaKrBLxNpMJdSxVU3Lsj65hn0UyA, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.EdgeToEdge);
        if (string != null) {
            setSubtitleText(string);
            int i3 = IsEnabledMessage + 109;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 2 % 2;
            }
        }
        setSubtitleTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.onStart, -1));
        setBulletColor(typedArrayObtainStyledAttributes.getColor(R.styleable.getLifecycleRegistry, -1));
        typedArrayObtainStyledAttributes.recycle();
        int i5 = FlutterError + 69;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 29 / 0;
        }
    }

    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            ColorUtilsCompanion();
            int i3 = 2 / 0;
        } else {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            ColorUtilsCompanion();
        }
        int i4 = IsEnabledMessage + 43;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        Object obj = null;
        if (i2 == 1) {
            IsEnabledMessageCompanion(this, this.IsEnabledMessageCompanion);
            int i3 = IsEnabledMessage + 117;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 61;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0 ? i2 == 2 : i2 == 5) {
            ColorUtils(this.ColorUtilsCompanion, new Function0() { // from class: br.com.xpinc.mobile.soma.subtitlebullet.SomaXpSubtitleBulletView$$ExternalSyntheticLambda0
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = 2 % 2;
                    int i6 = FlutterError + 89;
                    IsEnabledMessage = i6 % 128;
                    int i7 = i6 % 2;
                    Unit unitIsEnabledMessageCompanion = SomaXpSubtitleBulletView.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                    int i8 = IsEnabledMessage + 77;
                    FlutterError = i8 % 128;
                    if (i8 % 2 == 0) {
                        return unitIsEnabledMessageCompanion;
                    }
                    throw null;
                }
            });
            return;
        }
        if (i2 != 3) {
            ViewExtentionKt.IsEnabledMessageCompanion(this);
            return;
        }
        ColorUtils(this.ColorUtilsCompanion, new Function0() { // from class: br.com.xpinc.mobile.soma.subtitlebullet.SomaXpSubtitleBulletView$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = 2 % 2;
                int i6 = FlutterError + 37;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                Unit unitFlutterError = SomaXpSubtitleBulletView.FlutterError(this.IsEnabledMessageCompanion);
                int i8 = ColorUtilsCompanion + 79;
                FlutterError = i8 % 128;
                if (i8 % 2 != 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        });
        int i5 = FlutterError + 57;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessage(SomaXpSubtitleBulletView somaXpSubtitleBulletView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpSubtitleBulletView, "");
        somaXpSubtitleBulletView.IsEnabledMessageCompanion();
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 5;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ColorUtilsCompanion(SomaXpSubtitleBulletView somaXpSubtitleBulletView) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpSubtitleBulletView, "");
        somaXpSubtitleBulletView.IsEnabledMessageCompanion();
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void setSubtitleText(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.subtitleText = str;
        this.ColorUtils.FlutterError.setText(str);
        int i4 = IsEnabledMessage + 47;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setSubtitleTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 59;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            this.subtitleTextColor = i;
            throw null;
        }
        this.subtitleTextColor = i;
        if (-1 != i) {
            this.ColorUtils.FlutterError.setTextColor(i);
        }
        int i4 = FlutterError + 45;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setBulletColor(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 107;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        this.bulletColor = i;
        if (-1 != i) {
            int i6 = i4 + 113;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                ImageView imageView = this.ColorUtils.IsEnabledMessageCompanion;
                Intrinsics.checkNotNullExpressionValue(imageView, "");
                br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(imageView, i);
            } else {
                ImageView imageView2 = this.ColorUtils.IsEnabledMessageCompanion;
                Intrinsics.checkNotNullExpressionValue(imageView2, "");
                br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(imageView2, i);
                int i7 = 16 / 0;
            }
        }
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(SomaXpSubtitleBulletView somaXpSubtitleBulletView, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        somaXpSubtitleBulletView.ColorUtils(i, null);
        int i5 = FlutterError + 51;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    private final void ColorUtils(int i, Function0<Unit> function0) {
        int i2 = 2 % 2;
        removeAllViews();
        if (i == R.layout.IPostMessageServiceStubProxy) {
            int i3 = FlutterError + 121;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            ViewSomaXpSubtitleBulletBinding viewSomaXpSubtitleBulletBindingColorUtils = ViewSomaXpSubtitleBulletBinding.ColorUtils(LayoutInflater.from(getContext()), this);
            this.ColorUtils = viewSomaXpSubtitleBulletBindingColorUtils;
            setCurrentView(viewSomaXpSubtitleBulletBindingColorUtils.FlutterError());
            int i5 = FlutterError + 63;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        } else if (i == R.layout.ITrustedWebActivityCallbackStub) {
            setCurrentView(LayoutInflater.from(getContext()).inflate(i, this));
        }
        if (function0 != null) {
            int i7 = FlutterError + 73;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            function0.invoke();
        }
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        setSubtitleText(this.subtitleText);
        setSubtitleTextColor(this.subtitleTextColor);
        setBulletColor(this.bulletColor);
        int i4 = IsEnabledMessage + 55;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        int i4 = FlutterError + 11;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final int getSubtitleTextColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.subtitleTextColor;
        int i6 = i2 + 27;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final String getSubtitleText() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 39;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.subtitleText;
        int i4 = i2 + 69;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 29;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        View view = this.currentView;
        int i5 = i2 + 75;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return view;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.currentState;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getBulletColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 3;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.bulletColor;
        int i6 = i2 + 125;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpSubtitleBulletView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpSubtitleBulletView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpSubtitleBulletView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 2;
                int i = ColorUtilsCompanion + 115;
                ColorUtils = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 3;
                int i4 = ColorUtils + 111;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SomaXpSubtitleBulletView somaXpSubtitleBulletView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(somaXpSubtitleBulletView);
        int i4 = FlutterError + 117;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit FlutterError(SomaXpSubtitleBulletView somaXpSubtitleBulletView) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(somaXpSubtitleBulletView);
        int i4 = IsEnabledMessage + 121;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }
}

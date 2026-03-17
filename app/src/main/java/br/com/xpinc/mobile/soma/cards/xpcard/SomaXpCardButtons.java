package br.com.xpinc.mobile.soma.cards.xpcard;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.mobile.soma.cards.R;
import br.com.xpinc.mobile.soma.cards.databinding.SomaPrimaryButtonBinding;
import br.com.xpinc.mobile.soma.cards.databinding.SomaSecondaryButtonBinding;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 ,2\u00020\u0001:\u0001,B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\r2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\r2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\r2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0016J\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0016J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0016J\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u0016J\u0017\u0010\u0010\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u001cJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u001cJ\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u001cJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u001dR5\u0010!\u001a\u0015\u0012\t\u0012\u00070\u001f¢\u0006\u0002\b \u0012\u0004\u0012\u00020\r\u0018\u00010\u001e8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010'\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010\u001cR\u0016\u0010\u0012\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010("}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXpCardButtons;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXpCardButtonContent;", "", "IsEnabledMessage", "(Ljava/util/List;)V", "FlutterError", "IsEnabledMessageCompanion", "ColorUtils", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXpCardButtonContent;Z)V", "(Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXpCardButtonContent;)V", "Lcom/xpinc/soma/buttons/SomaButton;", "(Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXpCardButtonContent;)Lcom/xpinc/soma/buttons/SomaButton;", "Landroid/view/View;", "addView", "(Landroid/view/View;)V", "(I)V", "()V", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "clickAction", "Lkotlin/jvm/functions/Function1;", "getClickAction", "()Lkotlin/jvm/functions/Function1;", "setClickAction", "(Lkotlin/jvm/functions/Function1;)V", "marginSeparator", "I", "getMarginSeparator", "()I", "setMarginSeparator", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpCardButtons extends LinearLayout {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int ColorUtils;
    private Function1<? super String, Unit> clickAction;
    private int marginSeparator;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = i3 | i;
        int i8 = ~i;
        int i9 = ~i2;
        int i10 = ~(i8 | i9);
        int i11 = ~i3;
        int i12 = i10 | (~(i11 | i2));
        int i13 = ~(i9 | i3);
        int i14 = i12 | i13;
        int i15 = (~(i2 | i11 | i)) | i13;
        int i16 = i3 + i + i4 + (1881146393 * i5) + ((-1035018111) * i6);
        int i17 = i16 * i16;
        int i18 = ((i3 * (-1924067824)) - 304087040) + ((-1924067824) * i) + (i7 * (-674303503)) + ((-674303503) * i14) + (674303503 * i15) + (1696595968 * i4) + (1612709888 * i5) + ((-182452224) * i6) + ((-1611137024) * i17);
        int i19 = (i3 * (-928100048)) + 945860906 + (i * (-928100048)) + (i7 * (-189)) + (i14 * (-189)) + (i15 * PsExtractor.PRIVATE_STREAM_1) + (i4 * (-928100237)) + (i5 * (-1331189957)) + (i6 * 1329932787) + (i17 * 1550319616);
        int i20 = i18 + (i19 * i19 * 1690828800);
        return i20 != 1 ? i20 != 2 ? i20 != 3 ? FlutterError(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpCardButtons(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = ColorUtils + 81;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            attributeSet = null;
        }
        i = (i3 & 4) != 0 ? R.attr.ColorUtils : i;
        if ((i3 & 8) != 0) {
            int i6 = FlutterError + 5;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            i2 = R.style.IsEnabledMessage;
            int i8 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpCardButtons(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.marginSeparator = (int) ContextExtensionKt.ColorUtils(context, R.attr.ICustomTabsCallbackDefault);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.onConfigurationChanged, i, i2);
        this.marginSeparator = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.onCreate, ContextExtensionKt.ColorUtils(context, R.attr.ICustomTabsCallbackDefault));
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(0);
        setGravity(8388613);
    }

    public final void IsEnabledMessage(List<SomaXpCardButtonContent> p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        removeAllViews();
        FlutterError(p0);
        int i4 = ColorUtils + 41;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void FlutterError(List<SomaXpCardButtonContent> p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(p0);
        FlutterError(-84223306, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), 84223306, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), new Object[]{this, p0}, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils());
        FlutterError();
        int i4 = FlutterError + 55;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 81 / 0;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SomaXpCardButtons somaXpCardButtons = (SomaXpCardButtons) objArr[0];
        List list = (List) objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (list.isEmpty()) {
            ViewExtentionKt.IsEnabledMessageCompanion(somaXpCardButtons);
            return null;
        }
        boolean z = list.size() == 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            somaXpCardButtons.ColorUtilsCompanion((SomaXpCardButtonContent) it.next(), z);
            int i4 = FlutterError + 63;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 / 4;
            }
        }
        return null;
    }

    private final void ColorUtils(List<SomaXpCardButtonContent> p0) {
        int i;
        int i2 = 2 % 2;
        if (p0.size() > 1) {
            int i3 = ColorUtils + 25;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            i = 0;
        } else {
            i = -2;
        }
        this.ColorUtils = i;
        int i5 = FlutterError + 125;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    private final void ColorUtilsCompanion(SomaXpCardButtonContent p0, boolean p1) {
        int i = 2 % 2;
        int i2 = WhenMappings.$EnumSwitchMapping$0[p0.IsEnabledMessage().ordinal()];
        if (i2 == 1) {
            if (p1) {
                ColorUtils(p0);
                return;
            }
            IsEnabledMessageCompanion(p0);
            int i3 = ColorUtils + 15;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            return;
        }
        if (i2 == 2) {
            ColorUtilsCompanion(p0);
            int i4 = ColorUtils + 77;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            return;
        }
        int i5 = ColorUtils + 103;
        int i6 = i5 % 128;
        FlutterError = i6;
        int i7 = i5 % 2;
        if (i2 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        int i8 = i6 + 125;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
        IsEnabledMessage(p0);
    }

    private final void ColorUtils(SomaXpCardButtonContent p0) {
        int i = 2 % 2;
        SomaButton somaButtonFlutterError = FlutterError(p0);
        somaButtonFlutterError.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        addView(somaButtonFlutterError);
        int i2 = ColorUtils + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private final void IsEnabledMessageCompanion(SomaXpCardButtonContent p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        addView(FlutterError(p0));
        int i4 = ColorUtils + 1;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0032 A[PHI: r1
      0x0032: PHI (r1v3 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>) = 
      (r1v2 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>)
      (r1v4 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>)
     binds: [B:8:0x0030, B:5:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtilsCompanion(java.lang.Object[] r5) {
        /*
            r0 = 0
            r1 = r5[r0]
            br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons r1 = (br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons) r1
            r2 = 1
            r5 = r5[r2]
            br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtonContent r5 = (br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtonContent) r5
            r2 = 2
            int r3 = r2 % r2
            int r3 = br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons.FlutterError
            int r3 = r3 + 115
            int r4 = r3 % 128
            br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons.ColorUtils = r4
            int r3 = r3 % r2
            java.lang.String r4 = ""
            if (r3 == 0) goto L28
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r4)
            kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r1 = r1.clickAction
            r3 = 70
            int r3 = r3 / r0
            if (r1 == 0) goto L47
            goto L32
        L28:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r4)
            kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r1 = r1.clickAction
            if (r1 == 0) goto L47
        L32:
            int r3 = br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons.FlutterError
            int r3 = r3 + 13
            int r4 = r3 % 128
            br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons.ColorUtils = r4
            int r3 = r3 % r2
            java.lang.String r5 = r5.ColorUtilsCompanion()
            r1.invoke(r5)
            if (r3 == 0) goto L47
            r5 = 31
            int r5 = r5 / r0
        L47:
            int r5 = br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons.FlutterError
            int r5 = r5 + 9
            int r0 = r5 % 128
            br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons.ColorUtils = r0
            int r5 = r5 % r2
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons.ColorUtilsCompanion(java.lang.Object[]):java.lang.Object");
    }

    private final void ColorUtilsCompanion(final SomaXpCardButtonContent p0) {
        int i = 2 % 2;
        SomaButton somaButton = SomaSecondaryButtonBinding.IsEnabledMessage(LayoutInflater.from(getContext())).FlutterError;
        somaButton.setLayoutParams(new LinearLayout.LayoutParams(this.ColorUtils, -2));
        somaButton.setText(p0.FlutterError());
        somaButton.setEnabled(p0.ColorUtils());
        somaButton.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 87;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SomaXpCardButtons somaXpCardButtons = this.ColorUtilsCompanion;
                if (i4 == 0) {
                    SomaXpCardButtons.IsEnabledMessageCompanion(somaXpCardButtons, p0, view);
                } else {
                    SomaXpCardButtons.IsEnabledMessageCompanion(somaXpCardButtons, p0, view);
                    int i5 = 72 / 0;
                }
            }
        });
        addView(somaButton);
        int i2 = FlutterError + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void IsEnabledMessage(SomaXpCardButtonContent p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            SomaButton somaButtonFlutterError = FlutterError(p0);
            somaButtonFlutterError.setIcon(ContextCompat.getDrawable(somaButtonFlutterError.getContext(), R.drawable.FlutterError));
            addView(somaButtonFlutterError);
            int i3 = 17 / 0;
        } else {
            SomaButton somaButtonFlutterError2 = FlutterError(p0);
            somaButtonFlutterError2.setIcon(ContextCompat.getDrawable(somaButtonFlutterError2.getContext(), R.drawable.FlutterError));
            addView(somaButtonFlutterError2);
        }
        int i4 = ColorUtils + 25;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final SomaButton FlutterError(final SomaXpCardButtonContent p0) {
        int i = 2 % 2;
        SomaButton somaButton = SomaPrimaryButtonBinding.ColorUtils(LayoutInflater.from(getContext())).IsEnabledMessage;
        somaButton.setLayoutParams(new LinearLayout.LayoutParams(this.ColorUtils, -2));
        somaButton.setText(p0.FlutterError());
        somaButton.setEnabled(p0.ColorUtils());
        somaButton.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 59;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    SomaXpCardButtons.FlutterError(this.ColorUtilsCompanion, p0, view);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                SomaXpCardButtons.FlutterError(this.ColorUtilsCompanion, p0, view);
                int i4 = FlutterError + 81;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(somaButton, "");
        int i2 = ColorUtils + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return somaButton;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0029 A[PHI: r3
      0x0029: PHI (r3v2 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>) = 
      (r3v1 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>)
      (r3v7 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>)
     binds: [B:8:0x0027, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessage(br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons r3, br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtonContent r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons.ColorUtils
            int r1 = r1 + 115
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons.FlutterError = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r3 = r3.clickAction
            r1 = 28
            int r1 = r1 / 0
            if (r3 == 0) goto L30
            goto L29
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r3 = r3.clickAction
            if (r3 == 0) goto L30
        L29:
            java.lang.String r4 = r4.ColorUtilsCompanion()
            r3.invoke(r4)
        L30:
            int r3 = br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons.ColorUtils
            int r3 = r3 + 85
            int r4 = r3 % 128
            br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons.FlutterError = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L3c
            return
        L3c:
            r3 = 0
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons.IsEnabledMessage(br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons, br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtonContent):void");
    }

    @Override // android.view.ViewGroup
    public final void addView(View p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.addView(p0);
        IsEnabledMessageCompanion(indexOfChild(p0));
        int i4 = ColorUtils + 73;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        if (getChildCount() <= 1) {
            return;
        }
        if (p0 > 0) {
            int i2 = ColorUtils + 43;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                ColorUtils(p0);
                ColorUtilsCompanion(p0);
                throw null;
            }
            ColorUtils(p0);
            ColorUtilsCompanion(p0);
        }
        int i3 = FlutterError + 45;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 32 / 0;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXpCardButtons$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void ColorUtils(int p0) {
        View childAt;
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            childAt = getChildAt(p0);
            int i3 = 94 / 0;
            if (childAt == null) {
                return;
            }
        } else {
            childAt = getChildAt(p0);
            if (childAt == null) {
                return;
            }
        }
        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        }
        int i4 = FlutterError + 39;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.setMargins(this.marginSeparator / 3, 1, 1, 1);
            childAt.setLayoutParams(layoutParams2);
        } else {
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams3.setMargins(this.marginSeparator / 2, 0, 0, 0);
            childAt.setLayoutParams(layoutParams3);
        }
    }

    private final void ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        View childAt = getChildAt(p0 - 1);
        if (childAt != null) {
            int i4 = ColorUtils + 107;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            int i6 = ColorUtils + 119;
            FlutterError = i6 % 128;
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            if (i6 % 2 == 0) {
                layoutParams2.setMargins(1, 1, this.marginSeparator << 3, 1);
            } else {
                layoutParams2.setMargins(0, 0, this.marginSeparator / 2, 0);
            }
            childAt.setLayoutParams(layoutParams2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void FlutterError() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons.FlutterError
            int r1 = r1 + 45
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1d
            int r1 = r6.getChildCount()
            float r1 = (float) r1
            r6.setWeightSum(r1)
            int r1 = r6.getChildCount()
            if (r1 <= 0) goto L60
            goto L2c
        L1d:
            int r1 = r6.getChildCount()
            float r1 = (float) r1
            r6.setWeightSum(r1)
            int r1 = r6.getChildCount()
            r2 = 1
            if (r1 <= r2) goto L60
        L2c:
            r1 = r6
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            kotlin.sequences.Sequence r1 = androidx.core.view.ViewGroupKt.IsEnabledMessageCompanion(r1)
            java.util.Iterator r1 = r1.iterator()
        L37:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L60
            java.lang.Object r2 = r1.next()
            android.view.View r2 = (android.view.View) r2
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            if (r3 == 0) goto L58
            android.widget.LinearLayout$LayoutParams r3 = (android.widget.LinearLayout.LayoutParams) r3
            android.view.ViewGroup$LayoutParams r3 = (android.view.ViewGroup.LayoutParams) r3
            r4 = r3
            android.widget.LinearLayout$LayoutParams r4 = (android.widget.LinearLayout.LayoutParams) r4
            r5 = 1065353216(0x3f800000, float:1.0)
            r4.weight = r5
            r2.setLayoutParams(r3)
            goto L37
        L58:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams"
            r0.<init>(r1)
            throw r0
        L60:
            int r1 = br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons.FlutterError
            int r1 = r1 + 37
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons.ColorUtils = r2
            int r1 = r1 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cards.xpcard.SomaXpCardButtons.FlutterError():void");
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SomaXpCardButtons somaXpCardButtons = (SomaXpCardButtons) objArr[0];
        SomaXpCardButtonContent somaXpCardButtonContent = (SomaXpCardButtonContent) objArr[1];
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessage(somaXpCardButtons, somaXpCardButtonContent);
                Callback.onClick_exit();
                return null;
            }
            IsEnabledMessage(somaXpCardButtons, somaXpCardButtonContent);
            Callback.onClick_exit();
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SomaXpCardButtons somaXpCardButtons = (SomaXpCardButtons) objArr[0];
        SomaXpCardButtonContent somaXpCardButtonContent = (SomaXpCardButtonContent) objArr[1];
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(1451791517, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -1451791514, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), new Object[]{somaXpCardButtons, somaXpCardButtonContent}, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils());
            Callback.onClick_exit();
            int i4 = FlutterError + 89;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public final void setMarginSeparator(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 49;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.marginSeparator = i;
        if (i4 == 0) {
            throw null;
        }
    }

    public final void setClickAction(Function1<? super String, Unit> function1) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.clickAction = function1;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getMarginSeparator() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.marginSeparator;
        }
        throw null;
    }

    public final Function1<String, Unit> getClickAction() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 37;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        Function1 function1 = this.clickAction;
        int i4 = i2 + 103;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return function1;
        }
        obj.hashCode();
        throw null;
    }

    private static final void FlutterError(SomaXpCardButtons somaXpCardButtons, SomaXpCardButtonContent somaXpCardButtonContent) {
        FlutterError(1451791517, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -1451791514, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), new Object[]{somaXpCardButtons, somaXpCardButtonContent}, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils());
    }

    private final void IsEnabledMessageCompanion(List<SomaXpCardButtonContent> p0) {
        FlutterError(-84223306, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), 84223306, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), new Object[]{this, p0}, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardButtons(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardButtons(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardButtons(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int FlutterError;

        static {
            int[] iArr = new int[CardButtonStyle.values().length];
            try {
                iArr[CardButtonStyle.ColorUtils.ordinal()] = 1;
                int i = ColorUtils + 125;
                FlutterError = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CardButtonStyle.FlutterError.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CardButtonStyle.ColorUtilsCompanion.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = FlutterError + 47;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 66 / 0;
            }
        }
    }

    public static /* synthetic */ void FlutterError(SomaXpCardButtons somaXpCardButtons, SomaXpCardButtonContent somaXpCardButtonContent, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(-1025542121, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), 1025542123, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), new Object[]{somaXpCardButtons, somaXpCardButtonContent, view}, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils());
        int i4 = FlutterError + 119;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaXpCardButtons somaXpCardButtons, SomaXpCardButtonContent somaXpCardButtonContent, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(-1836578839, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), 1836578840, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), new Object[]{somaXpCardButtons, somaXpCardButtonContent, view}, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils());
        int i4 = FlutterError + 61;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}

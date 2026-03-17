package br.com.xpinc.soma.assetcard.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.soma.assetcard.R;
import br.com.xpinc.soma.assetcard.components.vo.CardButtonStyle;
import br.com.xpinc.soma.assetcard.components.vo.SomaAssertCardButtonVO;
import br.com.xpinc.soma.assetcard.databinding.SomaAssetCardButtonsPrimaryButtonBinding;
import br.com.xpinc.soma.assetcard.databinding.SomaAssetCardButtonsSecondaryButtonBinding;
import br.com.xpinc.stock.R;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.buttons.SomaButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0000\u0018\u0000 22\u00020\u0001:\u00012B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015H\u0002¢\u0006\u0004\b\u0013\u0010\u0016J\u0017\u0010\u0010\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0010\u0010\u0014J\u0017\u0010\u000e\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u000e\u0010\u0014J\u0017\u0010\f\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\f\u0010\u0014J\u0017\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u000f\u0010\u0014R5\u0010\u001a\u001a\u0015\u0012\t\u0012\u00070\u0018¢\u0006\u0002\b\u0019\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00178\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R*\u0010'\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R*\u0010*\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010\"\u001a\u0004\b+\u0010$\"\u0004\b,\u0010&R6\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00110\u00152\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00110\u00158\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u0016\"\u0004\b0\u00101R\u0016\u0010\u0013\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\""}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/SomaAssetCardButtonsView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtils", "()V", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "FlutterError", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssertCardButtonVO;", "Lcom/xpinc/soma/buttons/SomaButton;", "IsEnabledMessage", "(Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssertCardButtonVO;)Lcom/xpinc/soma/buttons/SomaButton;", "", "()Ljava/util/List;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "clickAction", "Lkotlin/jvm/functions/Function1;", "getClickAction", "()Lkotlin/jvm/functions/Function1;", "setClickAction", "(Lkotlin/jvm/functions/Function1;)V", "value", "buttonItemMarginStart", "I", "getButtonItemMarginStart", "()I", "setButtonItemMarginStart", "(I)V", "buttonItemMarginEnd", "getButtonItemMarginEnd", "setButtonItemMarginEnd", "buttonItemHeight", "getButtonItemHeight", "setButtonItemHeight", MessagingConstants.ContentCard.UIKeys.BUTTONS, "Ljava/util/List;", "getButtons", "setButtons", "(Ljava/util/List;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaAssetCardButtonsView extends LinearLayout {
    private static int ColorUtils = 1;
    private static final Companion Companion = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int IsEnabledMessage;
    private int buttonItemHeight;
    private int buttonItemMarginEnd;
    private int buttonItemMarginStart;
    private List<SomaAssertCardButtonVO> buttons;
    private Function1<? super String, Unit> clickAction;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i;
        int i8 = ~(i7 | i2);
        int i9 = ~i2;
        int i10 = ~((~i6) | i9);
        int i11 = ~(i9 | i);
        int i12 = i10 | i11;
        int i13 = (~(i6 | i7)) | i11 | i8;
        int i14 = i2 + i + i3 + ((-168536539) * i4) + (1787681333 * i5);
        int i15 = i14 * i14;
        int i16 = ((-1349843359) * i2) + 1460535296 + ((-923239215) * i) + ((-1716058528) * i8) + (i12 * (-1289454384)) + ((-1289454384) * i13) + (366215168 * i3) + (1604583424 * i4) + (216268800 * i5) + (1778253824 * i15);
        int i17 = (i2 * (-925914073)) + 175428941 + (i * (-925912777)) + (i8 * (-864)) + (i12 * 432) + (i13 * 432) + (i3 * (-925913209)) + (i4 * 1252505731) + (i5 * 30625011) + (i15 * (-2030960640));
        int i18 = i16 + (i17 * i17 * 899809280);
        if (i18 != 1) {
            return i18 != 2 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
        }
        final SomaAssetCardButtonsView somaAssetCardButtonsView = (SomaAssetCardButtonsView) objArr[0];
        final SomaAssertCardButtonVO somaAssertCardButtonVO = (SomaAssertCardButtonVO) objArr[1];
        int i19 = 2 % 2;
        SomaButton somaButton = SomaAssetCardButtonsPrimaryButtonBinding.ColorUtilsCompanion(LayoutInflater.from(somaAssetCardButtonsView.getContext()), somaAssetCardButtonsView).IsEnabledMessageCompanion;
        somaButton.setLayoutParams(new LinearLayout.LayoutParams(somaAssetCardButtonsView.IsEnabledMessage, somaAssetCardButtonsView.buttonItemHeight));
        somaButton.setText(somaAssertCardButtonVO.getTitle());
        somaButton.setEnabled(somaAssertCardButtonVO.isEnabled());
        somaButton.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.soma.assetcard.components.SomaAssetCardButtonsView$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i20 = 2 % 2;
                int i21 = IsEnabledMessageCompanion + 43;
                ColorUtils = i21 % 128;
                int i22 = i21 % 2;
                SomaAssetCardButtonsView.IsEnabledMessageCompanion(this.IsEnabledMessage, somaAssertCardButtonVO, view);
                int i23 = ColorUtils + 99;
                IsEnabledMessageCompanion = i23 % 128;
                if (i23 % 2 != 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(somaButton, "");
        int i20 = FlutterError + 83;
        IsEnabledMessageCompanion = i20 % 128;
        int i21 = i20 % 2;
        return somaButton;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaAssetCardButtonsView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i3 & 2) != 0) {
            int i4 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i5 = FlutterError + 95;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = R.attr.ColorUtils;
                obj.hashCode();
                throw null;
            }
            i = R.attr.ColorUtils;
            int i7 = FlutterError + 7;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
        }
        if ((i3 & 8) != 0) {
            int i10 = IsEnabledMessageCompanion + 117;
            FlutterError = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = R.style.IsEnabledMessage;
                throw null;
            }
            i2 = R.style.IsEnabledMessage;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaAssetCardButtonsView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.buttons = CollectionsKt.emptyList();
        ColorUtils();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaControllerCompatCallback, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setButtonItemMarginStart((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver, 0.0f));
        setButtonItemMarginEnd((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompat, 0.0f));
        setButtonItemHeight((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatCallbackMessageHandler, 0.0f));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setButtonItemMarginStart(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 117;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if (this.buttonItemMarginStart != i) {
            int i6 = i4 + 5;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                this.buttonItemMarginStart = i;
                IsEnabledMessageCompanion();
            } else {
                this.buttonItemMarginStart = i;
                IsEnabledMessageCompanion();
                throw null;
            }
        }
    }

    public final void setButtonItemMarginEnd(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 9;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if (this.buttonItemMarginEnd != i) {
            int i6 = i4 + 55;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            this.buttonItemMarginEnd = i;
            IsEnabledMessageCompanion();
            int i8 = FlutterError + 63;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
        }
    }

    public final void setButtonItemHeight(int i) {
        int i2 = 2 % 2;
        if (this.buttonItemHeight != i) {
            int i3 = IsEnabledMessageCompanion + 41;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                this.buttonItemHeight = i;
                IsEnabledMessageCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            this.buttonItemHeight = i;
            IsEnabledMessageCompanion();
        }
        int i4 = IsEnabledMessageCompanion + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setButtons(List<SomaAssertCardButtonVO> list) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(list, "");
            this.buttons = list;
            IsEnabledMessageCompanion();
        } else {
            Intrinsics.checkNotNullParameter(list, "");
            this.buttons = list;
            IsEnabledMessageCompanion();
            int i3 = 58 / 0;
        }
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        setOrientation(0);
        setGravity(8388613);
        int i2 = FlutterError + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0039, code lost:
    
        if (r11.buttons.isEmpty() != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
    
        if (r11.buttons.isEmpty() != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
    
        com.xpinc.soma.utils.ViewExtentionKt.IsEnabledMessageCompanion(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
    
        com.xpinc.soma.utils.ViewExtentionKt.FlutterError(r11);
        FlutterError();
        r1 = br.com.xpinc.soma.assetcard.components.SomaAssetCardButtonsView.IsEnabledMessageCompanion + 85;
        br.com.xpinc.soma.assetcard.components.SomaAssetCardButtonsView.FlutterError = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007d, code lost:
    
        if ((r1 % 2) != 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0080, code lost:
    
        r0 = null;
        r0.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion() {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.soma.assetcard.components.SomaAssetCardButtonsView.IsEnabledMessageCompanion
            int r1 = r1 + 81
            int r2 = r1 % 128
            br.com.xpinc.soma.assetcard.components.SomaAssetCardButtonsView.FlutterError = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L3c
            r11.removeAllViews()
            java.lang.Object[] r9 = new java.lang.Object[r2]
            r9[r3] = r11
            int r10 = br.com.xpinc.stock.R.drawable.ColorUtils()
            int r6 = br.com.xpinc.stock.R.drawable.ColorUtils()
            int r7 = br.com.xpinc.stock.R.drawable.ColorUtils()
            int r8 = br.com.xpinc.stock.R.drawable.ColorUtils()
            r5 = -1703455341(0xffffffff9a775593, float:-5.114753E-23)
            r4 = 1703455341(0x6588aa6d, float:8.0673205E22)
            ColorUtilsCompanion(r4, r5, r6, r7, r8, r9, r10)
            java.util.List<br.com.xpinc.soma.assetcard.components.vo.SomaAssertCardButtonVO> r1 = r11.buttons
            boolean r1 = r1.isEmpty()
            r2 = 83
            int r2 = r2 / r3
            if (r1 == 0) goto L6b
            goto L64
        L3c:
            r11.removeAllViews()
            java.lang.Object[] r8 = new java.lang.Object[r2]
            r8[r3] = r11
            int r9 = br.com.xpinc.stock.R.drawable.ColorUtils()
            int r5 = br.com.xpinc.stock.R.drawable.ColorUtils()
            int r6 = br.com.xpinc.stock.R.drawable.ColorUtils()
            int r7 = br.com.xpinc.stock.R.drawable.ColorUtils()
            r4 = -1703455341(0xffffffff9a775593, float:-5.114753E-23)
            r3 = 1703455341(0x6588aa6d, float:8.0673205E22)
            ColorUtilsCompanion(r3, r4, r5, r6, r7, r8, r9)
            java.util.List<br.com.xpinc.soma.assetcard.components.vo.SomaAssertCardButtonVO> r1 = r11.buttons
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L6b
        L64:
            r0 = r11
            android.view.View r0 = (android.view.View) r0
            com.xpinc.soma.utils.ViewExtentionKt.IsEnabledMessageCompanion(r0)
            return
        L6b:
            r1 = r11
            android.view.View r1 = (android.view.View) r1
            com.xpinc.soma.utils.ViewExtentionKt.FlutterError(r1)
            r11.FlutterError()
            int r1 = br.com.xpinc.soma.assetcard.components.SomaAssetCardButtonsView.IsEnabledMessageCompanion
            int r1 = r1 + 85
            int r2 = r1 % 128
            br.com.xpinc.soma.assetcard.components.SomaAssetCardButtonsView.FlutterError = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L80
            return
        L80:
            r0 = 0
            r0.hashCode()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.assetcard.components.SomaAssetCardButtonsView.IsEnabledMessageCompanion():void");
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SomaAssetCardButtonsView somaAssetCardButtonsView = (SomaAssetCardButtonsView) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        somaAssetCardButtonsView.IsEnabledMessage = somaAssetCardButtonsView.buttons.size() <= 1 ? -2 : 0;
        int i4 = FlutterError + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        if (this.buttons.size() == 1) {
            int i2 = IsEnabledMessageCompanion + 81;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            addView(IsEnabledMessage((SomaAssertCardButtonVO) CollectionsKt.first((List) this.buttons)));
            return;
        }
        List list = (List) ColorUtilsCompanion(1613907361, -1613907359, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), new Object[]{this}, R.drawable.ColorUtils());
        setWeightSum(list.size());
        Iterator it = list.iterator();
        while (!(!it.hasNext())) {
            addView((SomaButton) it.next());
            int i4 = IsEnabledMessageCompanion + 21;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private final SomaButton IsEnabledMessage(SomaAssertCardButtonVO p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = WhenMappings.$EnumSwitchMapping$0[p0.getStyle().ordinal()];
        if (i4 != 1) {
            if (i4 == 2) {
                return IsEnabledMessageCompanion(p0);
            }
            if (i4 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            return ColorUtils(p0);
        }
        SomaButton somaButtonFlutterError = FlutterError(p0);
        int i5 = IsEnabledMessageCompanion + 77;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return somaButtonFlutterError;
    }

    private final SomaButton FlutterError(SomaAssertCardButtonVO p0) {
        int i = 2 % 2;
        SomaButton somaButton = (SomaButton) ColorUtilsCompanion(-1969615943, 1969615944, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), new Object[]{this, p0}, R.drawable.ColorUtils());
        somaButton.setLayoutParams(new LinearLayout.LayoutParams(-1, this.buttonItemHeight));
        int i2 = FlutterError + 111;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return somaButton;
        }
        throw null;
    }

    private final SomaButton IsEnabledMessageCompanion(final SomaAssertCardButtonVO p0) {
        int i = 2 % 2;
        SomaButton somaButton = SomaAssetCardButtonsSecondaryButtonBinding.FlutterError(LayoutInflater.from(getContext()), this).IsEnabledMessageCompanion;
        somaButton.setLayoutParams(new LinearLayout.LayoutParams(this.IsEnabledMessage, this.buttonItemHeight));
        somaButton.setText(p0.getTitle());
        somaButton.setEnabled(p0.isEnabled());
        somaButton.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.soma.assetcard.components.SomaAssetCardButtonsView$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 109;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    SomaAssetCardButtonsView.FlutterError(this.ColorUtilsCompanion, p0, view);
                    throw null;
                }
                SomaAssetCardButtonsView.FlutterError(this.ColorUtilsCompanion, p0, view);
                int i4 = ColorUtils + 51;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(somaButton, "");
        int i2 = IsEnabledMessageCompanion + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return somaButton;
        }
        throw null;
    }

    private static final void ColorUtilsCompanion(SomaAssetCardButtonsView somaAssetCardButtonsView, SomaAssertCardButtonVO somaAssertCardButtonVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaAssetCardButtonsView, "");
        Intrinsics.checkNotNullParameter(somaAssertCardButtonVO, "");
        Function1<? super String, Unit> function1 = somaAssetCardButtonsView.clickAction;
        if (function1 != null) {
            int i4 = FlutterError + 85;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            function1.invoke(somaAssertCardButtonVO.getAction());
        }
        int i6 = FlutterError + 5;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final SomaButton ColorUtils(SomaAssertCardButtonVO p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            SomaButton somaButton = (SomaButton) ColorUtilsCompanion(-1969615943, 1969615944, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), new Object[]{this, p0}, R.drawable.ColorUtils());
            somaButton.setIcon(ContextCompat.getDrawable(somaButton.getContext(), br.com.xpinc.soma.assetcard.R.drawable.FlutterError));
            int i3 = FlutterError + 67;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return somaButton;
            }
            obj.hashCode();
            throw null;
        }
        SomaButton somaButton2 = (SomaButton) ColorUtilsCompanion(-1969615943, 1969615944, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), new Object[]{this, p0}, R.drawable.ColorUtils());
        somaButton2.setIcon(ContextCompat.getDrawable(somaButton2.getContext(), br.com.xpinc.soma.assetcard.R.drawable.FlutterError));
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0029 A[PHI: r3
      0x0029: PHI (r3v2 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>) = 
      (r3v1 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>)
      (r3v7 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>)
     binds: [B:23:0x0027, B:20:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void FlutterError(br.com.xpinc.soma.assetcard.components.SomaAssetCardButtonsView r3, br.com.xpinc.soma.assetcard.components.vo.SomaAssertCardButtonVO r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.soma.assetcard.components.SomaAssetCardButtonsView.FlutterError
            int r1 = r1 + 103
            int r2 = r1 % 128
            br.com.xpinc.soma.assetcard.components.SomaAssetCardButtonsView.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r3 = r3.clickAction
            r1 = 53
            int r1 = r1 / 0
            if (r3 == 0) goto L30
            goto L29
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r3 = r3.clickAction
            if (r3 == 0) goto L30
        L29:
            java.lang.String r4 = r4.getAction()
            r3.invoke(r4)
        L30:
            int r3 = br.com.xpinc.soma.assetcard.components.SomaAssetCardButtonsView.FlutterError
            int r3 = r3 + 111
            int r4 = r3 % 128
            br.com.xpinc.soma.assetcard.components.SomaAssetCardButtonsView.IsEnabledMessageCompanion = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L3c
            return
        L3c:
            r3 = 0
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.assetcard.components.SomaAssetCardButtonsView.FlutterError(br.com.xpinc.soma.assetcard.components.SomaAssetCardButtonsView, br.com.xpinc.soma.assetcard.components.vo.SomaAssertCardButtonVO):void");
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/SomaAssetCardButtonsView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SomaButton somaButtonIsEnabledMessageCompanion;
        SomaAssetCardButtonsView somaAssetCardButtonsView = (SomaAssetCardButtonsView) objArr[0];
        int i = 2 % 2;
        List<SomaAssertCardButtonVO> list = somaAssetCardButtonsView.buttons;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = FlutterError + 51;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SomaAssertCardButtonVO somaAssertCardButtonVO = (SomaAssertCardButtonVO) obj;
            int i5 = WhenMappings.$EnumSwitchMapping$0[somaAssertCardButtonVO.getStyle().ordinal()];
            if (i5 == 1) {
                somaButtonIsEnabledMessageCompanion = (SomaButton) ColorUtilsCompanion(-1969615943, 1969615944, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), new Object[]{somaAssetCardButtonsView, somaAssertCardButtonVO}, R.drawable.ColorUtils());
            } else if (i5 == 2) {
                somaButtonIsEnabledMessageCompanion = somaAssetCardButtonsView.IsEnabledMessageCompanion(somaAssertCardButtonVO);
            } else {
                if (i5 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                int i6 = IsEnabledMessageCompanion + 69;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                somaButtonIsEnabledMessageCompanion = somaAssetCardButtonsView.ColorUtils(somaAssertCardButtonVO);
            }
            SomaButton somaButton = somaButtonIsEnabledMessageCompanion;
            ViewGroup.LayoutParams layoutParams = somaButton.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            int i8 = IsEnabledMessageCompanion + 11;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            LinearLayout.LayoutParams layoutParams3 = layoutParams2;
            layoutParams3.weight = 1.0f;
            if (i2 == 0) {
                layoutParams3.setMargins(0, 0, somaAssetCardButtonsView.buttonItemMarginEnd, 0);
            } else {
                layoutParams3.setMargins(somaAssetCardButtonsView.buttonItemMarginStart, 0, 0, 0);
            }
            somaButton.setLayoutParams(layoutParams2);
            arrayList.add(somaButtonIsEnabledMessageCompanion);
            i2++;
        }
        return arrayList;
    }

    public final void setClickAction(Function1<? super String, Unit> function1) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 27;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.clickAction = function1;
        int i5 = i2 + 123;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final Function1<String, Unit> getClickAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.clickAction;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<SomaAssertCardButtonVO> getButtons() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.buttons;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getButtonItemMarginStart() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 45;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.buttonItemMarginStart;
        int i6 = i2 + 51;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getButtonItemMarginEnd() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.buttonItemMarginEnd;
        int i6 = i3 + 55;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final int getButtonItemHeight() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 41;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.buttonItemHeight;
        int i6 = i2 + 99;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion() {
        ColorUtilsCompanion(1703455341, -1703455341, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), new Object[]{this}, R.drawable.ColorUtils());
    }

    private static /* synthetic */ void ColorUtilsCompanion(SomaAssetCardButtonsView somaAssetCardButtonsView, SomaAssertCardButtonVO somaAssertCardButtonVO, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtilsCompanion(somaAssetCardButtonsView, somaAssertCardButtonVO);
                Callback.onClick_exit();
            } else {
                ColorUtilsCompanion(somaAssetCardButtonsView, somaAssertCardButtonVO);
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

    private static /* synthetic */ void ColorUtils(SomaAssetCardButtonsView somaAssetCardButtonsView, SomaAssertCardButtonVO somaAssertCardButtonVO, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(somaAssetCardButtonsView, somaAssertCardButtonVO);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 7;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final List<SomaButton> IsEnabledMessage() {
        return (List) ColorUtilsCompanion(1613907361, -1613907359, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), new Object[]{this}, R.drawable.ColorUtils());
    }

    private final SomaButton ColorUtilsCompanion(SomaAssertCardButtonVO p0) {
        return (SomaButton) ColorUtilsCompanion(-1969615943, 1969615944, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils(), new Object[]{this, p0}, R.drawable.ColorUtils());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetCardButtonsView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetCardButtonsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetCardButtonsView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        Object obj = null;
        int i = IsEnabledMessage + 65;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int FlutterError;

        static {
            int[] iArr = new int[CardButtonStyle.values().length];
            try {
                iArr[CardButtonStyle.IsEnabledMessage.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CardButtonStyle.ColorUtilsCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CardButtonStyle.IsEnabledMessageCompanion.ordinal()] = 3;
                int i = ColorUtils + 59;
                FlutterError = i % 128;
                if (i % 2 != 0) {
                    int i2 = 5 / 3;
                } else {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = ColorUtils + 43;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaAssetCardButtonsView somaAssetCardButtonsView, SomaAssertCardButtonVO somaAssertCardButtonVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(somaAssetCardButtonsView, somaAssertCardButtonVO, view);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void FlutterError(SomaAssetCardButtonsView somaAssetCardButtonsView, SomaAssertCardButtonVO somaAssertCardButtonVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(somaAssetCardButtonsView, somaAssertCardButtonVO, view);
        int i4 = IsEnabledMessageCompanion + 5;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}

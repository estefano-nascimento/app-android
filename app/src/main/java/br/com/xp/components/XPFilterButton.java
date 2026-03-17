package br.com.xp.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.util.ConvertUnit;
import br.com.xp.xpviewcomponents.R;
import br.com.xpinc.mobile.soma.textfield.SomaXpContactInfoView$$ExternalSyntheticLambda0;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u000eJ\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0010\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u0019¢\u0006\u0004\b\u001f\u0010 J\r\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\rJ\u0019\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\"0!¢\u0006\u0004\b\u0010\u0010#J!\u0010%\u001a\u00020\u000b2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\"0!¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000f¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000f¢\u0006\u0004\b*\u0010(J\u0015\u0010+\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000f¢\u0006\u0004\b+\u0010(J\u0015\u0010,\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000f¢\u0006\u0004\b,\u0010(J\u0015\u0010-\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000f¢\u0006\u0004\b-\u0010(J\r\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010.J\u0015\u00100\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u0012¢\u0006\u0004\b0\u0010\u001dJ\u0015\u00103\u001a\u00020\u000b2\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J\u0015\u00106\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u0019¢\u0006\u0004\b6\u0010 J\r\u0010\u0015\u001a\u00020\u0019¢\u0006\u0004\b\u0015\u00107J\u0017\u00109\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u0012H\u0016¢\u0006\u0004\b9\u0010\u001dJ\r\u0010:\u001a\u00020\u000b¢\u0006\u0004\b:\u0010\rJ\r\u00109\u001a\u00020\u000b¢\u0006\u0004\b9\u0010\rR\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010;R\u0011\u0010\u0017\u001a\u00020<8\u0006¢\u0006\u0006\n\u0004\b\u0015\u0010=R\u0011\u0010\u0015\u001a\u00020>8\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010?R\u0011\u0010\u0010\u001a\u00020>8\u0006¢\u0006\u0006\n\u0004\b\f\u0010?R\u0011\u0010\f\u001a\u00020>8\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010?R\"\u0010@\u001a\u00020\u000f8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010(R\"\u0010E\u001a\u00020\u000f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bE\u0010A\u001a\u0004\bF\u0010C\"\u0004\bG\u0010(R\"\u0010H\u001a\u00020\u000f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010A\u001a\u0004\bI\u0010C\"\u0004\bJ\u0010(R\"\u0010K\u001a\u00020\u00128\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010.\"\u0004\bN\u0010\u001dR.\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\"0!8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010#\"\u0004\bR\u0010&R\"\u0010S\u001a\u00020\n8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010\u000eR\"\u0010X\u001a\u00020\u000f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bX\u0010A\u001a\u0004\bY\u0010C\"\u0004\bZ\u0010(R\"\u0010\u001e\u001a\u00020\u00198\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010[\u001a\u0004\b\\\u00107\"\u0004\b]\u0010 "}, d2 = {"Lbr/com/xp/components/XPFilterButton;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "Lbr/com/xp/components/XPFilterInvestment;", "p2", "<init>", "(Landroid/content/Context;Lbr/com/xp/components/XPFilterInvestment;)V", "Lbr/com/xp/components/FilterType;", "", "IsEnabledMessageCompanion", "()V", "(Lbr/com/xp/components/FilterType;)V", "", "ColorUtils", "(ILandroid/content/Context;)I", "", "IsEnabledMessage", "(Lbr/com/xp/components/FilterType;)Z", "FlutterError", "(I)Lbr/com/xp/components/FilterType;", "ColorUtilsCompanion", "(Lbr/com/xp/components/FilterType;)I", "", "(I)Ljava/lang/String;", "selected", "setButtonSelected", "(Z)V", "group", "setButtonGroup", "(Ljava/lang/String;)V", "Lkotlin/Pair;", "", "()Lkotlin/Pair;", "value", "setValue", "(Lkotlin/Pair;)V", "setButtonType", "(I)V", TtmlNode.ATTR_TTS_COLOR, "setButtonSelectedColor", "setButtonColor", "setButtonIcon", "setButtonTextColor", "()Z", "status", "setCheckedStatus", "", "buttonTextSize", "setButtonTextSize", "(F)V", "string", "setButtonText", "()Ljava/lang/String;", "boolean", "setEnabled", "setDisabled", "Lbr/com/xp/components/XPFilterInvestment;", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "Landroid/widget/LinearLayout;", "Landroid/widget/LinearLayout;", "defaultSelectedColor", "I", "getDefaultSelectedColor", "()I", "setDefaultSelectedColor", "defaultColor", "getDefaultColor", "setDefaultColor", "defaultIconColor", "getDefaultIconColor", "setDefaultIconColor", "defaultSelectedStatus", "Z", "getDefaultSelectedStatus", "setDefaultSelectedStatus", "defaultValue", "Lkotlin/Pair;", "getDefaultValue", "setDefaultValue", "defaultType", "Lbr/com/xp/components/FilterType;", "getDefaultType", "()Lbr/com/xp/components/FilterType;", "setDefaultType", "defaultTypeInt", "getDefaultTypeInt", "setDefaultTypeInt", "Ljava/lang/String;", "getGroup", "setGroup"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPFilterButton extends RelativeLayout {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final LinearLayout IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final LinearLayout FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final TextView ColorUtilsCompanion;
    private final XPFilterInvestment IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final LinearLayout ColorUtils;
    private int defaultColor;
    private int defaultIconColor;
    private int defaultSelectedColor;
    private boolean defaultSelectedStatus;
    private FilterType defaultType;
    private int defaultTypeInt;
    private Pair<String, Double> defaultValue;
    public String group;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i3;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = ~i5;
        int i11 = i9 | (~(i8 | i10));
        int i12 = ~(i5 | i3 | i);
        int i13 = i11 | i12;
        int i14 = i10 | i3;
        int i15 = i3 + i + i4 + (112060874 * i6) + ((-1891258303) * i2);
        int i16 = i15 * i15;
        int i17 = (i3 * 1286644997) + 1783103488 + (1286644997 * i) + (i13 * (-1821943044)) + ((-651081208) * i12) + ((-1821943044) * i14) + ((-535298048) * i4) + ((-1427111936) * i6) + (1712848896 * i2) + (159514624 * i16);
        int i18 = ((i3 * (-1669307009)) - 1771304782) + (i * (-1669307009)) + (i13 * 564) + (i12 * (-1128)) + (i14 * 564) + (i4 * (-1669306445)) + (i6 * (-1582645698)) + (i2 * (-198941581)) + (i16 * (-203030528));
        return i17 + ((i18 * i18) * (-2008154112)) != 1 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPFilterButton(Context context, XPFilterInvestment xPFilterInvestment) {
        super(context, null);
        String str = "";
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(xPFilterInvestment, "");
        this.IsEnabledMessage = xPFilterInvestment;
        this.defaultSelectedColor = R.color.IsEnabledMessage;
        this.defaultColor = R.color.IsEnabledMessage;
        this.defaultIconColor = R.color.IsEnabledMessage;
        this.defaultValue = new Pair<>("", Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
        this.defaultType = FilterType.WakelockPlusApiCompanion;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, R.styleable.ReportDrawnCompositioncheckReporter1, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ReportDrawnKtReportDrawn1);
        typedArrayObtainStyledAttributes.getString(R.styleable.ReportDrawnKtReportDrawnAfterfullyDrawnReporter1);
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.ReportDrawnKtReportDrawnWhen11invokeinlinedonDispose1, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.IsEnabledMessage)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.ReportDrawnCompositionobserveReporter1, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.IsEnabledMessage)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        int i = typedArrayObtainStyledAttributes.getInt(R.styleable.PredictiveBackHandlerKtPredictiveBackHandler31invokeinlinedonDispose1, R.color.ArtificialStackFrames);
        float f = typedArrayObtainStyledAttributes.getFloat(R.styleable.ReportDrawnKtReportDrawn2, 16.0f);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ReportDrawnCompositionsnapshotStateObserver1, false);
        int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.ReportDrawnKt, ColorUtilsCompanion(FilterType.WakelockPlusApiCompanion));
        typedArrayObtainStyledAttributes.recycle();
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ((LayoutInflater) systemService).inflate(R.layout.IsEnabledMessage, (ViewGroup) this, true);
        View childAt = getChildAt(0);
        Intrinsics.checkNotNull(childAt, "");
        TextView textView = (TextView) ((ViewGroup) childAt).getChildAt(1).findViewById(R.id.MediaBrowserCompatCallbackHandler);
        this.ColorUtilsCompanion = textView;
        View childAt2 = getChildAt(0);
        Intrinsics.checkNotNull(childAt2, "");
        this.FlutterError = (LinearLayout) ((ViewGroup) childAt2).getChildAt(2).findViewById(R.id.ITrustedWebActivityService);
        View childAt3 = getChildAt(0);
        Intrinsics.checkNotNull(childAt3, "");
        this.ColorUtils = (LinearLayout) ((ViewGroup) childAt3).getChildAt(0).findViewById(R.id._CREATION);
        View childAt4 = getChildAt(0);
        Intrinsics.checkNotNull(childAt4, "");
        this.IsEnabledMessageCompanion = (LinearLayout) ((ViewGroup) childAt4).getChildAt(3).findViewById(R.id.IEngagementSignalsCallbackStub);
        this.defaultIconColor = i;
        setGravity(17);
        Object[] objArr = {Integer.valueOf(i2)};
        this.defaultType = (FilterType) IsEnabledMessage(1775073324, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1775073323, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), objArr);
        this.defaultTypeInt = i2;
        textView.setTextColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.IsEnabledMessage)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        IsEnabledMessage();
        if (string == null) {
            int i3 = WakelockPlusApiCompanion + 79;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
        } else {
            int i6 = ToggleMessage + 25;
            WakelockPlusApiCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 % 2;
            }
            str = string;
        }
        setButtonText(str);
        setButtonTextSize(f);
        setButtonTextColor(color);
        setButtonSelectedColor(color2);
        setButtonColor(color);
        setButtonSelected(z);
        setButtonIcon(i);
        FlutterError(this.defaultType);
        textView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.XPFilterButton$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessageCompanion + 3;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                XPFilterButton.m111$r8$lambda$v4hi053nl9hI0dAXDq_QtuoJXY(this.FlutterError, view);
                int i11 = IsEnabledMessageCompanion + 51;
                ColorUtils = i11 % 128;
                if (i11 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
        r1 = br.com.xp.components.XPFilterButton.ToggleMessage + 117;
        br.com.xp.components.XPFilterButton.WakelockPlusApiCompanion = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
    
        if ((r1 % 2) == 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        r1 = 37 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String getGroup() {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.components.XPFilterButton.ToggleMessage
            int r1 = r1 + 27
            int r2 = r1 % 128
            br.com.xp.components.XPFilterButton.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L16
            java.lang.String r1 = r3.group
            r2 = 1
            int r2 = r2 / 0
            if (r1 == 0) goto L1b
            goto L1a
        L16:
            java.lang.String r1 = r3.group
            if (r1 == 0) goto L1b
        L1a:
            return r1
        L1b:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            int r1 = br.com.xp.components.XPFilterButton.ToggleMessage
            int r1 = r1 + 117
            int r2 = r1 % 128
            br.com.xp.components.XPFilterButton.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            r0 = 0
            if (r1 == 0) goto L30
            r1 = 37
            int r1 = r1 / 0
        L30:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.XPFilterButton.getGroup():java.lang.String");
    }

    private static final void IsEnabledMessage(XPFilterButton xPFilterButton) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xPFilterButton, "");
            IsEnabledMessage(xPFilterButton.defaultType);
            throw null;
        }
        Intrinsics.checkNotNullParameter(xPFilterButton, "");
        if (!(!IsEnabledMessage(xPFilterButton.defaultType))) {
            FilterType filterType = xPFilterButton.defaultType;
            xPFilterButton.IsEnabledMessageCompanion();
            xPFilterButton.IsEnabledMessageCompanion(xPFilterButton.defaultType);
        }
        int i3 = WakelockPlusApiCompanion + 77;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 43;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.defaultSelectedStatus = !this.defaultSelectedStatus;
        IsEnabledMessage();
        this.IsEnabledMessage.IsEnabledMessage(this);
        int i4 = ToggleMessage + 57;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 16 / 0;
        }
    }

    private final void IsEnabledMessageCompanion(FilterType p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 47;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this.defaultSelectedStatus && p0 == FilterType.IsEnabledMessage) {
            TextView textView = this.ColorUtilsCompanion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            textView.setTextColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(br.com.xp.shared.R.color.ToggleMessageCompanion)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        }
        int i3 = ToggleMessage + 85;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static int ColorUtils(int p0, Context p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        int iIntValue = ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{p1, Integer.valueOf(br.com.xp.shared.R.color.IsEnabledMessageCompanion)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue();
        if (p0 == 1) {
            return ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{p1, Integer.valueOf(br.com.xp.shared.R.color.IsEnabledMessageCompanion)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue();
        }
        if (p0 == 2) {
            return ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{p1, Integer.valueOf(br.com.xp.shared.R.color.ColorUtilsCompanion)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue();
        }
        if (p0 == 3) {
            return ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{p1, Integer.valueOf(br.com.xp.shared.R.color.ToggleMessage)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue();
        }
        int i2 = ToggleMessage + 23;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        if (p0 == 4) {
            return ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{p1, Integer.valueOf(br.com.xp.shared.R.color.FlutterError)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue();
        }
        int i5 = i3 + 59;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0 ? p0 == 5 : p0 == 4) {
            return ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{p1, Integer.valueOf(br.com.xp.shared.R.color.ColorUtils)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue();
        }
        int i6 = i3 + 111;
        ToggleMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return iIntValue;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean IsEnabledMessage(br.com.xp.components.FilterType r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            br.com.xp.components.FilterType r1 = br.com.xp.components.FilterType.ColorUtilsCompanion
            r2 = 1
            if (r4 == r1) goto L2d
            int r1 = br.com.xp.components.XPFilterButton.WakelockPlusApiCompanion
            int r1 = r1 + 61
            int r3 = r1 % 128
            br.com.xp.components.XPFilterButton.ToggleMessage = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L29
            br.com.xp.components.FilterType r1 = br.com.xp.components.FilterType.WakelockPlusApi
            if (r4 == r1) goto L2d
            br.com.xp.components.FilterType r1 = br.com.xp.components.FilterType.ColorUtils
            if (r4 == r1) goto L2d
            int r4 = br.com.xp.components.XPFilterButton.WakelockPlusApiCompanion
            int r4 = r4 + 51
            int r1 = r4 % 128
            br.com.xp.components.XPFilterButton.ToggleMessage = r1
            int r4 = r4 % r0
            if (r4 != 0) goto L27
            goto L3a
        L27:
            r4 = 0
            goto L3b
        L29:
            br.com.xp.components.FilterType r4 = br.com.xp.components.FilterType.WakelockPlusApi
            r4 = 0
            throw r4
        L2d:
            int r4 = br.com.xp.components.XPFilterButton.WakelockPlusApiCompanion
            int r4 = r4 + 49
            int r1 = r4 % 128
            br.com.xp.components.XPFilterButton.ToggleMessage = r1
            int r4 = r4 % r0
            if (r4 != 0) goto L3a
            r4 = 4
            int r4 = r4 / r0
        L3a:
            r4 = r2
        L3b:
            r4 = r4 ^ r2
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.XPFilterButton.IsEnabledMessage(br.com.xp.components.FilterType):boolean");
    }

    private void FlutterError(FilterType p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.defaultType = p0;
        switch (WhenMappings.$EnumSwitchMapping$0[p0.ordinal()]) {
            case 1:
                this.ColorUtilsCompanion.setClickable(false);
                this.FlutterError.setVisibility(0);
                this.ColorUtilsCompanion.setVisibility(8);
                return;
            case 2:
                this.ColorUtilsCompanion.setClickable(false);
                setButtonTextSize(24.0f);
                return;
            case 3:
                this.ColorUtilsCompanion.setClickable(false);
                setButtonSelectedColor(R.color.IsEnabledMessageCompanion);
                setButtonColor(R.color.IsEnabledMessageCompanion);
                setButtonTextColor(R.color.IsEnabledMessageCompanion);
                return;
            case 4:
                this.ColorUtilsCompanion.setClickable(true);
                return;
            case 5:
                this.ColorUtilsCompanion.setClickable(true);
                this.ColorUtilsCompanion.setTextSize(18.0f);
                this.ColorUtilsCompanion.setTypeface(null, 1);
                this.ColorUtilsCompanion.setLetterSpacing(0.3f);
                setButtonText(ColorUtils(Integer.parseInt(this.defaultValue.getFirst())));
                setButtonSelectedColor(R.color.ArtificialStackFrames);
                return;
            case 6:
                this.ColorUtilsCompanion.setClickable(true);
                int i4 = WakelockPlusApiCompanion + 101;
                ToggleMessage = i4 % 128;
                int i5 = i4 % 2;
                return;
            case 7:
                this.ColorUtilsCompanion.setClickable(true);
                this.FlutterError.setVisibility(8);
                this.ColorUtils.setVisibility(0);
                LinearLayout linearLayout = this.ColorUtils;
                int i6 = Integer.parseInt(this.defaultValue.getFirst());
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                linearLayout.setBackgroundColor(ColorUtils(i6, context));
                this.ColorUtilsCompanion.setVisibility(0);
                TextView textView = this.ColorUtilsCompanion;
                ConvertUnit.Companion companion = ConvertUnit.INSTANCE;
                int iFlutterError = ConvertUnit.Companion.FlutterError(90);
                ConvertUnit.Companion companion2 = ConvertUnit.INSTANCE;
                int iFlutterError2 = ConvertUnit.Companion.FlutterError(8);
                ConvertUnit.Companion companion3 = ConvertUnit.INSTANCE;
                textView.setPadding(iFlutterError, iFlutterError2, 0, ConvertUnit.Companion.FlutterError(8));
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        int iIntValue = ((Number) objArr[0]).intValue();
        int i = 2 % 2;
        FilterType filterType = FilterType.ColorUtilsCompanion;
        switch (iIntValue) {
            case 0:
                FilterType filterType2 = FilterType.ColorUtilsCompanion;
                int i2 = ToggleMessage + 85;
                WakelockPlusApiCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return filterType2;
                }
                int i3 = 5 / 2;
                return filterType2;
            case 1:
                return FilterType.WakelockPlusApi;
            case 2:
                return FilterType.ColorUtils;
            case 3:
                return FilterType.WakelockPlusApiCompanion;
            case 4:
                return FilterType.IsEnabledMessage;
            case 5:
                return FilterType.FlutterError;
            case 6:
                return FilterType.IsEnabledMessageCompanion;
            default:
                int i4 = WakelockPlusApiCompanion + 121;
                ToggleMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return filterType;
                }
                int i5 = 4 % 2;
                return filterType;
        }
    }

    public static int ColorUtilsCompanion(FilterType p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            int i3 = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        switch (WhenMappings.$EnumSwitchMapping$0[p0.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                int i4 = ToggleMessage + 17;
                WakelockPlusApiCompanion = i4 % 128;
                int i5 = i4 % 2;
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            case 7:
                return 6;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final String ColorUtils(int p0) {
        int i = 2 % 2;
        String string = "";
        if (p0 > 0) {
            int i2 = WakelockPlusApiCompanion + 61;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 1;
            while (true) {
                String string2 = getContext().getString(R.string.FlutterError);
                StringBuilder sb = new StringBuilder();
                sb.append(string);
                sb.append(string2);
                string = sb.toString();
                if (i4 == p0) {
                    break;
                }
                int i5 = ToggleMessage + 29;
                WakelockPlusApiCompanion = i5 % 128;
                i4 = i5 % 2 != 0 ? i4 + 43 : i4 + 1;
            }
        }
        return string;
    }

    public final void setButtonSelected(boolean selected) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.defaultSelectedStatus = selected;
            IsEnabledMessage();
            throw null;
        }
        this.defaultSelectedStatus = selected;
        IsEnabledMessage();
        int i3 = ToggleMessage + 13;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 98 / 0;
        }
    }

    public final void setButtonGroup(String group) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(group, "");
        setGroup(group);
        int i4 = ToggleMessage + 19;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        if (!this.defaultSelectedStatus) {
            this.ColorUtilsCompanion.setTextColor(this.defaultColor);
            if (this.defaultType != FilterType.IsEnabledMessage) {
                this.ColorUtilsCompanion.setTypeface(null, 0);
                int i2 = ToggleMessage + 9;
                WakelockPlusApiCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 4 % 4;
                }
            }
            this.IsEnabledMessageCompanion.setVisibility(8);
            return;
        }
        int i4 = WakelockPlusApiCompanion + 75;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            this.ColorUtilsCompanion.setTextColor(this.defaultSelectedColor);
            this.ColorUtilsCompanion.setTypeface(null, 1);
            this.IsEnabledMessageCompanion.setVisibility(1);
        } else {
            this.ColorUtilsCompanion.setTextColor(this.defaultSelectedColor);
            this.ColorUtilsCompanion.setTypeface(null, 1);
            this.IsEnabledMessageCompanion.setVisibility(0);
        }
    }

    public final void setButtonType(int value) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 55;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.defaultTypeInt = value;
        Object[] objArr = {Integer.valueOf(value)};
        FlutterError((FilterType) IsEnabledMessage(1775073324, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1775073323, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), objArr));
        int i4 = WakelockPlusApiCompanion + 5;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setButtonIcon(int color) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 95;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        this.defaultIconColor = color;
        invalidate();
        int i4 = ToggleMessage + 67;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setButtonTextColor(int color) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.setTextColor(color);
        int i4 = WakelockPlusApiCompanion + 115;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setButtonTextSize(float buttonTextSize) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 111;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.setTextSize(buttonTextSize);
        int i4 = WakelockPlusApiCompanion + 125;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setButtonText(String string) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 61;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(string, "");
            this.ColorUtilsCompanion.setText(string);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(string, "");
        this.ColorUtilsCompanion.setText(string);
        int i3 = ToggleMessage + 93;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 93;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion.getText().toString();
        }
        this.ColorUtilsCompanion.getText().toString();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        r4 = null;
        r4.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002a, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        setDisabled();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r4 != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r4 != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        setEnabled();
        r4 = br.com.xp.components.XPFilterButton.WakelockPlusApiCompanion + 75;
        br.com.xp.components.XPFilterButton.ToggleMessage = r4 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if ((r4 % 2) == 0) goto L11;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setEnabled(boolean r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.components.XPFilterButton.ToggleMessage
            int r1 = r1 + 1
            int r2 = r1 % 128
            br.com.xp.components.XPFilterButton.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L15
            r1 = 44
            int r1 = r1 / 0
            if (r4 == 0) goto L2b
            goto L17
        L15:
            if (r4 == 0) goto L2b
        L17:
            r3.setEnabled()
            int r4 = br.com.xp.components.XPFilterButton.WakelockPlusApiCompanion
            int r4 = r4 + 75
            int r1 = r4 % 128
            br.com.xp.components.XPFilterButton.ToggleMessage = r1
            int r4 = r4 % r0
            if (r4 == 0) goto L26
            return
        L26:
            r4 = 0
            r4.hashCode()
            throw r4
        L2b:
            r3.setDisabled()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.XPFilterButton.setEnabled(boolean):void");
    }

    public final void setDisabled() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        TextView textView = this.ColorUtilsCompanion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        textView.setTextColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ColorUtilsCompanion)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        setClickable(false);
        int i4 = ToggleMessage + 33;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setEnabled() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            TextView textView = this.ColorUtilsCompanion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            textView.setTextColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.IsEnabledMessage)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
            setClickable(false);
        } else {
            TextView textView2 = this.ColorUtilsCompanion;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            textView2.setTextColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context2, Integer.valueOf(R.color.IsEnabledMessage)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
            setClickable(true);
        }
        int i3 = ToggleMessage + 43;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 61 / 0;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        XPFilterButton xPFilterButton = (XPFilterButton) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(xPFilterButton);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanion + 41;
            ToggleMessage = i4 % 128;
            Object obj = null;
            if (i4 % 2 != 0) {
                return null;
            }
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public final void setValue(Pair<String, Double> value) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 1;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(value, "");
        this.defaultValue = value;
        int i4 = WakelockPlusApiCompanion + 103;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setGroup(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.group = str;
        int i4 = WakelockPlusApiCompanion + 111;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setDefaultValue(Pair<String, Double> pair) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pair, "");
        this.defaultValue = pair;
        int i4 = WakelockPlusApiCompanion + 111;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setDefaultTypeInt(int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 63;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.defaultTypeInt = i;
        if (i4 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setDefaultType(FilterType filterType) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 67;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(filterType, "");
        this.defaultType = filterType;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setDefaultSelectedStatus(boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 75;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.defaultSelectedStatus = z;
        if (i3 != 0) {
            int i4 = 9 / 0;
        }
    }

    public final void setDefaultSelectedColor(int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 15;
        int i4 = i3 % 128;
        WakelockPlusApiCompanion = i4;
        int i5 = i3 % 2;
        this.defaultSelectedColor = i;
        if (i5 != 0) {
            throw null;
        }
        int i6 = i4 + 33;
        ToggleMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setDefaultIconColor(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 105;
        int i4 = i3 % 128;
        ToggleMessage = i4;
        int i5 = i3 % 2;
        this.defaultIconColor = i;
        int i6 = i4 + 79;
        WakelockPlusApiCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    public final void setDefaultColor(int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 99;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.defaultColor = i;
        if (i4 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setCheckedStatus(boolean status) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 33;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        this.defaultSelectedStatus = status;
        int i5 = i3 + 81;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setButtonSelectedColor(int color) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 13;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        this.defaultSelectedColor = color;
        int i5 = i2 + 125;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 95 / 0;
        }
    }

    public final void setButtonColor(int color) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 81;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        this.defaultColor = color;
        int i5 = i2 + 21;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 58 / 0;
        }
    }

    private static FilterType IsEnabledMessage(int p0) {
        Object[] objArr = {Integer.valueOf(p0)};
        return (FilterType) IsEnabledMessage(1775073324, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1775073323, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), objArr);
    }

    public final Pair<String, Double> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 83;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        Pair<String, Double> pair = this.defaultValue;
        int i5 = i2 + 53;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return pair;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Pair<String, Double> getDefaultValue() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 41;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        Pair<String, Double> pair = this.defaultValue;
        int i5 = i3 + 41;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return pair;
    }

    public final int getDefaultTypeInt() {
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 83;
        int i4 = i3 % 128;
        ToggleMessage = i4;
        if (i3 % 2 == 0) {
            i = this.defaultTypeInt;
            int i5 = 47 / 0;
        } else {
            i = this.defaultTypeInt;
        }
        int i6 = i4 + 111;
        WakelockPlusApiCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final FilterType getDefaultType() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        FilterType filterType = this.defaultType;
        int i5 = i3 + 57;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return filterType;
    }

    public final boolean getDefaultSelectedStatus() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 19;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.defaultSelectedStatus;
        int i5 = i3 + 67;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final int getDefaultSelectedColor() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 121;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.defaultSelectedColor;
        int i6 = i2 + 53;
        WakelockPlusApiCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getDefaultIconColor() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.defaultIconColor;
        int i6 = i3 + 27;
        WakelockPlusApiCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getDefaultColor() {
        int i;
        int i2 = 2 % 2;
        int i3 = ToggleMessage;
        int i4 = i3 + 51;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            i = this.defaultColor;
            int i5 = 45 / 0;
        } else {
            i = this.defaultColor;
        }
        int i6 = i3 + 79;
        WakelockPlusApiCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 23;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.defaultSelectedStatus;
        int i5 = i2 + 11;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        static {
            int[] iArr = new int[FilterType.values().length];
            try {
                iArr[FilterType.ColorUtilsCompanion.ordinal()] = 1;
                int i = FlutterError + 7;
                ColorUtils = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FilterType.WakelockPlusApi.ordinal()] = 2;
                int i4 = ColorUtils + 93;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FilterType.ColorUtils.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FilterType.WakelockPlusApiCompanion.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FilterType.IsEnabledMessage.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FilterType.FlutterError.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[FilterType.IsEnabledMessageCompanion.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(XPFilterButton xPFilterButton, View view) {
        int iColorUtilsCompanion = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
        IsEnabledMessage(-1537815156, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1537815156, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), iColorUtilsCompanion, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{xPFilterButton, view});
    }

    /* JADX INFO: renamed from: $r8$lambda$v4hi05-3nl9hI0dAXDq_QtuoJXY, reason: not valid java name */
    public static /* synthetic */ void m111$r8$lambda$v4hi053nl9hI0dAXDq_QtuoJXY(XPFilterButton xPFilterButton, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int iColorUtilsCompanion = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
            IsEnabledMessage(-1537815156, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1537815156, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), iColorUtilsCompanion, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{xPFilterButton, view});
            return;
        }
        int iColorUtilsCompanion2 = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
        IsEnabledMessage(-1537815156, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1537815156, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), iColorUtilsCompanion2, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{xPFilterButton, view});
        throw null;
    }
}

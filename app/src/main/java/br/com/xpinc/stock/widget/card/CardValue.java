package br.com.xpinc.stock.widget.card;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.databinding.CardValueBinding;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 <2\u00020\u0001:\u0002=<B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR.\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R:\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00192\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR.\u0010 \u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u0014\u001a\u0004\b!\u0010\u0016\"\u0004\b\"\u0010\u0018R.\u0010#\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0014\u001a\u0004\b$\u0010\u0016\"\u0004\b%\u0010\u0018R:\u0010&\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00192\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001b\u001a\u0004\b'\u0010\u001d\"\u0004\b(\u0010\u001fR.\u0010)\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0014\u001a\u0004\b*\u0010\u0016\"\u0004\b+\u0010\u0018R.\u0010,\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0014\u001a\u0004\b-\u0010\u0016\"\u0004\b.\u0010\u0018R.\u0010/\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0014\u001a\u0004\b0\u0010\u0016\"\u0004\b1\u0010\u0018R:\u00102\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00192\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010\u001b\u001a\u0004\b3\u0010\u001d\"\u0004\b4\u0010\u001fR*\u00106\u001a\u0002052\u0006\u0010\u0012\u001a\u0002058\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;"}, d2 = {"Lbr/com/xpinc/stock/widget/card/CardValue;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "visibility", "", "setVisibilityLabel2", "(Z)V", "Lbr/com/xpinc/stock/widget/databinding/CardValueBinding;", "IsEnabledMessage", "Lbr/com/xpinc/stock/widget/databinding/CardValueBinding;", "IsEnabledMessageCompanion", "", "value", "label1", "Ljava/lang/String;", "getLabel1", "()Ljava/lang/String;", "setLabel1", "(Ljava/lang/String;)V", "Lkotlin/Function0;", "label1IconAction", "Lkotlin/jvm/functions/Function0;", "getLabel1IconAction", "()Lkotlin/jvm/functions/Function0;", "setLabel1IconAction", "(Lkotlin/jvm/functions/Function0;)V", "value1", "getValue1", "setValue1", "label2", "getLabel2", "setLabel2", "label2IconAction", "getLabel2IconAction", "setLabel2IconAction", "value2", "getValue2", "setValue2", "description", "getDescription", "setDescription", "linkText", "getLinkText", "setLinkText", "linkAction", "getLinkAction", "setLinkAction", "Lbr/com/xpinc/stock/widget/card/CardValue$CardValueState;", "state", "Lbr/com/xpinc/stock/widget/card/CardValue$CardValueState;", "getState", "()Lbr/com/xpinc/stock/widget/card/CardValue$CardValueState;", "setState", "(Lbr/com/xpinc/stock/widget/card/CardValue$CardValueState;)V", "Companion", "CardValueState"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CardValue extends FrameLayout {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CardValueBinding IsEnabledMessageCompanion;
    private String description;
    private String label1;
    private Function0<Unit> label1IconAction;
    private String label2;
    private Function0<Unit> label2IconAction;
    private Function0<Unit> linkAction;
    private String linkText;
    private CardValueState state;
    private String value1;
    private String value2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardValue(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.label1 = "";
        this.value1 = "";
        this.label2 = "";
        this.value2 = "";
        this.description = "";
        this.linkText = "";
        this.state = CardValueState.FlutterError;
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        this.IsEnabledMessageCompanion = CardValueBinding.IsEnabledMessageCompanion((LayoutInflater) systemService, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ITrustedWebActivityService);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        try {
            setLabel1(typedArrayObtainStyledAttributes.getString(R.styleable.INotificationSideChannelDefault));
            setLabel2(typedArrayObtainStyledAttributes.getString(R.styleable.INotificationSideChannel));
            setValue1(typedArrayObtainStyledAttributes.getString(R.styleable.INotificationSideChannelDefault));
            setValue2(typedArrayObtainStyledAttributes.getString(R.styleable.INotificationSideChannel));
            setDescription(typedArrayObtainStyledAttributes.getString(R.styleable.ITrustedWebActivityServiceDefault));
            setLinkText(typedArrayObtainStyledAttributes.getString(R.styleable.ITrustedWebActivityService_Parcel));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void setLabel1(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.label1 = str;
            SomaTextView somaTextView = this.IsEnabledMessageCompanion.ColorUtilsCompanion;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.label1 = str;
        SomaTextView somaTextView2 = this.IsEnabledMessageCompanion.ColorUtilsCompanion;
        String str2 = this.label1;
        if (str2 == null) {
            int i3 = ColorUtils + 21;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            str2 = "";
        }
        somaTextView2.setText(str2);
    }

    private static final void FlutterError(Function0 function0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
        } else {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0035, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        r4 = r3.IsEnabledMessageCompanion.ColorUtils;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, "");
        com.xpinc.soma.utils.ViewExtentionKt.IsEnabledMessageCompanion(r4);
        r4 = br.com.xpinc.stock.widget.card.CardValue.ColorUtils + 51;
        br.com.xpinc.stock.widget.card.CardValue.ColorUtilsCompanion = r4 % 128;
        r4 = r4 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0016, code lost:
    
        if (r4 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        if (r4 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        r3.IsEnabledMessageCompanion.ColorUtils.setOnClickListener(new br.com.xpinc.stock.widget.card.CardValue$$ExternalSyntheticLambda2(r4));
        r4 = r3.IsEnabledMessageCompanion.ColorUtils;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, "");
        com.xpinc.soma.utils.ViewExtentionKt.FlutterError(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setLabel1IconAction(final kotlin.jvm.functions.Function0<kotlin.Unit> r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.card.CardValue.ColorUtils
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.card.CardValue.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L19
            r3.label1IconAction = r4
            r1 = 44
            int r1 = r1 / 0
            if (r4 == 0) goto L36
            goto L1d
        L19:
            r3.label1IconAction = r4
            if (r4 == 0) goto L36
        L1d:
            br.com.xpinc.stock.widget.databinding.CardValueBinding r0 = r3.IsEnabledMessageCompanion
            androidx.appcompat.widget.AppCompatImageView r0 = r0.ColorUtils
            br.com.xpinc.stock.widget.card.CardValue$$ExternalSyntheticLambda2 r1 = new br.com.xpinc.stock.widget.card.CardValue$$ExternalSyntheticLambda2
            r1.<init>()
            r0.setOnClickListener(r1)
            br.com.xpinc.stock.widget.databinding.CardValueBinding r4 = r3.IsEnabledMessageCompanion
            androidx.appcompat.widget.AppCompatImageView r4 = r4.ColorUtils
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            android.view.View r4 = (android.view.View) r4
            com.xpinc.soma.utils.ViewExtentionKt.FlutterError(r4)
            return
        L36:
            br.com.xpinc.stock.widget.databinding.CardValueBinding r4 = r3.IsEnabledMessageCompanion
            androidx.appcompat.widget.AppCompatImageView r4 = r4.ColorUtils
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            android.view.View r4 = (android.view.View) r4
            com.xpinc.soma.utils.ViewExtentionKt.IsEnabledMessageCompanion(r4)
            int r4 = br.com.xpinc.stock.widget.card.CardValue.ColorUtils
            int r4 = r4 + 51
            int r1 = r4 % 128
            br.com.xpinc.stock.widget.card.CardValue.ColorUtilsCompanion = r1
            int r4 = r4 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.card.CardValue.setLabel1IconAction(kotlin.jvm.functions.Function0):void");
    }

    public final void setValue1(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.value1 = str;
            SomaTextView somaTextView = this.IsEnabledMessageCompanion.ToggleMessageCompanion;
            throw null;
        }
        this.value1 = str;
        SomaTextView somaTextView2 = this.IsEnabledMessageCompanion.ToggleMessageCompanion;
        String str2 = this.value1;
        if (str2 == null) {
            int i3 = ColorUtilsCompanion + 93;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            str2 = "";
        }
        somaTextView2.setText(str2);
    }

    public final void setLabel2(String str) {
        int i = 2 % 2;
        this.label2 = str;
        SomaTextView somaTextView = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion;
        String str2 = this.label2;
        if (str2 == null) {
            int i2 = ColorUtilsCompanion + 45;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            str2 = "";
        }
        somaTextView.setText(str2);
        int i4 = ColorUtilsCompanion + 53;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtilsCompanion(Function0 function0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        int i4 = ColorUtilsCompanion + 3;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 20 / 0;
        }
    }

    public final void setLabel2IconAction(final Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.label2IconAction = function0;
        if (function0 == null) {
            AppCompatImageView appCompatImageView = this.IsEnabledMessageCompanion.ToggleMessage;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ViewExtentionKt.IsEnabledMessageCompanion(appCompatImageView);
            return;
        }
        this.IsEnabledMessageCompanion.ToggleMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.card.CardValue$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 103;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                CardValue.FlutterError(function0, view);
                if (i6 != 0) {
                    int i7 = 52 / 0;
                }
            }
        });
        AppCompatImageView appCompatImageView2 = this.IsEnabledMessageCompanion.ToggleMessage;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
        ViewExtentionKt.FlutterError(appCompatImageView2);
        int i4 = ColorUtilsCompanion + 29;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setValue2(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.value2 = str;
        SomaTextView somaTextView = this.IsEnabledMessageCompanion.Messages_gKt;
        String str2 = this.value2;
        if (str2 == null) {
            int i4 = ColorUtils + 115;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            str2 = "";
        }
        somaTextView.setText(str2);
    }

    public final void setDescription(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.description = str;
        SomaTextView somaTextView = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
        String str2 = this.description;
        if (str2 == null) {
            int i4 = ColorUtilsCompanion + 5;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            str2 = "";
        }
        somaTextView.setText(str2);
    }

    public final void setLinkText(String str) {
        int i = 2 % 2;
        this.linkText = str;
        String str2 = str;
        String str3 = "";
        if (str2 == null || StringsKt.isBlank(str2)) {
            LinkText linkText = this.IsEnabledMessageCompanion.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(linkText, "");
            ViewExtentionKt.IsEnabledMessageCompanion(linkText);
            return;
        }
        LinkText linkText2 = this.IsEnabledMessageCompanion.WakelockPlusApi;
        String str4 = this.linkText;
        if (str4 == null) {
            int i2 = ColorUtils + 39;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 20 / 0;
            }
        } else {
            str3 = str4;
        }
        linkText2.setText(str3);
        int i4 = ColorUtilsCompanion + 71;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessage(CardValue cardValue) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(cardValue, "");
            Function0<Unit> function0 = cardValue.linkAction;
            throw null;
        }
        Intrinsics.checkNotNullParameter(cardValue, "");
        Function0<Unit> function02 = cardValue.linkAction;
        if (function02 != null) {
            function02.invoke();
            int i3 = ColorUtilsCompanion + 83;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = ColorUtils + 89;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setLinkAction(Function0<Unit> function0) {
        int i = 2 % 2;
        this.linkAction = function0;
        this.IsEnabledMessageCompanion.WakelockPlusApi.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.card.CardValue$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 23;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                CardValue.FlutterError(this.ColorUtilsCompanion, view);
                int i5 = IsEnabledMessage + 109;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = ColorUtilsCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void setState(CardValueState cardValueState) {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(cardValueState, "");
        this.state = cardValueState;
        int i4 = WhenMappings.$EnumSwitchMapping$0[cardValueState.ordinal()];
        if (i4 == 1) {
            this.IsEnabledMessageCompanion.ArtificialStackFrames.setDisplayedChild(0);
            return;
        }
        int i5 = ColorUtilsCompanion;
        int i6 = i5 + 85;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0 ? i4 != 2 : i4 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int i7 = i5 + 95;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        this.IsEnabledMessageCompanion.ArtificialStackFrames.setDisplayedChild(1);
    }

    public final void setVisibilityLabel2(boolean visibility) {
        int i = 2 % 2;
        if (!visibility) {
            this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.setVisibility(8);
            this.IsEnabledMessageCompanion.Messages_gKt.setVisibility(8);
            return;
        }
        int i2 = ColorUtils + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.setVisibility(0);
        this.IsEnabledMessageCompanion.Messages_gKt.setVisibility(0);
        int i4 = ColorUtilsCompanion + 59;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/stock/widget/card/CardValue$CardValueState;", "", "<init>", "(Ljava/lang/String;I)V", "FlutterError", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CardValueState {
        private static int ColorUtilsCompanion = 0;
        private static final /* synthetic */ CardValueState[] IsEnabledMessage;
        private static final /* synthetic */ EnumEntries IsEnabledMessageCompanion;
        private static int Messages_gKt = 1;
        private static int ToggleMessage = 0;
        private static int WakelockPlusApi = 1;
        public static final CardValueState FlutterError = new CardValueState("SUCCESS", 0);
        public static final CardValueState ColorUtils = new CardValueState("ERROR", 1);

        private CardValueState(String str, int i) {
        }

        static {
            CardValueState[] cardValueStateArrFlutterError = FlutterError();
            IsEnabledMessage = cardValueStateArrFlutterError;
            IsEnabledMessageCompanion = EnumEntriesKt.enumEntries(cardValueStateArrFlutterError);
            int i = WakelockPlusApi + 31;
            ToggleMessage = i % 128;
            int i2 = i % 2;
        }

        public static CardValueState valueOf(String str) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 25;
            Messages_gKt = i2 % 128;
            if (i2 % 2 != 0) {
                return (CardValueState) Enum.valueOf(CardValueState.class, str);
            }
            int i3 = 30 / 0;
            return (CardValueState) Enum.valueOf(CardValueState.class, str);
        }

        public static CardValueState[] values() {
            int i = 2 % 2;
            int i2 = Messages_gKt + 81;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return (CardValueState[]) IsEnabledMessage.clone();
            }
            throw null;
        }

        private static final /* synthetic */ CardValueState[] FlutterError() {
            CardValueState[] cardValueStateArr;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 115;
            Messages_gKt = i3 % 128;
            if (i3 % 2 == 0) {
                cardValueStateArr = new CardValueState[5];
                cardValueStateArr[1] = FlutterError;
                cardValueStateArr[1] = ColorUtils;
            } else {
                cardValueStateArr = new CardValueState[]{FlutterError, ColorUtils};
            }
            int i4 = i2 + 83;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            return cardValueStateArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/widget/card/CardValue$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String getValue2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.value2;
        int i5 = i3 + 41;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getValue1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.value1;
        int i4 = i3 + 123;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 45 / 0;
        }
        return str;
    }

    public final CardValueState getState() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        CardValueState cardValueState = this.state;
        int i5 = i3 + 67;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return cardValueState;
    }

    public final String getLinkText() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.linkText;
        int i4 = i3 + 93;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Function0<Unit> getLinkAction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 83;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        Function0<Unit> function0 = this.linkAction;
        int i4 = i2 + 109;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return function0;
        }
        obj.hashCode();
        throw null;
    }

    public final Function0<Unit> getLabel2IconAction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Function0<Unit> function0 = this.label2IconAction;
        int i4 = i3 + 39;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return function0;
        }
        throw null;
    }

    public final String getLabel2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.label2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function0<Unit> getLabel1IconAction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 117;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Function0<Unit> function0 = this.label1IconAction;
        int i5 = i2 + 65;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 91 / 0;
        }
        return function0;
    }

    public final String getLabel1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.label1;
            int i4 = 5 / 0;
        } else {
            str = this.label1;
        }
        int i5 = i3 + 45;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.description;
        if (i3 == 0) {
            int i4 = 37 / 0;
        }
        return str;
    }

    private static /* synthetic */ void IsEnabledMessage(CardValue cardValue, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(cardValue);
            Callback.onClick_exit();
            int i4 = ColorUtils + 23;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtils(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(function0);
            Callback.onClick_exit();
            int i4 = ColorUtils + 107;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessage(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                FlutterError(function0);
                Callback.onClick_exit();
            } else {
                FlutterError(function0);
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
        int i = FlutterError + 103;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 39 / 0;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function0, view);
        int i4 = ColorUtilsCompanion + 117;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 15 / 0;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[CardValueState.values().length];
            try {
                iArr[CardValueState.FlutterError.ordinal()] = 1;
                int i = IsEnabledMessageCompanion + 5;
                IsEnabledMessage = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 / 4;
                } else {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CardValueState.ColorUtils.ordinal()] = 2;
                int i4 = IsEnabledMessageCompanion + 37;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void FlutterError(CardValue cardValue, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(cardValue, view);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function0, view);
        int i4 = ColorUtils + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
    }
}

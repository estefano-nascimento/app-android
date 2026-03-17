package br.com.xpinc.mobile.soma.cards;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBetweenAccountsBinding;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0002J\u0010\u00108\u001a\u0002052\u0006\u00106\u001a\u000207H\u0002J\u0010\u00109\u001a\u0002052\u0006\u00106\u001a\u000207H\u0002J\u0014\u0010:\u001a\u0002052\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.H\u0002J\u0010\u0010;\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u000e@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R(\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u000e@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R$\u0010\u0017\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\r\u001a\u0004\u0018\u00010\u001c@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R(\u0010\"\u001a\u0004\u0018\u00010\u001c2\b\u0010\r\u001a\u0004\u0018\u00010\u001c@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R(\u0010%\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u000e@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010\u0013R(\u0010(\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u000e@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010\u0013R$\u0010+\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0019\"\u0004\b-\u0010\u001bR(\u0010/\u001a\u0004\u0018\u00010.2\b\u0010\r\u001a\u0004\u0018\u00010.@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u0006<"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/SomaXpCardBetweenAccounts;", "Landroidx/cardview/widget/CardView;", "context", "Landroid/content/Context;", "attrSet", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "binding", "Lbr/com/xpinc/mobile/soma/cards/databinding/SomaXpCardBetweenAccountsBinding;", "value", "", "senderAvailableBalance", "getSenderAvailableBalance", "()Ljava/lang/String;", "setSenderAvailableBalance", "(Ljava/lang/String;)V", "senderAccountName", "getSenderAccountName", "setSenderAccountName", "iconColor", "getIconColor", "()I", "setIconColor", "(I)V", "Landroid/graphics/drawable/Drawable;", "senderIcon", "getSenderIcon", "()Landroid/graphics/drawable/Drawable;", "setSenderIcon", "(Landroid/graphics/drawable/Drawable;)V", "receiverIcon", "getReceiverIcon", "setReceiverIcon", "receiverAvailableBalance", "getReceiverAvailableBalance", "setReceiverAvailableBalance", "receiverAccountName", "getReceiverAccountName", "setReceiverAccountName", "containerBackgroundColor", "getContainerBackgroundColor", "setContainerBackgroundColor", "Lbr/com/xpinc/mobile/soma/cards/SomaXpCardBetweenAccountsState;", "state", "getState", "()Lbr/com/xpinc/mobile/soma/cards/SomaXpCardBetweenAccountsState;", "setState", "(Lbr/com/xpinc/mobile/soma/cards/SomaXpCardBetweenAccountsState;)V", "setUpContainer", "", "typedArray", "Landroid/content/res/TypedArray;", "setUpReceiverInformation", "setUpSenderInformation", "setupState", "getColor", "cards_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpCardBetweenAccounts extends CardView {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final SomaXpCardBetweenAccountsBinding ColorUtils;
    private int containerBackgroundColor;
    private int iconColor;
    private String receiverAccountName;
    private String receiverAvailableBalance;
    private Drawable receiverIcon;
    private String senderAccountName;
    private String senderAvailableBalance;
    private Drawable senderIcon;
    private SomaXpCardBetweenAccountsState state;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpCardBetweenAccounts(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = ColorUtilsCompanion + 1;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i6 = ColorUtilsCompanion + 47;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            i = 0;
        }
        if ((i3 & 8) != 0) {
            int i8 = 2 % 2;
            i2 = 0;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpCardBetweenAccounts(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaXpCardBetweenAccounts somaXpCardBetweenAccounts = this;
        SomaXpCardBetweenAccountsBinding somaXpCardBetweenAccountsBindingColorUtilsCompanion = SomaXpCardBetweenAccountsBinding.ColorUtilsCompanion(LayoutInflater.from(context), somaXpCardBetweenAccounts);
        Intrinsics.checkNotNullExpressionValue(somaXpCardBetweenAccountsBindingColorUtilsCompanion, "");
        this.ColorUtils = somaXpCardBetweenAccountsBindingColorUtilsCompanion;
        this.senderAvailableBalance = (String) ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context}, 1738735734, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1738735734);
        this.senderAccountName = (String) ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context}, 1738735734, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1738735734);
        this.iconColor = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.WakelockPlusApiCompanionExternalSyntheticLambda0);
        this.senderIcon = ContextCompat.getDrawable(context, R.drawable.IsEnabledMessageCompanion);
        this.receiverIcon = ContextCompat.getDrawable(context, R.drawable.ColorUtilsCompanion);
        this.receiverAvailableBalance = (String) ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context}, 1738735734, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1738735734);
        this.receiverAccountName = (String) ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context}, 1738735734, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1738735734);
        this.containerBackgroundColor = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.CoroutineDebuggingKt);
        LayoutInflater.from(context).inflate(R.layout.IsEnabledMessage, (ViewGroup) somaXpCardBetweenAccounts, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.IResultReceiverStub, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setRadius(ContextExtensionKt.ColorUtils(context, R.attr.ToggleMessageCompanion));
        setCardElevation(0.0f);
        ColorUtilsCompanion(typedArrayObtainStyledAttributes);
        IsEnabledMessage(typedArrayObtainStyledAttributes);
        IsEnabledMessageCompanion(typedArrayObtainStyledAttributes);
        FlutterError(this);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setSenderAvailableBalance(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.senderAvailableBalance = str;
            this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda0.setText(str);
        } else {
            this.senderAvailableBalance = str;
            this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda0.setText(str);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setSenderAccountName(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.senderAccountName = str;
        this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1.setText(str);
        int i4 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setIconColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.iconColor = i;
        int iColorUtilsCompanion = ColorUtilsCompanion(i);
        AppCompatImageView appCompatImageView = this.ColorUtils.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        ExtentionsKt.ColorUtils(appCompatImageView, iColorUtilsCompanion);
        AppCompatImageView appCompatImageView2 = this.ColorUtils.WakelockPlusApiCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
        ExtentionsKt.ColorUtils(appCompatImageView2, iColorUtilsCompanion);
        int i5 = ColorUtilsCompanion + 47;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setSenderIcon(Drawable drawable) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.senderIcon = drawable;
            AppCompatImageView appCompatImageView = this.ColorUtils.WakelockPlusApiCompanion;
            appCompatImageView.setImageDrawable(drawable);
            Intrinsics.checkNotNull(appCompatImageView);
            ExtentionsKt.ColorUtils(appCompatImageView, ColorUtilsCompanion(this.iconColor));
            return;
        }
        this.senderIcon = drawable;
        AppCompatImageView appCompatImageView2 = this.ColorUtils.WakelockPlusApiCompanion;
        appCompatImageView2.setImageDrawable(drawable);
        Intrinsics.checkNotNull(appCompatImageView2);
        ExtentionsKt.ColorUtils(appCompatImageView2, ColorUtilsCompanion(this.iconColor));
        int i3 = 27 / 0;
    }

    public final void setReceiverIcon(Drawable drawable) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.receiverIcon = drawable;
        AppCompatImageView appCompatImageView = this.ColorUtils.Messages_gKt;
        appCompatImageView.setImageDrawable(drawable);
        Intrinsics.checkNotNull(appCompatImageView);
        ExtentionsKt.ColorUtils(appCompatImageView, ColorUtilsCompanion(this.iconColor));
        int i4 = IsEnabledMessageCompanion + 31;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setReceiverAvailableBalance(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.receiverAvailableBalance = str;
            this.ColorUtils.ToggleMessageCompanion.setText(str);
        } else {
            this.receiverAvailableBalance = str;
            this.ColorUtils.ToggleMessageCompanion.setText(str);
            int i3 = 50 / 0;
        }
    }

    public final void setReceiverAccountName(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.receiverAccountName = str;
            this.ColorUtils.WakelockPlusApi.setText(str);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.receiverAccountName = str;
        this.ColorUtils.WakelockPlusApi.setText(str);
        int i3 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setContainerBackgroundColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            this.containerBackgroundColor = i;
            this.ColorUtils.FlutterError.setBackgroundColor(i);
            throw null;
        }
        this.containerBackgroundColor = i;
        this.ColorUtils.FlutterError.setBackgroundColor(i);
        int i4 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setState(SomaXpCardBetweenAccountsState somaXpCardBetweenAccountsState) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.state = somaXpCardBetweenAccountsState;
        IsEnabledMessage(somaXpCardBetweenAccountsState);
        int i4 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(TypedArray typedArray) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.styleable.IResultReceiverDefault;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        setContainerBackgroundColor(typedArray.getColor(i4, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.CoroutineDebuggingKt)));
        int i5 = R.styleable.IResultReceiver2;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        setIconColor(typedArray.getResourceId(i5, ContextExtensionKt.IsEnabledMessageCompanion(context2, R.attr.WakelockPlusApiCompanionExternalSyntheticLambda0)));
        int i6 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 61 / 0;
        }
    }

    private final void IsEnabledMessage(TypedArray typedArray) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String string = typedArray.getString(R.styleable.IResultReceiverStubProxy);
        if (string != null) {
            setReceiverAvailableBalance(string);
        }
        Drawable drawable = typedArray.getDrawable(R.styleable.IResultReceiver2_Parcel);
        if (drawable != null) {
            int i4 = ColorUtilsCompanion + 63;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            setReceiverIcon(drawable);
        }
        String string2 = typedArray.getString(R.styleable.IResultReceiver_Parcel);
        if (string2 != null) {
            int i6 = IsEnabledMessageCompanion + 73;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            setReceiverAccountName(string2);
        }
    }

    private final void IsEnabledMessageCompanion(TypedArray typedArray) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String string = typedArray.getString(R.styleable.IResultReceiver2Stub);
        if (string != null) {
            setSenderAvailableBalance(string);
        }
        Drawable drawable = typedArray.getDrawable(R.styleable.ResultReceiver);
        if (drawable != null) {
            setSenderIcon(drawable);
            int i4 = ColorUtilsCompanion + 39;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        String string2 = typedArray.getString(R.styleable.IResultReceiver2Default);
        if (string2 != null) {
            setSenderAccountName(string2);
        }
    }

    private static /* synthetic */ void FlutterError(SomaXpCardBetweenAccounts somaXpCardBetweenAccounts) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        somaXpCardBetweenAccounts.IsEnabledMessage((SomaXpCardBetweenAccountsState) null);
        if (i3 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage(br.com.xpinc.mobile.soma.cards.SomaXpCardBetweenAccountsState r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cards.SomaXpCardBetweenAccounts.IsEnabledMessageCompanion
            int r1 = r1 + 43
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cards.SomaXpCardBetweenAccounts.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 8
            r3 = 0
            if (r1 == 0) goto L17
            r1 = 12
            int r1 = r1 / r3
            if (r5 == 0) goto L3c
            goto L19
        L17:
            if (r5 == 0) goto L3c
        L19:
            int[] r1 = br.com.xpinc.mobile.soma.cards.SomaXpCardBetweenAccounts.WhenMappings.$EnumSwitchMapping$0
            int r5 = r5.ordinal()
            r5 = r1[r5]
            r1 = 1
            if (r5 != r1) goto L3c
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBetweenAccountsBinding r5 = r4.ColorUtils
            androidx.constraintlayout.widget.Group r5 = r5.IsEnabledMessageCompanion
            r5.setVisibility(r3)
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBetweenAccountsBinding r5 = r4.ColorUtils
            androidx.constraintlayout.widget.Group r5 = r5.ColorUtilsCompanion
            r5.setVisibility(r2)
            int r5 = br.com.xpinc.mobile.soma.cards.SomaXpCardBetweenAccounts.ColorUtilsCompanion
            int r5 = r5 + 17
            int r1 = r5 % 128
            br.com.xpinc.mobile.soma.cards.SomaXpCardBetweenAccounts.IsEnabledMessageCompanion = r1
            int r5 = r5 % r0
            return
        L3c:
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBetweenAccountsBinding r5 = r4.ColorUtils
            androidx.constraintlayout.widget.Group r5 = r5.IsEnabledMessageCompanion
            r5.setVisibility(r2)
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBetweenAccountsBinding r5 = r4.ColorUtils
            androidx.constraintlayout.widget.Group r5 = r5.ColorUtilsCompanion
            r5.setVisibility(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cards.SomaXpCardBetweenAccounts.IsEnabledMessage(br.com.xpinc.mobile.soma.cards.SomaXpCardBetweenAccountsState):void");
    }

    private final int ColorUtilsCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i3 % 128;
        try {
            if (i3 % 2 == 0) {
                i = ContextCompat.getColor(getContext(), i);
                int i4 = 3 / 0;
            } else {
                i = ContextCompat.getColor(getContext(), i);
            }
        } catch (Exception unused) {
        }
        return i;
    }

    public final SomaXpCardBetweenAccountsState getState() {
        SomaXpCardBetweenAccountsState somaXpCardBetweenAccountsState;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            somaXpCardBetweenAccountsState = this.state;
            int i4 = 75 / 0;
        } else {
            somaXpCardBetweenAccountsState = this.state;
        }
        int i5 = i3 + 1;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return somaXpCardBetweenAccountsState;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Drawable getSenderIcon() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.senderIcon;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSenderAvailableBalance() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.senderAvailableBalance;
        int i5 = i3 + 55;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getSenderAccountName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 101;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.senderAccountName;
        int i5 = i2 + 109;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Drawable getReceiverIcon() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Drawable drawable = this.receiverIcon;
        int i4 = i3 + 117;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return drawable;
    }

    public final String getReceiverAvailableBalance() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 35;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.receiverAvailableBalance;
        int i5 = i2 + 15;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getReceiverAccountName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.receiverAccountName;
        if (i3 == 0) {
            int i4 = 85 / 0;
        }
        return str;
    }

    public final int getIconColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 79;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.iconColor;
        int i6 = i2 + 17;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getContainerBackgroundColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 47;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.containerBackgroundColor;
        int i5 = i2 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardBetweenAccounts(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        static {
            int[] iArr = new int[SomaXpCardBetweenAccountsState.values().length];
            try {
                iArr[SomaXpCardBetweenAccountsState.ColorUtils.ordinal()] = 1;
                int i = ColorUtilsCompanion + 63;
                FlutterError = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 / 5;
                } else {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = ColorUtilsCompanion + 53;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardBetweenAccounts(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardBetweenAccounts(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}

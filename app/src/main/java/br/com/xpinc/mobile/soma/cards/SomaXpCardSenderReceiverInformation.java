package br.com.xpinc.mobile.soma.cards;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardSenderReceiverInformationBinding;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R.\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR.\u0010\u001b\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR*\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/SomaXpCardSenderReceiverInformation;", "Landroidx/cardview/widget/CardView;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/content/res/TypedArray;", "", "ColorUtilsCompanion", "(Landroid/content/res/TypedArray;)V", "Lbr/com/xpinc/mobile/soma/cards/databinding/SomaXpCardSenderReceiverInformationBinding;", "FlutterError", "Lbr/com/xpinc/mobile/soma/cards/databinding/SomaXpCardSenderReceiverInformationBinding;", "ColorUtils", "", "value", "senderAccountName", "Ljava/lang/String;", "getSenderAccountName", "()Ljava/lang/String;", "setSenderAccountName", "(Ljava/lang/String;)V", "receiverAccountName", "getReceiverAccountName", "setReceiverAccountName", "senderReceiverAccountNameColor", "I", "getSenderReceiverAccountNameColor", "()I", "setSenderReceiverAccountNameColor", "(I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpCardSenderReceiverInformation extends CardView {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SomaXpCardSenderReceiverInformationBinding ColorUtils;
    private String receiverAccountName;
    private String senderAccountName;
    private int senderReceiverAccountNameColor;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpCardSenderReceiverInformation(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i5 = ColorUtilsCompanion + 63;
            ColorUtils = i5 % 128;
            i = i5 % 2 != 0 ? 1 : 0;
            int i6 = 2 % 2;
        }
        if ((i3 & 8) != 0) {
            int i7 = ColorUtilsCompanion + 3;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            i2 = 0;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpCardSenderReceiverInformation(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaXpCardSenderReceiverInformation somaXpCardSenderReceiverInformation = this;
        SomaXpCardSenderReceiverInformationBinding somaXpCardSenderReceiverInformationBindingFlutterError = SomaXpCardSenderReceiverInformationBinding.FlutterError(LayoutInflater.from(context), somaXpCardSenderReceiverInformation);
        Intrinsics.checkNotNullExpressionValue(somaXpCardSenderReceiverInformationBindingFlutterError, "");
        this.ColorUtils = somaXpCardSenderReceiverInformationBindingFlutterError;
        this.senderReceiverAccountNameColor = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.CoroutineDebuggingKt);
        LayoutInflater.from(context).inflate(R.layout.ToggleMessage, (ViewGroup) somaXpCardSenderReceiverInformation, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.IResultReceiver2StubProxy, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setCardElevation(0.0f);
        setRadius(ContextExtensionKt.ColorUtils(context, R.attr.ToggleMessageCompanion));
        ColorUtilsCompanion(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setSenderAccountName(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.senderAccountName = str;
            this.ColorUtils.IsEnabledMessageCompanion.setText(str);
            throw null;
        }
        this.senderAccountName = str;
        this.ColorUtils.IsEnabledMessageCompanion.setText(str);
        int i3 = ColorUtilsCompanion + 101;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    public final void setReceiverAccountName(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.receiverAccountName = str;
        this.ColorUtils.IsEnabledMessage.setText(str);
        int i4 = ColorUtilsCompanion + 83;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 60 / 0;
        }
    }

    public final void setSenderReceiverAccountNameColor(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 41;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.senderReceiverAccountNameColor = i;
        this.ColorUtils.IsEnabledMessage.setTextColor(i);
        this.ColorUtils.IsEnabledMessageCompanion.setTextColor(i);
        int i5 = ColorUtilsCompanion + 51;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    private final void ColorUtilsCompanion(TypedArray p0) {
        int i = 2 % 2;
        int i2 = R.styleable.ResultReceiver1;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        setSenderReceiverAccountNameColor(p0.getColor(i2, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.WakelockPlusApiCodec)));
        String string = p0.getString(R.styleable.ResultReceiverMyResultReceiver);
        if (string != null) {
            int i3 = ColorUtilsCompanion + 69;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                setSenderAccountName(string);
            } else {
                setSenderAccountName(string);
                throw null;
            }
        }
        String string2 = p0.getString(R.styleable.ResultReceiverMyRunnable);
        if (string2 != null) {
            int i4 = ColorUtilsCompanion + 123;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            setReceiverAccountName(string2);
        }
    }

    public final int getSenderReceiverAccountNameColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 3;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.senderReceiverAccountNameColor;
        int i6 = i2 + 93;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getSenderAccountName() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 75;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.senderAccountName;
            int i4 = 9 / 0;
        } else {
            str = this.senderAccountName;
        }
        int i5 = i2 + 87;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getReceiverAccountName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.receiverAccountName;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardSenderReceiverInformation(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardSenderReceiverInformation(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardSenderReceiverInformation(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}

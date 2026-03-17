package br.com.xpinc.mobile.soma.badgenotification;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.xpComponents.R;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBadgeNotificationBinding;
import com.xpinc.soma.typography.SomaBadgeNotification;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 *2\u00020\u0001:\u0001*B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0012\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R*\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00068\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0011\"\u0004\b\"\u0010#R*\u0010$\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010\u001c\"\u0004\b&\u0010\u001eR*\u0010'\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001a\u001a\u0004\b(\u0010\u001c\"\u0004\b)\u0010\u001e"}, d2 = {"Lbr/com/xpinc/mobile/soma/badgenotification/SomaXpBadgeNotification;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessageCompanion", "()V", "ColorUtilsCompanion", "", "ColorUtils", "()Ljava/lang/String;", "FlutterError", "", "IsEnabledMessage", "()Z", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpBadgeNotificationBinding;", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpBadgeNotificationBinding;", "value", "numberBadge", "I", "getNumberBadge", "()I", "setNumberBadge", "(I)V", "textBadge", "Ljava/lang/String;", "getTextBadge", "setTextBadge", "(Ljava/lang/String;)V", "badgeTextColor", "getBadgeTextColor", "setBadgeTextColor", "badgeBackgroundColor", "getBadgeBackgroundColor", "setBadgeBackgroundColor", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpBadgeNotification extends FrameLayout {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private ViewSomaXpBadgeNotificationBinding FlutterError;
    private int badgeBackgroundColor;
    private int badgeTextColor;
    private int numberBadge;
    private String textBadge;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpBadgeNotification(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = FlutterError + 25;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i7 = FlutterError + 21;
            int i8 = i7 % 128;
            IsEnabledMessageCompanion = i8;
            int i9 = i7 % 2;
            int i10 = i8 + 105;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            int i12 = 2 % 2;
            i = 0;
        }
        if ((i3 & 8) != 0) {
            int i13 = IsEnabledMessageCompanion;
            int i14 = i13 + 101;
            FlutterError = i14 % 128;
            int i15 = i14 % 2;
            int i16 = i13 + 29;
            FlutterError = i16 % 128;
            int i17 = i16 % 2;
            int i18 = 2 % 2;
            i2 = 0;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpBadgeNotification(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewSomaXpBadgeNotificationBinding viewSomaXpBadgeNotificationBindingIsEnabledMessageCompanion = ViewSomaXpBadgeNotificationBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpBadgeNotificationBindingIsEnabledMessageCompanion, "");
        this.FlutterError = viewSomaXpBadgeNotificationBindingIsEnabledMessageCompanion;
        this.textBadge = ExtentionsKt.FlutterError(context);
        this.badgeTextColor = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ICustomTabsCallbackDefault);
        this.badgeBackgroundColor = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.WakelockPlusApiCodec);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.getDefaultViewModelProviderFactory, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setNumberBadge(typedArrayObtainStyledAttributes.getInt(R.styleable.getLifecycle, 0));
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.getOnBackPressedDispatcher);
        if (string != null) {
            setTextBadge(string);
            int i3 = IsEnabledMessageCompanion + 45;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
        }
        setBadgeBackgroundColor(typedArrayObtainStyledAttributes.getResourceId(R.styleable.addOnUserLeaveHintListener, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.WakelockPlusApiCodec)));
        setBadgeTextColor(typedArrayObtainStyledAttributes.getResourceId(R.styleable.getSavedStateRegistry, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ICustomTabsCallbackDefault)));
        typedArrayObtainStyledAttributes.recycle();
        int i6 = IsEnabledMessageCompanion + 65;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/badgenotification/SomaXpBadgeNotification$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setNumberBadge(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.numberBadge = i;
        ColorUtilsCompanion();
        int i5 = FlutterError + 37;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setTextBadge(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.textBadge = str;
        ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 37;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setBadgeTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 121;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            this.badgeTextColor = i;
            this.FlutterError.ColorUtils.setBadgeTextColor(this.badgeTextColor);
        } else {
            this.badgeTextColor = i;
            this.FlutterError.ColorUtils.setBadgeTextColor(this.badgeTextColor);
            throw null;
        }
    }

    public final void setBadgeBackgroundColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 123;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            this.badgeBackgroundColor = i;
            IsEnabledMessageCompanion();
            int i4 = 6 / 0;
        } else {
            this.badgeBackgroundColor = i;
            IsEnabledMessageCompanion();
        }
        int i5 = FlutterError + 7;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.FlutterError.ColorUtils.setBadgeBackgroundColor(this.badgeBackgroundColor);
            return;
        }
        this.FlutterError.ColorUtils.setBadgeBackgroundColor(this.badgeBackgroundColor);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaBadgeNotification somaBadgeNotification = this.FlutterError.ColorUtils;
        Object obj = null;
        if (this.numberBadge == 0) {
            int i4 = IsEnabledMessageCompanion + 39;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                this.textBadge.length();
                obj.hashCode();
                throw null;
            }
            if (this.textBadge.length() == 0) {
                Intrinsics.checkNotNull(somaBadgeNotification);
                ExtentionsKt.IsEnabledMessage(somaBadgeNotification);
                return;
            }
        }
        Intrinsics.checkNotNull(somaBadgeNotification);
        int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaBadgeNotification}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils);
        somaBadgeNotification.setText(ColorUtils());
        int i5 = FlutterError + 65;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final String ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this.numberBadge <= 0) {
            return this.textBadge;
        }
        if (!IsEnabledMessage()) {
            String strValueOf = String.valueOf(this.numberBadge);
            int i4 = FlutterError + 87;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return strValueOf;
        }
        int i6 = IsEnabledMessageCompanion + 117;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        String strFlutterError = FlutterError();
        if (i7 == 0) {
            return strFlutterError;
        }
        int i8 = 86 / 0;
        return strFlutterError;
    }

    private final String FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String string = getContext().getString(R.string.FlutterError, "9");
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i4 = IsEnabledMessageCompanion + 63;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final String getTextBadge() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 73;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.textBadge;
        int i5 = i2 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getNumberBadge() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 57;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.numberBadge;
        int i6 = i2 + 123;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getBadgeTextColor() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.badgeTextColor;
        if (i3 == 0) {
            int i5 = 24 / 0;
        }
        return i4;
    }

    public final int getBadgeBackgroundColor() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.badgeBackgroundColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final boolean IsEnabledMessage() {
        boolean z;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 83;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this.numberBadge > 9) {
            int i5 = i2 + 73;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            z = true;
        } else {
            z = false;
        }
        int i7 = IsEnabledMessageCompanion + 27;
        FlutterError = i7 % 128;
        if (i7 % 2 == 0) {
            return z;
        }
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpBadgeNotification(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpBadgeNotification(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpBadgeNotification(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = ColorUtils + 91;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}

package br.com.xpinc.mobile.soma.textfield;

import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.mobile.soma.textfield.databinding.ViewSomaXpContactInfoBinding;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR.\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R.\u0010\u0019\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\"\u0010\u001d\u001a\u00020\u001c8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\""}, d2 = {"Lbr/com/xpinc/mobile/soma/textfield/SomaXpContactInfoView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "FlutterError", "()V", "Lbr/com/xpinc/mobile/soma/textfield/databinding/ViewSomaXpContactInfoBinding;", "Lbr/com/xpinc/mobile/soma/textfield/databinding/ViewSomaXpContactInfoBinding;", "IsEnabledMessageCompanion", "", "value", "contactInfoLabel", "Ljava/lang/String;", "getContactInfoLabel", "()Ljava/lang/String;", "setContactInfoLabel", "(Ljava/lang/String;)V", "contactInfoPhoneNumber", "getContactInfoPhoneNumber", "setContactInfoPhoneNumber", "", "contactInfoOpenDialWhenClick", "Z", "getContactInfoOpenDialWhenClick", "()Z", "setContactInfoOpenDialWhenClick", "(Z)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpContactInfoView extends ConstraintLayout {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final Companion Companion = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ViewSomaXpContactInfoBinding IsEnabledMessageCompanion;
    private String contactInfoLabel;
    private boolean contactInfoOpenDialWhenClick;
    private String contactInfoPhoneNumber;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpContactInfoView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = IsEnabledMessage + 123;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 2;
            }
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i6 = IsEnabledMessage + 67;
            ColorUtils = i6 % 128;
            i = i6 % 2 != 0 ? 1 : 0;
            int i7 = 2 % 2;
        }
        this(context, attributeSet, i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpContactInfoView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewSomaXpContactInfoBinding viewSomaXpContactInfoBindingFlutterError = ViewSomaXpContactInfoBinding.FlutterError(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpContactInfoBindingFlutterError, "");
        this.IsEnabledMessageCompanion = viewSomaXpContactInfoBindingFlutterError;
        this.contactInfoOpenDialWhenClick = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatQueueItem1, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatToken);
        if (string != null) {
            setContactInfoPhoneNumber(string);
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatQueueItemApi21Impl);
        if (string2 != null) {
            int i3 = ColorUtils + 79;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            setContactInfoLabel(string2);
            int i5 = ColorUtils + 101;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
        }
        this.contactInfoOpenDialWhenClick = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaSessionCompatRegistrationCallbackHandler, true);
        typedArrayObtainStyledAttributes.recycle();
        setOnClickListener(new SomaXpContactInfoView$$ExternalSyntheticLambda0(this));
        int i7 = ColorUtils + 5;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 == 0) {
            throw null;
        }
    }

    public final void setContactInfoLabel(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.contactInfoLabel = str;
            this.IsEnabledMessageCompanion.ColorUtilsCompanion.setText(str);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.contactInfoLabel = str;
        this.IsEnabledMessageCompanion.ColorUtilsCompanion.setText(str);
        int i3 = ColorUtils + 39;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setContactInfoPhoneNumber(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.contactInfoPhoneNumber = str;
        this.IsEnabledMessageCompanion.FlutterError.setText(str);
        int i4 = IsEnabledMessage + 21;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void FlutterError(SomaXpContactInfoView somaXpContactInfoView) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpContactInfoView, "");
        if (somaXpContactInfoView.contactInfoOpenDialWhenClick) {
            int i4 = ColorUtils + 121;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            somaXpContactInfoView.FlutterError();
            int i6 = IsEnabledMessage + 95;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    private final void FlutterError() {
        int i = 2 % 2;
        getContext().startActivity(new Intent("android.intent.action.DIAL", Uri.fromParts("tel", this.contactInfoPhoneNumber, null)));
        int i2 = ColorUtils + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/textfield/SomaXpContactInfoView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setContactInfoOpenDialWhenClick(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.contactInfoOpenDialWhenClick = z;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getContactInfoPhoneNumber() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.contactInfoPhoneNumber;
            int i4 = 60 / 0;
        } else {
            str = this.contactInfoPhoneNumber;
        }
        int i5 = i3 + 25;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean getContactInfoOpenDialWhenClick() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 25;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.contactInfoOpenDialWhenClick;
        int i5 = i2 + 87;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String getContactInfoLabel() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.contactInfoLabel;
        int i5 = i3 + 85;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    private static /* synthetic */ void IsEnabledMessage(SomaXpContactInfoView somaXpContactInfoView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(somaXpContactInfoView);
            Callback.onClick_exit();
            int i4 = ColorUtils + 51;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpContactInfoView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpContactInfoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpContactInfoView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void ColorUtils(SomaXpContactInfoView somaXpContactInfoView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(somaXpContactInfoView, view);
        int i4 = IsEnabledMessage + 35;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 85 / 0;
        }
    }
}

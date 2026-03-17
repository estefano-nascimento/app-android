package br.com.xpinc.mobile.soma.feedbackmessage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.feedbackmessage.databinding.ViewSomaXpFeedbackMessageBinding;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.utils.AttrExtensionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001:\u0001KB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0010R.\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R.\u0010\u001a\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R.\u0010\u001d\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\u000eR:\u0010#\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\"2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\"8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R.\u0010)\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0015\u001a\u0004\b*\u0010\u0017\"\u0004\b+\u0010\u0019R:\u0010,\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\"2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\"8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010$\u001a\u0004\b-\u0010&\"\u0004\b.\u0010(R:\u0010/\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\"2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\"8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010$\u001a\u0004\b0\u0010&\"\u0004\b1\u0010(R.\u00102\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0015\u001a\u0004\b3\u0010\u0017\"\u0004\b4\u0010\u0019R.\u00105\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010\u0015\u001a\u0004\b6\u0010\u0017\"\u0004\b7\u0010\u0019R.\u00109\u001a\u0004\u0018\u0001082\b\u0010\u0013\u001a\u0004\u0018\u0001088\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010?\u001a\u0004\u0018\u00010\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0016\u0010E\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010\r\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bG\u0010FR\u0016\u0010H\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bH\u0010FR\u0016\u0010G\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bI\u0010FR\u0016\u0010J\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010F"}, d2 = {"Lbr/com/xpinc/mobile/soma/feedbackmessage/SomaXpFeedbackMessageView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lbr/com/xpinc/mobile/soma/feedbackmessage/SomaXpFeedbackMessageView$State;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/soma/feedbackmessage/SomaXpFeedbackMessageView$State;)V", "Lbr/com/xpinc/mobile/soma/feedbackmessage/databinding/ViewSomaXpFeedbackMessageBinding;", "Lbr/com/xpinc/mobile/soma/feedbackmessage/databinding/ViewSomaXpFeedbackMessageBinding;", "FlutterError", "", "value", "feedbackMessageTitle", "Ljava/lang/String;", "getFeedbackMessageTitle", "()Ljava/lang/String;", "setFeedbackMessageTitle", "(Ljava/lang/String;)V", "feedbackMessageSubtitle", "getFeedbackMessageSubtitle", "setFeedbackMessageSubtitle", "feedbackMessageState", "Lbr/com/xpinc/mobile/soma/feedbackmessage/SomaXpFeedbackMessageView$State;", "getFeedbackMessageState", "()Lbr/com/xpinc/mobile/soma/feedbackmessage/SomaXpFeedbackMessageView$State;", "setFeedbackMessageState", "Lkotlin/Function0;", "feedbackMessageIconAction", "Lkotlin/jvm/functions/Function0;", "getFeedbackMessageIconAction", "()Lkotlin/jvm/functions/Function0;", "setFeedbackMessageIconAction", "(Lkotlin/jvm/functions/Function0;)V", "feedbackMessagePrimaryActionText", "getFeedbackMessagePrimaryActionText", "setFeedbackMessagePrimaryActionText", "primaryActionClickListener", "getPrimaryActionClickListener", "setPrimaryActionClickListener", "secondaryActionClickListener", "getSecondaryActionClickListener", "setSecondaryActionClickListener", "feedbackMessageSecondaryActionText", "getFeedbackMessageSecondaryActionText", "setFeedbackMessageSecondaryActionText", "feedbackMessageErrorCode", "getFeedbackMessageErrorCode", "setFeedbackMessageErrorCode", "Landroid/graphics/drawable/Drawable;", "feedbackIllustration", "Landroid/graphics/drawable/Drawable;", "getFeedbackIllustration", "()Landroid/graphics/drawable/Drawable;", "setFeedbackIllustration", "(Landroid/graphics/drawable/Drawable;)V", "feedbackIconSize", "Ljava/lang/Integer;", "getFeedbackIconSize", "()Ljava/lang/Integer;", "setFeedbackIconSize", "(Ljava/lang/Integer;)V", "IsEnabledMessageCompanion", "I", "IsEnabledMessage", "ColorUtils", "ToggleMessageCompanion", "WakelockPlusApi", "State"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpFeedbackMessageView extends ConstraintLayout {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    private int ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private ViewSomaXpFeedbackMessageBinding FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int ColorUtilsCompanion;
    private int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private int IsEnabledMessage;
    private Integer feedbackIconSize;
    private Drawable feedbackIllustration;
    private String feedbackMessageErrorCode;
    private Function0<Unit> feedbackMessageIconAction;
    private String feedbackMessagePrimaryActionText;
    private String feedbackMessageSecondaryActionText;
    private State feedbackMessageState;
    private String feedbackMessageSubtitle;
    private String feedbackMessageTitle;
    private Function0<Unit> primaryActionClickListener;
    private Function0<Unit> secondaryActionClickListener;

    public static /* synthetic */ Object IsEnabledMessage(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i;
        int i9 = (~(i7 | i8)) | (~(i6 | i)) | (~(i3 | i));
        int i10 = ~i3;
        int i11 = (~(i10 | i)) | i6;
        int i12 = (~(i | i6 | i3)) | (~(i8 | i10));
        int i13 = i6 + i3 + i5 + ((-373584967) * i4) + ((-1711780345) * i2);
        int i14 = i13 * i13;
        int i15 = (i6 * 1075882953) + 1902575616 + (1075882953 * i3) + ((-462509112) * i9) + (925018224 * i11) + (462509112 * i12) + (1538392064 * i5) + ((-375259136) * i4) + ((-1109524480) * i2) + (585564160 * i14);
        int i16 = ((i6 * 235012993) - 778813113) + (i3 * 235012993) + (i9 * (-632)) + (i11 * 1264) + (i12 * 632) + (i5 * 235013625) + (i4 * 915899377) + (i2 * (-1709701169)) + (i14 * 1974403072);
        return i15 + ((i16 * i16) * (-848756736)) != 1 ? FlutterError(objArr) : ColorUtilsCompanion(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpFeedbackMessageView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = ToggleMessage + 105;
            WakelockPlusApiCompanion = i4 % 128;
            Object obj = null;
            if (i4 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i5 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i6 = WakelockPlusApiCompanion + 107;
            ToggleMessage = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 % 2;
            }
            i = 0;
        }
        if ((i3 & 8) != 0) {
            int i8 = 2 % 2;
            i2 = 0;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpFeedbackMessageView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        context.setTheme(ExtentionsKt.ColorUtilsCompanion(context, R.attr.FlutterError).resourceId);
        LayoutInflater.from(context).inflate(R.layout.FlutterError, (ViewGroup) this, true);
        this.FlutterError = ViewSomaXpFeedbackMessageBinding.IsEnabledMessageCompanion(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatQueueItem1, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.IsEnabledMessageCompanion = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.PlaybackStateCompat);
        this.ColorUtilsCompanion = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatRegistrationCallback);
        this.ColorUtils = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatResultReceiverWrapper);
        this.IsEnabledMessage = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.PlaybackStateCompat1);
        this.WakelockPlusApi = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatToken1);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompatApi21Impl);
        if (string != null) {
            setFeedbackMessageTitle(string);
            int i3 = 2 % 2;
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.ParcelableVolumeInfo1);
        if (string2 != null) {
            setFeedbackMessageSubtitle(string2);
            int i4 = 2 % 2;
        }
        setFeedbackMessageState(State.values()[typedArrayObtainStyledAttributes.getInt(R.styleable.PlaybackStateCompatActions, 0)]);
        String string3 = typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatToken);
        if (string3 != null) {
            setFeedbackMessagePrimaryActionText(string3);
        }
        String string4 = typedArrayObtainStyledAttributes.getString(R.styleable.ParcelableVolumeInfo);
        if (string4 != null) {
            int i5 = WakelockPlusApiCompanion + 19;
            ToggleMessage = i5 % 128;
            if (i5 % 2 != 0) {
                setFeedbackMessageSecondaryActionText(string4);
                throw null;
            }
            setFeedbackMessageSecondaryActionText(string4);
        }
        String string5 = typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatQueueItem);
        if (string5 != null) {
            setFeedbackMessageErrorCode(string5);
            int i6 = 2 % 2;
        }
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaSessionCompatResultReceiverWrapper1);
        if (drawable != null) {
            int i7 = WakelockPlusApiCompanion + 3;
            ToggleMessage = i7 % 128;
            int i8 = i7 % 2;
            setFeedbackIllustration(drawable);
            int i9 = WakelockPlusApiCompanion + 67;
            ToggleMessage = i9 % 128;
            int i10 = i9 % 2;
            int i11 = 2 % 2;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setFeedbackMessageTitle(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.feedbackMessageTitle = str;
            this.FlutterError.ToggleMessage.setText(str);
        } else {
            this.feedbackMessageTitle = str;
            this.FlutterError.ToggleMessage.setText(str);
            throw null;
        }
    }

    public final void setFeedbackMessageSubtitle(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 103;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.feedbackMessageSubtitle = str;
            this.FlutterError.WakelockPlusApi.setText(str);
            int i3 = 62 / 0;
        } else {
            this.feedbackMessageSubtitle = str;
            this.FlutterError.WakelockPlusApi.setText(str);
        }
        int i4 = WakelockPlusApiCompanion + 23;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setFeedbackMessageState(State state) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.feedbackMessageState = state;
            ColorUtilsCompanion(state);
            throw null;
        }
        this.feedbackMessageState = state;
        ColorUtilsCompanion(state);
        int i3 = WakelockPlusApiCompanion + 11;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void IsEnabledMessage(Function0 function0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 67;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        if (function0 != null) {
            int i5 = i2 + 91;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            function0.invoke();
            if (i6 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        int i7 = WakelockPlusApiCompanion + 99;
        ToggleMessage = i7 % 128;
        int i8 = i7 % 2;
    }

    public final void setFeedbackMessageIconAction(final Function0<Unit> function0) {
        int i = 2 % 2;
        this.feedbackMessageIconAction = function0;
        this.FlutterError.ToggleMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 7;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    SomaXpFeedbackMessageView.IsEnabledMessage(function0, view);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                SomaXpFeedbackMessageView.IsEnabledMessage(function0, view);
                int i4 = ColorUtils + 15;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        int i2 = ToggleMessage + 37;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void setFeedbackMessagePrimaryActionText(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.feedbackMessagePrimaryActionText = str;
            this.FlutterError.ColorUtils.setText(str);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.feedbackMessagePrimaryActionText = str;
        this.FlutterError.ColorUtils.setText(str);
        int i3 = ToggleMessage + 15;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 35 / 0;
        }
    }

    private static final void FlutterError(Function0 function0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (function0 != null) {
            function0.invoke();
            int i3 = ToggleMessage + 111;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    public final void setPrimaryActionClickListener(final Function0<Unit> function0) {
        int i;
        int i2 = 2 % 2;
        this.primaryActionClickListener = function0;
        this.FlutterError.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 103;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    SomaXpFeedbackMessageView.ColorUtils(function0, view);
                    throw null;
                }
                SomaXpFeedbackMessageView.ColorUtils(function0, view);
                int i5 = FlutterError + 117;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        SomaButton somaButton = this.FlutterError.ColorUtils;
        if (function0 == null) {
            i = 8;
        } else {
            int i3 = ToggleMessage + 53;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            i = 0;
        }
        somaButton.setVisibility(i);
        int i5 = WakelockPlusApiCompanion + 73;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 67 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function0 function0 = (Function0) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        if (function0 != null) {
            function0.invoke();
        }
        int i4 = ToggleMessage + 119;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 93 / 0;
        }
        return null;
    }

    public final void setSecondaryActionClickListener(final Function0<Unit> function0) {
        int i;
        int i2 = 2 % 2;
        this.secondaryActionClickListener = function0;
        this.FlutterError.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 49;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                SomaXpFeedbackMessageView.ColorUtilsCompanion(function0, view);
                int i6 = ColorUtilsCompanion + 77;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        SomaButton somaButton = this.FlutterError.ColorUtilsCompanion;
        if (function0 == null) {
            int i3 = WakelockPlusApiCompanion;
            int i4 = i3 + 105;
            ToggleMessage = i4 % 128;
            i = i4 % 2 != 0 ? 107 : 8;
            int i5 = i3 + 63;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
        } else {
            i = 0;
        }
        somaButton.setVisibility(i);
    }

    public final void setFeedbackMessageSecondaryActionText(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.feedbackMessageSecondaryActionText = str;
            this.FlutterError.ColorUtilsCompanion.setText(str);
            throw null;
        }
        this.feedbackMessageSecondaryActionText = str;
        this.FlutterError.ColorUtilsCompanion.setText(str);
        int i3 = WakelockPlusApiCompanion + 11;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    public final void setFeedbackIllustration(Drawable drawable) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        this.feedbackIllustration = drawable;
        DrawableCompat.ColorUtils(DrawableCompat.WakelockPlusApi(this.FlutterError.ToggleMessageCompanion.getDrawable()), (ColorStateList) null);
        this.FlutterError.ToggleMessageCompanion.setImageDrawable(drawable);
        int i4 = WakelockPlusApiCompanion + 73;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x001b A[PHI: r1
      0x001b: PHI (r1v5 br.com.xpinc.mobile.soma.feedbackmessage.databinding.ViewSomaXpFeedbackMessageBinding) = 
      (r1v4 br.com.xpinc.mobile.soma.feedbackmessage.databinding.ViewSomaXpFeedbackMessageBinding)
      (r1v14 br.com.xpinc.mobile.soma.feedbackmessage.databinding.ViewSomaXpFeedbackMessageBinding)
     binds: [B:48:0x0019, B:45:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x001d A[PHI: r1
      0x001d: PHI (r1v13 br.com.xpinc.mobile.soma.feedbackmessage.databinding.ViewSomaXpFeedbackMessageBinding) = 
      (r1v4 br.com.xpinc.mobile.soma.feedbackmessage.databinding.ViewSomaXpFeedbackMessageBinding)
      (r1v14 br.com.xpinc.mobile.soma.feedbackmessage.databinding.ViewSomaXpFeedbackMessageBinding)
     binds: [B:48:0x0019, B:45:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion(br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView.State r4) {
        /*
            Method dump skipped, instruction units count: 574
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView.ColorUtilsCompanion(br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView$State):void");
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010"}, d2 = {"Lbr/com/xpinc/mobile/soma/feedbackmessage/SomaXpFeedbackMessageView$State;", "", "", "p0", "<init>", "(Ljava/lang/String;I)V", "ToggleMessage", "ColorUtilsCompanion", "WakelockPlusApiCodec", "ColorUtils", "IsEnabledMessageCompanion", "WakelockPlusApi", "WakelockPlusApiCompanion", "Messages_gKt", "FlutterError", "ToggleMessageCompanion", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class State extends Enum<State> {
        private static int ArtificialStackFrames = 1;
        private static int ICustomTabsCallback = 0;
        private static final /* synthetic */ State[] WakelockPlusApiCompanionExternalSyntheticLambda0;
        private static final /* synthetic */ EnumEntries WakelockPlusApiCompanionExternalSyntheticLambda1;
        private static int WakelockPlusApiCompanioncodec2 = 0;
        private static int _CREATION = 1;
        public static final State ToggleMessage = new State("SUCCESS", 0);
        public static final State ColorUtilsCompanion = new State("ERROR", 1);
        public static final State WakelockPlusApiCodec = new State("WARNING", 2);
        public static final State ColorUtils = new State("INFO", 3);
        public static final State IsEnabledMessageCompanion = new State("LOADING", 4);
        public static final State WakelockPlusApi = new State("WAITING", 5);
        public static final State WakelockPlusApiCompanion = new State("RETRY", 6);
        public static final State Messages_gKt = new State("REGISTER", 7);
        public static final State FlutterError = new State("ERROR_REFRESH", 8);
        public static final State ToggleMessageCompanion = new State("SUCCESS_ANALYSIS", 9);
        public static final State IsEnabledMessage = new State("EMPTY", 10);

        private State(String str, int i) {
            super(str, i);
        }

        static {
            State[] stateArrColorUtilsCompanion = ColorUtilsCompanion();
            WakelockPlusApiCompanionExternalSyntheticLambda0 = stateArrColorUtilsCompanion;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = EnumEntriesKt.enumEntries(stateArrColorUtilsCompanion);
            int i = _CREATION + 33;
            ICustomTabsCallback = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }

        public static State valueOf(String str) {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanioncodec2 + 67;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            State state = (State) Enum.valueOf(State.class, str);
            int i4 = ArtificialStackFrames + 79;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            return state;
        }

        public static State[] values() {
            int i = 2 % 2;
            int i2 = ArtificialStackFrames + 63;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
            State[] stateArr = (State[]) WakelockPlusApiCompanionExternalSyntheticLambda0.clone();
            int i4 = ArtificialStackFrames + 119;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            return stateArr;
        }

        private static final /* synthetic */ State[] ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanioncodec2;
            int i3 = i2 + 41;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
            State[] stateArr = {ToggleMessage, ColorUtilsCompanion, WakelockPlusApiCodec, ColorUtils, IsEnabledMessageCompanion, WakelockPlusApi, WakelockPlusApiCompanion, Messages_gKt, FlutterError, ToggleMessageCompanion, IsEnabledMessage};
            int i5 = i2 + 37;
            ArtificialStackFrames = i5 % 128;
            if (i5 % 2 != 0) {
                return stateArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setFeedbackMessageErrorCode(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView.ToggleMessage
            int r1 = r1 + 125
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            r5.feedbackMessageErrorCode = r6
            br.com.xpinc.mobile.soma.feedbackmessage.databinding.ViewSomaXpFeedbackMessageBinding r1 = r5.FlutterError
            com.xpinc.soma.typography.SomaTextView r1 = r1.Messages_gKt
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            r1.setText(r6)
            br.com.xpinc.mobile.soma.feedbackmessage.databinding.ViewSomaXpFeedbackMessageBinding r1 = r5.FlutterError
            android.widget.LinearLayout r1 = r1.IsEnabledMessage
            java.lang.String r2 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            android.view.View r1 = (android.view.View) r1
            r2 = 0
            r3 = 1
            if (r6 == 0) goto L3a
            int r6 = r6.length()
            if (r6 == 0) goto L3a
            int r6 = br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView.ToggleMessage
            int r6 = r6 + 121
            int r4 = r6 % 128
            br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView.WakelockPlusApiCompanion = r4
            int r6 = r6 % r0
            if (r6 != 0) goto L38
            goto L3a
        L38:
            r6 = r2
            goto L3b
        L3a:
            r6 = r3
        L3b:
            r6 = r6 ^ r3
            if (r6 == 0) goto L48
            int r6 = br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView.ToggleMessage
            int r6 = r6 + 15
            int r3 = r6 % 128
            br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView.WakelockPlusApiCompanion = r3
            int r6 = r6 % r0
            goto L4a
        L48:
            r2 = 8
        L4a:
            r1.setVisibility(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView.setFeedbackMessageErrorCode(java.lang.String):void");
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function0 function0 = (Function0) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessage(function0);
                Callback.onClick_exit();
                int i4 = 59 / 0;
            } else {
                IsEnabledMessage(function0);
                Callback.onClick_exit();
            }
            int i5 = WakelockPlusApiCompanion + 61;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public final void setFeedbackIconSize(Integer num) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 115;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        this.feedbackIconSize = num;
        if (i3 != 0) {
            int i4 = 96 / 0;
        }
    }

    public final Function0<Unit> getSecondaryActionClickListener() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 29;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Function0<Unit> function0 = this.secondaryActionClickListener;
        int i4 = i2 + 101;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 79 / 0;
        }
        return function0;
    }

    public final Function0<Unit> getPrimaryActionClickListener() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 111;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        Function0<Unit> function0 = this.primaryActionClickListener;
        int i5 = i2 + 31;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return function0;
        }
        throw null;
    }

    public final String getFeedbackMessageTitle() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 83;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        String str = this.feedbackMessageTitle;
        int i5 = i3 + 111;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getFeedbackMessageSubtitle() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 3;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.feedbackMessageSubtitle;
        int i5 = i2 + 71;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final State getFeedbackMessageState() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        State state = this.feedbackMessageState;
        int i5 = i3 + 51;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 79 / 0;
        }
        return state;
    }

    public final String getFeedbackMessageSecondaryActionText() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.feedbackMessageSecondaryActionText;
        if (i3 != 0) {
            int i4 = 51 / 0;
        }
        return str;
    }

    public final String getFeedbackMessagePrimaryActionText() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 81;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.feedbackMessagePrimaryActionText;
        int i5 = i2 + 41;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Function0<Unit> getFeedbackMessageIconAction() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Function0<Unit> function0 = this.feedbackMessageIconAction;
        if (i3 != 0) {
            int i4 = 66 / 0;
        }
        return function0;
    }

    public final String getFeedbackMessageErrorCode() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.feedbackMessageErrorCode;
        }
        throw null;
    }

    public final Drawable getFeedbackIllustration() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.feedbackIllustration;
        }
        throw null;
    }

    public final Integer getFeedbackIconSize() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 19;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer num = this.feedbackIconSize;
        if (i3 == 0) {
            int i4 = 45 / 0;
        }
        return num;
    }

    private static /* synthetic */ void Messages_gKt(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), new Object[]{function0}, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), 1759463250, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -1759463249);
            Callback.onClick_exit();
            int i4 = ToggleMessage + 119;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(function0);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanion + 91;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static final void ColorUtilsCompanion(Function0 function0) {
        IsEnabledMessage(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), new Object[]{function0}, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), 1759463250, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -1759463249);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpFeedbackMessageView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpFeedbackMessageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpFeedbackMessageView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function0, view);
        int i4 = ToggleMessage + 31;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.ToggleMessage.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.WakelockPlusApiCodec.ordinal()] = 2;
                int i = IsEnabledMessageCompanion + 75;
                FlutterError = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.ColorUtilsCompanion.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[State.ColorUtils.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[State.WakelockPlusApi.ordinal()] = 5;
                int i4 = IsEnabledMessageCompanion + 11;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 2 % 2;
                }
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[State.IsEnabledMessageCompanion.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[State.WakelockPlusApiCompanion.ordinal()] = 7;
                int i6 = IsEnabledMessageCompanion + 11;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                int i8 = 2 % 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[State.Messages_gKt.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[State.FlutterError.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[State.ToggleMessageCompanion.ordinal()] = 10;
                int i9 = 2 % 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[State.IsEnabledMessage.ordinal()] = 11;
                int i10 = IsEnabledMessageCompanion + 67;
                FlutterError = i10 % 128;
                int i11 = i10 % 2;
                int i12 = 2 % 2;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void ColorUtils(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        IsEnabledMessageCompanion(function0, view);
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 23;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), new Object[]{function0, view}, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), 255795319, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -255795319);
        } else {
            IsEnabledMessage(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), new Object[]{function0, view}, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), 255795319, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -255795319);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}

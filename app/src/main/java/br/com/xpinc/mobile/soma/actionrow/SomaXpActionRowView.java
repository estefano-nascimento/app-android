package br.com.xpinc.mobile.soma.actionrow;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.actionrow.SomaXpActionRowView;
import br.com.xpinc.mobile.soma.badgenotification.SomaXpBadgeNotification;
import br.com.xpinc.mobile.soma.xpComponents.R;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpActionRowBinding;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.toggles.SomaSwitch;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import io.reactivex.internal.operators.single.SingleDoOnDispose;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 [2\u00020\u0001:\u0003\\][B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\rR\u0014\u0010\f\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0018R.\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000b0\u00198\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010\"\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u00128\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010(\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u0010/\u001a\u00020.2\u0006\u0010!\u001a\u00020.8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R*\u00105\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u00128\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010#\u001a\u0004\b6\u0010%\"\u0004\b7\u0010'R*\u0010!\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u00128\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010#\u001a\u0004\b8\u0010%\"\u0004\b9\u0010'R*\u0010:\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010)\u001a\u0004\b;\u0010+\"\u0004\b<\u0010-R*\u0010=\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u00128\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010#\u001a\u0004\b>\u0010%\"\u0004\b?\u0010'R*\u0010@\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e8G@GX\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\b@\u0010B\"\u0004\bC\u0010\u0011R*\u0010E\u001a\u00020D2\u0006\u0010!\u001a\u00020D8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR*\u0010K\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bK\u0010)\u001a\u0004\bL\u0010+\"\u0004\bM\u0010-R.\u0010O\u001a\u0004\u0018\u00010N2\b\u0010!\u001a\u0004\u0018\u00010N8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR*\u0010U\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010A\u001a\u0004\bV\u0010B\"\u0004\bW\u0010\u0011R*\u0010X\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bX\u0010)\u001a\u0004\bY\u0010+\"\u0004\bZ\u0010-"}, d2 = {"Lbr/com/xpinc/mobile/soma/actionrow/SomaXpActionRowView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtils", "()V", "", "enabled", "setEnabled", "(Z)V", "", "(Ljava/lang/String;Ljava/lang/Integer;)V", "FlutterError", "(ZZ)V", "IsEnabledMessage", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpActionRowBinding;", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpActionRowBinding;", "Lkotlin/Function1;", "Lbr/com/xpinc/mobile/soma/actionrow/SomaXpActionRowView$Action;", "onItemClickListItem", "Lkotlin/jvm/functions/Function1;", "getOnItemClickListItem", "()Lkotlin/jvm/functions/Function1;", "setOnItemClickListItem", "(Lkotlin/jvm/functions/Function1;)V", "value", "label", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "labelSize", "I", "getLabelSize", "()I", "setLabelSize", "(I)V", "", "labelSizeFloat", CoreConstants.Wrapper.Type.FLUTTER, "getLabelSizeFloat", "()F", "setLabelSizeFloat", "(F)V", "subtitle", "getSubtitle", "setSubtitle", "getValue", "setValue", "valueColor", "getValueColor", "setValueColor", "iconText", "getIconText", "setIconText", "isChecked", "Z", "()Z", "setChecked", "Lbr/com/xpinc/mobile/soma/actionrow/SomaXpActionRowView$Type;", "type", "Lbr/com/xpinc/mobile/soma/actionrow/SomaXpActionRowView$Type;", "getType", "()Lbr/com/xpinc/mobile/soma/actionrow/SomaXpActionRowView$Type;", "setType", "(Lbr/com/xpinc/mobile/soma/actionrow/SomaXpActionRowView$Type;)V", "image", "getImage", "setImage", "Landroid/graphics/drawable/Drawable;", "imageDrawable", "Landroid/graphics/drawable/Drawable;", "getImageDrawable", "()Landroid/graphics/drawable/Drawable;", "setImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "hasAction", "getHasAction", "setHasAction", "badgeNotificationNumber", "getBadgeNotificationNumber", "setBadgeNotificationNumber", "Companion", "Type", "Action"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpActionRowView extends ConstraintLayout {
    private static int ColorUtilsCompanion = 0;
    private static final Companion Companion = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final ViewSomaXpActionRowBinding ColorUtils;
    private int badgeNotificationNumber;
    private boolean hasAction;
    private String iconText;
    private int image;
    private Drawable imageDrawable;
    private boolean isChecked;
    private String label;
    private int labelSize;
    private float labelSizeFloat;
    private Function1<? super Action, Unit> onItemClickListItem;
    private String subtitle;
    private Type type;
    private String value;
    private int valueColor;

    public static /* synthetic */ Object IsEnabledMessage(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~(i7 | i);
        int i9 = (~(i7 | i5)) | i8 | (~(i | i5));
        int i10 = (~((~i) | i3)) | (~(i3 | i5));
        int i11 = (~((~i5) | i7)) | i8;
        int i12 = i3 + i + i4 + (1821889583 * i2) + ((-349070011) * i6);
        int i13 = i12 * i12;
        int i14 = (575745661 * i3) + 325058560 + (1920428227 * i) + (i9 * 448227522) + ((-448227522) * i10) + (448227522 * i11) + (1472200704 * i4) + (473956352 * i2) + (1723858944 * i6) + ((-1436549120) * i13);
        int i15 = (i3 * 921699331) + 387174459 + (i * 921699517) + (i9 * 62) + (i10 * (-62)) + (i11 * 62) + (i4 * 921699455) + (i2 * 347275089) + (i6 * 1925323067) + (i13 * 94371840);
        return i14 + ((i15 * i15) * (-174063616)) != 1 ? IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpActionRowView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = ColorUtilsCompanion + 65;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            i = R.attr.FlutterError;
            int i6 = IsEnabledMessage + 15;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 % 2;
            }
        }
        this(context, attributeSet, i, (i3 & 8) != 0 ? R.style.ColorUtils : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpActionRowView(Context context, AttributeSet attributeSet, int i, int i2) {
        Type.Switch text;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewSomaXpActionRowBinding viewSomaXpActionRowBindingIsEnabledMessage = ViewSomaXpActionRowBinding.IsEnabledMessage(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpActionRowBindingIsEnabledMessage, "");
        this.ColorUtils = viewSomaXpActionRowBindingIsEnabledMessage;
        this.onItemClickListItem = new Function1() { // from class: br.com.xpinc.mobile.soma.actionrow.SomaXpActionRowView$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 15;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                Unit unitIsEnabledMessageCompanion = SomaXpActionRowView.IsEnabledMessageCompanion((SomaXpActionRowView.Action) obj);
                int i6 = IsEnabledMessage + 101;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        this.label = ExtentionsKt.FlutterError(context);
        this.subtitle = ExtentionsKt.FlutterError(context);
        this.value = ExtentionsKt.FlutterError(context);
        this.iconText = ExtentionsKt.FlutterError(context);
        Object obj = null;
        byte b = 0;
        byte b2 = 0;
        byte b3 = 0;
        boolean z = false;
        this.type = new Type.Switch(z, z, 3, 0 == true ? 1 : 0);
        int i3 = 1;
        this.hasAction = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.createFullyDrawnExecutor, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.addObserverForBackInvokerlambda7, true));
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.addMenuProvider);
        int i4 = 2;
        if (string != null) {
            setLabel(string);
            int i5 = 2 % 2;
        }
        setLabelSizeFloat(typedArrayObtainStyledAttributes.getDimension(R.styleable.getActivityResultRegistry, ContextExtensionKt.ColorUtils(context, R.attr.ICustomTabsCallback)));
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.addContentView);
        if (string2 != null) {
            setSubtitle(string2);
            int i6 = 2 % 2;
        }
        String string3 = typedArrayObtainStyledAttributes.getString(R.styleable.getSavedStateRegistryControllerannotations);
        if (string3 != null) {
            int i7 = IsEnabledMessage + 15;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            setIconText(string3);
        }
        viewSomaXpActionRowBindingIsEnabledMessage.WakelockPlusApiCompanion.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.getDefaultViewModelCreationExtras, 0));
        viewSomaXpActionRowBindingIsEnabledMessage.WakelockPlusApi.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.addOnMultiWindowModeChangedListener, 0));
        viewSomaXpActionRowBindingIsEnabledMessage.Messages_gKt.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.addOnTrimMemoryListener, 0));
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.addOnConfigurationChangedListener, 0);
        AppCompatImageView appCompatImageView = viewSomaXpActionRowBindingIsEnabledMessage.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(appCompatImageView, color);
        viewSomaXpActionRowBindingIsEnabledMessage.ColorUtilsCompanion.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.addOnContextAvailableListener, 0));
        viewSomaXpActionRowBindingIsEnabledMessage.ToggleMessage.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.addOnPictureInPictureModeChangedListener, 0));
        setHasAction(typedArrayObtainStyledAttributes.getBoolean(R.styleable.addOnNewIntentListener, true));
        setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(R.styleable.accessonBackPresseds1027565324));
        int i9 = typedArrayObtainStyledAttributes.getInt(R.styleable.menuHostHelperlambda0, 2);
        if (i9 != 0) {
            if (i9 != 1) {
                int i10 = IsEnabledMessage + 117;
                ColorUtilsCompanion = i10 % 128;
                if (i10 % 2 != 0) {
                    Type.None none = Type.None.INSTANCE;
                    obj.hashCode();
                    throw null;
                }
                text = Type.None.INSTANCE;
            } else {
                text = new Type.Text(b3 == true ? 1 : 0, typedArrayObtainStyledAttributes.getString(R.styleable.getOnBackPressedDispatcherannotations), i3, b2 == true ? 1 : 0);
                int i11 = IsEnabledMessage + 59;
                ColorUtilsCompanion = i11 % 128;
                int i12 = i11 % 2;
            }
            int i13 = 2 % 2;
        } else {
            text = new Type.Switch(typedArrayObtainStyledAttributes.getBoolean(R.styleable.ensureViewModelStore, false), z, i4, b == true ? 1 : 0);
        }
        setType(text);
        setBadgeNotificationNumber(typedArrayObtainStyledAttributes.getInt(R.styleable.addObserverForBackInvoker, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    private static final Unit ColorUtilsCompanion(Action action) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(action, "");
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void setLabel(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.label = str;
        this.ColorUtils.WakelockPlusApiCompanion.setText(str);
        int i4 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 80 / 0;
        }
    }

    public final void setLabelSize(int i) {
        ViewSomaXpActionRowBinding viewSomaXpActionRowBinding;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            this.labelSize = i;
            viewSomaXpActionRowBinding = this.ColorUtils;
        } else {
            this.labelSize = i;
            viewSomaXpActionRowBinding = this.ColorUtils;
        }
        viewSomaXpActionRowBinding.WakelockPlusApiCompanion.setTextSize(0, getResources().getDimension(this.labelSize));
    }

    public final void setLabelSizeFloat(float f) {
        SomaTextView somaTextView;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.labelSizeFloat = f;
            somaTextView = this.ColorUtils.WakelockPlusApiCompanion;
        } else {
            this.labelSizeFloat = f;
            somaTextView = this.ColorUtils.WakelockPlusApiCompanion;
        }
        somaTextView.setTextSize(0, this.labelSizeFloat);
        int i3 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setSubtitle(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.subtitle = str;
        String str2 = str;
        if (str2.length() == 0) {
            int i2 = ColorUtilsCompanion + 33;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                SomaTextView somaTextView = this.ColorUtils.WakelockPlusApi;
                Intrinsics.checkNotNullExpressionValue(somaTextView, "");
                ExtentionsKt.IsEnabledMessage(somaTextView);
                int i3 = 64 / 0;
            } else {
                SomaTextView somaTextView2 = this.ColorUtils.WakelockPlusApi;
                Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
                ExtentionsKt.IsEnabledMessage(somaTextView2);
            }
        } else {
            SomaTextView somaTextView3 = this.ColorUtils.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
            int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
            ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaTextView3}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils);
            int i4 = IsEnabledMessage + 47;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        this.ColorUtils.WakelockPlusApi.setText(str2);
    }

    public final void setValue(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.value = str;
        String str2 = str;
        if (str2.length() == 0) {
            SomaTextView somaTextView = this.ColorUtils.Messages_gKt;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.IsEnabledMessage(somaTextView);
            int i4 = IsEnabledMessage + 11;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            SomaTextView somaTextView2 = this.ColorUtils.Messages_gKt;
            Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
            int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
            ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaTextView2}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils);
        }
        this.ColorUtils.Messages_gKt.setText(str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setValueColor(int r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.actionrow.SomaXpActionRowView.ColorUtilsCompanion
            int r1 = r1 + 13
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.actionrow.SomaXpActionRowView.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            r3.valueColor = r4
            r1 = 48
            int r1 = r1 / 0
            if (r4 == 0) goto L22
            goto L1b
        L17:
            r3.valueColor = r4
            if (r4 == 0) goto L22
        L1b:
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpActionRowBinding r1 = r3.ColorUtils
            com.xpinc.soma.typography.SomaTextView r1 = r1.Messages_gKt
            r1.setTextColor(r4)
        L22:
            int r4 = br.com.xpinc.mobile.soma.actionrow.SomaXpActionRowView.ColorUtilsCompanion
            int r4 = r4 + 3
            int r1 = r4 % 128
            br.com.xpinc.mobile.soma.actionrow.SomaXpActionRowView.IsEnabledMessage = r1
            int r4 = r4 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.actionrow.SomaXpActionRowView.setValueColor(int):void");
    }

    public final void setIconText(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.iconText = str;
            this.ColorUtils.ToggleMessage.setText(str);
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            this.iconText = str;
            this.ColorUtils.ToggleMessage.setText(str);
            int i3 = 45 / 0;
        }
    }

    public final void setChecked(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.isChecked = z;
        this.ColorUtils.ToggleMessageCompanion.setChecked(z);
        int i4 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isChecked() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.ToggleMessageCompanion.isChecked();
            throw null;
        }
        boolean zIsChecked = this.ColorUtils.ToggleMessageCompanion.isChecked();
        int i3 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return zIsChecked;
        }
        throw null;
    }

    public final void setType(Type type) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(type, "");
        this.type = type;
        if (!(!(type instanceof Type.Switch))) {
            Type.Switch r4 = (Type.Switch) type;
            FlutterError(r4.IsEnabledMessage(), r4.ColorUtilsCompanion());
            int i2 = ColorUtilsCompanion + 43;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        if (type instanceof Type.Text) {
            Type.Text text = (Type.Text) type;
            ColorUtils(text.IsEnabledMessage(), text.ColorUtils());
        } else {
            if (!(type instanceof Type.None)) {
                throw new NoWhenBranchMatchedException();
            }
            int i4 = IsEnabledMessage + 67;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                IsEnabledMessage();
                return;
            }
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setImage(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            this.image = i;
            setImageDrawable(ContextCompat.getDrawable(getContext(), i));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.image = i;
        setImageDrawable(ContextCompat.getDrawable(getContext(), i));
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
    }

    public final void setImageDrawable(Drawable drawable) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.imageDrawable = drawable;
            this.ColorUtils.IsEnabledMessage.setImageDrawable(drawable);
            throw null;
        }
        this.imageDrawable = drawable;
        this.ColorUtils.IsEnabledMessage.setImageDrawable(drawable);
        int i3 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setHasAction(boolean z) {
        int i = 2 % 2;
        this.hasAction = z;
        if (!z) {
            AppCompatImageView appCompatImageView = this.ColorUtils.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ExtentionsKt.IsEnabledMessage(appCompatImageView);
            return;
        }
        int i2 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AppCompatImageView appCompatImageView2 = this.ColorUtils.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
        int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{appCompatImageView2}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils);
        int i4 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setBadgeNotificationNumber(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            this.badgeNotificationNumber = i;
            ColorUtils();
            throw null;
        }
        this.badgeNotificationNumber = i;
        ColorUtils();
        int i4 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        this.ColorUtils.FlutterError.setNumberBadge(this.badgeNotificationNumber);
        if (this.badgeNotificationNumber != 0) {
            SomaXpBadgeNotification somaXpBadgeNotification = this.ColorUtils.FlutterError;
            Intrinsics.checkNotNullExpressionValue(somaXpBadgeNotification, "");
            int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
            ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaXpBadgeNotification}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils);
            int i2 = IsEnabledMessage + 121;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        int i4 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            SomaXpBadgeNotification somaXpBadgeNotification2 = this.ColorUtils.FlutterError;
            Intrinsics.checkNotNullExpressionValue(somaXpBadgeNotification2, "");
            ExtentionsKt.IsEnabledMessage(somaXpBadgeNotification2);
        } else {
            SomaXpBadgeNotification somaXpBadgeNotification3 = this.ColorUtils.FlutterError;
            Intrinsics.checkNotNullExpressionValue(somaXpBadgeNotification3, "");
            ExtentionsKt.IsEnabledMessage(somaXpBadgeNotification3);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // android.view.View
    public final void setEnabled(boolean enabled) {
        int i = 2 % 2;
        if (this.type instanceof Type.Switch) {
            int i2 = ColorUtilsCompanion + 95;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            this.ColorUtils.ToggleMessageCompanion.setEnabled(enabled);
            int i4 = ColorUtilsCompanion + 59;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } else {
            Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        }
        super.setEnabled(enabled);
    }

    private final void ColorUtils(String p0, Integer p1) {
        String string;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SomaTextView somaTextView = this.ColorUtils.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaTextView}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils);
        AppCompatImageView appCompatImageView = this.ColorUtils.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        int iColorUtils2 = DigestSignatureSpi.SHA512_256.ColorUtils();
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{appCompatImageView}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils2);
        SomaSwitch somaSwitch = this.ColorUtils.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaSwitch, "");
        ExtentionsKt.IsEnabledMessage(somaSwitch);
        SomaTextView somaTextView2 = this.ColorUtils.Messages_gKt;
        if (p1 != null) {
            int i4 = IsEnabledMessage + 101;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                getContext().getString(p1.intValue());
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            string = getContext().getString(p1.intValue());
        } else {
            string = p0;
        }
        somaTextView2.setText(string);
        setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.actionrow.SomaXpActionRowView$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 35;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                SomaXpActionRowView.ColorUtils(this.IsEnabledMessageCompanion, view);
                if (i7 != 0) {
                    throw null;
                }
            }
        });
    }

    private static final void ColorUtils(SomaXpActionRowView somaXpActionRowView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaXpActionRowView, "");
            somaXpActionRowView.onItemClickListItem.invoke(Action.Text.INSTANCE);
        } else {
            Intrinsics.checkNotNullParameter(somaXpActionRowView, "");
            somaXpActionRowView.onItemClickListItem.invoke(Action.Text.INSTANCE);
            throw null;
        }
    }

    private static final void FlutterError(SomaXpActionRowView somaXpActionRowView, boolean z) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaXpActionRowView, "");
        somaXpActionRowView.onItemClickListItem.invoke(new Action.Switch(z));
        int i2 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private final void FlutterError(boolean p0, boolean p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaTextView somaTextView = this.ColorUtils.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        ExtentionsKt.IsEnabledMessage(somaTextView);
        AppCompatImageView appCompatImageView = this.ColorUtils.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        ExtentionsKt.IsEnabledMessage(appCompatImageView);
        AppCompatImageView appCompatImageView2 = this.ColorUtils.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
        ExtentionsKt.IsEnabledMessage(appCompatImageView2);
        SomaSwitch somaSwitch = this.ColorUtils.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaSwitch, "");
        int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaSwitch}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils);
        this.ColorUtils.ToggleMessageCompanion.setChecked(p0);
        if (p1) {
            this.ColorUtils.ToggleMessageCompanion.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.mobile.soma.actionrow.SomaXpActionRowView$$ExternalSyntheticLambda1
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 25;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    SomaXpActionRowView.ColorUtilsCompanion(this.IsEnabledMessageCompanion, z);
                    if (i6 == 0) {
                        throw null;
                    }
                }
            });
            return;
        }
        this.ColorUtils.ToggleMessageCompanion.setClickable(false);
        setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.actionrow.SomaXpActionRowView$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 117;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                SomaXpActionRowView.IsEnabledMessage(this.ColorUtilsCompanion, view);
                if (i6 != 0) {
                    throw null;
                }
            }
        });
        int i4 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SomaXpActionRowView somaXpActionRowView = (SomaXpActionRowView) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaXpActionRowView, "");
        somaXpActionRowView.onItemClickListItem.invoke(new Action.Switch(somaXpActionRowView.ColorUtils.ToggleMessageCompanion.isChecked()));
        int i2 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 59 / 0;
        }
        return null;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            AppCompatImageView appCompatImageView = this.ColorUtils.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ExtentionsKt.IsEnabledMessage(appCompatImageView);
            SomaSwitch somaSwitch = this.ColorUtils.ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaSwitch, "");
            ExtentionsKt.IsEnabledMessage(somaSwitch);
            throw null;
        }
        AppCompatImageView appCompatImageView2 = this.ColorUtils.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
        ExtentionsKt.IsEnabledMessage(appCompatImageView2);
        SomaSwitch somaSwitch2 = this.ColorUtils.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaSwitch2, "");
        ExtentionsKt.IsEnabledMessage(somaSwitch2);
        int i3 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/mobile/soma/actionrow/SomaXpActionRowView$Type;", "", "<init>", "()V", "Switch", "Text", CoreConstants.Wrapper.Name.NONE, "Lbr/com/xpinc/mobile/soma/actionrow/SomaXpActionRowView$Type$None;", "Lbr/com/xpinc/mobile/soma/actionrow/SomaXpActionRowView$Type$Switch;", "Lbr/com/xpinc/mobile/soma/actionrow/SomaXpActionRowView$Type$Text;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class Type {

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0010\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013"}, d2 = {"Lbr/com/xpinc/mobile/soma/actionrow/SomaXpActionRowView$Type$Switch;", "Lbr/com/xpinc/mobile/soma/actionrow/SomaXpActionRowView$Type;", "", "p0", "p1", "<init>", "(ZZ)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Z", "IsEnabledMessage", "()Z", "ColorUtils", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Switch extends Type {
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
            private final boolean ColorUtils;

            /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
            private final boolean FlutterError;

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ Switch(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                if ((i & 1) != 0) {
                    int i2 = ColorUtils + 125;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    z = false;
                }
                if ((i & 2) != 0) {
                    int i4 = ColorUtilsCompanion + 83;
                    ColorUtils = i4 % 128;
                    z2 = i4 % 2 != 0;
                    int i5 = 2 % 2;
                }
                this(z, z2);
            }

            private Switch(boolean z, boolean z2) {
                super(null);
                this.ColorUtils = z;
                this.FlutterError = z2;
            }

            public final String toString() {
                int i = 2 % 2;
                boolean z = this.ColorUtils;
                boolean z2 = this.FlutterError;
                StringBuilder sb = new StringBuilder("Switch(ColorUtils=");
                sb.append(z);
                sb.append(", FlutterError=");
                sb.append(z2);
                sb.append(")");
                String string = sb.toString();
                int i2 = ColorUtilsCompanion + 11;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 96 / 0;
                }
                return string;
            }

            public final boolean IsEnabledMessage() {
                boolean z;
                int i = 2 % 2;
                int i2 = ColorUtils;
                int i3 = i2 + 65;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    z = this.ColorUtils;
                    int i4 = 29 / 0;
                } else {
                    z = this.ColorUtils;
                }
                int i5 = i2 + 65;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return z;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 99;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                int iM = UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
                return i3 == 0 ? (iM % 82) % UByte$$ExternalSyntheticBackport0.m(this.FlutterError) : (iM * 31) + UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
            }

            public final boolean ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion;
                int i3 = i2 + 101;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                boolean z = this.FlutterError;
                int i4 = i2 + 111;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return z;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 33;
                int i3 = i2 % 128;
                ColorUtils = i3;
                if (i2 % 2 == 0) {
                    throw null;
                }
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof Switch)) {
                    return false;
                }
                Switch r7 = (Switch) p0;
                if (this.ColorUtils == r7.ColorUtils) {
                    if (this.FlutterError == r7.FlutterError) {
                        return true;
                    }
                    int i4 = i3 + 89;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return false;
                }
                int i6 = i3 + 19;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                int i8 = i3 + 7;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                return false;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public Switch() {
                boolean z = false;
                this(z, z, 3, null);
            }
        }

        private Type() {
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/soma/actionrow/SomaXpActionRowView$Type$Text;", "Lbr/com/xpinc/mobile/soma/actionrow/SomaXpActionRowView$Type;", "", "p0", "", "p1", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "FlutterError", "Ljava/lang/String;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Text extends Type {
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;
            private final Integer ColorUtils;
            private final String FlutterError;

            private Text(Integer num, String str) {
                super(null);
                this.ColorUtils = num;
                this.FlutterError = str;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ Text(Integer num, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                if ((i & 1) != 0) {
                    int i2 = ColorUtilsCompanion + 121;
                    IsEnabledMessageCompanion = i2 % 128;
                    if (i2 % 2 == 0) {
                        int i3 = 2 / 5;
                    } else {
                        int i4 = 2 % 2;
                    }
                    num = null;
                }
                if ((i & 2) != 0) {
                    int i5 = IsEnabledMessageCompanion + 125;
                    int i6 = i5 % 128;
                    ColorUtilsCompanion = i6;
                    int i7 = i5 % 2;
                    int i8 = i6 + 61;
                    IsEnabledMessageCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    int i10 = 2 % 2;
                    str = null;
                }
                this(num, str);
            }

            public final String toString() {
                int i = 2 % 2;
                Integer num = this.ColorUtils;
                String str = this.FlutterError;
                StringBuilder sb = new StringBuilder("Text(ColorUtils=");
                sb.append(num);
                sb.append(", FlutterError=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessageCompanion + 7;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 99 / 0;
                }
                return string;
            }

            public final int hashCode() {
                int iHashCode;
                int i = 2 % 2;
                Integer num = this.ColorUtils;
                int iHashCode2 = 0;
                if (num == null) {
                    iHashCode = 0;
                } else {
                    iHashCode = num.hashCode();
                    int i2 = IsEnabledMessageCompanion + 37;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                }
                String str = this.FlutterError;
                if (str != null) {
                    int i4 = ColorUtilsCompanion + 83;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    iHashCode2 = str.hashCode();
                }
                return (iHashCode * 31) + iHashCode2;
            }

            public final Integer ColorUtils() {
                Integer num;
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion;
                int i3 = i2 + 3;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    num = this.ColorUtils;
                    int i4 = 9 / 0;
                } else {
                    num = this.ColorUtils;
                }
                int i5 = i2 + 77;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return num;
            }

            public final String IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 55;
                int i3 = i2 % 128;
                IsEnabledMessageCompanion = i3;
                int i4 = i2 % 2;
                String str = this.FlutterError;
                int i5 = i3 + 83;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return str;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof Text)) {
                    int i2 = ColorUtilsCompanion + 19;
                    IsEnabledMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    return false;
                }
                Text text = (Text) p0;
                if (!Intrinsics.areEqual(this.ColorUtils, text.ColorUtils)) {
                    return false;
                }
                if (Intrinsics.areEqual(this.FlutterError, text.FlutterError)) {
                    return true;
                }
                int i4 = IsEnabledMessageCompanion + 15;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }

            public Text() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/actionrow/SomaXpActionRowView$Type$None;", "Lbr/com/xpinc/mobile/soma/actionrow/SomaXpActionRowView$Type;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class None extends Type {
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;
            public static final None INSTANCE = new None();

            private None() {
                super(null);
            }

            static {
                int i = ColorUtils + 111;
                ColorUtilsCompanion = i % 128;
                if (i % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        public /* synthetic */ Type(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/mobile/soma/actionrow/SomaXpActionRowView$Action;", "", "<init>", "()V", "Switch", "Text", "Lbr/com/xpinc/mobile/soma/actionrow/SomaXpActionRowView$Action$Switch;", "Lbr/com/xpinc/mobile/soma/actionrow/SomaXpActionRowView$Action$Text;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class Action {

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/soma/actionrow/SomaXpActionRowView$Action$Switch;", "Lbr/com/xpinc/mobile/soma/actionrow/SomaXpActionRowView$Action;", "", "p0", "<init>", "(Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Z", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Switch extends Action {
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            private final boolean IsEnabledMessage;

            public Switch(boolean z) {
                super(null);
                this.IsEnabledMessage = z;
            }

            public final String toString() {
                int i = 2 % 2;
                boolean z = this.IsEnabledMessage;
                StringBuilder sb = new StringBuilder("Switch(IsEnabledMessage=");
                sb.append(z);
                sb.append(")");
                String string = sb.toString();
                int i2 = ColorUtils + 71;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    return string;
                }
                throw null;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = FlutterError + 75;
                ColorUtils = i2 % 128;
                Object obj = null;
                if (i2 % 2 != 0) {
                    UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
                    obj.hashCode();
                    throw null;
                }
                int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
                int i3 = ColorUtils + 125;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    return iM;
                }
                throw null;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                if (this == p0) {
                    int i2 = ColorUtils + 109;
                    FlutterError = i2 % 128;
                    int i3 = i2 % 2;
                    return true;
                }
                if (!(p0 instanceof Switch)) {
                    int i4 = ColorUtils + 119;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    return false;
                }
                if (this.IsEnabledMessage == ((Switch) p0).IsEnabledMessage) {
                    int i6 = FlutterError + 107;
                    ColorUtils = i6 % 128;
                    if (i6 % 2 != 0) {
                        int i7 = 57 / 0;
                    }
                    return true;
                }
                int i8 = ColorUtils + 29;
                FlutterError = i8 % 128;
                if (i8 % 2 != 0) {
                    return false;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        private Action() {
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/actionrow/SomaXpActionRowView$Action$Text;", "Lbr/com/xpinc/mobile/soma/actionrow/SomaXpActionRowView$Action;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Text extends Action {
            private static int ColorUtils = 0;
            public static final Text INSTANCE = new Text();
            private static int IsEnabledMessage = 1;

            private Text() {
                super(null);
            }

            static {
                int i = IsEnabledMessage + 59;
                ColorUtils = i % 128;
                int i2 = i % 2;
            }
        }

        public /* synthetic */ Action(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/actionrow/SomaXpActionRowView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SomaXpActionRowView somaXpActionRowView = (SomaXpActionRowView) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(somaXpActionRowView);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 23;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public final void setOnItemClickListItem(Function1<? super Action, Unit> function1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        this.onItemClickListItem = function1;
        int i4 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final int getValueColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.valueColor;
        int i6 = i3 + 19;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 13;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.value;
        int i4 = i2 + 73;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final Type getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Type type = this.type;
        int i5 = i3 + 125;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 33 / 0;
        }
        return type;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 117;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.subtitle;
        int i5 = i2 + 111;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Function1<Action, Unit> getOnItemClickListItem() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.onItemClickListItem;
        }
        throw null;
    }

    public final float getLabelSizeFloat() {
        float f;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            f = this.labelSizeFloat;
            int i4 = 32 / 0;
        } else {
            f = this.labelSizeFloat;
        }
        int i5 = i3 + 79;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final int getLabelSize() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.labelSize;
        int i6 = i3 + 83;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 3;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.label;
        int i4 = i2 + 41;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 94 / 0;
        }
        return str;
    }

    public final Drawable getImageDrawable() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Drawable drawable = this.imageDrawable;
        int i4 = i3 + 69;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return drawable;
    }

    public final int getImage() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 123;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 != 0) {
            i = this.image;
            int i5 = 53 / 0;
        } else {
            i = this.image;
        }
        int i6 = i4 + 111;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 17 / 0;
        }
        return i;
    }

    public final String getIconText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.iconText;
        }
        throw null;
    }

    public final boolean getHasAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.hasAction;
        }
        throw null;
    }

    public final int getBadgeNotificationNumber() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.badgeNotificationNumber;
        int i5 = i3 + 51;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    private static final void IsEnabledMessage(SomaXpActionRowView somaXpActionRowView) {
        IsEnabledMessage(883227847, new Object[]{somaXpActionRowView}, SingleDoOnDispose.ColorUtils(), -883227846, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils());
    }

    private static /* synthetic */ void ColorUtilsCompanion(SomaXpActionRowView somaXpActionRowView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessage(883227847, new Object[]{somaXpActionRowView}, SingleDoOnDispose.ColorUtils(), -883227846, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils());
                Callback.onClick_exit();
                int i4 = 38 / 0;
            } else {
                IsEnabledMessage(883227847, new Object[]{somaXpActionRowView}, SingleDoOnDispose.ColorUtils(), -883227846, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils());
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpActionRowView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpActionRowView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpActionRowView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = FlutterError + 73;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(SomaXpActionRowView somaXpActionRowView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(somaXpActionRowView, view);
        int i4 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(SomaXpActionRowView somaXpActionRowView, boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(somaXpActionRowView, z);
        int i4 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtils(SomaXpActionRowView somaXpActionRowView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(-868520774, new Object[]{somaXpActionRowView, view}, SingleDoOnDispose.ColorUtils(), 868520774, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils());
        int i4 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(Action action) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(action);
        }
        ColorUtilsCompanion(action);
        throw null;
    }
}

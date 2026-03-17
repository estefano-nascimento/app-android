package br.com.xpinc.mobile.soma.circularprogress;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0016\u0018\u0000 g2\u00020\u0001:\u0002ghB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001c\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010!\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00102\b\b\u0002\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u000e\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010%R\u0014\u0010\u0012\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\f\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)R\u0014\u0010-\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010)R\u0016\u0010/\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010.R\u0016\u00102\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00108\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00105R\u0016\u0010,\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00101R\u0016\u00109\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010.R\u0016\u0010*\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010.R\u0016\u0010(\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u00101R\u0016\u0010$\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010.R\u0016\u00104\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010.R\u0016\u0010:\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010.R\u0016\u00107\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010.R\u0016\u0010&\u001a\u00020\u00108\u0002@BX\u0082\f¢\u0006\u0006\n\u0004\b;\u00101R*\u0010=\u001a\u00020\u00102\u0006\u0010<\u001a\u00020\u00108\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b=\u00101\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR*\u0010B\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010.\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR*\u0010G\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bG\u0010.\u001a\u0004\bH\u0010D\"\u0004\bI\u0010FR*\u0010J\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bJ\u0010.\u001a\u0004\bK\u0010D\"\u0004\bL\u0010FR*\u0010N\u001a\u00020M2\u0006\u0010<\u001a\u00020M8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR*\u0010\u001e\u001a\u00020\u00102\u0006\u0010<\u001a\u00020\u00108\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u00101\u001a\u0004\bT\u0010?\"\u0004\bU\u0010AR*\u0010V\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bV\u0010.\u001a\u0004\bW\u0010D\"\u0004\bX\u0010FR*\u0010Y\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bY\u0010.\u001a\u0004\bZ\u0010D\"\u0004\b[\u0010FR*\u0010\\\u001a\u0002032\u0006\u0010<\u001a\u0002038\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\\\u00105\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R*\u0010a\u001a\u0002032\u0006\u0010<\u001a\u0002038\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\ba\u00105\u001a\u0004\bb\u0010^\"\u0004\bc\u0010`R*\u0010d\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bd\u0010.\u001a\u0004\be\u0010D\"\u0004\bf\u0010F"}, d2 = {"Lbr/com/xpinc/mobile/soma/circularprogress/SomaCircularProgressView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "p0", "Landroid/graphics/Paint$Cap;", "FlutterError", "(I)Landroid/graphics/Paint$Cap;", "ColorUtilsCompanion", "(I)I", "", "p1", "IsEnabledMessage", "", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "onDraw", "(Landroid/graphics/Canvas;)V", "", "Landroid/graphics/Paint;", "p2", "IsEnabledMessageCompanion", "(Landroid/graphics/Canvas;Ljava/lang/String;Landroid/graphics/Paint;)V", "progress", "", "duration", "setProgressWithAnimation", "(FJ)V", "Landroid/graphics/RectF;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroid/graphics/RectF;", "CoroutineDebuggingKt", "ColorUtils", "WakelockPlusApiCompanioncodec2", "Landroid/graphics/Paint;", "ArtificialStackFrames", "ICustomTabsCallbackStub", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanion", "I", "Messages_gKt", "_BOUNDARY", CoreConstants.Wrapper.Type.FLUTTER, "ToggleMessageCompanion", "", "ICustomTabsCallbackDefault", "Z", "ToggleMessage", "_CREATION", "WakelockPlusApi", "WakelockPlusApiCodec", "ICustomTabsCallback", "ICustomTabsService", "value", "cpvTextSize", "getCpvTextSize", "()F", "setCpvTextSize", "(F)V", "cpvTextColor", "getCpvTextColor", "()I", "setCpvTextColor", "(I)V", "cpvProgressColor", "getCpvProgressColor", "setCpvProgressColor", "cpvBackgroundProgressColor", "getCpvBackgroundProgressColor", "setCpvBackgroundProgressColor", "Lbr/com/xpinc/mobile/soma/circularprogress/SomaCircularProgressView$ProgressCapType;", "progressCapType", "Lbr/com/xpinc/mobile/soma/circularprogress/SomaCircularProgressView$ProgressCapType;", "getProgressCapType", "()Lbr/com/xpinc/mobile/soma/circularprogress/SomaCircularProgressView$ProgressCapType;", "setProgressCapType", "(Lbr/com/xpinc/mobile/soma/circularprogress/SomaCircularProgressView$ProgressCapType;)V", "getProgress", "setProgress", "cpvMin", "getCpvMin", "setCpvMin", "cpvMax", "getCpvMax", "setCpvMax", "showShadow", "getShowShadow", "()Z", "setShowShadow", "(Z)V", "showText", "getShowText", "setShowText", "startAngle", "getStartAngle", "setStartAngle", "Companion", "ProgressCapType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class SomaCircularProgressView extends View {
    private static int ICustomTabsCallbackStubProxy = 1;
    private static int ICustomTabsCallback_Parcel = 0;
    private static int ICustomTabsServiceDefault = 0;
    private static int ICustomTabsService_Parcel = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Paint FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int ArtificialStackFrames;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final RectF ColorUtils;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private int _CREATION;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private boolean ToggleMessage;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private final Paint IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private float CoroutineDebuggingKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private int ICustomTabsCallback;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private int WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private float WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private float WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final RectF ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final Paint WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Paint IsEnabledMessage;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private float ToggleMessageCompanion;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private boolean WakelockPlusApi;
    private int cpvBackgroundProgressColor;
    private int cpvMax;
    private int cpvMin;
    private int cpvProgressColor;
    private int cpvTextColor;
    private float cpvTextSize;
    private float progress;
    private ProgressCapType progressCapType;
    private boolean showShadow;
    private boolean showText;
    private int startAngle;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int ColorUtilsCompanion = R.dimen.IsEnabledMessageCompanion;
    private static final int FlutterError = ProgressCapType.IsEnabledMessageCompanion.IsEnabledMessage();
    private static final int IsEnabledMessageCompanion = R.dimen.FlutterError;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaCircularProgressView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ICustomTabsService_Parcel + 49;
            int i4 = i3 % 128;
            ICustomTabsCallback_Parcel = i4;
            if (i3 % 2 != 0) {
                throw null;
            }
            int i5 = i4 + 79;
            ICustomTabsService_Parcel = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i7 = ICustomTabsService_Parcel + 81;
            ICustomTabsCallback_Parcel = i7 % 128;
            int i8 = i7 % 2;
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaCircularProgressView(Context context, AttributeSet attributeSet, int i) {
        int resourceId;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = new RectF();
        this.ColorUtils = new RectF();
        Paint paint = new Paint(1);
        this.IsEnabledMessage = paint;
        Paint paint2 = new Paint(1);
        this.FlutterError = paint2;
        Paint paint3 = new Paint(1);
        this.IsEnabledMessageCompanion = paint3;
        Paint paint4 = new Paint(1);
        this.WakelockPlusApiCompanion = paint4;
        int i2 = FlutterError;
        this.Messages_gKt = i2;
        int i3 = ColorUtilsCompanion;
        this.ToggleMessageCompanion = ExtentionsKt.ColorUtilsCompanion(context, i3);
        int i4 = IsEnabledMessageCompanion;
        this.WakelockPlusApiCompanioncodec2 = ExtentionsKt.ColorUtilsCompanion(context, i4);
        this.ICustomTabsCallback = 100;
        this.CoroutineDebuggingKt = ExtentionsKt.ColorUtilsCompanion(context, i3);
        this.cpvTextSize = ExtentionsKt.ColorUtilsCompanion(context, i4);
        this.progressCapType = ProgressCapType.IsEnabledMessageCompanion;
        this.cpvMax = 100;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IResultReceiver2StubProxy, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        try {
            this.ToggleMessageCompanion = typedArrayObtainStyledAttributes.getDimension(R.styleable.ActivityViewModelLazyKtviewModelsfactoryPromise1, ExtentionsKt.ColorUtilsCompanion(context, i3));
            this.ToggleMessage = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ActivityViewModelLazyKtviewModelsfactoryPromise2, false);
            this.WakelockPlusApi = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ActivityViewModelLazyKtviewModels3, false);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = ExtentionsKt.IsEnabledMessageCompanion(context, attributeSet);
            this.WakelockPlusApiCodec = typedArrayObtainStyledAttributes.getColor(R.styleable.ResultReceiverMyResultReceiver, 0);
            this.ArtificialStackFrames = typedArrayObtainStyledAttributes.getColor(R.styleable.IResultReceiver2_Parcel, 0);
            this.WakelockPlusApiCompanioncodec2 = typedArrayObtainStyledAttributes.getDimension(R.styleable.ActivityViewModelLazyKt, ExtentionsKt.ColorUtilsCompanion(context, i4));
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = typedArrayObtainStyledAttributes.getColor(R.styleable.ResultReceiver1, 0);
            this.ICustomTabsCallbackDefault = typedArrayObtainStyledAttributes.getInt(R.styleable.ResultReceiver, 0);
            this.ICustomTabsCallback = typedArrayObtainStyledAttributes.getInt(R.styleable.IResultReceiver2Stub, 100);
            this._CREATION = ColorUtilsCompanion(typedArrayObtainStyledAttributes.getInt(R.styleable.ActivityViewModelLazyKtviewModels4, 0));
            this.Messages_gKt = typedArrayObtainStyledAttributes.getInt(R.styleable.ActivityViewModelLazyKtviewModels1, i2);
            Typeface typeface = null;
            if (!isInEditMode() && (resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ResultReceiverMyRunnable, -1)) != -1) {
                typeface = (Typeface) ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{context, Integer.valueOf(resourceId)}, DigestSignatureSpi.SHA512_256.ColorUtils(), -1311098450, DigestSignatureSpi.SHA512_256.ColorUtils(), 1311098450, DigestSignatureSpi.SHA512_256.ColorUtils());
                int i5 = ICustomTabsService_Parcel + 125;
                ICustomTabsCallback_Parcel = i5 % 128;
                int i6 = i5 % 2;
                int i7 = 2 % 2;
            }
            typedArrayObtainStyledAttributes.recycle();
            Paint.Cap capFlutterError = FlutterError(this.Messages_gKt);
            paint.setColor(this.ArtificialStackFrames);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(this.ToggleMessageCompanion);
            paint.setStrokeCap(capFlutterError);
            paint2.setColor(this.WakelockPlusApiCodec);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(this.ToggleMessageCompanion);
            paint2.setStrokeCap(capFlutterError);
            paint4.setColor(IsEnabledMessage(this.WakelockPlusApiCodec));
            paint4.setStyle(Paint.Style.STROKE);
            paint4.setStrokeWidth(this.ToggleMessageCompanion);
            paint4.setStrokeCap(capFlutterError);
            if (!isInEditMode() && typeface != null) {
                int i8 = ICustomTabsCallback_Parcel + 93;
                ICustomTabsService_Parcel = i8 % 128;
                int i9 = i8 % 2;
                paint3.setTypeface(typeface);
            }
            paint3.setColor(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            paint3.setStyle(Paint.Style.FILL);
            paint3.setTextSize(this.WakelockPlusApiCompanioncodec2);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void setCpvTextSize(float f) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 65;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        this.cpvTextSize = f;
        this.WakelockPlusApiCompanioncodec2 = f;
        if (!isInEditMode()) {
            int i4 = ICustomTabsCallback_Parcel + 19;
            ICustomTabsService_Parcel = i4 % 128;
            int i5 = i4 % 2;
            this.IsEnabledMessageCompanion.setTextSize(f);
        }
        invalidate();
    }

    public final void setCpvTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsService_Parcel + 7;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        this.cpvTextColor = i;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i;
        this.IsEnabledMessageCompanion.setColor(i);
        invalidate();
        int i5 = ICustomTabsCallback_Parcel + 67;
        ICustomTabsService_Parcel = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setCpvProgressColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsService_Parcel + 85;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        this.cpvProgressColor = i;
        this.WakelockPlusApiCodec = i;
        this.FlutterError.setColor(i);
        invalidate();
        int i5 = ICustomTabsService_Parcel + 67;
        ICustomTabsCallback_Parcel = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setCpvBackgroundProgressColor(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsService_Parcel + 117;
        ICustomTabsCallback_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            this.cpvBackgroundProgressColor = i;
            this.ArtificialStackFrames = i;
            this.WakelockPlusApiCompanion.setColor(i);
            invalidate();
            int i4 = 33 / 0;
        } else {
            this.cpvBackgroundProgressColor = i;
            this.ArtificialStackFrames = i;
            this.WakelockPlusApiCompanion.setColor(i);
            invalidate();
        }
        int i5 = ICustomTabsService_Parcel + 111;
        ICustomTabsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setProgressCapType(ProgressCapType progressCapType) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 9;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(progressCapType, "");
            this.progressCapType = progressCapType;
            Paint.Cap capFlutterError = FlutterError(progressCapType.IsEnabledMessage());
            this.IsEnabledMessage.setStrokeCap(capFlutterError);
            this.FlutterError.setStrokeCap(capFlutterError);
            this.WakelockPlusApiCompanion.setStrokeCap(capFlutterError);
            invalidate();
            return;
        }
        Intrinsics.checkNotNullParameter(progressCapType, "");
        this.progressCapType = progressCapType;
        Paint.Cap capFlutterError2 = FlutterError(progressCapType.IsEnabledMessage());
        this.IsEnabledMessage.setStrokeCap(capFlutterError2);
        this.FlutterError.setStrokeCap(capFlutterError2);
        this.WakelockPlusApiCompanion.setStrokeCap(capFlutterError2);
        invalidate();
        throw null;
    }

    public final void setProgress(float f) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 61;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        this.progress = f;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = f;
        invalidate();
        int i4 = ICustomTabsCallback_Parcel + 77;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setCpvMin(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback_Parcel + 87;
        ICustomTabsService_Parcel = i3 % 128;
        int i4 = i3 % 2;
        this.cpvMin = i;
        this.ICustomTabsCallbackDefault = i;
        invalidate();
        int i5 = ICustomTabsCallback_Parcel + 17;
        ICustomTabsService_Parcel = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setCpvMax(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback_Parcel + 67;
        ICustomTabsService_Parcel = i3 % 128;
        int i4 = i3 % 2;
        this.cpvMax = i;
        this.ICustomTabsCallback = i;
        invalidate();
        int i5 = ICustomTabsCallback_Parcel + 53;
        ICustomTabsService_Parcel = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setShowShadow(boolean z) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 89;
        ICustomTabsService_Parcel = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.showShadow = z;
            this.ToggleMessage = z;
            invalidate();
            obj.hashCode();
            throw null;
        }
        this.showShadow = z;
        this.ToggleMessage = z;
        invalidate();
        int i3 = ICustomTabsService_Parcel + 41;
        ICustomTabsCallback_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setShowText(boolean z) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 115;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        this.showText = z;
        this.WakelockPlusApi = z;
        invalidate();
        int i4 = ICustomTabsService_Parcel + 87;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void setStartAngle(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback_Parcel + 103;
        ICustomTabsService_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            this.startAngle = ColorUtilsCompanion(i);
            this._CREATION = ColorUtilsCompanion(i);
            invalidate();
        } else {
            this.startAngle = ColorUtilsCompanion(i);
            this._CREATION = ColorUtilsCompanion(i);
            invalidate();
            throw null;
        }
    }

    private static Paint.Cap FlutterError(int p0) {
        Paint.Cap cap;
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel;
        int i3 = i2 + 87;
        ICustomTabsService_Parcel = i3 % 128;
        int i4 = i3 % 2;
        if (p0 != 0) {
            int i5 = i2 + 59;
            int i6 = i5 % 128;
            ICustomTabsService_Parcel = i6;
            if (i5 % 2 != 0 ? p0 == 1 : p0 == 0) {
                cap = Paint.Cap.ROUND;
            } else {
                int i7 = i6 + 119;
                ICustomTabsCallback_Parcel = i7 % 128;
                int i8 = i7 % 2;
                cap = Paint.Cap.SQUARE;
            }
        } else {
            cap = Paint.Cap.BUTT;
        }
        int i9 = ICustomTabsService_Parcel + 63;
        ICustomTabsCallback_Parcel = i9 % 128;
        if (i9 % 2 == 0) {
            return cap;
        }
        throw null;
    }

    private static int ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel;
        int i3 = i2 + 109;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        int i5 = ((p0 * SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS) / 100) - 90;
        int i6 = i2 + 87;
        ICustomTabsCallback_Parcel = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    private static int IsEnabledMessage(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsService_Parcel + 47;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        int iArgb = Color.argb(MathKt.roundToInt(Color.alpha(i) * 0.3f), Color.red(i), Color.green(i), Color.blue(i));
        int i5 = ICustomTabsService_Parcel + 113;
        ICustomTabsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return iArgb;
    }

    @Override // android.view.View
    protected void onMeasure(int p0, int p1) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 19;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        int iMin = Math.min(View.getDefaultSize(getSuggestedMinimumWidth(), p0), View.getDefaultSize(getSuggestedMinimumHeight(), p1));
        setMeasuredDimension(iMin, iMin);
        RectF rectF = this.ColorUtils;
        float f = this.ToggleMessageCompanion / 2.0f;
        float f2 = 0.0f + f;
        float f3 = iMin - f;
        rectF.set(f2, f2, f3, f3);
        this.ColorUtilsCompanion.set(this.ColorUtils.left + this.ToggleMessageCompanion, this.ColorUtils.top + this.ToggleMessageCompanion, this.ColorUtils.right - this.ToggleMessageCompanion, this.ColorUtils.bottom - this.ToggleMessageCompanion);
        int i4 = ICustomTabsCallback_Parcel + 73;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.view.View
    protected void onDraw(Canvas p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 63;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onDraw(p0);
        p0.drawOval(this.ColorUtilsCompanion, this.IsEnabledMessage);
        float f = (this.WakelockPlusApiCompanionExternalSyntheticLambda1 * 360.0f) / this.ICustomTabsCallback;
        p0.drawArc(this.ColorUtilsCompanion, this._CREATION, f, false, this.FlutterError);
        if (this.ToggleMessage) {
            p0.drawArc(this.ColorUtils, this._CREATION, f, false, this.WakelockPlusApiCompanion);
            int i4 = ICustomTabsCallback_Parcel + 123;
            ICustomTabsService_Parcel = i4 % 128;
            int i5 = i4 % 2;
        }
        if (this.WakelockPlusApi) {
            IsEnabledMessageCompanion(p0, String.valueOf(this.WakelockPlusApiCompanionExternalSyntheticLambda1), this.IsEnabledMessageCompanion);
        }
    }

    private void IsEnabledMessageCompanion(Canvas p0, String p1, Paint p2) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 77;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        String strIsEnabledMessage = ExtentionsKt.IsEnabledMessage(p1);
        p0.drawText(strIsEnabledMessage, (getWidth() / 2.0f) - (p2.measureText(strIsEnabledMessage) / 2.0f), (getHeight() / 2.0f) - ((p2.descent() + p2.ascent()) / 2.0f), p2);
        int i4 = ICustomTabsCallback_Parcel + 113;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void setProgressWithAnimation$default(SomaCircularProgressView somaCircularProgressView, float f, long j, int i, Object obj) {
        int i2 = 2 % 2;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setProgressWithAnimation");
        }
        int i3 = ICustomTabsCallback_Parcel + 59;
        int i4 = i3 % 128;
        ICustomTabsService_Parcel = i4;
        int i5 = i3 % 2;
        if ((i & 2) != 0) {
            int i6 = i4 + 17;
            ICustomTabsCallback_Parcel = i6 % 128;
            int i7 = i6 % 2;
            j = 1500;
        }
        somaCircularProgressView.setProgressWithAnimation(f, j);
    }

    public void setProgressWithAnimation(float progress, long duration) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 99;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "progress", progress);
        objectAnimatorOfFloat.setDuration(duration);
        objectAnimatorOfFloat.start();
        int i4 = ICustomTabsService_Parcel + 29;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\t\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/soma/circularprogress/SomaCircularProgressView$Companion;", "", "<init>", "()V", "", "ColorUtilsCompanion", "I", "ColorUtils", "FlutterError", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ICustomTabsServiceDefault + 1;
        ICustomTabsCallbackStubProxy = i % 128;
        int i2 = i % 2;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lbr/com/xpinc/mobile/soma/circularprogress/SomaCircularProgressView$ProgressCapType;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "WakelockPlusApi", "I", "IsEnabledMessage", "()I", "ColorUtilsCompanion", "ColorUtils", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ProgressCapType {
        private static final /* synthetic */ EnumEntries FlutterError;
        private static final /* synthetic */ ProgressCapType[] IsEnabledMessage;
        private static int Messages_gKt = 1;
        private static int ToggleMessage = 1;
        private static int ToggleMessageCompanion;
        private static int WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        private final int IsEnabledMessage;
        public static final ProgressCapType ColorUtilsCompanion = new ProgressCapType("BUTT", 0, 0);
        public static final ProgressCapType ColorUtils = new ProgressCapType("ROUND", 1, 1);
        public static final ProgressCapType IsEnabledMessageCompanion = new ProgressCapType("SQUARE", 2, 2);

        private ProgressCapType(String str, int i, int i2) {
            this.IsEnabledMessage = i2;
        }

        static {
            ProgressCapType[] progressCapTypeArrColorUtilsCompanion = ColorUtilsCompanion();
            IsEnabledMessage = progressCapTypeArrColorUtilsCompanion;
            FlutterError = EnumEntriesKt.enumEntries(progressCapTypeArrColorUtilsCompanion);
            int i = ToggleMessageCompanion + 71;
            ToggleMessage = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }

        public static ProgressCapType valueOf(String str) {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 99;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            ProgressCapType progressCapType = (ProgressCapType) Enum.valueOf(ProgressCapType.class, str);
            int i4 = Messages_gKt + 37;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            return progressCapType;
        }

        public static ProgressCapType[] values() {
            int i = 2 % 2;
            int i2 = Messages_gKt + 7;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            ProgressCapType[] progressCapTypeArr = (ProgressCapType[]) IsEnabledMessage.clone();
            int i3 = WakelockPlusApiCompanion + 49;
            Messages_gKt = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 15 / 0;
            }
            return progressCapTypeArr;
        }

        public final int IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 27;
            Messages_gKt = i2 % 128;
            if (i2 % 2 != 0) {
                return this.IsEnabledMessage;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static final /* synthetic */ ProgressCapType[] ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = Messages_gKt;
            int i3 = i2 + 5;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            ProgressCapType[] progressCapTypeArr = {ColorUtilsCompanion, ColorUtils, IsEnabledMessageCompanion};
            int i5 = i2 + 35;
            WakelockPlusApiCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 89 / 0;
            }
            return progressCapTypeArr;
        }
    }

    public final int getStartAngle() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 125;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.startAngle;
        if (i3 != 0) {
            int i5 = 49 / 0;
        }
        return i4;
    }

    public final boolean getShowText() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 61;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return this.showText;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getShowShadow() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel;
        int i3 = i2 + 23;
        ICustomTabsService_Parcel = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.showShadow;
        int i5 = i2 + 15;
        ICustomTabsService_Parcel = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ProgressCapType getProgressCapType() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 95;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ProgressCapType progressCapType = this.progressCapType;
        if (i3 != 0) {
            int i4 = 59 / 0;
        }
        return progressCapType;
    }

    public final float getProgress() {
        float f;
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 119;
        int i3 = i2 % 128;
        ICustomTabsCallback_Parcel = i3;
        if (i2 % 2 != 0) {
            f = this.progress;
            int i4 = 88 / 0;
        } else {
            f = this.progress;
        }
        int i5 = i3 + 99;
        ICustomTabsService_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final float getCpvTextSize() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel;
        int i3 = i2 + 105;
        ICustomTabsService_Parcel = i3 % 128;
        int i4 = i3 % 2;
        float f = this.cpvTextSize;
        int i5 = i2 + 57;
        ICustomTabsService_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final int getCpvTextColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel;
        int i3 = i2 + 43;
        ICustomTabsCallback_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this.cpvTextColor;
        int i5 = i2 + 3;
        ICustomTabsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int getCpvProgressColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 29;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            return this.cpvProgressColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getCpvMin() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 49;
        int i3 = i2 % 128;
        ICustomTabsService_Parcel = i3;
        int i4 = i2 % 2;
        int i5 = this.cpvMin;
        int i6 = i3 + 27;
        ICustomTabsCallback_Parcel = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final int getCpvMax() {
        int i;
        int i2 = 2 % 2;
        int i3 = ICustomTabsService_Parcel + 9;
        int i4 = i3 % 128;
        ICustomTabsCallback_Parcel = i4;
        if (i3 % 2 != 0) {
            i = this.cpvMax;
            int i5 = 91 / 0;
        } else {
            i = this.cpvMax;
        }
        int i6 = i4 + 97;
        ICustomTabsService_Parcel = i6 % 128;
        if (i6 % 2 != 0) {
            return i;
        }
        throw null;
    }

    public final int getCpvBackgroundProgressColor() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 59;
        int i3 = i2 % 128;
        ICustomTabsService_Parcel = i3;
        int i4 = i2 % 2;
        int i5 = this.cpvBackgroundProgressColor;
        int i6 = i3 + 47;
        ICustomTabsCallback_Parcel = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCircularProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCircularProgressView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}

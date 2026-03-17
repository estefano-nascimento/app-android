package com.xpinc.soma.avatar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.xpinc.soma.avatar.SomaAvatarCircleVO;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 .2\u00020\u0001:\u0001.B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R.\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0015\u0010\u001d\u001a\u00020\u001a8CX\u0083\u0084\u0002¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0015\u0010\u001f\u001a\u00020\u001a8CX\u0083\u0084\u0002¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0015\u0010!\u001a\u00020\u001a8CX\u0083\u0084\u0002¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0016\u0010$\u001a\u00020\"8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010#R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b!\u0010%R\u0018\u0010\u001e\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010'R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010(\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b,\u0010+R\u0016\u0010,\u001a\u00020\u00068\u0002@CX\u0083\f¢\u0006\u0006\n\u0004\b$\u0010+R\u0016\u0010-\u001a\u00020\u00068\u0002@CX\u0083\f¢\u0006\u0006\n\u0004\b\u001f\u0010+"}, d2 = {"Lcom/xpinc/soma/avatar/SomaAvatarCircle;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/graphics/Canvas;", "", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Bitmap;", "IsEnabledMessage", "(Landroid/graphics/Bitmap;)V", "Lcom/xpinc/soma/avatar/SomaAvatarCircleVO;", "value", "avatarCircleVO", "Lcom/xpinc/soma/avatar/SomaAvatarCircleVO;", "getAvatarCircleVO", "()Lcom/xpinc/soma/avatar/SomaAvatarCircleVO;", "setAvatarCircleVO", "(Lcom/xpinc/soma/avatar/SomaAvatarCircleVO;)V", "Landroid/graphics/Paint;", "WakelockPlusApi", "Lkotlin/Lazy;", "ColorUtilsCompanion", "ToggleMessageCompanion", "IsEnabledMessageCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ColorUtils", "", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "Ljava/lang/Integer;", "", "Ljava/lang/String;", "Messages_gKt", "Ljava/lang/Float;", "WakelockPlusApiCompanion", "I", "ToggleMessage", "ArtificialStackFrames", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaAvatarCircle extends AppCompatImageView {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Integer IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private String ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private float FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int ArtificialStackFrames;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private Float WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final int Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;
    private final int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final Lazy ColorUtils;
    private SomaAvatarCircleVO avatarCircleVO;

    public /* synthetic */ SomaAvatarCircle(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessageCompanion : i, (i3 & 8) != 0 ? R.style.ColorUtilsCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaAvatarCircle(final Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.avatar.SomaAvatarCircle$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaAvatarCircle.FlutterError();
            }
        });
        this.IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.avatar.SomaAvatarCircle$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaAvatarCircle.IsEnabledMessage(this.ColorUtilsCompanion);
            }
        });
        this.ColorUtils = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.avatar.SomaAvatarCircle$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaAvatarCircle.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, context);
            }
        });
        int color = Color.parseColor(getResources().getString(R.color.ColorUtilsCompanion));
        this.WakelockPlusApiCompanion = color;
        int color2 = Color.parseColor(getResources().getString(R.color.ColorUtils));
        this.Messages_gKt = color2;
        this.ToggleMessage = color;
        this.ArtificialStackFrames = color2;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaMetadataCompatBuilder, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.FlutterError = typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaControllerCallbackStubProxy, 0.0f);
        this.WakelockPlusApi = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaControllerCallbackDefault, 0.0f));
        this.ToggleMessage = Color.parseColor(getResources().getString(typedArrayObtainStyledAttributes.getResourceId(R.styleable.RatingCompatStyle, R.color.ColorUtilsCompanion)));
        this.ArtificialStackFrames = Color.parseColor(getResources().getString(typedArrayObtainStyledAttributes.getResourceId(R.styleable.RatingCompatApi19Impl, R.color.ColorUtils)));
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.IMediaControllerCallbackStub);
        String str = string;
        this.ToggleMessageCompanion = (str == null || StringsKt.isBlank(str)) ^ true ? string : null;
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R.styleable.IMediaControllerCallback, 0));
        this.IsEnabledMessage = numValueOf.intValue() != 0 ? numValueOf : null;
        if (this.avatarCircleVO == null) {
            String str2 = this.ToggleMessageCompanion;
            if (str2 != null) {
                setAvatarCircleVO(new SomaAvatarCircleVO.ImageAcronym(str2, null, null, 6, null));
            }
            Integer num = this.IsEnabledMessage;
            if (num != null) {
                setAvatarCircleVO(new SomaAvatarCircleVO.ImageSource(num.intValue()));
            }
        }
        int i3 = (int) this.FlutterError;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i3, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "");
        setImageBitmap(bitmapCreateBitmap);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setAvatarCircleVO(SomaAvatarCircleVO somaAvatarCircleVO) {
        this.avatarCircleVO = somaAvatarCircleVO;
        if (somaAvatarCircleVO instanceof SomaAvatarCircleVO.ImageAcronym) {
            SomaAvatarCircleVO.ImageAcronym imageAcronym = (SomaAvatarCircleVO.ImageAcronym) somaAvatarCircleVO;
            Integer num = imageAcronym.IsEnabledMessageCompanion;
            if (num != null) {
                this.ArtificialStackFrames = Color.parseColor(getResources().getString(num.intValue()));
            }
            Integer num2 = imageAcronym.ColorUtilsCompanion;
            if (num2 != null) {
                this.ToggleMessage = Color.parseColor(getResources().getString(num2.intValue()));
            }
            this.ToggleMessageCompanion = imageAcronym.FlutterError;
        }
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    protected final void onDraw(Canvas p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        super.onDraw(p0);
        SomaAvatarCircleVO somaAvatarCircleVO = this.avatarCircleVO;
        if (somaAvatarCircleVO != null) {
            if (!(somaAvatarCircleVO instanceof SomaAvatarCircleVO.ImageAcronym)) {
                if (somaAvatarCircleVO instanceof SomaAvatarCircleVO.ImageDrawable) {
                    IsEnabledMessage(DrawableKt.ColorUtils(((SomaAvatarCircleVO.ImageDrawable) somaAvatarCircleVO).IsEnabledMessageCompanion, 0, 0, 7));
                    return;
                }
                if (somaAvatarCircleVO instanceof SomaAvatarCircleVO.ImageBitmap) {
                    IsEnabledMessage(((SomaAvatarCircleVO.ImageBitmap) somaAvatarCircleVO).ColorUtils);
                    return;
                } else {
                    if (!(somaAvatarCircleVO instanceof SomaAvatarCircleVO.ImageSource)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Drawable drawableColorUtilsCompanion = AppCompatResources.ColorUtilsCompanion(getContext(), ((SomaAvatarCircleVO.ImageSource) somaAvatarCircleVO).FlutterError);
                    if (drawableColorUtilsCompanion != null) {
                        IsEnabledMessage(DrawableKt.ColorUtils(drawableColorUtilsCompanion, 0, 0, 7));
                        return;
                    }
                    return;
                }
            }
            String str = ((SomaAvatarCircleVO.ImageAcronym) somaAvatarCircleVO).FlutterError;
            float f = this.FlutterError;
            float f2 = f / 2.0f;
            int i = (int) f;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "");
            p0.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, (Paint) this.IsEnabledMessageCompanion.getValue());
            p0.drawCircle(f2, f2, f2, (Paint) this.IsEnabledMessageCompanion.getValue());
            ((Paint) this.ColorUtils.getValue()).getTextBounds(str, 0, str.length(), new Rect());
            float fMeasureText = ((Paint) this.ColorUtils.getValue()).measureText(str) / 2.0f;
            p0.drawText(str, f2 - fMeasureText, f2 + ((((Paint) this.ColorUtils.getValue()).descent() - ((Paint) this.ColorUtils.getValue()).ascent()) / 4.0f), (Paint) this.ColorUtils.getValue());
            setImageBitmap(bitmapCreateBitmap);
        }
    }

    private final void IsEnabledMessage(Bitmap p0) {
        int width = p0.getWidth() <= p0.getHeight() ? 0 : (p0.getWidth() / 2) - (p0.getHeight() / 2);
        int height = p0.getHeight() <= p0.getWidth() ? 0 : (p0.getHeight() / 2) - (p0.getWidth() / 2);
        int height2 = p0.getHeight() < p0.getWidth() ? p0.getHeight() : p0.getWidth();
        float f = height2 / 2;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(p0, width, height, height2, height2);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "");
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(p0, width, height, height2, height2);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap2, "");
        Canvas canvas = new Canvas(bitmapCreateBitmap2);
        Rect rect = new Rect(0, 0, height2, height2);
        canvas.drawCircle(f, f, f, (Paint) this.ColorUtilsCompanion.getValue());
        canvas.drawBitmap(bitmapCreateBitmap, rect, rect, (Paint) this.ColorUtilsCompanion.getValue());
        int i = (int) this.FlutterError;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i;
            layoutParams.height = i;
        }
        setImageBitmap(bitmapCreateBitmap2);
    }

    public static /* synthetic */ Paint IsEnabledMessage(SomaAvatarCircle somaAvatarCircle) {
        Intrinsics.checkNotNullParameter(somaAvatarCircle, "");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(somaAvatarCircle.ArtificialStackFrames);
        return paint;
    }

    public static /* synthetic */ Paint IsEnabledMessageCompanion(SomaAvatarCircle somaAvatarCircle, Context context) {
        Intrinsics.checkNotNullParameter(somaAvatarCircle, "");
        Intrinsics.checkNotNullParameter(context, "");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setTextAlign(Paint.Align.LEFT);
        paint.setColor(somaAvatarCircle.ToggleMessage);
        Float f = somaAvatarCircle.WakelockPlusApi;
        if (f != null) {
            paint.setTextSize(f.floatValue());
        }
        paint.setTypeface(ResourcesCompat.ColorUtils(context, R.font.IsEnabledMessage));
        return paint;
    }

    public static /* synthetic */ Paint FlutterError() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
        return paint;
    }

    public final SomaAvatarCircleVO getAvatarCircleVO() {
        return this.avatarCircleVO;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAvatarCircle(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAvatarCircle(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAvatarCircle(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}

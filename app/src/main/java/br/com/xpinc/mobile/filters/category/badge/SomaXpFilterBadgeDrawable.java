package br.com.xpinc.mobile.filters.category.badge;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.widget.TextViewCompat;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.filters.R;
import br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u0000 .2\u00020\u0001:\u0001.B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010!R\u0016\u0010$\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001aR\u001b\u0010\u001b\u001a\u00020%8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010&\u001a\u0004\b\"\u0010'R\u001b\u0010\u001e\u001a\u00020%8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b \u0010&\u001a\u0004\b\u0019\u0010'R\u001b\u0010\u0017\u001a\u00020%8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010&\u001a\u0004\b \u0010'R\u001b\u0010#\u001a\u00020%8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b\u001c\u0010'R\u001b\u0010(\u001a\u00020%8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b\u0015\u0010'R$\u0010-\u001a\u00020*2\u0006\u0010\u0003\u001a\u00020*8\u0006@GX\u0087\u000e¢\u0006\f\n\u0004\b$\u0010+\"\u0004\b\u0015\u0010,"}, d2 = {"Lbr/com/xpinc/mobile/filters/category/badge/SomaXpFilterBadgeDrawable;", "Landroid/graphics/drawable/Drawable;", "Landroid/content/Context;", "p0", "", "p1", "p2", "<init>", "(Landroid/content/Context;II)V", "Landroid/graphics/Canvas;", "", "draw", "(Landroid/graphics/Canvas;)V", "setAlpha", "(I)V", "Landroid/graphics/ColorFilter;", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "getOpacity", "()I", "Landroid/graphics/Paint;", "ColorUtilsCompanion", "(Landroid/graphics/Paint;II)V", "WakelockPlusApiCompanion", "Landroid/content/Context;", "ColorUtils", "I", "ToggleMessageCompanion", "IsEnabledMessageCompanion", "Landroid/text/TextPaint;", "Messages_gKt", "Landroid/text/TextPaint;", "IsEnabledMessage", "Landroid/graphics/Paint;", "FlutterError", "WakelockPlusApi", "ToggleMessage", "", "Lkotlin/Lazy;", "()F", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanioncodec2", "", "Ljava/lang/String;", "(Ljava/lang/String;)V", "ArtificialStackFrames", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpFilterBadgeDrawable extends Drawable {
    private static int ArtificialStackFrames = 1;
    private static final Companion Companion = new Companion(null);
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int _BOUNDARY = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Paint FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final TextPaint IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private String ArtificialStackFrames;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private int ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Context ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final Lazy WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanionExternalSyntheticLambda1;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = i7 | i4;
        int i9 = (~i8) | (~(i7 | i6));
        int i10 = (~((~i6) | i7 | (~i4))) | (~(i2 | i4));
        int i11 = i2 + i4 + i3 + ((-540997959) * i5) + (162607451 * i);
        int i12 = i11 * i11;
        int i13 = ((-612843245) * i2) + 1723858944 + (1667710703 * i4) + (i9 * (-1007206674)) + (1007206674 * i8) + ((-1007206674) * i10) + ((-1620049920) * i3) + ((-672137216) * i5) + (483393536 * i) + (377683968 * i12);
        int i14 = (i2 * 228155117) + 240245784 + (i4 * 228155665) + (i9 * 274) + (i8 * (-274)) + (i10 * 274) + (i3 * 228155391) + (i5 * (-329950905)) + (i * (-2026639707)) + (i12 * 159186944);
        int i15 = i13 + (i14 * i14 * (-1451425792));
        return i15 != 1 ? i15 != 2 ? i15 != 3 ? FlutterError(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
    }

    public SomaXpFilterBadgeDrawable(Context context, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = context;
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessageCompanion = i2;
        TextPaint textPaint = new TextPaint();
        this.IsEnabledMessage = textPaint;
        Paint paint = new Paint();
        this.FlutterError = paint;
        this.ToggleMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.filters.category.badge.SomaXpFilterBadgeDrawable$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 55;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return Float.valueOf(((Float) SomaXpFilterBadgeDrawable.FlutterError(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1073668023, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{this.FlutterError}, 1073668025, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion())).floatValue());
                }
                Float.valueOf(((Float) SomaXpFilterBadgeDrawable.FlutterError(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1073668023, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{this.FlutterError}, 1073668025, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion())).floatValue());
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.filters.category.badge.SomaXpFilterBadgeDrawable$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = FlutterError + 55;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                Float fValueOf = Float.valueOf(SomaXpFilterBadgeDrawable.ColorUtils(this.ColorUtilsCompanion));
                int i6 = IsEnabledMessage + 9;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    return fValueOf;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.WakelockPlusApiCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.filters.category.badge.SomaXpFilterBadgeDrawable$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 95;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                Float fValueOf = Float.valueOf(SomaXpFilterBadgeDrawable.ColorUtilsCompanion(this.IsEnabledMessage));
                if (i5 == 0) {
                    int i6 = 16 / 0;
                }
                return fValueOf;
            }
        });
        this.WakelockPlusApi = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.filters.category.badge.SomaXpFilterBadgeDrawable$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = FlutterError + 29;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    Float.valueOf(SomaXpFilterBadgeDrawable.FlutterError(this.IsEnabledMessage));
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Float fValueOf = Float.valueOf(SomaXpFilterBadgeDrawable.FlutterError(this.IsEnabledMessage));
                int i5 = FlutterError + 83;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return fValueOf;
            }
        });
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.filters.category.badge.SomaXpFilterBadgeDrawable$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = FlutterError + 75;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                Float fValueOf = Float.valueOf(SomaXpFilterBadgeDrawable.IsEnabledMessage(this.ColorUtils));
                if (i5 == 0) {
                    int i6 = 23 / 0;
                }
                return fValueOf;
            }
        });
        this.ArtificialStackFrames = "";
        int i3 = ExtentionsKt.ColorUtilsCompanion(context, R.attr.ColorUtils).data;
        FlutterError(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -505137087, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{this, textPaint, Integer.valueOf(i3), Integer.valueOf(i2)}, 505137087, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
        FlutterError(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -505137087, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{this, paint, Integer.valueOf(i3), Integer.valueOf(i2)}, 505137087, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
        paint.setColor(i);
        int textSize = (int) textPaint.getTextSize();
        this.ToggleMessage = textSize;
        setBounds(new Rect(0, textSize, textSize, textSize));
    }

    private final float FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        float fFloatValue = ((Number) this.ToggleMessageCompanion.getValue()).floatValue();
        int i4 = ArtificialStackFrames + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return fFloatValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final float ToggleMessage(SomaXpFilterBadgeDrawable somaXpFilterBadgeDrawable) {
        float fColorUtils;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaXpFilterBadgeDrawable, "");
            fColorUtils = (somaXpFilterBadgeDrawable.ToggleMessage * 2.0f) / ContextExtensionKt.ColorUtils(somaXpFilterBadgeDrawable.ColorUtils, R.attr.IsEnabledMessage);
        } else {
            Intrinsics.checkNotNullParameter(somaXpFilterBadgeDrawable, "");
            fColorUtils = (somaXpFilterBadgeDrawable.ToggleMessage / 2.0f) + ContextExtensionKt.ColorUtils(somaXpFilterBadgeDrawable.ColorUtils, R.attr.IsEnabledMessage);
        }
        int i3 = ArtificialStackFrames + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return fColorUtils;
    }

    private final float ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return ((Number) this.Messages_gKt.getValue()).floatValue();
        }
        ((Number) this.Messages_gKt.getValue()).floatValue();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SomaXpFilterBadgeDrawable somaXpFilterBadgeDrawable = (SomaXpFilterBadgeDrawable) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpFilterBadgeDrawable, "");
        float fExactCenterX = somaXpFilterBadgeDrawable.getBounds().exactCenterX();
        int i4 = ArtificialStackFrames + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return Float.valueOf(fExactCenterX);
        }
        int i5 = 9 / 0;
        return Float.valueOf(fExactCenterX);
    }

    private final float IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 59;
        ArtificialStackFrames = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ((Number) this.WakelockPlusApiCompanion.getValue()).floatValue();
            obj.hashCode();
            throw null;
        }
        float fFloatValue = ((Number) this.WakelockPlusApiCompanion.getValue()).floatValue();
        int i3 = ArtificialStackFrames + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            return fFloatValue;
        }
        throw null;
    }

    private static final float Messages_gKt(SomaXpFilterBadgeDrawable somaXpFilterBadgeDrawable) {
        float fExactCenterY;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaXpFilterBadgeDrawable, "");
            fExactCenterY = somaXpFilterBadgeDrawable.getBounds().exactCenterY();
            int i3 = 80 / 0;
        } else {
            Intrinsics.checkNotNullParameter(somaXpFilterBadgeDrawable, "");
            fExactCenterY = somaXpFilterBadgeDrawable.getBounds().exactCenterY();
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 29;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 92 / 0;
        }
        return fExactCenterY;
    }

    private final float IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return ((Number) this.WakelockPlusApi.getValue()).floatValue();
        }
        int i3 = 61 / 0;
        return ((Number) this.WakelockPlusApi.getValue()).floatValue();
    }

    private static final float WakelockPlusApiCompanion(SomaXpFilterBadgeDrawable somaXpFilterBadgeDrawable) {
        float fExactCenterX;
        float fMeasureText;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaXpFilterBadgeDrawable, "");
            fExactCenterX = somaXpFilterBadgeDrawable.getBounds().exactCenterX();
            TextPaint textPaint = somaXpFilterBadgeDrawable.IsEnabledMessage;
            String str = somaXpFilterBadgeDrawable.ArtificialStackFrames;
            fMeasureText = textPaint.measureText(str, 0, str.length()) + 1.0f;
        } else {
            Intrinsics.checkNotNullParameter(somaXpFilterBadgeDrawable, "");
            fExactCenterX = somaXpFilterBadgeDrawable.getBounds().exactCenterX();
            TextPaint textPaint2 = somaXpFilterBadgeDrawable.IsEnabledMessage;
            String str2 = somaXpFilterBadgeDrawable.ArtificialStackFrames;
            fMeasureText = textPaint2.measureText(str2, 0, str2.length()) / 2.0f;
        }
        return fExactCenterX - fMeasureText;
    }

    private final float ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return ((Number) this.WakelockPlusApiCompanionExternalSyntheticLambda1.getValue()).floatValue();
        }
        ((Number) this.WakelockPlusApiCompanionExternalSyntheticLambda1.getValue()).floatValue();
        throw null;
    }

    private static final float WakelockPlusApi(SomaXpFilterBadgeDrawable somaXpFilterBadgeDrawable) {
        float fDescent;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaXpFilterBadgeDrawable, "");
            fDescent = (somaXpFilterBadgeDrawable.getBounds().bottom >>> 5) % ((somaXpFilterBadgeDrawable.IsEnabledMessage.descent() * somaXpFilterBadgeDrawable.IsEnabledMessage.ascent()) - 2.0f);
        } else {
            Intrinsics.checkNotNullParameter(somaXpFilterBadgeDrawable, "");
            fDescent = (somaXpFilterBadgeDrawable.getBounds().bottom / 2) - ((somaXpFilterBadgeDrawable.IsEnabledMessage.descent() + somaXpFilterBadgeDrawable.IsEnabledMessage.ascent()) / 2.0f);
        }
        int i3 = ArtificialStackFrames + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            return fDescent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.ArtificialStackFrames = str;
            invalidateSelf();
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            this.ArtificialStackFrames = str;
            invalidateSelf();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.drawCircle(ColorUtils(), IsEnabledMessage(), FlutterError(), this.FlutterError);
        p0.drawText(this.ArtificialStackFrames, IsEnabledMessageCompanion(), ColorUtilsCompanion(), this.IsEnabledMessage);
        int i4 = ArtificialStackFrames + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 25 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SomaXpFilterBadgeDrawable somaXpFilterBadgeDrawable = (SomaXpFilterBadgeDrawable) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 21;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        somaXpFilterBadgeDrawable.IsEnabledMessage.setAlpha(iIntValue);
        int i4 = ArtificialStackFrames + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.setColorFilter(p0);
        int i4 = ArtificialStackFrames + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SomaXpFilterBadgeDrawable somaXpFilterBadgeDrawable = (SomaXpFilterBadgeDrawable) objArr[0];
        Paint paint = (Paint) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int iIntValue2 = ((Number) objArr[3]).intValue();
        int i = 2 % 2;
        TextView textView = new TextView(new ContextThemeWrapper(somaXpFilterBadgeDrawable.ColorUtils, iIntValue));
        TextViewCompat.FlutterError(textView, iIntValue2);
        paint.setTypeface(textView.getTypeface());
        paint.setTextSize(textView.getTextSize());
        ColorStateList textColors = textView.getTextColors();
        if (textColors != null) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            paint.setColor(textColors.getColorForState(new int[]{android.R.attr.state_enabled}, 0));
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        ArtificialStackFrames = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/filters/category/badge/SomaXpFilterBadgeDrawable$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SomaXpFilterBadgeDrawable somaXpFilterBadgeDrawable = (SomaXpFilterBadgeDrawable) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        float fToggleMessage = ToggleMessage(somaXpFilterBadgeDrawable);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return Float.valueOf(fToggleMessage);
        }
        throw null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int p0) {
        FlutterError(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 1725307590, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{this, Integer.valueOf(p0)}, -1725307589, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        int i3 = i2 % 128;
        ArtificialStackFrames = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 66 / 0;
        }
        return -3;
    }

    private static final float ToggleMessageCompanion(SomaXpFilterBadgeDrawable somaXpFilterBadgeDrawable) {
        return ((Float) FlutterError(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1011136157, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{somaXpFilterBadgeDrawable}, 1011136160, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion())).floatValue();
    }

    private final void ColorUtilsCompanion(Paint p0, int p1, int p2) {
        FlutterError(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -505137087, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{this, p0, Integer.valueOf(p1), Integer.valueOf(p2)}, 505137087, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
    }

    static {
        int i = WakelockPlusApiCodec + 9;
        _BOUNDARY = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ float ColorUtilsCompanion(SomaXpFilterBadgeDrawable somaXpFilterBadgeDrawable) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        float fMessages_gKt = Messages_gKt(somaXpFilterBadgeDrawable);
        int i4 = ArtificialStackFrames + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return fMessages_gKt;
    }

    public static /* synthetic */ float ColorUtils(SomaXpFilterBadgeDrawable somaXpFilterBadgeDrawable) {
        float fFloatValue;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            int iIsEnabledMessageCompanion = TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion();
            fFloatValue = ((Float) FlutterError(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1011136157, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{somaXpFilterBadgeDrawable}, 1011136160, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion)).floatValue();
            int i3 = 5 / 0;
        } else {
            int iIsEnabledMessageCompanion2 = TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion();
            fFloatValue = ((Float) FlutterError(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1011136157, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{somaXpFilterBadgeDrawable}, 1011136160, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion2)).floatValue();
        }
        int i4 = ArtificialStackFrames + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return fFloatValue;
        }
        throw null;
    }

    public static /* synthetic */ float FlutterError(SomaXpFilterBadgeDrawable somaXpFilterBadgeDrawable) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            WakelockPlusApiCompanion(somaXpFilterBadgeDrawable);
            obj.hashCode();
            throw null;
        }
        float fWakelockPlusApiCompanion = WakelockPlusApiCompanion(somaXpFilterBadgeDrawable);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            return fWakelockPlusApiCompanion;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ float IsEnabledMessage(SomaXpFilterBadgeDrawable somaXpFilterBadgeDrawable) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        float fWakelockPlusApi = WakelockPlusApi(somaXpFilterBadgeDrawable);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return fWakelockPlusApi;
        }
        throw null;
    }
}

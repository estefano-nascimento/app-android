package br.com.xpinc.mobile.soma.cards;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardStockBinding;
import br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardStockSkeletonBinding;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cards.SomaCard;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.AttrExtensionKt;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001FB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u000b2\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0013\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR.\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010#\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R.\u0010*\u001a\u0004\u0018\u00010)2\b\u0010\u001c\u001a\u0004\u0018\u00010)8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R.\u00101\u001a\u0004\u0018\u0001002\b\u0010\u001c\u001a\u0004\u0018\u0001008\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R:\u00107\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010\u0014R.\u0010<\u001a\u0004\u0018\u00010\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR(\u0010B\u001a\u0004\u0018\u00010)2\b\u0010\u0003\u001a\u0004\u0018\u00010)8\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\bB\u0010+\"\u0004\b\u0010\u0010/R$\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\bC\u0010$\"\u0004\b\u0010\u0010(R$\u0010D\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\f\u0010$\"\u0004\b\u000f\u0010(R$\u0010E\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\bE\u0010$\"\u0004\b\f\u0010("}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/SomaXpCardStock;", "Lcom/xpinc/soma/cards/SomaCard;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "FlutterError", "(Landroid/util/AttributeSet;)V", "()V", "IsEnabledMessage", "IsEnabledMessageCompanion", "", "Lbr/com/xpinc/mobile/soma/cards/SomaXpCardStock$LabelValueVO;", "ColorUtilsCompanion", "(Ljava/util/List;)V", "Landroid/view/ContextThemeWrapper;", "Landroid/view/ContextThemeWrapper;", "Lbr/com/xpinc/mobile/soma/cards/databinding/SomaXpCardStockBinding;", "Lbr/com/xpinc/mobile/soma/cards/databinding/SomaXpCardStockBinding;", "Lbr/com/xpinc/mobile/soma/cards/databinding/SomaXpCardStockSkeletonBinding;", "Lbr/com/xpinc/mobile/soma/cards/databinding/SomaXpCardStockSkeletonBinding;", "", "value", "badge", "Ljava/lang/String;", "getBadge", "()Ljava/lang/String;", "setBadge", "(Ljava/lang/String;)V", "imageResource", "I", "getImageResource", "()I", "setImageResource", "(I)V", "Landroid/graphics/drawable/Drawable;", "imageDrawable", "Landroid/graphics/drawable/Drawable;", "getImageDrawable", "()Landroid/graphics/drawable/Drawable;", "setImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/Bitmap;", "imageBitmap", "Landroid/graphics/Bitmap;", "getImageBitmap", "()Landroid/graphics/Bitmap;", "setImageBitmap", "(Landroid/graphics/Bitmap;)V", "labelValues", "Ljava/util/List;", "getLabelValues", "()Ljava/util/List;", "setLabelValues", "iconRes", "Ljava/lang/Integer;", "getIconRes", "()Ljava/lang/Integer;", "setIconRes", "(Ljava/lang/Integer;)V", "ColorUtils", "Messages_gKt", "ToggleMessage", "WakelockPlusApi", "LabelValueVO"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpCardStock extends SomaCard {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    private Drawable ColorUtils;
    private final ContextThemeWrapper ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private SomaXpCardStockSkeletonBinding FlutterError;
    private SomaXpCardStockBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int IsEnabledMessage;
    private int WakelockPlusApi;
    private String badge;
    private Integer iconRes;
    private Bitmap imageBitmap;
    private Drawable imageDrawable;
    private int imageResource;
    private List<LabelValueVO> labelValues;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpCardStock(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = ToggleMessage + 37;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            attributeSet = null;
        }
        i = (i3 & 4) != 0 ? R.attr.ToggleMessage : i;
        if ((i3 & 8) != 0) {
            int i7 = ToggleMessageCompanion + 123;
            ToggleMessage = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = R.style.IsEnabledMessageCompanion;
                throw null;
            }
            i2 = R.style.IsEnabledMessageCompanion;
            int i9 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpCardStock(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2, R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1, R.layout.ArtificialStackFrames);
        Intrinsics.checkNotNullParameter(context, "");
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i2);
        this.ColorUtilsCompanion = contextThemeWrapper;
        this.IsEnabledMessageCompanion = SomaXpCardStockBinding.IsEnabledMessage(LayoutInflater.from(contextThemeWrapper), this);
    }

    public final void setBadge(String str) {
        SomaTextView somaTextView;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 119;
        int i4 = i3 % 128;
        ToggleMessage = i4;
        int i5 = i3 % 2;
        this.badge = str;
        SomaXpCardStockBinding somaXpCardStockBinding = this.IsEnabledMessageCompanion;
        if (somaXpCardStockBinding != null) {
            int i6 = i2 + 125;
            ToggleMessage = i6 % 128;
            if (i6 % 2 == 0) {
                somaTextView = somaXpCardStockBinding.IsEnabledMessage;
                int i7 = 73 / 0;
            } else {
                somaTextView = somaXpCardStockBinding.IsEnabledMessage;
            }
        } else {
            int i8 = i4 + 97;
            ToggleMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            somaTextView = null;
        }
        ColorUtils(somaTextView, str);
        int i10 = ToggleMessageCompanion + 125;
        ToggleMessage = i10 % 128;
        int i11 = i10 % 2;
    }

    public final void setImageResource(int i) {
        CardView cardView;
        AppCompatImageView appCompatImageView;
        CardView cardView2;
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 87;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            this.imageResource = i;
            throw null;
        }
        this.imageResource = i;
        if (i != 0) {
            SomaXpCardStockBinding somaXpCardStockBinding = this.IsEnabledMessageCompanion;
            if (somaXpCardStockBinding != null && (cardView2 = somaXpCardStockBinding.Messages_gKt) != null) {
                ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{cardView2}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
            }
        } else {
            SomaXpCardStockBinding somaXpCardStockBinding2 = this.IsEnabledMessageCompanion;
            if (somaXpCardStockBinding2 != null && (cardView = somaXpCardStockBinding2.Messages_gKt) != null) {
                br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(cardView);
            }
        }
        SomaXpCardStockBinding somaXpCardStockBinding3 = this.IsEnabledMessageCompanion;
        if (somaXpCardStockBinding3 == null || (appCompatImageView = somaXpCardStockBinding3.IsEnabledMessageCompanion) == null) {
            return;
        }
        int i4 = ToggleMessage + 95;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        appCompatImageView.setImageResource(i);
        int i6 = ToggleMessage + 75;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setImageDrawable(android.graphics.drawable.Drawable r14) {
        /*
            r13 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cards.SomaXpCardStock.ToggleMessage
            int r1 = r1 + 119
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cards.SomaXpCardStock.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L9e
            r13.imageDrawable = r14
            if (r14 == 0) goto L6f
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardStockBinding r1 = r13.IsEnabledMessageCompanion
            if (r1 == 0) goto L6c
            androidx.cardview.widget.CardView r1 = r1.Messages_gKt
            if (r1 == 0) goto L6c
            int r3 = br.com.xpinc.mobile.soma.cards.SomaXpCardStock.ToggleMessageCompanion
            int r3 = r3 + 37
            int r4 = r3 % 128
            br.com.xpinc.mobile.soma.cards.SomaXpCardStock.ToggleMessage = r4
            int r3 = r3 % r0
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L4a
            android.view.View r1 = (android.view.View) r1
            java.lang.Object[] r7 = new java.lang.Object[r5]
            r7[r4] = r1
            int r12 = org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi.SHA512_256.ColorUtils()
            int r10 = org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi.SHA512_256.ColorUtils()
            int r8 = org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi.SHA512_256.ColorUtils()
            int r6 = org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi.SHA512_256.ColorUtils()
            r11 = -949218576(0xffffffffc76c12f0, float:-60434.938)
            r9 = 949218577(0x3893ed11, float:7.053663E-5)
            br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(r6, r7, r8, r9, r10, r11, r12)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            goto L6d
        L4a:
            android.view.View r1 = (android.view.View) r1
            java.lang.Object[] r7 = new java.lang.Object[r5]
            r7[r4] = r1
            int r12 = org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi.SHA512_256.ColorUtils()
            int r10 = org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi.SHA512_256.ColorUtils()
            int r8 = org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi.SHA512_256.ColorUtils()
            int r6 = org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi.SHA512_256.ColorUtils()
            r11 = -949218576(0xffffffffc76c12f0, float:-60434.938)
            r9 = 949218577(0x3893ed11, float:7.053663E-5)
            br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(r6, r7, r8, r9, r10, r11, r12)
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            throw r2
        L6c:
            r1 = r2
        L6d:
            if (r1 != 0) goto L92
        L6f:
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardStockBinding r1 = r13.IsEnabledMessageCompanion
            if (r1 == 0) goto L92
            androidx.cardview.widget.CardView r1 = r1.Messages_gKt
            if (r1 == 0) goto L92
            int r3 = br.com.xpinc.mobile.soma.cards.SomaXpCardStock.ToggleMessage
            int r3 = r3 + 33
            int r4 = r3 % 128
            br.com.xpinc.mobile.soma.cards.SomaXpCardStock.ToggleMessageCompanion = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L8a
            android.view.View r1 = (android.view.View) r1
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L92
        L8a:
            android.view.View r1 = (android.view.View) r1
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r1)
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            throw r2
        L92:
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardStockBinding r0 = r13.IsEnabledMessageCompanion
            if (r0 == 0) goto L9d
            androidx.appcompat.widget.AppCompatImageView r0 = r0.IsEnabledMessageCompanion
            if (r0 == 0) goto L9d
            r0.setImageDrawable(r14)
        L9d:
            return
        L9e:
            r13.imageDrawable = r14
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cards.SomaXpCardStock.setImageDrawable(android.graphics.drawable.Drawable):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setImageBitmap(android.graphics.Bitmap r11) {
        /*
            r10 = this;
            r0 = 2
            int r1 = r0 % r0
            r10.imageBitmap = r11
            if (r11 == 0) goto L3f
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardStockBinding r1 = r10.IsEnabledMessageCompanion
            if (r1 == 0) goto L3c
            int r2 = br.com.xpinc.mobile.soma.cards.SomaXpCardStock.ToggleMessage
            int r2 = r2 + 111
            int r3 = r2 % 128
            br.com.xpinc.mobile.soma.cards.SomaXpCardStock.ToggleMessageCompanion = r3
            int r2 = r2 % r0
            androidx.cardview.widget.CardView r1 = r1.Messages_gKt
            if (r1 == 0) goto L3c
            android.view.View r1 = (android.view.View) r1
            r2 = 1
            java.lang.Object[] r4 = new java.lang.Object[r2]
            r2 = 0
            r4[r2] = r1
            int r9 = org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi.SHA512_256.ColorUtils()
            int r7 = org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi.SHA512_256.ColorUtils()
            int r5 = org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi.SHA512_256.ColorUtils()
            int r3 = org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi.SHA512_256.ColorUtils()
            r8 = -949218576(0xffffffffc76c12f0, float:-60434.938)
            r6 = 949218577(0x3893ed11, float:7.053663E-5)
            br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(r3, r4, r5, r6, r7, r8, r9)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            goto L3d
        L3c:
            r1 = 0
        L3d:
            if (r1 != 0) goto L57
        L3f:
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardStockBinding r1 = r10.IsEnabledMessageCompanion
            if (r1 == 0) goto L57
            androidx.cardview.widget.CardView r1 = r1.Messages_gKt
            if (r1 == 0) goto L57
            int r2 = br.com.xpinc.mobile.soma.cards.SomaXpCardStock.ToggleMessageCompanion
            int r2 = r2 + 61
            int r3 = r2 % 128
            br.com.xpinc.mobile.soma.cards.SomaXpCardStock.ToggleMessage = r3
            int r2 = r2 % r0
            android.view.View r1 = (android.view.View) r1
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L57:
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardStockBinding r0 = r10.IsEnabledMessageCompanion
            if (r0 == 0) goto L62
            androidx.appcompat.widget.AppCompatImageView r0 = r0.IsEnabledMessageCompanion
            if (r0 == 0) goto L62
            r0.setImageBitmap(r11)
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cards.SomaXpCardStock.setImageBitmap(android.graphics.Bitmap):void");
    }

    public final void setLabelValues(List<LabelValueVO> list) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 63;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.labelValues = list;
            ColorUtilsCompanion(list);
            obj.hashCode();
            throw null;
        }
        this.labelValues = list;
        ColorUtilsCompanion(list);
        int i3 = ToggleMessage + 99;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    public final void setIconRes(Integer num) {
        ImageView imageView;
        int i = 2 % 2;
        this.iconRes = num;
        if (num != null) {
            int i2 = ToggleMessageCompanion + 115;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            int iIntValue = num.intValue();
            SomaXpCardStockBinding somaXpCardStockBinding = this.IsEnabledMessageCompanion;
            if (somaXpCardStockBinding != null) {
                int i4 = ToggleMessage + 19;
                ToggleMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                ImageView imageView2 = somaXpCardStockBinding.ColorUtilsCompanion;
                if (imageView2 != null) {
                    int i6 = ToggleMessage + 65;
                    ToggleMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    imageView2.setVisibility(0);
                    int i8 = ToggleMessageCompanion + 51;
                    ToggleMessage = i8 % 128;
                    int i9 = i8 % 2;
                }
            }
            SomaXpCardStockBinding somaXpCardStockBinding2 = this.IsEnabledMessageCompanion;
            if (somaXpCardStockBinding2 == null || (imageView = somaXpCardStockBinding2.ColorUtilsCompanion) == null) {
                return;
            }
            imageView.setImageDrawable(ContextCompat.getDrawable(getContext(), iIntValue));
        }
    }

    private final void IsEnabledMessageCompanion(Drawable drawable) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 43;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        this.ColorUtils = drawable;
        SomaXpCardStockSkeletonBinding somaXpCardStockSkeletonBinding = this.FlutterError;
        Object obj = null;
        if (somaXpCardStockSkeletonBinding != null) {
            int i5 = i3 + 81;
            ToggleMessage = i5 % 128;
            if (i5 % 2 == 0) {
                ConstraintLayout constraintLayout = somaXpCardStockSkeletonBinding.ColorUtils;
                obj.hashCode();
                throw null;
            }
            ConstraintLayout constraintLayout2 = somaXpCardStockSkeletonBinding.ColorUtils;
            if (constraintLayout2 != null) {
                constraintLayout2.setBackground(this.ColorUtils);
            }
        }
        SomaXpCardStockSkeletonBinding somaXpCardStockSkeletonBinding2 = this.FlutterError;
        if (somaXpCardStockSkeletonBinding2 != null) {
            int i6 = ToggleMessageCompanion + 15;
            ToggleMessage = i6 % 128;
            if (i6 % 2 == 0) {
                ShimmerFrameLayout shimmerFrameLayout = somaXpCardStockSkeletonBinding2.FlutterError;
                throw null;
            }
            ShimmerFrameLayout shimmerFrameLayout2 = somaXpCardStockSkeletonBinding2.FlutterError;
            if (shimmerFrameLayout2 != null) {
                int i7 = ToggleMessage + 79;
                ToggleMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    shimmerFrameLayout2.setBackground(this.ColorUtils);
                } else {
                    shimmerFrameLayout2.setBackground(this.ColorUtils);
                    int i8 = 62 / 0;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028 A[PHI: r5
      0x0028: PHI (r5v5 com.xpinc.soma.typography.SomaTextView) = (r5v4 com.xpinc.soma.typography.SomaTextView), (r5v6 com.xpinc.soma.typography.SomaTextView) binds: [B:10:0x0026, B:7:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion(int r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cards.SomaXpCardStock.ToggleMessage
            int r2 = r1 + 117
            int r3 = r2 % 128
            br.com.xpinc.mobile.soma.cards.SomaXpCardStock.ToggleMessageCompanion = r3
            int r2 = r2 % r0
            r4.IsEnabledMessage = r5
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardStockBinding r5 = r4.IsEnabledMessageCompanion
            if (r5 == 0) goto L2d
            int r1 = r1 + 97
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cards.SomaXpCardStock.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L24
            com.xpinc.soma.typography.SomaTextView r5 = r5.ToggleMessageCompanion
            r1 = 24
            int r1 = r1 / 0
            if (r5 == 0) goto L2d
            goto L28
        L24:
            com.xpinc.soma.typography.SomaTextView r5 = r5.ToggleMessageCompanion
            if (r5 == 0) goto L2d
        L28:
            int r1 = r4.IsEnabledMessage
            r5.setTextColor(r1)
        L2d:
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardStockBinding r5 = r4.IsEnabledMessageCompanion
            if (r5 == 0) goto L43
            int r1 = br.com.xpinc.mobile.soma.cards.SomaXpCardStock.ToggleMessage
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cards.SomaXpCardStock.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            com.xpinc.soma.typography.SomaTextView r5 = r5.IsEnabledMessage
            if (r5 == 0) goto L43
            int r0 = r4.IsEnabledMessage
            r5.setTextColor(r0)
        L43:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cards.SomaXpCardStock.IsEnabledMessageCompanion(int):void");
    }

    private final void IsEnabledMessage(int i) {
        int i2 = 2 % 2;
        this.ToggleMessage = i;
        SomaXpCardStockBinding somaXpCardStockBinding = this.IsEnabledMessageCompanion;
        Object obj = null;
        if (somaXpCardStockBinding != null) {
            int i3 = ToggleMessageCompanion + 3;
            ToggleMessage = i3 % 128;
            if (i3 % 2 == 0) {
                ImageView imageView = somaXpCardStockBinding.ColorUtilsCompanion;
                obj.hashCode();
                throw null;
            }
            ImageView imageView2 = somaXpCardStockBinding.ColorUtilsCompanion;
            if (imageView2 != null) {
                ImageViewExtensionsKt.IsEnabledMessage(imageView2, i);
            }
        }
        int i4 = ToggleMessageCompanion + 103;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void FlutterError(int i) {
        int i2 = 2 % 2;
        this.WakelockPlusApi = i;
        SomaXpCardStockBinding somaXpCardStockBinding = this.IsEnabledMessageCompanion;
        if (somaXpCardStockBinding != null) {
            int i3 = ToggleMessageCompanion + 89;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            SomaTextView somaTextView = somaXpCardStockBinding.WakelockPlusApi;
            if (somaTextView != null) {
                int i5 = ToggleMessageCompanion + 59;
                ToggleMessage = i5 % 128;
                int i6 = i5 % 2;
                somaTextView.setTextColor(this.WakelockPlusApi);
                if (i6 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 105;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            super.FlutterError();
            IsEnabledMessageCompanion(this.IsEnabledMessage);
            FlutterError(this.WakelockPlusApi);
        } else {
            super.FlutterError();
            IsEnabledMessageCompanion(this.IsEnabledMessage);
            FlutterError(this.WakelockPlusApi);
            throw null;
        }
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.IsEnabledMessage();
        IsEnabledMessageCompanion(this.ColorUtils);
        int i4 = ToggleMessageCompanion + 17;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void IsEnabledMessageCompanion() {
        CardView cardView;
        int i = 2 % 2;
        super.IsEnabledMessageCompanion();
        SomaXpCardStockBinding somaXpCardStockBinding = this.IsEnabledMessageCompanion;
        if (somaXpCardStockBinding != null && (cardView = somaXpCardStockBinding.Messages_gKt) != null) {
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(cardView);
        }
        Integer numValueOf = Integer.valueOf(this.imageResource);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int i2 = ToggleMessageCompanion + 1;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            setImageResource(numValueOf.intValue());
        }
        Bitmap bitmap = this.imageBitmap;
        if (bitmap != null) {
            int i4 = ToggleMessageCompanion + 111;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0) {
                setImageBitmap(bitmap);
                somaTextView.hashCode();
                throw null;
            }
            setImageBitmap(bitmap);
        }
        Drawable drawable = this.imageDrawable;
        if (drawable != null) {
            setImageDrawable(drawable);
        }
        String str = this.badge;
        if (str != null) {
            SomaXpCardStockBinding somaXpCardStockBinding2 = this.IsEnabledMessageCompanion;
            ColorUtils(somaXpCardStockBinding2 != null ? somaXpCardStockBinding2.IsEnabledMessage : null, str);
            int i5 = ToggleMessageCompanion + 25;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        List<LabelValueVO> list = this.labelValues;
        if (list != null) {
            ColorUtilsCompanion(list);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f A[PHI: r3
      0x001f: PHI (r3v5 br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardStockBinding) = 
      (r3v4 br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardStockBinding)
      (r3v9 br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardStockBinding)
     binds: [B:8:0x001d, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion(java.util.List<br.com.xpinc.mobile.soma.cards.SomaXpCardStock.LabelValueVO> r28) {
        /*
            Method dump skipped, instruction units count: 446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cards.SomaXpCardStock.ColorUtilsCompanion(java.util.List):void");
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/SomaXpCardStock$LabelValueVO;", "", "", "label", "value", "", "percentage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Double;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Lbr/com/xpinc/mobile/soma/cards/SomaXpCardStock$LabelValueVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getValue", "Ljava/lang/Double;", "getPercentage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class LabelValueVO {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private final String label;
        private final Double percentage;
        private final String value;

        public LabelValueVO(String str, String str2, Double d) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.label = str;
            this.value = str2;
            this.percentage = d;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ LabelValueVO(String str, String str2, Double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 4) != 0) {
                int i2 = ColorUtilsCompanion + 111;
                int i3 = i2 % 128;
                FlutterError = i3;
                Object obj = null;
                if (i2 % 2 != 0) {
                    obj.hashCode();
                    throw null;
                }
                int i4 = i3 + 5;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 2 % 5;
                } else {
                    int i6 = 2 % 2;
                }
                d = null;
            }
            this(str, str2, d);
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.label;
            String str2 = this.value;
            Double d = this.percentage;
            StringBuilder sb = new StringBuilder("LabelValueVO(label=");
            sb.append(str);
            sb.append(", value=");
            sb.append(str2);
            sb.append(", percentage=");
            sb.append(d);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 101;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i;
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 47;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                this.label.hashCode();
                this.value.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iHashCode = this.label.hashCode();
            int iHashCode2 = this.value.hashCode();
            Double d = this.percentage;
            if (d == null) {
                int i4 = ColorUtilsCompanion + 5;
                FlutterError = i4 % 128;
                i = i4 % 2 != 0 ? 1 : 0;
            } else {
                int iHashCode3 = d.hashCode();
                int i5 = ColorUtilsCompanion + 29;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 5 % 5;
                }
                i = iHashCode3;
            }
            return (((iHashCode * 31) + iHashCode2) * 31) + i;
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 87;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.value;
            int i5 = i3 + 67;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Double getPercentage() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 75;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            Double d = this.percentage;
            int i5 = i2 + 43;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return d;
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 35;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.label;
            int i5 = i2 + 55;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 10 / 0;
            }
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtilsCompanion + 35;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 14 / 0;
                }
                return true;
            }
            if (!(other instanceof LabelValueVO)) {
                int i4 = FlutterError + 25;
                ColorUtilsCompanion = i4 % 128;
                return i4 % 2 == 0;
            }
            LabelValueVO labelValueVO = (LabelValueVO) other;
            if (!Intrinsics.areEqual(this.label, labelValueVO.label)) {
                int i5 = ColorUtilsCompanion + 93;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.value, labelValueVO.value)) {
                return Intrinsics.areEqual((Object) this.percentage, (Object) labelValueVO.percentage);
            }
            int i7 = ColorUtilsCompanion + 17;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }

        public final LabelValueVO copy(String label, String value, Double percentage) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(label, "");
            Intrinsics.checkNotNullParameter(value, "");
            LabelValueVO labelValueVO = new LabelValueVO(label, value, percentage);
            int i2 = FlutterError + 91;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return labelValueVO;
        }

        public final Double component3() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 75;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            Double d = this.percentage;
            int i5 = i3 + 49;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return d;
            }
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = FlutterError + 73;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.value;
            int i5 = i3 + 39;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 37 / 0;
            }
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 123;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.label;
            int i4 = i3 + 113;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 25 / 0;
            }
            return str;
        }

        public static /* synthetic */ LabelValueVO copy$default(LabelValueVO labelValueVO, String str, String str2, Double d, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                str = labelValueVO.label;
                int i3 = ColorUtilsCompanion + 13;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
            }
            if ((i & 2) != 0) {
                str2 = labelValueVO.value;
            }
            if ((i & 4) != 0) {
                int i5 = ColorUtilsCompanion + 13;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    Double d2 = labelValueVO.percentage;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                d = labelValueVO.percentage;
            }
            return labelValueVO.copy(str, str2, d);
        }
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void FlutterError(AttributeSet p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 105;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.FlutterError(p0);
        Context context = getContext();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        context.setTheme(ContextExtensionKt.ToggleMessage(context2, R.attr.WakelockPlusApi).resourceId);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(p0, R.styleable.ActivityViewModelLazyKt, getDefStyleAttr(), 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setImageResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.ActivityViewModelLazyKtviewModels1, 0));
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ActivityViewModelLazyKtviewModels4);
        setBadge(string != null ? string : "");
        IsEnabledMessage(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.ActivityViewModelLazyKtviewModels2));
        IsEnabledMessageCompanion(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.ActivityViewModelLazyKtviewModelsfactoryPromise1));
        FlutterError(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.ActivityViewModelLazyKtviewModelsfactoryPromise2));
        IsEnabledMessageCompanion(typedArrayObtainStyledAttributes.getDrawable(R.styleable.ActivityViewModelLazyKtviewModels3));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        int i4 = ToggleMessageCompanion + 121;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<LabelValueVO> getLabelValues() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<LabelValueVO> list = this.labelValues;
        if (i3 != 0) {
            int i4 = 17 / 0;
        }
        return list;
    }

    public final int getImageResource() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.imageResource;
        if (i3 == 0) {
            int i5 = 50 / 0;
        }
        return i4;
    }

    public final Drawable getImageDrawable() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.imageDrawable;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Bitmap getImageBitmap() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Bitmap bitmap = this.imageBitmap;
        if (i3 != 0) {
            int i4 = 41 / 0;
        }
        return bitmap;
    }

    public final Integer getIconRes() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 15;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        Integer num = this.iconRes;
        int i5 = i3 + 97;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getBadge() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 85;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.badge;
        int i5 = i2 + 71;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 29 / 0;
        }
        return str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardStock(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardStock(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardStock(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}

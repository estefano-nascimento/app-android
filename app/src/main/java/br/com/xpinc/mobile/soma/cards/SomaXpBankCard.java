package br.com.xpinc.mobile.soma.cards;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.cardview.widget.CardView;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBankBinding;
import br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl;
import com.dynatrace.android.callback.Callback;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "You need to use the SomaCardBankInfo inside Soma Core")
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR.\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R.\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R.\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/SomaXpBankCard;", "Landroidx/cardview/widget/CardView;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lbr/com/xpinc/mobile/soma/cards/databinding/SomaXpCardBankBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/soma/cards/databinding/SomaXpCardBankBinding;", "", "value", "bank", "Ljava/lang/String;", "getBank", "()Ljava/lang/String;", "setBank", "(Ljava/lang/String;)V", "bankBranch", "getBankBranch", "setBankBranch", "bankAccount", "getBankAccount", "setBankAccount", "Lkotlin/Function0;", "", "onBankBranchCopied", "Lkotlin/jvm/functions/Function0;", "getOnBankBranchCopied", "()Lkotlin/jvm/functions/Function0;", "setOnBankBranchCopied", "(Lkotlin/jvm/functions/Function0;)V", "onBankAccountCopied", "getOnBankAccountCopied", "setOnBankAccountCopied"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpBankCard extends CardView {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private SomaXpCardBankBinding ColorUtilsCompanion;
    private String bank;
    private String bankAccount;
    private String bankBranch;
    private Function0<Unit> onBankAccountCopied;
    private Function0<Unit> onBankBranchCopied;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i2;
        int i9 = (~(i7 | i8)) | (~(i7 | i4)) | (~(i8 | i4));
        int i10 = ~i4;
        int i11 = (~(i10 | i3)) | (~(i8 | i3));
        int i12 = ~(i8 | i7 | i10);
        int i13 = i4 + i3 + i5 + ((-2109949842) * i6) + (2078889904 * i);
        int i14 = i13 * i13;
        int i15 = ((-1963971821) * i4) + 932184064 + (61854959 * i3) + (1134570258 * i9) + (i11 * (-1134570258)) + ((-1134570258) * i12) + (1196425216 * i5) + (610271232 * i6) + (922746880 * i) + (671350784 * i14);
        int i16 = (i4 * (-573803825)) + 196542130 + (i3 * (-573802789)) + (i9 * AppToAppConstants.ERROR_AUTH_CODE_EXPIRED) + (i11 * 518) + (i12 * 518) + (i5 * (-573803307)) + (i6 * (-843101306)) + (i * (-1524517520)) + (i14 * 458489856);
        return i15 + ((i16 * i16) * 64749568) != 1 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpBankCard(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 79;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            attributeSet = null;
        }
        i = (i3 & 4) != 0 ? 0 : i;
        if ((i3 & 8) != 0) {
            int i7 = FlutterError + 43;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            i2 = 0;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpBankCard(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaXpBankCard somaXpBankCard = this;
        SomaXpCardBankBinding somaXpCardBankBindingFlutterError = SomaXpCardBankBinding.FlutterError(LayoutInflater.from(context), somaXpBankCard);
        Intrinsics.checkNotNullExpressionValue(somaXpCardBankBindingFlutterError, "");
        this.ColorUtilsCompanion = somaXpCardBankBindingFlutterError;
        context.setTheme(ExtentionsKt.ColorUtilsCompanion(context, R.attr.WakelockPlusApiCompanion).resourceId);
        LayoutInflater.from(context).inflate(R.layout.ColorUtilsCompanion, somaXpBankCard);
        setBackground(null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PlaybackStateCompatActions, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ParcelableVolumeInfo1);
        if (string != null) {
            setBank(string);
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompatCustomActionBuilder);
        if (string2 != null) {
            int i3 = IsEnabledMessageCompanion + 27;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                setBankBranch(string2);
                throw null;
            }
            setBankBranch(string2);
        }
        String string3 = typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompat);
        if (string3 != null) {
            int i4 = IsEnabledMessageCompanion + 111;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                setBankAccount(string3);
                int i5 = 45 / 0;
            } else {
                setBankAccount(string3);
            }
            int i6 = 2 % 2;
        }
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatCustomAction, 0));
        numValueOf = numValueOf.intValue() == 0 ? null : numValueOf;
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            this.ColorUtilsCompanion.WakelockPlusApiCompanion.setTextColor(iIntValue);
            this.ColorUtilsCompanion.IsEnabledMessageCompanion.setTextColor(iIntValue);
            this.ColorUtilsCompanion.ColorUtils.setTextColor(iIntValue);
            int i7 = 2 % 2;
        }
        Integer numValueOf2 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatBuilder, 0));
        if (numValueOf2.intValue() == 0) {
            int i8 = IsEnabledMessageCompanion + 39;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            int i10 = IsEnabledMessageCompanion + 15;
            FlutterError = i10 % 128;
            if (i10 % 2 != 0) {
                int iIntValue2 = numValueOf2.intValue();
                this.ColorUtilsCompanion.Messages_gKt.setTextColor(iIntValue2);
                this.ColorUtilsCompanion.WakelockPlusApi.setTextColor(iIntValue2);
                this.ColorUtilsCompanion.ColorUtilsCompanion.setTextColor(iIntValue2);
                int i11 = 33 / 0;
            } else {
                int iIntValue3 = numValueOf2.intValue();
                this.ColorUtilsCompanion.Messages_gKt.setTextColor(iIntValue3);
                this.ColorUtilsCompanion.WakelockPlusApi.setTextColor(iIntValue3);
                this.ColorUtilsCompanion.ColorUtilsCompanion.setTextColor(iIntValue3);
            }
            int i12 = 2 % 2;
        }
        Integer numValueOf3 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatCustomAction1, 0));
        numValueOf3 = numValueOf3.intValue() == 0 ? null : numValueOf3;
        if (numValueOf3 != null) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(numValueOf3.intValue(), PorterDuff.Mode.SRC_IN);
            this.ColorUtilsCompanion.FlutterError.setColorFilter(porterDuffColorFilter);
            this.ColorUtilsCompanion.IsEnabledMessage.setColorFilter(porterDuffColorFilter);
        }
        Integer numValueOf4 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatApi22Impl, 0));
        Integer num = numValueOf4.intValue() != 0 ? numValueOf4 : null;
        if (num != null) {
            this.ColorUtilsCompanion.ToggleMessageCompanion.setCardBackgroundColor(num.intValue());
        }
        typedArrayObtainStyledAttributes.recycle();
        this.ColorUtilsCompanion.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.cards.SomaXpBankCard$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i13 = 2 % 2;
                int i14 = ColorUtils + 35;
                IsEnabledMessage = i14 % 128;
                int i15 = i14 % 2;
                SomaXpBankCard.ColorUtils(this.FlutterError, view);
                int i16 = IsEnabledMessage + 71;
                ColorUtils = i16 % 128;
                if (i16 % 2 != 0) {
                    throw null;
                }
            }
        });
        this.ColorUtilsCompanion.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.cards.SomaXpBankCard$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i13 = 2 % 2;
                int i14 = ColorUtilsCompanion + 17;
                FlutterError = i14 % 128;
                if (i14 % 2 != 0) {
                    SomaXpBankCard.IsEnabledMessage(this.IsEnabledMessage, view);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                SomaXpBankCard.IsEnabledMessage(this.IsEnabledMessage, view);
                int i15 = ColorUtilsCompanion + 103;
                FlutterError = i15 % 128;
                int i16 = i15 % 2;
            }
        });
        this.onBankBranchCopied = new Function0() { // from class: br.com.xpinc.mobile.soma.cards.SomaXpBankCard$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i13 = 2 % 2;
                int i14 = IsEnabledMessage + 91;
                IsEnabledMessageCompanion = i14 % 128;
                int i15 = i14 % 2;
                Unit unitFlutterError = SomaXpBankCard.FlutterError();
                int i16 = IsEnabledMessage + 41;
                IsEnabledMessageCompanion = i16 % 128;
                int i17 = i16 % 2;
                return unitFlutterError;
            }
        };
        this.onBankAccountCopied = new Function0() { // from class: br.com.xpinc.mobile.soma.cards.SomaXpBankCard$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i13 = 2 % 2;
                int i14 = ColorUtils + 17;
                IsEnabledMessageCompanion = i14 % 128;
                int i15 = i14 % 2;
                Unit unitIsEnabledMessageCompanion = SomaXpBankCard.IsEnabledMessageCompanion();
                int i16 = IsEnabledMessageCompanion + 117;
                ColorUtils = i16 % 128;
                if (i16 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        };
    }

    public final void setBank(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.bank = str;
            this.ColorUtilsCompanion.Messages_gKt.setText(str);
            int i3 = 1 / 0;
        } else {
            this.bank = str;
            this.ColorUtilsCompanion.Messages_gKt.setText(str);
        }
        int i4 = IsEnabledMessageCompanion + 35;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setBankBranch(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.bankBranch = str;
            this.ColorUtilsCompanion.WakelockPlusApi.setText(str);
            int i3 = 70 / 0;
        } else {
            this.bankBranch = str;
            this.ColorUtilsCompanion.WakelockPlusApi.setText(str);
        }
        int i4 = FlutterError + 25;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setBankAccount(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.bankAccount = str;
        this.ColorUtilsCompanion.ColorUtilsCompanion.setText(str);
        int i4 = FlutterError + 67;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void FlutterError(SomaXpBankCard somaXpBankCard) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpBankCard, "");
        String str = somaXpBankCard.bankBranch;
        if (str != null) {
            String string = somaXpBankCard.getResources().getString(R.string.FlutterError);
            Intrinsics.checkNotNullExpressionValue(string, "");
            ExtentionsKt.ColorUtilsCompanion(str, somaXpBankCard, string);
            int i4 = FlutterError + 31;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        somaXpBankCard.onBankBranchCopied.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023 A[PHI: r1
      0x0023: PHI (r1v5 java.lang.String) = (r1v4 java.lang.String), (r1v7 java.lang.String) binds: [B:8:0x0021, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void ColorUtils(br.com.xpinc.mobile.soma.cards.SomaXpBankCard r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cards.SomaXpBankCard.IsEnabledMessageCompanion
            int r1 = r1 + 63
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cards.SomaXpBankCard.FlutterError = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            java.lang.String r1 = r6.bankAccount
            r3 = 66
            int r3 = r3 / 0
            if (r1 == 0) goto L36
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            java.lang.String r1 = r6.bankAccount
            if (r1 == 0) goto L36
        L23:
            r3 = r6
            android.view.View r3 = (android.view.View) r3
            android.content.res.Resources r4 = r6.getResources()
            int r5 = br.com.xpinc.mobile.soma.cards.R.string.FlutterError
            java.lang.String r4 = r4.getString(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtilsCompanion(r1, r3, r4)
        L36:
            kotlin.jvm.functions.Function0<kotlin.Unit> r6 = r6.onBankAccountCopied
            r6.invoke()
            int r6 = br.com.xpinc.mobile.soma.cards.SomaXpBankCard.IsEnabledMessageCompanion
            int r6 = r6 + 121
            int r1 = r6 % 128
            br.com.xpinc.mobile.soma.cards.SomaXpBankCard.FlutterError = r1
            int r6 = r6 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cards.SomaXpBankCard.ColorUtils(br.com.xpinc.mobile.soma.cards.SomaXpBankCard):void");
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 121;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SomaXpBankCard somaXpBankCard = (SomaXpBankCard) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                FlutterError(somaXpBankCard);
                throw null;
            }
            FlutterError(somaXpBankCard);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 123;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } finally {
            Callback.onClick_exit();
        }
    }

    public final void setOnBankBranchCopied(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        this.onBankBranchCopied = function0;
        int i4 = FlutterError + 17;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setOnBankAccountCopied(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        this.onBankAccountCopied = function0;
        int i4 = IsEnabledMessageCompanion + 37;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function0<Unit> getOnBankBranchCopied() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 57;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Function0<Unit> function0 = this.onBankBranchCopied;
        int i5 = i2 + 99;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return function0;
    }

    public final Function0<Unit> getOnBankAccountCopied() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Function0<Unit> function0 = this.onBankAccountCopied;
        int i5 = i2 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return function0;
    }

    public final String getBankBranch() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 125;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.bankBranch;
            int i4 = 21 / 0;
        } else {
            str = this.bankBranch;
        }
        int i5 = i2 + 123;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBankAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.bankAccount;
        int i4 = i3 + 91;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getBank() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.bank;
        int i5 = i3 + 17;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    private static final Unit ColorUtils() {
        int iFlutterError = PdfViewerRepositoryImpl.FlutterError();
        int iFlutterError2 = PdfViewerRepositoryImpl.FlutterError();
        int iFlutterError3 = PdfViewerRepositoryImpl.FlutterError();
        return (Unit) IsEnabledMessage(PdfViewerRepositoryImpl.FlutterError(), iFlutterError, -630320392, 630320392, new Object[0], iFlutterError2, iFlutterError3);
    }

    private static /* synthetic */ void FlutterError(SomaXpBankCard somaXpBankCard, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(somaXpBankCard);
            Callback.onClick_exit();
            int i4 = FlutterError + 15;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpBankCard(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpBankCard(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpBankCard(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ Unit FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object[] objArr = new Object[0];
        int iFlutterError = PdfViewerRepositoryImpl.FlutterError();
        if (i3 == 0) {
            throw null;
        }
        Unit unit = (Unit) IsEnabledMessage(PdfViewerRepositoryImpl.FlutterError(), iFlutterError, -630320392, 630320392, objArr, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError());
        int i4 = IsEnabledMessageCompanion + 9;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(SomaXpBankCard somaXpBankCard, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(somaXpBankCard, view);
        int i4 = IsEnabledMessageCompanion + 97;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtils(SomaXpBankCard somaXpBankCard, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), -900582506, 900582507, new Object[]{somaXpBankCard, view}, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError());
        } else {
            IsEnabledMessage(PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), -900582506, 900582507, new Object[]{somaXpBankCard, view}, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError());
            throw null;
        }
    }
}

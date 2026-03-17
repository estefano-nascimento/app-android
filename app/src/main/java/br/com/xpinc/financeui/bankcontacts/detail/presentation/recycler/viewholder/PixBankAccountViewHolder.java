package br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder;

import android.content.Context;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.DebounceClickListener;
import br.com.xpinc.financeui.bankcontacts.contacts.R;
import br.com.xpinc.financeui.bankcontacts.contacts.databinding.BankContactDeletableItemViewBinding;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.PixAccountContactCellVO;
import com.google.android.recaptcha.internal.zzmp;
import com.xpinc.soma.cells.SomaCellItemView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u000fR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\"\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\"\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u001f\u0010\f\u001a\u0006*\u00020\u00150\u00158CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0011\u0010\u0017"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/recycler/viewholder/PixBankAccountViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/databinding/BankContactDeletableItemViewBinding;", "p0", "Lkotlin/Function1;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/PixAccountContactCellVO;", "", "p1", "p2", "<init>", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/databinding/BankContactDeletableItemViewBinding;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", "IsEnabledMessage", "(Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/PixAccountContactCellVO;Z)V", "ColorUtilsCompanion", "(Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/PixAccountContactCellVO;)V", "FlutterError", "IsEnabledMessageCompanion", "ColorUtils", "Lbr/com/xpinc/financeui/bankcontacts/contacts/databinding/BankContactDeletableItemViewBinding;", "Lkotlin/jvm/functions/Function1;", "Landroid/content/Context;", "Lkotlin/Lazy;", "()Landroid/content/Context;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixBankAccountViewHolder extends RecyclerView.ViewHolder {
    private static int FlutterError = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final BankContactDeletableItemViewBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function1<PixAccountContactCellVO, Unit> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function1<PixAccountContactCellVO, Unit> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i2;
        int i9 = (~((~i6) | i8)) | i7;
        int i10 = i | i8;
        int i11 = (~(i6 | i7 | i8)) | (~(i2 | i));
        int i12 = i2 + i + i5 + (2049387148 * i4) + ((-609071723) * i3);
        int i13 = i12 * i12;
        int i14 = ((1483459036 * i2) - 1284505600) + (2005429323 * i) + (i9 * 1605645861) + (1083675574 * i10) + (1605645861 * i11) + ((-1205862400) * i5) + ((-243269632) * i4) + ((-895483904) * i3) + ((-1334837248) * i13);
        int i15 = ((i2 * 335895516) - 1139737737) + (i * 335898315) + (i9 * 933) + (i10 * (-1866)) + (i11 * 933) + (i5 * 335896449) + (i4 * (-616405876)) + (i3 * 126640917) + (i13 * 2020605952);
        return i14 + ((i15 * i15) * (-544210944)) != 1 ? ColorUtils(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PixBankAccountViewHolder(BankContactDeletableItemViewBinding bankContactDeletableItemViewBinding, Function1<? super PixAccountContactCellVO, Unit> function1, Function1<? super PixAccountContactCellVO, Unit> function12) {
        super(bankContactDeletableItemViewBinding.getRoot());
        Intrinsics.checkNotNullParameter(bankContactDeletableItemViewBinding, "");
        this.ColorUtilsCompanion = bankContactDeletableItemViewBinding;
        this.ColorUtils = function1;
        this.FlutterError = function12;
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.PixBankAccountViewHolder$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 5;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                PixBankAccountViewHolder pixBankAccountViewHolder = this.ColorUtils;
                if (i3 == 0) {
                    return PixBankAccountViewHolder.IsEnabledMessageCompanion(pixBankAccountViewHolder);
                }
                PixBankAccountViewHolder.IsEnabledMessageCompanion(pixBankAccountViewHolder);
                throw null;
            }
        });
    }

    private static final Context ColorUtils(PixBankAccountViewHolder pixBankAccountViewHolder) {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pixBankAccountViewHolder, "");
        Context context = pixBankAccountViewHolder.ColorUtilsCompanion.getRoot().getContext();
        int i4 = ToggleMessage + 53;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return context;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        PixBankAccountViewHolder pixBankAccountViewHolder = (PixBankAccountViewHolder) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Context context = (Context) pixBankAccountViewHolder.IsEnabledMessage.getValue();
        int i4 = FlutterError + 41;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return context;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0036, code lost:
    
        if (r14 != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005b, code lost:
    
        if (r14 != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        FlutterError(r13);
        r13 = br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.PixBankAccountViewHolder.FlutterError + 31;
        br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.PixBankAccountViewHolder.ToggleMessage = r13 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0069, code lost:
    
        if ((r13 % 2) != 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
    
        r13 = 77 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006f, code lost:
    
        IsEnabledMessageCompanion(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0072, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(br.com.xpinc.financeui.bankcontacts.detail.presentation.model.PixAccountContactCellVO r13, boolean r14) {
        /*
            r12 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.PixBankAccountViewHolder.ToggleMessage
            int r1 = r1 + 103
            int r2 = r1 % 128
            br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.PixBankAccountViewHolder.FlutterError = r2
            int r1 = r1 % r0
            r2 = 1
            java.lang.String r3 = ""
            r4 = 0
            if (r1 == 0) goto L39
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r3)
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r8[r4] = r12
            r8[r2] = r13
            int r11 = com.google.android.recaptcha.internal.zzmp.IsEnabledMessage()
            int r10 = com.google.android.recaptcha.internal.zzmp.IsEnabledMessage()
            int r9 = com.google.android.recaptcha.internal.zzmp.IsEnabledMessage()
            int r7 = com.google.android.recaptcha.internal.zzmp.IsEnabledMessage()
            r6 = -1612121678(0xffffffff9fe8f9b2, float:-9.866891E-20)
            r5 = 1612121679(0x6017064f, float:4.352989E19)
            ColorUtils(r5, r6, r7, r8, r9, r10, r11)
            r1 = 4
            int r1 = r1 / r4
            if (r14 == 0) goto L6f
            goto L5d
        L39:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r3)
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r8[r4] = r12
            r8[r2] = r13
            int r11 = com.google.android.recaptcha.internal.zzmp.IsEnabledMessage()
            int r10 = com.google.android.recaptcha.internal.zzmp.IsEnabledMessage()
            int r9 = com.google.android.recaptcha.internal.zzmp.IsEnabledMessage()
            int r7 = com.google.android.recaptcha.internal.zzmp.IsEnabledMessage()
            r6 = -1612121678(0xffffffff9fe8f9b2, float:-9.866891E-20)
            r5 = 1612121679(0x6017064f, float:4.352989E19)
            ColorUtils(r5, r6, r7, r8, r9, r10, r11)
            if (r14 == 0) goto L6f
        L5d:
            r12.FlutterError(r13)
            int r13 = br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.PixBankAccountViewHolder.FlutterError
            int r13 = r13 + 31
            int r14 = r13 % 128
            br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.PixBankAccountViewHolder.ToggleMessage = r14
            int r13 = r13 % r0
            if (r13 != 0) goto L6e
            r13 = 77
            int r13 = r13 / r4
        L6e:
            return
        L6f:
            r12.IsEnabledMessageCompanion(r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.PixBankAccountViewHolder.IsEnabledMessage(br.com.xpinc.financeui.bankcontacts.detail.presentation.model.PixAccountContactCellVO, boolean):void");
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        PixBankAccountViewHolder pixBankAccountViewHolder = (PixBankAccountViewHolder) objArr[0];
        PixAccountContactCellVO pixAccountContactCellVO = (PixAccountContactCellVO) objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SomaCellItemView somaCellItemView = pixBankAccountViewHolder.ColorUtilsCompanion.ColorUtilsCompanion;
        somaCellItemView.setTitle(pixAccountContactCellVO.getHeading());
        somaCellItemView.setDescription(pixAccountContactCellVO.getDescription());
        somaCellItemView.setIconResource(R.drawable.FlutterError);
        int iIsEnabledMessage = zzmp.IsEnabledMessage();
        somaCellItemView.setIconTint(ContextCompat.getColor((Context) ColorUtils(2115841654, -2115841654, zzmp.IsEnabledMessage(), new Object[]{pixBankAccountViewHolder}, zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), iIsEnabledMessage), R.color.IsEnabledMessageCompanion));
        int i4 = FlutterError + 51;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private final void FlutterError(final PixAccountContactCellVO p0) {
        int i = 2 % 2;
        this.ColorUtilsCompanion.ColorUtilsCompanion.setOnClickListener(null);
        this.ColorUtilsCompanion.ColorUtilsCompanion.setHasAction(false);
        this.ColorUtilsCompanion.FlutterError.setVisibility(0);
        DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
        AppCompatImageView appCompatImageView = this.ColorUtilsCompanion.FlutterError;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        DebounceClickListener.Companion.IsEnabledMessage(appCompatImageView, new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.PixBankAccountViewHolder$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 105;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                PixBankAccountViewHolder pixBankAccountViewHolder = this.IsEnabledMessageCompanion;
                if (i4 != 0) {
                    return PixBankAccountViewHolder.ColorUtilsCompanion(pixBankAccountViewHolder, p0);
                }
                PixBankAccountViewHolder.ColorUtilsCompanion(pixBankAccountViewHolder, p0);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = ToggleMessage + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 38 / 0;
        }
    }

    private static final Unit IsEnabledMessage(PixBankAccountViewHolder pixBankAccountViewHolder, PixAccountContactCellVO pixAccountContactCellVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pixBankAccountViewHolder, "");
            Intrinsics.checkNotNullParameter(pixAccountContactCellVO, "");
            Function1<PixAccountContactCellVO, Unit> function1 = pixBankAccountViewHolder.FlutterError;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(pixBankAccountViewHolder, "");
        Intrinsics.checkNotNullParameter(pixAccountContactCellVO, "");
        Function1<PixAccountContactCellVO, Unit> function12 = pixBankAccountViewHolder.FlutterError;
        if (function12 != null) {
            function12.invoke(pixAccountContactCellVO);
            int i3 = FlutterError + 11;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
        }
        Unit unit = Unit.INSTANCE;
        int i5 = ToggleMessage + 121;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return unit;
    }

    private final void IsEnabledMessageCompanion(final PixAccountContactCellVO p0) {
        int i = 2 % 2;
        this.ColorUtilsCompanion.FlutterError.setVisibility(8);
        this.ColorUtilsCompanion.ColorUtilsCompanion.setHasAction(true);
        DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
        SomaCellItemView somaCellItemView = this.ColorUtilsCompanion.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaCellItemView, "");
        DebounceClickListener.Companion.IsEnabledMessage(somaCellItemView, new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.PixBankAccountViewHolder$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 97;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    PixBankAccountViewHolder.IsEnabledMessageCompanion(this.IsEnabledMessage, p0);
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = PixBankAccountViewHolder.IsEnabledMessageCompanion(this.IsEnabledMessage, p0);
                int i4 = IsEnabledMessageCompanion + 67;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        });
        int i2 = FlutterError + 37;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtils(PixBankAccountViewHolder pixBankAccountViewHolder, PixAccountContactCellVO pixAccountContactCellVO) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pixBankAccountViewHolder, "");
        Intrinsics.checkNotNullParameter(pixAccountContactCellVO, "");
        Function1<PixAccountContactCellVO, Unit> function1 = pixBankAccountViewHolder.ColorUtils;
        if (function1 != null) {
            int i4 = ToggleMessage + 39;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            function1.invoke(pixAccountContactCellVO);
        }
        return Unit.INSTANCE;
    }

    private final void ColorUtilsCompanion(PixAccountContactCellVO p0) {
        int iIsEnabledMessage = zzmp.IsEnabledMessage();
        ColorUtils(1612121679, -1612121678, zzmp.IsEnabledMessage(), new Object[]{this, p0}, zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), iIsEnabledMessage);
    }

    private final Context IsEnabledMessageCompanion() {
        Object[] objArr = {this};
        int iIsEnabledMessage = zzmp.IsEnabledMessage();
        return (Context) ColorUtils(2115841654, -2115841654, zzmp.IsEnabledMessage(), objArr, zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), iIsEnabledMessage);
    }

    public static /* synthetic */ Context IsEnabledMessageCompanion(PixBankAccountViewHolder pixBankAccountViewHolder) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Context contextColorUtils = ColorUtils(pixBankAccountViewHolder);
        int i4 = ToggleMessage + 69;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 90 / 0;
        }
        return contextColorUtils;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(PixBankAccountViewHolder pixBankAccountViewHolder, PixAccountContactCellVO pixAccountContactCellVO) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(pixBankAccountViewHolder, pixAccountContactCellVO);
        if (i3 != 0) {
            int i4 = 37 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(PixBankAccountViewHolder pixBankAccountViewHolder, PixAccountContactCellVO pixAccountContactCellVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(pixBankAccountViewHolder, pixAccountContactCellVO);
        int i4 = FlutterError + 105;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }
}

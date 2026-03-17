package br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder;

import android.content.Context;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.topaz.heartbeat.sensors.a;
import br.com.xpinc.financecomponenents.DebounceClickListener;
import br.com.xpinc.financeui.bankcontacts.contacts.R;
import br.com.xpinc.financeui.bankcontacts.contacts.databinding.BankContactDeletableItemViewBinding;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankAccountContactCellVO;
import com.xpinc.soma.cells.SomaCellItemView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R\"\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R\u001f\u0010\u000e\u001a\u0006*\u00020\u00150\u00158CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u0014\u0010\u0017"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/recycler/viewholder/ContactBankAccountViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/databinding/BankContactDeletableItemViewBinding;", "p0", "Lkotlin/Function1;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountContactCellVO;", "", "p1", "p2", "<init>", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/databinding/BankContactDeletableItemViewBinding;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountContactCellVO;Z)V", "IsEnabledMessage", "(Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountContactCellVO;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/financeui/bankcontacts/contacts/databinding/BankContactDeletableItemViewBinding;", "FlutterError", "Lkotlin/jvm/functions/Function1;", "ColorUtils", "Landroid/content/Context;", "Lkotlin/Lazy;", "()Landroid/content/Context;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ContactBankAccountViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function1<BankAccountContactCellVO, Unit> ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function1<BankAccountContactCellVO, Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final BankContactDeletableItemViewBinding FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    public static /* synthetic */ Object FlutterError(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i2;
        int i9 = ~(i7 | i8);
        int i10 = ~(i7 | i);
        int i11 = ~i;
        int i12 = i11 | i4;
        int i13 = ~(i2 | i12);
        int i14 = i9 | i10 | i13;
        int i15 = i13 | (~(i7 | i11 | i8));
        int i16 = (~i12) | i10;
        int i17 = i4 + i + i5 + ((-573665793) * i3) + ((-1595597844) * i6);
        int i18 = i17 * i17;
        int i19 = ((-1787860089) * i4) + 959184896 + (1033409659 * i) + ((-1473697548) * i14) + (1473697548 * i15) + ((-1410634874) * i16) + ((-377225216) * i5) + (1316749312 * i3) + (833617920 * i6) + (497221632 * i18);
        int i20 = ((i4 * 2143800573) - 1595758) + (i * 2143800249) + (i14 * (-324)) + (i15 * 324) + (i16 * 162) + (i5 * 2143800411) + (i3 * 1405922725) + (i6 * (-1943733020)) + (i18 * 1827733504);
        return i19 + ((i20 * i20) * (-911933440)) != 1 ? FlutterError(objArr) : ColorUtils(objArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ContactBankAccountViewHolder(BankContactDeletableItemViewBinding bankContactDeletableItemViewBinding, Function1<? super BankAccountContactCellVO, Unit> function1, Function1<? super BankAccountContactCellVO, Unit> function12) {
        super(bankContactDeletableItemViewBinding.getRoot());
        Intrinsics.checkNotNullParameter(bankContactDeletableItemViewBinding, "");
        this.FlutterError = bankContactDeletableItemViewBinding;
        this.IsEnabledMessageCompanion = function1;
        this.ColorUtils = function12;
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.ContactBankAccountViewHolder$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 19;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                ContactBankAccountViewHolder contactBankAccountViewHolder = this.ColorUtils;
                if (i3 == 0) {
                    return ContactBankAccountViewHolder.ColorUtilsCompanion(contactBankAccountViewHolder);
                }
                ContactBankAccountViewHolder.ColorUtilsCompanion(contactBankAccountViewHolder);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private final Context ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return (Context) this.IsEnabledMessage.getValue();
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ContactBankAccountViewHolder contactBankAccountViewHolder = (ContactBankAccountViewHolder) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(contactBankAccountViewHolder, "");
        Context context = contactBankAccountViewHolder.FlutterError.getRoot().getContext();
        int i4 = Messages_gKt + 35;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return context;
        }
        throw null;
    }

    public final void ColorUtilsCompanion(BankAccountContactCellVO p0, boolean p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessageCompanion(p0);
        if (!p1) {
            IsEnabledMessage(p0);
            return;
        }
        FlutterError(1285074802, new Object[]{this, p0}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -1285074802, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
        int i4 = ColorUtils + 109;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void IsEnabledMessage(final BankAccountContactCellVO p0) {
        int i = 2 % 2;
        this.FlutterError.FlutterError.setOnClickListener(null);
        this.FlutterError.FlutterError.setVisibility(8);
        this.FlutterError.ColorUtilsCompanion.setHasAction(true);
        DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
        SomaCellItemView somaCellItemView = this.FlutterError.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaCellItemView, "");
        DebounceClickListener.Companion.IsEnabledMessage(somaCellItemView, new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.ContactBankAccountViewHolder$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 119;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = ContactBankAccountViewHolder.IsEnabledMessageCompanion(this.IsEnabledMessage, p0);
                int i5 = ColorUtilsCompanion + 15;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        int i2 = ColorUtils + 51;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0029 A[PHI: r3
      0x0029: PHI (r3v2 kotlin.jvm.functions.Function1<br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankAccountContactCellVO, kotlin.Unit>) = 
      (r3v1 kotlin.jvm.functions.Function1<br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankAccountContactCellVO, kotlin.Unit>)
      (r3v4 kotlin.jvm.functions.Function1<br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankAccountContactCellVO, kotlin.Unit>)
     binds: [B:20:0x0027, B:17:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtils(br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.ContactBankAccountViewHolder r3, br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankAccountContactCellVO r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.ContactBankAccountViewHolder.Messages_gKt
            int r1 = r1 + 107
            int r2 = r1 % 128
            br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.ContactBankAccountViewHolder.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.functions.Function1<br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankAccountContactCellVO, kotlin.Unit> r3 = r3.IsEnabledMessageCompanion
            r1 = 44
            int r1 = r1 / 0
            if (r3 == 0) goto L2c
            goto L29
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.functions.Function1<br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankAccountContactCellVO, kotlin.Unit> r3 = r3.IsEnabledMessageCompanion
            if (r3 == 0) goto L2c
        L29:
            r3.invoke(r4)
        L2c:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            int r4 = br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.ContactBankAccountViewHolder.ColorUtils
            int r4 = r4 + 77
            int r1 = r4 % 128
            br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.ContactBankAccountViewHolder.Messages_gKt = r1
            int r4 = r4 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.ContactBankAccountViewHolder.ColorUtils(br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.ContactBankAccountViewHolder, br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankAccountContactCellVO):kotlin.Unit");
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final ContactBankAccountViewHolder contactBankAccountViewHolder = (ContactBankAccountViewHolder) objArr[0];
        final BankAccountContactCellVO bankAccountContactCellVO = (BankAccountContactCellVO) objArr[1];
        int i = 2 % 2;
        Object obj = null;
        contactBankAccountViewHolder.FlutterError.ColorUtilsCompanion.setOnClickListener(null);
        contactBankAccountViewHolder.FlutterError.ColorUtilsCompanion.setHasAction(false);
        contactBankAccountViewHolder.FlutterError.FlutterError.setVisibility(0);
        DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
        AppCompatImageView appCompatImageView = contactBankAccountViewHolder.FlutterError.FlutterError;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        DebounceClickListener.Companion.IsEnabledMessage(appCompatImageView, new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.ContactBankAccountViewHolder$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unitFlutterError;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 69;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    unitFlutterError = ContactBankAccountViewHolder.FlutterError(this.ColorUtils, bankAccountContactCellVO);
                    int i4 = 54 / 0;
                } else {
                    unitFlutterError = ContactBankAccountViewHolder.FlutterError(this.ColorUtils, bankAccountContactCellVO);
                }
                int i5 = IsEnabledMessageCompanion + 27;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 29 / 0;
                }
                return unitFlutterError;
            }
        });
        int i2 = Messages_gKt + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(ContactBankAccountViewHolder contactBankAccountViewHolder, BankAccountContactCellVO bankAccountContactCellVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(contactBankAccountViewHolder, "");
        Intrinsics.checkNotNullParameter(bankAccountContactCellVO, "");
        Function1<BankAccountContactCellVO, Unit> function1 = contactBankAccountViewHolder.ColorUtils;
        if (function1 != null) {
            function1.invoke(bankAccountContactCellVO);
        }
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 45;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private final void IsEnabledMessageCompanion(BankAccountContactCellVO p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.ColorUtilsCompanion.setTitle(p0.getHeading());
        this.FlutterError.ColorUtilsCompanion.setIconTint(ContextCompat.getColor(ColorUtils(), R.color.IsEnabledMessageCompanion));
        this.FlutterError.ColorUtilsCompanion.setDescription(ColorUtils().getString(R.string.IsEnabledMessage, p0.getAgency(), p0.getBankAccount()));
        this.FlutterError.ColorUtilsCompanion.setIconResource(R.drawable.ColorUtils);
        int i4 = ColorUtils + 61;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(BankAccountContactCellVO p0) {
        FlutterError(1285074802, new Object[]{this, p0}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -1285074802, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
    }

    private static final Context IsEnabledMessageCompanion(ContactBankAccountViewHolder contactBankAccountViewHolder) {
        return (Context) FlutterError(-1621447635, new Object[]{contactBankAccountViewHolder}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 1621447636, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Context ColorUtilsCompanion(ContactBankAccountViewHolder contactBankAccountViewHolder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Context context = (Context) FlutterError(-1621447635, new Object[]{contactBankAccountViewHolder}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 1621447636, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
        int i4 = Messages_gKt + 93;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return context;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(ContactBankAccountViewHolder contactBankAccountViewHolder, BankAccountContactCellVO bankAccountContactCellVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(contactBankAccountViewHolder, bankAccountContactCellVO);
        if (i3 != 0) {
            int i4 = 4 / 0;
        }
        int i5 = ColorUtils + 77;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(ContactBankAccountViewHolder contactBankAccountViewHolder, BankAccountContactCellVO bankAccountContactCellVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(contactBankAccountViewHolder, bankAccountContactCellVO);
        int i4 = ColorUtils + 117;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }
}

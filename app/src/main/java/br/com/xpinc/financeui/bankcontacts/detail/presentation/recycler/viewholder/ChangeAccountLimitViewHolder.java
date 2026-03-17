package br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.DebounceClickListener;
import br.com.xpinc.financeui.bankcontacts.contacts.databinding.ViewFinanceChangeLimitBinding;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.ChangeLimitCTACellVO;
import com.xpinc.soma.typography.LinkText;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u001f\u0010\u0014\u001a\u0006*\u00020\u00100\u00108CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\f\u0010\u0013"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/recycler/viewholder/ChangeAccountLimitViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/databinding/ViewFinanceChangeLimitBinding;", "p0", "Lkotlin/Function0;", "", "p1", "<init>", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/databinding/ViewFinanceChangeLimitBinding;Lkotlin/jvm/functions/Function0;)V", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/ChangeLimitCTACellVO;", "IsEnabledMessage", "(Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/ChangeLimitCTACellVO;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/financeui/bankcontacts/contacts/databinding/ViewFinanceChangeLimitBinding;", "ColorUtils", "Lkotlin/jvm/functions/Function0;", "Landroid/content/Context;", "FlutterError", "Lkotlin/Lazy;", "()Landroid/content/Context;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ChangeAccountLimitViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ViewFinanceChangeLimitBinding ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion;
    private final Function0<Unit> IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChangeAccountLimitViewHolder(ViewFinanceChangeLimitBinding viewFinanceChangeLimitBinding, Function0<Unit> function0) {
        super(viewFinanceChangeLimitBinding.getRoot());
        Intrinsics.checkNotNullParameter(viewFinanceChangeLimitBinding, "");
        this.ColorUtils = viewFinanceChangeLimitBinding;
        this.IsEnabledMessage = function0;
        this.IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.ChangeAccountLimitViewHolder$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 49;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                ChangeAccountLimitViewHolder changeAccountLimitViewHolder = this.ColorUtils;
                if (i3 != 0) {
                    return ChangeAccountLimitViewHolder.FlutterError(changeAccountLimitViewHolder);
                }
                ChangeAccountLimitViewHolder.FlutterError(changeAccountLimitViewHolder);
                throw null;
            }
        });
    }

    private final Context ColorUtilsCompanion() {
        Context context;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            context = (Context) this.IsEnabledMessageCompanion.getValue();
            int i3 = 39 / 0;
        } else {
            context = (Context) this.IsEnabledMessageCompanion.getValue();
        }
        int i4 = ColorUtils + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return context;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Context ColorUtils(ChangeAccountLimitViewHolder changeAccountLimitViewHolder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(changeAccountLimitViewHolder, "");
            changeAccountLimitViewHolder.ColorUtils.getRoot().getContext();
            throw null;
        }
        Intrinsics.checkNotNullParameter(changeAccountLimitViewHolder, "");
        Context context = changeAccountLimitViewHolder.ColorUtils.getRoot().getContext();
        int i3 = ColorUtils + 47;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 32 / 0;
        }
        return context;
    }

    private static final Unit ColorUtilsCompanion(ChangeAccountLimitViewHolder changeAccountLimitViewHolder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(changeAccountLimitViewHolder, "");
            Function0<Unit> function0 = changeAccountLimitViewHolder.IsEnabledMessage;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(changeAccountLimitViewHolder, "");
        Function0<Unit> function02 = changeAccountLimitViewHolder.IsEnabledMessage;
        if (function02 != null) {
            function02.invoke();
            int i3 = ColorUtils + 3;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        Unit unit = Unit.INSTANCE;
        int i5 = ColorUtils + 9;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    public final void IsEnabledMessage(ChangeLimitCTACellVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.ColorUtilsCompanion.setText(p0.getAmount());
        this.ColorUtils.ColorUtils.setText(ColorUtilsCompanion().getString(p0.getHeading()));
        this.ColorUtils.IsEnabledMessageCompanion.setText(ColorUtilsCompanion().getString(p0.getAction()));
        DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
        LinkText linkText = this.ColorUtils.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(linkText, "");
        DebounceClickListener.Companion.IsEnabledMessage(linkText, new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.ChangeAccountLimitViewHolder$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 39;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                ChangeAccountLimitViewHolder changeAccountLimitViewHolder = this.IsEnabledMessageCompanion;
                if (i4 == 0) {
                    return ChangeAccountLimitViewHolder.IsEnabledMessageCompanion(changeAccountLimitViewHolder);
                }
                ChangeAccountLimitViewHolder.IsEnabledMessageCompanion(changeAccountLimitViewHolder);
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(ChangeAccountLimitViewHolder changeAccountLimitViewHolder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(changeAccountLimitViewHolder);
        int i4 = ColorUtils + 19;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Context FlutterError(ChangeAccountLimitViewHolder changeAccountLimitViewHolder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Context contextColorUtils = ColorUtils(changeAccountLimitViewHolder);
        int i4 = IsEnabledMessageCompanion + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return contextColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

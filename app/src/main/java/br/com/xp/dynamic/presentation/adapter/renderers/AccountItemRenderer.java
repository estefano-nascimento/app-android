package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicItemView;
import br.com.xp.dynamic.data.model.AccountItemVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/AccountItemRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ItemViewHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Lbr/com/xp/dynamic/presentation/adapter/renderers/AccountItemRenderer$AccountItemClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;Lbr/com/xp/dynamic/presentation/adapter/renderers/AccountItemRenderer$AccountItemClickListener;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/ItemViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/ItemViewHolder;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/AccountItemRenderer$AccountItemClickListener;", "getListener", "()Lbr/com/xp/dynamic/presentation/adapter/renderers/AccountItemRenderer$AccountItemClickListener;", "AccountItemClickListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AccountItemRenderer extends ViewRenderer<ItemViewHolder> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Context context;
    private final AccountItemClickListener listener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/AccountItemRenderer$AccountItemClickListener;", "", "", "action", "", "onAccountItemClick", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface AccountItemClickListener {
        void onAccountItemClick(String action);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountItemRenderer(Context context, DynamicComponent dynamicComponent, AccountItemClickListener accountItemClickListener) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        Intrinsics.checkNotNullParameter(accountItemClickListener, "");
        this.context = context;
        this.listener = accountItemClickListener;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 77;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (ItemViewHolder) viewHolder, z, i);
        if (i4 == 0) {
            throw null;
        }
        int i5 = ColorUtils + 65;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 76 / 0;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ItemViewHolder itemViewHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 == 0) {
            int i4 = 11 / 0;
        }
        return itemViewHolderCreateViewHolder;
    }

    public final void bindView(final SimpleVO model, ItemViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        holder.getItem().setSimpleVO(model);
        holder.getItem().setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.AccountItemRenderer$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 29;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    AccountItemRenderer.m164$r8$lambda$iQzSHHoDWTX28hwYwyVXgNlJmA(this.f$0, model, view);
                    int i4 = 22 / 0;
                } else {
                    AccountItemRenderer.m164$r8$lambda$iQzSHHoDWTX28hwYwyVXgNlJmA(this.f$0, model, view);
                }
                int i5 = IsEnabledMessageCompanion + 119;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 51 / 0;
                }
            }
        });
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final ItemViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Object obj = null;
        ItemViewHolder itemViewHolder = new ItemViewHolder(new XPDynamicItemView(this.context, null));
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return itemViewHolder;
        }
        obj.hashCode();
        throw null;
    }

    private static final void bindView$lambda$0(AccountItemRenderer accountItemRenderer, SimpleVO simpleVO, View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(accountItemRenderer, "");
        Intrinsics.checkNotNullParameter(simpleVO, "");
        AccountItemClickListener accountItemClickListener = accountItemRenderer.listener;
        Object objConvertValue = new ObjectMapper().convertValue(simpleVO.getValue(), (Class<Object>) AccountItemVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.AccountItemVO");
        }
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        accountItemClickListener.onAccountItemClick(((AccountItemVO) objConvertValue).getAction());
        int i4 = IsEnabledMessageCompanion + 97;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 90 / 0;
        }
    }

    public final AccountItemClickListener getListener() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 45;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        AccountItemClickListener accountItemClickListener = this.listener;
        int i4 = i2 + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return accountItemClickListener;
    }

    public final Context getContext() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.context;
        }
        throw null;
    }

    /* JADX INFO: renamed from: instrumented$0$bindView$-Lbr-com-xp-dynamic-data-model-SimpleVO-Lbr-com-xp-dynamic-presentation-adapter-renderers-ItemViewHolder-ZI-V, reason: not valid java name */
    private static /* synthetic */ void m165x36eebef5(AccountItemRenderer accountItemRenderer, SimpleVO simpleVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                bindView$lambda$0(accountItemRenderer, simpleVO, view);
                Callback.onClick_exit();
            } else {
                bindView$lambda$0(accountItemRenderer, simpleVO, view);
                Callback.onClick_exit();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$iQzSH-HoDWTX28hwYwyVXgNlJmA, reason: not valid java name */
    public static /* synthetic */ void m164$r8$lambda$iQzSHHoDWTX28hwYwyVXgNlJmA(AccountItemRenderer accountItemRenderer, SimpleVO simpleVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        m165x36eebef5(accountItemRenderer, simpleVO, view);
        int i4 = ColorUtils + 91;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}

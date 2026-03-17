package br.com.xpinc.financeui.bankcontacts.contacts.presentation.pattern;

import android.content.Context;
import br.com.xpinc.mobile.commons.navigation.finance.ted.TedNavigationMediator;
import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import com.squareup.moshi.Moshi;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/pattern/TedNavigationMediatorImpl;", "Lbr/com/xpinc/mobile/commons/navigation/finance/ted/TedNavigationMediator;", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "p1", "Lcom/squareup/moshi/Moshi;", "p2", "<init>", "(Landroid/content/Context;Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;Lcom/squareup/moshi/Moshi;)V", "ColorUtils", "Landroid/content/Context;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "FlutterError", "Lcom/squareup/moshi/Moshi;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TedNavigationMediatorImpl implements TedNavigationMediator {
    private final Context ColorUtils;
    private final Moshi FlutterError;
    private final Navigator IsEnabledMessage;

    @Inject
    public TedNavigationMediatorImpl(Context context, Navigator navigator, Moshi moshi) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(navigator, "");
        Intrinsics.checkNotNullParameter(moshi, "");
        this.ColorUtils = context;
        this.IsEnabledMessage = navigator;
        this.FlutterError = moshi;
    }
}

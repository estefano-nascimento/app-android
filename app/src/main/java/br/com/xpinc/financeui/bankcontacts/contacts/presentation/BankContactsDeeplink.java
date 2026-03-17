package br.com.xpinc.financeui.bankcontacts.contacts.presentation;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import br.com.xpinc.deeplinkhandler.XpFinanceDeepLink;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.BankTransferContactsLobbyType;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\t\u001a\u00020\u000f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsDeeplink;", "Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroid/net/Uri;", "p1", "Landroid/content/Intent;", "IsEnabledMessageCompanion", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/content/Intent;", "", "FlutterError", "()Ljava/lang/String;", "IsEnabledMessage", "", "()Z", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankContactsDeeplink implements XpFinanceDeepLink {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public BankContactsDeeplink() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsDeeplink$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.deeplinkhandler.XpFinanceDeepLink
    public final Intent IsEnabledMessageCompanion(Context p0, Uri p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            BankContactsActivity.Companion companion = BankContactsActivity.INSTANCE;
            BankTransferContactsLobbyType.Companion companion2 = BankTransferContactsLobbyType.INSTANCE;
            return BankContactsActivity.Companion.IsEnabledMessageCompanion(p0, BankTransferContactsLobbyType.Companion.ColorUtilsCompanion(p1.getQueryParameter("lobbyType")));
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        BankContactsActivity.Companion companion3 = BankContactsActivity.INSTANCE;
        BankTransferContactsLobbyType.Companion companion4 = BankTransferContactsLobbyType.INSTANCE;
        BankContactsActivity.Companion.IsEnabledMessageCompanion(p0, BankTransferContactsLobbyType.Companion.ColorUtilsCompanion(p1.getQueryParameter("lobbyType")));
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.deeplinkhandler.XpFinanceDeepLink
    public final boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 53;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return true;
        }
        throw null;
    }

    @Override // br.com.xpinc.deeplinkhandler.XpFinanceDeepLink
    public final boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 81;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    @Override // br.com.xpinc.deeplinkhandler.XpFinanceDeepLink
    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return "/bankcontacts";
        }
        throw null;
    }

    static {
        int i = FlutterError + 85;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}

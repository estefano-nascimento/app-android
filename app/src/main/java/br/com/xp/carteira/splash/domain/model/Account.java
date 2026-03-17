package br.com.xp.carteira.splash.domain.model;

import android.os.Parcelable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0004"}, d2 = {"Lbr/com/xp/carteira/splash/domain/model/Account;", "Landroid/os/Parcelable;", "", "getFormattedDocument", "()Ljava/lang/String;", "getDocument", "document", "getTradingName", "tradingName", "getTradingAccount", "tradingAccount", "getType", "type", "getName", "name"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface Account extends Parcelable {
    String getDocument();

    String getFormattedDocument();

    String getName();

    String getTradingAccount();

    String getTradingName();

    String getType();
}

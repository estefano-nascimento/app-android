package br.com.xpinc.mobile.commons.navigation.internal;

import android.content.Context;
import android.content.Intent;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "p1", "Landroid/content/Intent;", "IsEnabledMessageCompanion", "(Landroid/content/Context;Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface Navigator {
    Intent IsEnabledMessageCompanion(Context p0, NavDirection p1);
}

package br.com.xpinc.mobile.commons.navigation.internal.domain.model;

import android.content.Context;
import android.content.Intent;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\n\b\u0000\u0010\u0002 \u0000*\u00020\u00012\u00020\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "T", "", "Landroid/content/Context;", "p0", "p1", "Landroid/content/Intent;", "ColorUtilsCompanion", "(Landroid/content/Context;Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IntentResolver<T extends NavDirection> {
    Intent ColorUtilsCompanion(Context p0, T p1);
}

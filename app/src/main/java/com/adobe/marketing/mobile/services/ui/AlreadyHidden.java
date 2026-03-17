package com.adobe.marketing.mobile.services.ui;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/AlreadyHidden;", "Lcom/adobe/marketing/mobile/services/ui/HideFailed;", "<init>", "()V"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AlreadyHidden extends HideFailed {
    public static final int $stable = 0;
    public static final AlreadyHidden INSTANCE = new AlreadyHidden();

    private AlreadyHidden() {
        super("Presentable is already hidden.", null);
    }
}

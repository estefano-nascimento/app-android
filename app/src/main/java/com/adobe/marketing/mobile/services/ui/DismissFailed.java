package com.adobe.marketing.mobile.services.ui;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0002\t\n"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/DismissFailed;", "Lcom/adobe/marketing/mobile/services/ui/PresentationError;", "", Constants.REASON, "<init>", "(Ljava/lang/String;)V", "Ljava/lang/String;", "getReason", "()Ljava/lang/String;", "Lcom/adobe/marketing/mobile/services/ui/AlreadyDismissed;", "Lcom/adobe/marketing/mobile/services/ui/NoActivityToDetachFrom;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class DismissFailed implements PresentationError {
    public static final int $stable = 0;
    private final String reason;

    private DismissFailed(String str) {
        this.reason = str;
    }

    public final String getReason() {
        return this.reason;
    }

    public /* synthetic */ DismissFailed(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }
}

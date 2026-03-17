package com.adobe.marketing.mobile.services.ui.alert;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001:\u0001\u000fB-\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\t\u001a\u0004\b\f\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\u000e\u0010\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/alert/AlertSettings;", "", "", "title", "message", "positiveButtonText", "negativeButtonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "getNegativeButtonText", "getPositiveButtonText", "getTitle", "Builder"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AlertSettings {
    public static final int $stable = 0;
    private final String message;
    private final String negativeButtonText;
    private final String positiveButtonText;
    private final String title;

    private AlertSettings(String str, String str2, String str3, String str4) {
        this.title = str;
        this.message = str2;
        this.positiveButtonText = str3;
        this.negativeButtonText = str4;
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\tR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\rR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\rR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0016\u0010\f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/alert/AlertSettings$Builder;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/services/ui/alert/AlertSettings;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/adobe/marketing/mobile/services/ui/alert/AlertSettings;", "", "message", "(Ljava/lang/String;)Lcom/adobe/marketing/mobile/services/ui/alert/AlertSettings$Builder;", "negativeButtonText", "positiveButtonText", "title", "Ljava/lang/String;"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        private String negativeButtonText;
        private String positiveButtonText;
        private String title = "";
        private String message = "";

        public final Builder title(String title) {
            Intrinsics.checkNotNullParameter(title, "");
            this.title = title;
            return this;
        }

        public final Builder message(String message) {
            Intrinsics.checkNotNullParameter(message, "");
            this.message = message;
            return this;
        }

        public final Builder positiveButtonText(String positiveButtonText) {
            Intrinsics.checkNotNullParameter(positiveButtonText, "");
            this.positiveButtonText = positiveButtonText;
            return this;
        }

        public final Builder negativeButtonText(String negativeButtonText) {
            Intrinsics.checkNotNullParameter(negativeButtonText, "");
            this.negativeButtonText = negativeButtonText;
            return this;
        }

        public final AlertSettings build() {
            if (this.positiveButtonText == null && this.negativeButtonText == null) {
                throw new IllegalArgumentException("At least one button must be defined.");
            }
            return new AlertSettings(this.title, this.message, this.positiveButtonText, this.negativeButtonText, null);
        }
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getPositiveButtonText() {
        return this.positiveButtonText;
    }

    public final String getNegativeButtonText() {
        return this.negativeButtonText;
    }

    public final String getMessage() {
        return this.message;
    }

    public /* synthetic */ AlertSettings(String str, String str2, String str3, String str4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4);
    }
}

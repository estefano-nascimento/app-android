package com.adobe.marketing.mobile.services.ui.floatingbutton;

import android.graphics.Bitmap;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u0001\u0015B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\b\u001a\u00020\u00078\u0007¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings;", "", "", "height", "width", "Landroid/graphics/Bitmap;", "initialGraphic", "", "cornerRadius", "<init>", "(IILandroid/graphics/Bitmap;F)V", CoreConstants.Wrapper.Type.FLUTTER, "getCornerRadius", "()F", "I", "getHeight", "()I", "Landroid/graphics/Bitmap;", "getInitialGraphic", "()Landroid/graphics/Bitmap;", "getWidth", "Builder"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FloatingButtonSettings {
    public static final int $stable = 8;
    private final float cornerRadius;
    private final int height;
    private final Bitmap initialGraphic;
    private final int width;

    private FloatingButtonSettings(int i, int i2, Bitmap bitmap, float f) {
        this.height = i;
        this.width = i2;
        this.initialGraphic = bitmap;
        this.cornerRadius = f;
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\fR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0011R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R\u0016\u0010\u0010\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings$Builder;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings;", "", "cornerRadius", "(F)Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings$Builder;", "", "height", "(I)Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings$Builder;", "Landroid/graphics/Bitmap;", "initialGraphic", "(Landroid/graphics/Bitmap;)Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings$Builder;", "width", CoreConstants.Wrapper.Type.FLUTTER, "I", "Landroid/graphics/Bitmap;"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        private Bitmap initialGraphic;
        private int height = 56;
        private int width = 56;
        private float cornerRadius = 5.0f;

        public final Builder height(int height) {
            this.height = height;
            return this;
        }

        public final Builder width(int width) {
            this.width = width;
            return this;
        }

        public final Builder cornerRadius(float cornerRadius) {
            this.cornerRadius = cornerRadius;
            return this;
        }

        public final Builder initialGraphic(Bitmap initialGraphic) {
            Intrinsics.checkNotNullParameter(initialGraphic, "");
            this.initialGraphic = initialGraphic;
            return this;
        }

        public final FloatingButtonSettings build() {
            Bitmap bitmap = this.initialGraphic;
            if (bitmap != null) {
                return new FloatingButtonSettings(this.height, this.width, bitmap, this.cornerRadius, null);
            }
            throw new IllegalArgumentException("Initial graphic must be set");
        }
    }

    public final int getWidth() {
        return this.width;
    }

    public final Bitmap getInitialGraphic() {
        return this.initialGraphic;
    }

    public final int getHeight() {
        return this.height;
    }

    public final float getCornerRadius() {
        return this.cornerRadius;
    }

    public /* synthetic */ FloatingButtonSettings(int i, int i2, Bitmap bitmap, float f, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, bitmap, f);
    }
}

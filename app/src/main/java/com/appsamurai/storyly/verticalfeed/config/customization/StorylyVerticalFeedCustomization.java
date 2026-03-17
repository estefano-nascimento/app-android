package com.appsamurai.storyly.verticalfeed.config.customization;

import android.graphics.drawable.Drawable;
import com.appsamurai.storyly.config.styling.story.a;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0001@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\u00020\u00068\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\"\u0010\u0010\u001a\u00020\u00068\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\b\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/config/customization/StorylyVerticalFeedCustomization;", "Lcom/appsamurai/storyly/config/styling/story/a;", "Lcom/appsamurai/storyly/verticalfeed/config/customization/StorylyVerticalFeedCustomization$Builder;", "builder", "<init>", "(Lcom/appsamurai/storyly/verticalfeed/config/customization/StorylyVerticalFeedCustomization$Builder;)V", "", "isProgressBarVisible", "Z", "isProgressBarVisible$storyly_release", "()Z", "setProgressBarVisible$storyly_release", "(Z)V", "isLikeButtonVisible", "isLikeButtonVisible$storyly_release", "setLikeButtonVisible$storyly_release", "isShareButtonVisible", "isShareButtonVisible$storyly_release", "setShareButtonVisible$storyly_release", "Landroid/graphics/drawable/Drawable;", "likeButtonIcon", "Landroid/graphics/drawable/Drawable;", "getLikeButtonIcon$storyly_release", "()Landroid/graphics/drawable/Drawable;", "setLikeButtonIcon$storyly_release", "(Landroid/graphics/drawable/Drawable;)V", "Builder"}, k = 1, mv = {1, 5, 1})
public final class StorylyVerticalFeedCustomization extends a {
    private boolean isLikeButtonVisible;
    private boolean isProgressBarVisible;
    private boolean isShareButtonVisible;
    private Drawable likeButtonIcon;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\f\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\u00020\u00048\u0001@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0017\u001a\u00020\u00048\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\"\u0010\u001a\u001a\u00020\u00048\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R$\u0010\u001d\u001a\u0004\u0018\u00010\n8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\""}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/config/customization/StorylyVerticalFeedCustomization$Builder;", "Lcom/appsamurai/storyly/config/styling/story/a$a;", "<init>", "()V", "", "isVisible", "setProgressBarVisibility", "(Z)Lcom/appsamurai/storyly/verticalfeed/config/customization/StorylyVerticalFeedCustomization$Builder;", "setLikeButtonVisibility", "setShareButtonVisibility", "Landroid/graphics/drawable/Drawable;", "icon", "setLikeButtonIcon", "(Landroid/graphics/drawable/Drawable;)Lcom/appsamurai/storyly/verticalfeed/config/customization/StorylyVerticalFeedCustomization$Builder;", "Lcom/appsamurai/storyly/verticalfeed/config/customization/StorylyVerticalFeedCustomization;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/appsamurai/storyly/verticalfeed/config/customization/StorylyVerticalFeedCustomization;", "isProgressBarVisible", "Z", "isProgressBarVisible$storyly_release", "()Z", "setProgressBarVisible$storyly_release", "(Z)V", "isLikeButtonVisible", "isLikeButtonVisible$storyly_release", "setLikeButtonVisible$storyly_release", "isShareButtonVisible", "isShareButtonVisible$storyly_release", "setShareButtonVisible$storyly_release", "likeButtonIcon", "Landroid/graphics/drawable/Drawable;", "getLikeButtonIcon$storyly_release", "()Landroid/graphics/drawable/Drawable;", "setLikeButtonIcon$storyly_release", "(Landroid/graphics/drawable/Drawable;)V"}, k = 1, mv = {1, 5, 1})
    public static final class Builder extends a.C0144a<Builder> {
        private Drawable likeButtonIcon;
        private boolean isProgressBarVisible = true;
        private boolean isLikeButtonVisible = true;
        private boolean isShareButtonVisible = true;

        public final Builder setLikeButtonIcon(Drawable icon) {
            setCloseButtonIcon$storyly_release(icon);
            return this;
        }

        @Override // com.appsamurai.storyly.config.styling.story.a.C0144a
        public final StorylyVerticalFeedCustomization build() {
            return new StorylyVerticalFeedCustomization(this);
        }

        public final void setShareButtonVisible$storyly_release(boolean z) {
            this.isShareButtonVisible = z;
        }

        public final Builder setShareButtonVisibility(boolean isVisible) {
            this.isShareButtonVisible = isVisible;
            return this;
        }

        public final void setProgressBarVisible$storyly_release(boolean z) {
            this.isProgressBarVisible = z;
        }

        public final Builder setProgressBarVisibility(boolean isVisible) {
            this.isProgressBarVisible = isVisible;
            return this;
        }

        public final void setLikeButtonVisible$storyly_release(boolean z) {
            this.isLikeButtonVisible = z;
        }

        public final Builder setLikeButtonVisibility(boolean isVisible) {
            this.isLikeButtonVisible = isVisible;
            return this;
        }

        public final void setLikeButtonIcon$storyly_release(Drawable drawable) {
            this.likeButtonIcon = drawable;
        }

        /* JADX INFO: renamed from: isShareButtonVisible$storyly_release, reason: from getter */
        public final boolean getIsShareButtonVisible() {
            return this.isShareButtonVisible;
        }

        /* JADX INFO: renamed from: isProgressBarVisible$storyly_release, reason: from getter */
        public final boolean getIsProgressBarVisible() {
            return this.isProgressBarVisible;
        }

        /* JADX INFO: renamed from: isLikeButtonVisible$storyly_release, reason: from getter */
        public final boolean getIsLikeButtonVisible() {
            return this.isLikeButtonVisible;
        }

        /* JADX INFO: renamed from: getLikeButtonIcon$storyly_release, reason: from getter */
        public final Drawable getLikeButtonIcon() {
            return this.likeButtonIcon;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StorylyVerticalFeedCustomization(Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "");
        this.isProgressBarVisible = builder.getIsProgressBarVisible();
        this.isLikeButtonVisible = builder.getIsLikeButtonVisible();
        this.isShareButtonVisible = builder.getIsShareButtonVisible();
        this.likeButtonIcon = builder.getLikeButtonIcon();
    }

    public final void setShareButtonVisible$storyly_release(boolean z) {
        this.isShareButtonVisible = z;
    }

    public final void setProgressBarVisible$storyly_release(boolean z) {
        this.isProgressBarVisible = z;
    }

    public final void setLikeButtonVisible$storyly_release(boolean z) {
        this.isLikeButtonVisible = z;
    }

    public final void setLikeButtonIcon$storyly_release(Drawable drawable) {
        this.likeButtonIcon = drawable;
    }

    /* JADX INFO: renamed from: isShareButtonVisible$storyly_release, reason: from getter */
    public final boolean getIsShareButtonVisible() {
        return this.isShareButtonVisible;
    }

    /* JADX INFO: renamed from: isProgressBarVisible$storyly_release, reason: from getter */
    public final boolean getIsProgressBarVisible() {
        return this.isProgressBarVisible;
    }

    /* JADX INFO: renamed from: isLikeButtonVisible$storyly_release, reason: from getter */
    public final boolean getIsLikeButtonVisible() {
        return this.isLikeButtonVisible;
    }

    /* JADX INFO: renamed from: getLikeButtonIcon$storyly_release, reason: from getter */
    public final Drawable getLikeButtonIcon() {
        return this.likeButtonIcon;
    }
}
